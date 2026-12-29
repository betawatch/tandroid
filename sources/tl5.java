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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tl5 {
    public static volatile tl5[] g = new tl5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final sl5 b;
    public final sl5 c;
    public final sl5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public tl5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new sl5(i);
        this.c = new sl5(i);
        this.d = new sl5(i);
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

    public static tl5 a(int i) {
        tl5 tl5Var;
        tl5 tl5Var2 = g[i];
        if (tl5Var2 != null) {
            return tl5Var2;
        }
        synchronized (h[i]) {
            tl5Var = g[i];
            if (tl5Var == null) {
                tl5[] tl5VarArr = g;
                tl5 tl5Var3 = new tl5(i);
                tl5VarArr[i] = tl5Var3;
                tl5Var = tl5Var3;
            }
        }
        return tl5Var;
    }

    public final sl5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        gn4.h("Unknown search type");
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
            edit.putString(mob.j(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final tl5 tl5Var;
        fud fudVar;
        final sl5 b = b(i2);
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
            tl5Var = this;
        } else {
            TLObject g2 = mk7.w1(i4).g2(str4);
            if (g2 == null) {
                mre a = mk7.w1(i4).e2().a(str4, null, new ubf() { // from class: ol5
                    @Override // ubf
                    public final void a(Object obj) {
                        tl5 tl5Var2 = tl5.this;
                        int i5 = tl5Var2.a;
                        sl5 sl5Var = b;
                        String str6 = sl5Var.k;
                        String str7 = str2;
                        if (TextUtils.equals(str6, str7)) {
                            TLObject g22 = mk7.w1(i5).g2(str4);
                            int i6 = i;
                            if (g22 != null) {
                                tl5Var2.e(i6, i2, i3, str7);
                                return;
                            }
                            if (r5[0] == sl5Var.e) {
                                sl5Var.e = null;
                                sl5Var.f = false;
                                sl5Var.n = true;
                                sl5Var.m = 0;
                                ex7.f(i5).k(ex7.K0, Integer.valueOf(i6), Integer.valueOf(sl5Var.m), Boolean.valueOf(sl5Var.n), Integer.valueOf(sl5Var.b()), Integer.valueOf(sl5Var.l), 0);
                            }
                        }
                    }
                });
                b.e = a;
                final Runnable[] runnableArr = {a};
                return;
            }
            tl5Var = this;
            tLObject = g2;
        }
        if (i2 == 1) {
            n5e n5eVar = new n5e();
            n5eVar.limit = 21;
            n5eVar.q = str2;
            n5eVar.filter = new tic((byte) 2);
            n5eVar.offset_peer = new o8c();
            fudVar = n5eVar;
            if (b.i != null) {
                n5eVar.offset_rate = b.g;
                n5eVar.offset_id = b.h;
                n5eVar.offset_peer = mk7.w1(i4).p1(b.i);
                fudVar = n5eVar;
            }
        } else if (tLObject != null) {
            k5e k5eVar = new k5e();
            k5eVar.filter = new tic((byte) 2);
            k5eVar.peer = mk7.r1(tLObject);
            k5eVar.q = str3;
            k5eVar.limit = 21;
            int i5 = b.h;
            fudVar = k5eVar;
            if (i5 != 0) {
                k5eVar.offset_id = i5;
                fudVar = k5eVar;
            }
        } else {
            fud fudVar2 = new fud();
            fudVar2.flags |= 1;
            fudVar2.hashtag = str2;
            fudVar2.limit = 21;
            fudVar2.offset_peer = new o8c();
            fudVar = fudVar2;
            if (b.i != null) {
                fudVar2.offset_rate = b.g;
                fudVar2.offset_id = b.h;
                fudVar2.offset_peer = mk7.w1(i4).p1(b.i);
                fudVar = fudVar2;
            }
        }
        int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(fudVar, new RequestDelegate() { // from class: pl5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                if (!(tLObject2 instanceof ifd)) {
                    return;
                }
                final ifd ifdVar = (ifd) tLObject2;
                final ArrayList arrayList = new ArrayList();
                ArrayList<TLRPC.Message> arrayList2 = ifdVar.messages;
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    final tl5 tl5Var2 = tl5.this;
                    if (i6 >= size) {
                        final int[] iArr = r4;
                        final sl5 sl5Var = b;
                        final int i7 = i;
                        final int i8 = i3;
                        nm.h3(new Runnable() { // from class: ql5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i9 = tl5.this.a;
                                int i10 = iArr[0];
                                sl5 sl5Var2 = sl5Var;
                                int i11 = sl5Var2.d;
                                HashMap hashMap = sl5Var2.b;
                                if (i10 == i11) {
                                    sl5Var2.d = -1;
                                    sl5Var2.f = false;
                                    ifd ifdVar2 = ifdVar;
                                    sl5Var2.g = ifdVar2.next_rate;
                                    ArrayList arrayList3 = arrayList;
                                    int size2 = arrayList3.size();
                                    int i12 = 0;
                                    while (i12 < size2) {
                                        Object obj = arrayList3.get(i12);
                                        i12++;
                                        dc7 dc7Var = (dc7) obj;
                                        rl5 rl5Var = new rl5(dc7Var.k);
                                        Integer num = (Integer) hashMap.get(rl5Var);
                                        if (num == null) {
                                            int i13 = sl5Var2.j;
                                            sl5Var2.j = i13 - 1;
                                            num = Integer.valueOf(i13);
                                            hashMap.put(rl5Var, num);
                                            sl5Var2.a.add(dc7Var);
                                        }
                                        TLRPC.Message message = dc7Var.k;
                                        message.realId = message.id;
                                        message.id = num.intValue();
                                    }
                                    if (!ifdVar2.messages.isEmpty()) {
                                        TLRPC.Message message2 = (TLRPC.Message) h50.g(1, ifdVar2.messages);
                                        sl5Var2.h = message2.realId;
                                        sl5Var2.i = message2.peer_id;
                                    }
                                    cn7.c0(i9).s1(ifdVar2.users, ifdVar2.chats, true, true);
                                    mk7.w1(i9).o4(ifdVar2.users, false);
                                    mk7.w1(i9).h4(ifdVar2.chats, false);
                                    sl5Var2.n = ifdVar2.messages.size() < 21;
                                    sl5Var2.m = Math.max(ifdVar2.count, ifdVar2.messages.size());
                                    ex7 f = ex7.f(i9);
                                    Integer valueOf = Integer.valueOf(arrayList3.size());
                                    int i14 = i7;
                                    f.k(ex7.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                    ex7.f(i9).k(ex7.K0, Integer.valueOf(i14), Integer.valueOf(sl5Var2.m), Boolean.valueOf(sl5Var2.n), Integer.valueOf(sl5Var2.b()), Integer.valueOf(sl5Var2.l), 0);
                                }
                            }
                        });
                        return;
                    }
                    TLRPC.Message message = arrayList2.get(i6);
                    i6++;
                    dc7 dc7Var = new dc7(tl5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                    if (dc7Var.L2()) {
                        dc7Var.W2 = true;
                    }
                    dc7Var.a6(str2, false);
                    arrayList.add(dc7Var);
                }
            }
        });
        b.d = sendRequest;
        final int[] iArr = {sendRequest};
    }
}
