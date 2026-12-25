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
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kr5 {
    public static volatile kr5[] g = new kr5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final jr5 b;
    public final jr5 c;
    public final jr5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public kr5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new jr5(i);
        this.c = new jr5(i);
        this.d = new jr5(i);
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

    public static kr5 a(int i) {
        kr5 kr5Var;
        kr5 kr5Var2 = g[i];
        if (kr5Var2 != null) {
            return kr5Var2;
        }
        synchronized (h[i]) {
            kr5Var = g[i];
            if (kr5Var == null) {
                kr5[] kr5VarArr = g;
                kr5 kr5Var3 = new kr5(i);
                kr5VarArr[i] = kr5Var3;
                kr5Var = kr5Var3;
            }
        }
        return kr5Var;
    }

    public final jr5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        hr4.g("Unknown search type");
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
            edit.putString(bxb.i(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final kr5 kr5Var;
        TLMethod_channels_searchPosts tLMethod_channels_searchPosts;
        final jr5 b = b(i2);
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
            kr5Var = this;
        } else {
            TLObject g2 = cq7.w1(i4).g2(str4);
            if (g2 == null) {
                vcc a = cq7.w1(i4).e2().a(str4, null, new cxc() { // from class: fr5
                    @Override // cxc
                    public final void a(Object obj) {
                        kr5 kr5Var2 = kr5.this;
                        int i5 = kr5Var2.a;
                        jr5 jr5Var = b;
                        String str6 = jr5Var.k;
                        String str7 = str2;
                        if (TextUtils.equals(str6, str7)) {
                            TLObject g22 = cq7.w1(i5).g2(str4);
                            int i6 = i;
                            if (g22 != null) {
                                kr5Var2.e(i6, i2, i3, str7);
                                return;
                            }
                            if (r5[0] == jr5Var.e) {
                                jr5Var.e = null;
                                jr5Var.f = false;
                                jr5Var.n = true;
                                jr5Var.m = 0;
                                v28.f(i5).k(v28.K0, Integer.valueOf(i6), Integer.valueOf(jr5Var.m), Boolean.valueOf(jr5Var.n), Integer.valueOf(jr5Var.b()), Integer.valueOf(jr5Var.l), 0);
                            }
                        }
                    }
                });
                b.e = a;
                final Runnable[] runnableArr = {a};
                return;
            }
            kr5Var = this;
            tLObject = g2;
        }
        if (i2 == 1) {
            TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
            tLMethod_messages_searchGlobal.limit = 21;
            tLMethod_messages_searchGlobal.q = str2;
            tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
            tLMethod_channels_searchPosts = tLMethod_messages_searchGlobal;
            if (b.i != null) {
                tLMethod_messages_searchGlobal.offset_rate = b.g;
                tLMethod_messages_searchGlobal.offset_id = b.h;
                tLMethod_messages_searchGlobal.offset_peer = cq7.w1(i4).q1(b.i);
                tLMethod_channels_searchPosts = tLMethod_messages_searchGlobal;
            }
        } else if (tLObject != null) {
            TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
            tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tLMethod_messages_search.peer = cq7.o1(tLObject);
            tLMethod_messages_search.q = str3;
            tLMethod_messages_search.limit = 21;
            int i5 = b.h;
            tLMethod_channels_searchPosts = tLMethod_messages_search;
            if (i5 != 0) {
                tLMethod_messages_search.offset_id = i5;
                tLMethod_channels_searchPosts = tLMethod_messages_search;
            }
        } else {
            TLMethod_channels_searchPosts tLMethod_channels_searchPosts2 = new TLMethod_channels_searchPosts();
            tLMethod_channels_searchPosts2.flags |= 1;
            tLMethod_channels_searchPosts2.hashtag = str2;
            tLMethod_channels_searchPosts2.limit = 21;
            tLMethod_channels_searchPosts2.offset_peer = new TLRPC.TL_inputPeerEmpty();
            tLMethod_channels_searchPosts = tLMethod_channels_searchPosts2;
            if (b.i != null) {
                tLMethod_channels_searchPosts2.offset_rate = b.g;
                tLMethod_channels_searchPosts2.offset_id = b.h;
                tLMethod_channels_searchPosts2.offset_peer = cq7.w1(i4).q1(b.i);
                tLMethod_channels_searchPosts = tLMethod_channels_searchPosts2;
            }
        }
        int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(tLMethod_channels_searchPosts, new RequestDelegate() { // from class: gr5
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
                    final kr5 kr5Var2 = kr5.this;
                    if (i6 >= size) {
                        final int[] iArr = r4;
                        final jr5 jr5Var = b;
                        final int i7 = i;
                        final int i8 = i3;
                        cn.g3(new Runnable() { // from class: hr5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i9 = kr5.this.a;
                                int i10 = iArr[0];
                                jr5 jr5Var2 = jr5Var;
                                int i11 = jr5Var2.d;
                                HashMap hashMap = jr5Var2.b;
                                if (i10 == i11) {
                                    jr5Var2.d = -1;
                                    jr5Var2.f = false;
                                    TLRPC.messages_Messages messages_messages2 = messages_messages;
                                    jr5Var2.g = messages_messages2.next_rate;
                                    ArrayList arrayList3 = arrayList;
                                    int size2 = arrayList3.size();
                                    int i12 = 0;
                                    while (i12 < size2) {
                                        Object obj = arrayList3.get(i12);
                                        i12++;
                                        qh7 qh7Var = (qh7) obj;
                                        ir5 ir5Var = new ir5(qh7Var.k);
                                        Integer num = (Integer) hashMap.get(ir5Var);
                                        if (num == null) {
                                            int i13 = jr5Var2.j;
                                            jr5Var2.j = i13 - 1;
                                            num = Integer.valueOf(i13);
                                            hashMap.put(ir5Var, num);
                                            jr5Var2.a.add(qh7Var);
                                        }
                                        TLRPC.Message message = qh7Var.k;
                                        message.realId = message.id;
                                        message.id = num.intValue();
                                    }
                                    if (!messages_messages2.messages.isEmpty()) {
                                        TLRPC.Message message2 = (TLRPC.Message) y50.g(1, messages_messages2.messages);
                                        jr5Var2.h = message2.realId;
                                        jr5Var2.i = message2.peer_id;
                                    }
                                    qs7.a0(i9).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                    cq7.w1(i9).p4(messages_messages2.users, false);
                                    cq7.w1(i9).i4(messages_messages2.chats, false);
                                    jr5Var2.n = messages_messages2.messages.size() < 21;
                                    jr5Var2.m = Math.max(messages_messages2.count, messages_messages2.messages.size());
                                    v28 f = v28.f(i9);
                                    Integer valueOf = Integer.valueOf(arrayList3.size());
                                    int i14 = i7;
                                    f.k(v28.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                    v28.f(i9).k(v28.K0, Integer.valueOf(i14), Integer.valueOf(jr5Var2.m), Boolean.valueOf(jr5Var2.n), Integer.valueOf(jr5Var2.b()), Integer.valueOf(jr5Var2.l), 0);
                                }
                            }
                        });
                        return;
                    }
                    TLRPC.Message message = arrayList2.get(i6);
                    i6++;
                    qh7 qh7Var = new qh7(kr5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                    if (qh7Var.J2()) {
                        qh7Var.V2 = true;
                    }
                    qh7Var.Y5(str2, false);
                    arrayList.add(qh7Var);
                }
            }
        });
        b.d = sendRequest;
        final int[] iArr = {sendRequest};
    }
}
