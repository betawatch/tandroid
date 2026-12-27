// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dr5 {
    public static volatile dr5[] g = new dr5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final cr5 b;
    public final cr5 c;
    public final cr5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public dr5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new cr5(i);
        this.c = new cr5(i);
        this.d = new cr5(i);
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("hashtag_search_history" + i, 0);
        this.e = sharedPreferences;
        int i2 = sharedPreferences.getInt("count", 0);
        arrayList.clear();
        arrayList.ensureCapacity(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            String string = sharedPreferences.getString("e_" + i3, "");
            if (!string.startsWith("#") && !string.startsWith("$")) {
                string = "#".concat(string);
            }
            arrayList.add(string);
        }
    }

    public static dr5 a(int i) {
        dr5 dr5Var;
        dr5 dr5Var2 = g[i];
        if (dr5Var2 != null) {
            return dr5Var2;
        }
        synchronized (h[i]) {
            dr5Var = g[i];
            if (dr5Var == null) {
                dr5[] dr5VarArr = g;
                dr5 dr5Var3 = new dr5(i);
                dr5VarArr[i] = dr5Var3;
                dr5Var = dr5Var3;
            }
        }
        return dr5Var;
    }

    public final cr5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        zq4.h("Unknown search type");
        return null;
    }

    public final void c(String str) {
        if (str.startsWith("#") || str.startsWith("$")) {
            ArrayList arrayList = this.f;
            int indexOf = arrayList.indexOf(str);
            if (indexOf != -1) {
                if (indexOf == 0) {
                    return;
                } else {
                    arrayList.remove(indexOf);
                }
            }
            arrayList.add(0, str);
            if (arrayList.size() >= 100) {
                arrayList.subList(99, arrayList.size()).clear();
            }
            d();
        }
    }

    public final void d() {
        SharedPreferences.Editor edit = this.e.edit();
        edit.clear();
        ArrayList arrayList = this.f;
        edit.putInt("count", arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            edit.putString(uwb.i(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final dr5 dr5Var;
        zxc zxcVar;
        final cr5 b = b(i2);
        String str5 = b.k;
        if (str5 == null && str == null) {
            return;
        }
        if (str == null) {
            str2 = str5;
        } else {
            if (str.isEmpty()) {
                return;
            }
            if (!TextUtils.equals(str, b.k)) {
                b.a();
            } else if (b.f) {
                return;
            }
            str2 = str;
        }
        b.k = str2;
        int indexOf = str2.indexOf(64);
        TLObject tLObject = null;
        if (indexOf >= 0) {
            String substring = str2.substring(indexOf + 1);
            str3 = str2.substring(0, indexOf);
            str4 = substring;
        } else {
            str3 = str2;
            str4 = null;
        }
        b.f = true;
        boolean isEmpty = TextUtils.isEmpty(str4);
        int i4 = this.a;
        if (isEmpty) {
            dr5Var = this;
        } else {
            TLObject g2 = wp7.w1(i4).g2(str4);
            if (g2 == null) {
                ktd a = wp7.w1(i4).e2().a(str4, null, new ege() { // from class: yq5
                    @Override // ege
                    public final void a(Object obj) {
                        dr5 dr5Var2 = dr5.this;
                        int i5 = dr5Var2.a;
                        cr5 cr5Var = b;
                        String str6 = cr5Var.k;
                        String str7 = str2;
                        if (TextUtils.equals(str6, str7)) {
                            TLObject g22 = wp7.w1(i5).g2(str4);
                            int i6 = i;
                            if (g22 != null) {
                                dr5Var2.e(i6, i2, i3, str7);
                                return;
                            }
                            if (r5[0] == cr5Var.e) {
                                cr5Var.e = null;
                                cr5Var.f = false;
                                cr5Var.n = true;
                                cr5Var.m = 0;
                                q28.f(i5).k(q28.K0, Integer.valueOf(i6), Integer.valueOf(cr5Var.m), Boolean.valueOf(cr5Var.n), Integer.valueOf(cr5Var.b()), Integer.valueOf(cr5Var.l), 0);
                            }
                        }
                    }
                });
                b.e = a;
                final Runnable[] runnableArr = {a};
                return;
            }
            dr5Var = this;
            tLObject = g2;
        }
        if (i2 == 1) {
            i9d i9dVar = new i9d();
            i9dVar.limit = 21;
            i9dVar.q = str2;
            i9dVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            i9dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
            zxcVar = i9dVar;
            if (b.i != null) {
                i9dVar.offset_rate = b.g;
                i9dVar.offset_id = b.h;
                i9dVar.offset_peer = wp7.w1(i4).q1(b.i);
                zxcVar = i9dVar;
            }
        } else if (tLObject != null) {
            f9d f9dVar = new f9d();
            f9dVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            f9dVar.peer = wp7.o1(tLObject);
            f9dVar.q = str3;
            f9dVar.limit = 21;
            int i5 = b.h;
            zxcVar = f9dVar;
            if (i5 != 0) {
                f9dVar.offset_id = i5;
                zxcVar = f9dVar;
            }
        } else {
            zxc zxcVar2 = new zxc();
            zxcVar2.flags |= 1;
            zxcVar2.hashtag = str2;
            zxcVar2.limit = 21;
            zxcVar2.offset_peer = new TLRPC.TL_inputPeerEmpty();
            zxcVar = zxcVar2;
            if (b.i != null) {
                zxcVar2.offset_rate = b.g;
                zxcVar2.offset_id = b.h;
                zxcVar2.offset_peer = wp7.w1(i4).q1(b.i);
                zxcVar = zxcVar2;
            }
        }
        int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(zxcVar, new RequestDelegate() { // from class: zq5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                    return;
                }
                final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                final ArrayList arrayList = new ArrayList();
                ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    final dr5 dr5Var2 = dr5.this;
                    if (i6 >= size) {
                        final int[] iArr = r4;
                        final cr5 cr5Var = b;
                        final int i7 = i;
                        final int i8 = i3;
                        an.h3(new Runnable() { // from class: ar5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i9 = dr5.this.a;
                                int i10 = iArr[0];
                                cr5 cr5Var2 = cr5Var;
                                int i11 = cr5Var2.d;
                                HashMap hashMap = cr5Var2.b;
                                if (i10 == i11) {
                                    cr5Var2.d = -1;
                                    cr5Var2.f = false;
                                    TLRPC.messages_Messages messages_messages2 = messages_messages;
                                    cr5Var2.g = messages_messages2.next_rate;
                                    ArrayList arrayList3 = arrayList;
                                    int size2 = arrayList3.size();
                                    int i12 = 0;
                                    while (i12 < size2) {
                                        Object obj = arrayList3.get(i12);
                                        i12++;
                                        hh7 hh7Var = (hh7) obj;
                                        br5 br5Var = new br5(hh7Var.k);
                                        Integer num = (Integer) hashMap.get(br5Var);
                                        if (num == null) {
                                            int i13 = cr5Var2.j;
                                            cr5Var2.j = i13 - 1;
                                            num = Integer.valueOf(i13);
                                            hashMap.put(br5Var, num);
                                            cr5Var2.a.add(hh7Var);
                                        }
                                        TLRPC.Message message = hh7Var.k;
                                        message.realId = message.id;
                                        message.id = num.intValue();
                                    }
                                    if (!messages_messages2.messages.isEmpty()) {
                                        TLRPC.Message message2 = (TLRPC.Message) w50.g(1, messages_messages2.messages);
                                        cr5Var2.h = message2.realId;
                                        cr5Var2.i = message2.peer_id;
                                    }
                                    ms7.b0(i9).r1(messages_messages2.users, messages_messages2.chats, true, true);
                                    wp7.w1(i9).q4(messages_messages2.users, false);
                                    wp7.w1(i9).j4(messages_messages2.chats, false);
                                    cr5Var2.n = messages_messages2.messages.size() < 21;
                                    cr5Var2.m = Math.max(messages_messages2.count, messages_messages2.messages.size());
                                    q28 f = q28.f(i9);
                                    Integer valueOf = Integer.valueOf(arrayList3.size());
                                    int i14 = i7;
                                    f.k(q28.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                    q28.f(i9).k(q28.K0, Integer.valueOf(i14), Integer.valueOf(cr5Var2.m), Boolean.valueOf(cr5Var2.n), Integer.valueOf(cr5Var2.b()), Integer.valueOf(cr5Var2.l), 0);
                                }
                            }
                        });
                        return;
                    }
                    TLRPC.Message message = arrayList2.get(i6);
                    i6++;
                    hh7 hh7Var = new hh7(dr5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                    if (hh7Var.J2()) {
                        hh7Var.V2 = true;
                    }
                    hh7Var.Y5(str2, false);
                    arrayList.add(hh7Var);
                }
            }
        });
        b.d = sendRequest;
        final int[] iArr = {sendRequest};
    }
}
