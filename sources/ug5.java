// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ug5 {
    public static volatile ug5[] g = new ug5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final tg5 b;
    public final tg5 c;
    public final tg5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public ug5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new tg5(i);
        this.c = new tg5(i);
        this.d = new tg5(i);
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

    public static ug5 a(int i) {
        ug5 ug5Var;
        ug5 ug5Var2 = g[i];
        if (ug5Var2 != null) {
            return ug5Var2;
        }
        synchronized (h[i]) {
            ug5Var = g[i];
            if (ug5Var == null) {
                ug5[] ug5VarArr = g;
                ug5 ug5Var3 = new ug5(i);
                ug5VarArr[i] = ug5Var3;
                ug5Var = ug5Var3;
            }
        }
        return ug5Var;
    }

    public final tg5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        zi4.h("Unknown search type");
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
            edit.putString(dja.j(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final ug5 ug5Var;
        m3e m3eVar;
        final tg5 b = b(i2);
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
            ug5Var = this;
        } else {
            TLObject g2 = rd7.w1(i4).g2(str4);
            if (g2 == null) {
                m0f Q = rd7.w1(i4).e2().Q(str4, null, new xjf() { // from class: pg5
                    @Override // xjf
                    public final void a(Object obj) {
                        ug5 ug5Var2 = ug5.this;
                        int i5 = ug5Var2.a;
                        tg5 tg5Var = b;
                        String str6 = tg5Var.k;
                        String str7 = str2;
                        if (TextUtils.equals(str6, str7)) {
                            TLObject g22 = rd7.w1(i5).g2(str4);
                            int i6 = i;
                            if (g22 != null) {
                                ug5Var2.e(i6, i2, i3, str7);
                                return;
                            }
                            if (r5[0] == tg5Var.e) {
                                tg5Var.e = null;
                                tg5Var.f = false;
                                tg5Var.n = true;
                                tg5Var.m = 0;
                                jq7.f(i5).k(jq7.K0, Integer.valueOf(i6), Integer.valueOf(tg5Var.m), Boolean.valueOf(tg5Var.n), Integer.valueOf(tg5Var.b()), Integer.valueOf(tg5Var.l), 0);
                            }
                        }
                    }
                });
                b.e = Q;
                final Runnable[] runnableArr = {Q};
                return;
            }
            ug5Var = this;
            tLObject = g2;
        }
        if (i2 == 1) {
            uee ueeVar = new uee();
            ueeVar.limit = 21;
            ueeVar.q = str2;
            ueeVar.filter = new jhc((byte) 2);
            ueeVar.offset_peer = new z2c();
            m3eVar = ueeVar;
            if (b.i != null) {
                ueeVar.offset_rate = b.g;
                ueeVar.offset_id = b.h;
                ueeVar.offset_peer = rd7.w1(i4).p1(b.i);
                m3eVar = ueeVar;
            }
        } else if (tLObject != null) {
            ree reeVar = new ree();
            reeVar.filter = new jhc((byte) 2);
            reeVar.peer = rd7.r1(tLObject);
            reeVar.q = str3;
            reeVar.limit = 21;
            int i5 = b.h;
            m3eVar = reeVar;
            if (i5 != 0) {
                reeVar.offset_id = i5;
                m3eVar = reeVar;
            }
        } else {
            m3e m3eVar2 = new m3e();
            m3eVar2.hashtag = str2;
            m3eVar2.limit = 21;
            m3eVar2.offset_peer = new z2c();
            m3eVar = m3eVar2;
            if (b.i != null) {
                m3eVar2.offset_rate = b.g;
                m3eVar2.offset_id = b.h;
                m3eVar2.offset_peer = rd7.w1(i4).p1(b.i);
                m3eVar = m3eVar2;
            }
        }
        int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(m3eVar, new RequestDelegate() { // from class: qg5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject2, bvb bvbVar) {
                if (!(tLObject2 instanceof und)) {
                    return;
                }
                final und undVar = (und) tLObject2;
                final ArrayList arrayList = new ArrayList();
                ArrayList<a9c> arrayList2 = undVar.messages;
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    final ug5 ug5Var2 = ug5.this;
                    if (i6 >= size) {
                        final int[] iArr = r4;
                        final tg5 tg5Var = b;
                        final int i7 = i;
                        final int i8 = i3;
                        pm.h3(new Runnable() { // from class: rg5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i9 = ug5.this.a;
                                int i10 = iArr[0];
                                tg5 tg5Var2 = tg5Var;
                                int i11 = tg5Var2.d;
                                HashMap hashMap = tg5Var2.b;
                                if (i10 == i11) {
                                    tg5Var2.d = -1;
                                    tg5Var2.f = false;
                                    und undVar2 = undVar;
                                    tg5Var2.g = undVar2.next_rate;
                                    ArrayList arrayList3 = arrayList;
                                    int size2 = arrayList3.size();
                                    int i12 = 0;
                                    while (i12 < size2) {
                                        Object obj = arrayList3.get(i12);
                                        i12++;
                                        n57 n57Var = (n57) obj;
                                        sg5 sg5Var = new sg5(n57Var.k);
                                        Integer num = (Integer) hashMap.get(sg5Var);
                                        if (num == null) {
                                            int i13 = tg5Var2.j;
                                            tg5Var2.j = i13 - 1;
                                            num = Integer.valueOf(i13);
                                            hashMap.put(sg5Var, num);
                                            tg5Var2.a.add(n57Var);
                                        }
                                        a9c a9cVar = n57Var.k;
                                        a9cVar.realId = a9cVar.id;
                                        a9cVar.id = num.intValue();
                                    }
                                    if (!undVar2.messages.isEmpty()) {
                                        a9c a9cVar2 = (a9c) b50.g(1, undVar2.messages);
                                        tg5Var2.h = a9cVar2.realId;
                                        tg5Var2.i = a9cVar2.peer_id;
                                    }
                                    hg7.c0(i9).s1(undVar2.users, undVar2.chats, true, true);
                                    rd7.w1(i9).o4(undVar2.users, false);
                                    rd7.w1(i9).h4(undVar2.chats, false);
                                    tg5Var2.n = undVar2.messages.size() < 21;
                                    tg5Var2.m = Math.max(undVar2.count, undVar2.messages.size());
                                    jq7 f = jq7.f(i9);
                                    Integer valueOf = Integer.valueOf(arrayList3.size());
                                    int i14 = i7;
                                    f.k(jq7.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                    jq7.f(i9).k(jq7.K0, Integer.valueOf(i14), Integer.valueOf(tg5Var2.m), Boolean.valueOf(tg5Var2.n), Integer.valueOf(tg5Var2.b()), Integer.valueOf(tg5Var2.l), 0);
                                }
                            }
                        });
                        return;
                    }
                    a9c a9cVar = arrayList2.get(i6);
                    i6++;
                    n57 n57Var = new n57(ug5Var2.a, a9cVar, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                    if (n57Var.L2()) {
                        n57Var.W2 = true;
                    }
                    n57Var.a6(str2, false);
                    arrayList.add(n57Var);
                }
            }
        });
        b.d = sendRequest;
        final int[] iArr = {sendRequest};
    }
}
