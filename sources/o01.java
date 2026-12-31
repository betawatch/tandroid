// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class o01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o01(int i, s8d s8dVar, TLRPC.Document document, int i2, ev0 ev0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = s8dVar;
        this.f = document;
        this.d = i2;
        this.e = ev0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fb A[LOOP:1: B:54:0x0192->B:73:0x01fb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v15, types: [int] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        es6 es6Var;
        String[] strArr;
        int i;
        byte b = this.a;
        String str = null;
        int i2 = this.d;
        int i3 = this.c;
        boolean z = false;
        byte b2 = 1;
        Object obj = this.e;
        Object obj2 = this.f;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e11 e11Var = (e11) obj3;
                z01 z01Var = (z01) obj2;
                v01 v01Var = (v01) obj;
                byte b3 = v01Var.a;
                ArrayList arrayList = e11Var.P;
                t01 t01Var = e11Var.a;
                if (i3 == e11Var.b) {
                    int i4 = z01Var.g;
                    a11 a11Var = z01Var.a;
                    if (i4 == i2 && z01Var.e != null && arrayList.contains(z01Var)) {
                        z01Var.e = null;
                        e11Var.v--;
                        if (b3 == 1) {
                            e11Var.A(z01Var.h, t01Var.h(), z01Var.i);
                            z01Var.f = t01Var.j(new e20(e11Var, z01Var, (byte) 27), 100L);
                            break;
                        } else {
                            arrayList.remove(z01Var);
                            if (b3 == 0) {
                                e11Var.x(z01Var.d, v01Var.c);
                                d11 d11Var = new d11(z01Var.b, z01Var.c, z01Var.d, v01Var.b, v01Var.c);
                                ArrayList arrayList2 = a11Var.f;
                                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                    if (((d11) arrayList2.get(i5)).a.equals(z01Var.b)) {
                                        arrayList2.set(i5, d11Var);
                                    }
                                }
                                a11 a11Var2 = new a11(a11Var.a, 0, null, 0, a11Var.e);
                                a11Var2.f.add(d11Var);
                                t01Var.b(a11Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                e11 e11Var2 = (e11) obj3;
                u01 u01Var = (u01) obj2;
                v01 v01Var2 = (v01) obj;
                if (i3 == e11Var2.b) {
                    int i6 = u01Var.e;
                    long j = u01Var.a;
                    if (i6 == i2 && e11Var2.d.get(Long.valueOf(j)) == u01Var && u01Var.c != null) {
                        boolean z2 = e11Var2.F;
                        t01 t01Var2 = e11Var2.a;
                        long h = t01Var2.h();
                        u01Var.c = null;
                        e11Var2.v--;
                        byte b4 = v01Var2.a;
                        int i7 = v01Var2.c;
                        if (b4 != 0) {
                            if (b4 != 1) {
                                if (b4 != 2) {
                                    if (b4 == 3) {
                                        t01Var2.d("rejoin needed at " + j);
                                        e11Var2.e(false);
                                        e11Var2.c = (byte) 3;
                                        e11Var2.o = h;
                                        t01Var2.f();
                                        break;
                                    }
                                } else {
                                    e11Var2.A(u01Var.f, h, u01Var.g);
                                    t01Var2.d("resync at " + j);
                                    if (z2) {
                                        e11Var2.z(v01Var2.d);
                                        break;
                                    } else {
                                        e11Var2.e(false);
                                        e11.d(e11Var2.l);
                                        e11Var2.l = null;
                                        e11Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                e11Var2.A(u01Var.f, h, u01Var.g);
                                u01Var.d = t01Var2.j(new e20(e11Var2, u01Var, (byte) 26), 100L);
                                break;
                            }
                        } else {
                            u01Var.h = v01Var2.b;
                            u01Var.i = i7;
                            u01Var.j = v01Var2.e;
                            if (z2) {
                                u01Var.l += i7;
                                HashMap hashMap = v01Var2.f;
                                if (hashMap != null) {
                                    e11Var2.I = hashMap;
                                    e11Var2.v(u01Var, hashMap);
                                }
                                e11Var2.i(u01Var, h);
                                break;
                            } else {
                                r64 k = e11Var2.k();
                                double max = h - Math.max(u01Var.f, e11Var2.w);
                                if (u01Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i7);
                                e11Var2.x(u01Var.b, i7);
                                e11Var2.w = h;
                                e11Var2.x = u01Var.b;
                                e11Var2.j();
                                e11Var2.w();
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                MediaController mediaController = (MediaController) obj3;
                jxb jxbVar = (jxb) obj2;
                TLObject tLObject = (TLObject) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ArrayList arrayList3 = mediaController.V0;
                HashMap hashMap2 = mediaController.W0;
                if (mediaController.d1 == i3 && (es6Var = mediaController.G0) != null && mediaController.y0 != null && jxbVar == null) {
                    mediaController.b1 = false;
                    pnd pndVar = (pnd) tLObject;
                    es6Var.h = pndVar.next_rate;
                    wi7.c0(i2).s1(pndVar.users, pndVar.chats, true, true);
                    gg7.w1(i2).o4(pndVar.users, false);
                    gg7.w1(i2).h4(pndVar.chats, false);
                    int size = pndVar.messages.size();
                    int i8 = 0;
                    for (int i9 = 0; i9 < size; i9++) {
                        z77 z77Var = new z77(i2, pndVar.messages.get(i9), false, true);
                        if (!z77Var.g5() && !hashMap2.containsKey(Integer.valueOf(z77Var.j1()))) {
                            arrayList3.add(0, z77Var);
                            hashMap2.put(Integer.valueOf(z77Var.j1()), z77Var);
                            i8++;
                        }
                    }
                    mediaController.s0();
                    mediaController.b1 = false;
                    mediaController.G0.g = arrayList3.size() == mediaController.G0.f;
                    if (oia.J0) {
                        mediaController.a();
                    }
                    if (i8 != 0) {
                        ws7.f(mediaController.y0.K1).k(77, Integer.valueOf(i8));
                        break;
                    }
                }
                break;
            case 3:
                gk9 gk9Var = (gk9) obj2;
                ate ateVar = (ate) obj;
                vj9 vj9Var = (vj9) ((je8) obj3).b;
                if (gk9Var.length() >= i3 && gk9Var.getSelectionStart() != gk9Var.getSelectionEnd() && ateVar.i0(vj9Var, 0, i2, i3)) {
                    vj9Var.n = true;
                    gk9Var.setSelection(i3);
                    vj9Var.n = false;
                    break;
                }
                break;
            case 4:
                gk9 gk9Var2 = (gk9) obj2;
                ate ateVar2 = (ate) obj;
                np9 np9Var = (np9) ((je8) obj3).b;
                if (gk9Var2.length() >= i3 && gk9Var2.getSelectionStart() != gk9Var2.getSelectionEnd()) {
                    if (ateVar2.w()) {
                        np9Var.x = true;
                        gk9Var2.setSelection(i3);
                        np9Var.x = false;
                        break;
                    } else if (ateVar2.i0(np9Var, 0, i2, i3)) {
                        np9Var.x = true;
                        gk9Var2.setSelection(i3);
                        np9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                gk9 gk9Var3 = (gk9) obj2;
                ate ateVar3 = (ate) obj;
                tp9 tp9Var = (tp9) ((g88) obj3).b;
                if (gk9Var3.length() >= i3 && gk9Var3.getSelectionStart() != gk9Var3.getSelectionEnd() && ateVar3.i0(tp9Var, 0, i2, i3)) {
                    tp9Var.K = true;
                    gk9Var3.setSelection(i3);
                    tp9Var.K = false;
                    break;
                }
                break;
            case 6:
                gk9 gk9Var4 = (gk9) obj2;
                ate ateVar4 = (ate) obj;
                cq9 cq9Var = (cq9) ((fx6) obj3).b;
                if (gk9Var4.length() >= i3 && gk9Var4.getSelectionStart() != gk9Var4.getSelectionEnd()) {
                    if (ateVar4.w()) {
                        cq9Var.J = true;
                        gk9Var4.setSelection(i3);
                        cq9Var.J = false;
                        break;
                    } else if (ateVar4.i0(cq9Var, 0, i2, i3)) {
                        cq9Var.J = true;
                        gk9Var4.setSelection(i3);
                        cq9Var.J = false;
                        break;
                    }
                }
                break;
            case 7:
                gk9 gk9Var5 = (gk9) obj2;
                ate ateVar5 = (ate) obj;
                cq9 cq9Var2 = (cq9) ((m59) obj3).b;
                if (gk9Var5.length() >= i3 && gk9Var5.getSelectionStart() != gk9Var5.getSelectionEnd()) {
                    if (ateVar5.w()) {
                        cq9Var2.n = true;
                        gk9Var5.setSelection(i3);
                        cq9Var2.n = false;
                        break;
                    } else if (ateVar5.i0(cq9Var2, 1, i2, i3)) {
                        cq9Var2.n = true;
                        gk9Var5.setSelection(i3);
                        cq9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                lz9 lz9Var = (lz9) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                lz9Var.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i10 = this.c;
                if (length == 0) {
                    pm.h3(new ua7((Object) lz9Var, i10, (Object) new ArrayList(), (Object) new ArrayList(), (Object) lz9Var.L, (byte) 25));
                    break;
                } else {
                    String S0 = rf6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i11 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr2 = new String[i11];
                    strArr2[0] = lowerCase;
                    if (S0 != null) {
                        strArr2[1] = S0;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    int i12 = 0;
                    while (true) {
                        String str2 = str;
                        if (i12 >= arrayList4.size()) {
                            if (lz9Var.K == null) {
                                lz9Var.K = new ArrayList();
                                ArrayList arrayList8 = uv2.r(i2).e0;
                                int size2 = arrayList8.size();
                                int i13 = 0;
                                while (i13 < size2) {
                                    Object obj4 = arrayList8.get(i13);
                                    i13++;
                                    rv2 rv2Var = (rv2) obj4;
                                    kz9 kz9Var = new kz9();
                                    kz9Var.b = rv2Var;
                                    kz9Var.a = (rv2Var.i + " " + rv2Var.j).toLowerCase();
                                    (rv2Var.j + " " + rv2Var.i).toLowerCase();
                                    lz9Var.K.add(kz9Var);
                                }
                            }
                            for (int i14 = 0; i14 < lz9Var.K.size(); i14++) {
                                kz9 kz9Var2 = (kz9) lz9Var.K.get(i14);
                                if ((S0 != null && (kz9Var2.a.toLowerCase().contains(S0) || kz9Var2.a.toLowerCase().contains(S0))) || kz9Var2.a.toLowerCase().contains(lowerCase) || kz9Var2.a.toLowerCase().contains(lowerCase)) {
                                    arrayList7.add(kz9Var2.b);
                                }
                            }
                            pm.h3(new ua7((Object) lz9Var, i10, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                            break;
                        } else {
                            s8d b22 = gg7.w1(i2).b2(Long.valueOf(((jub) arrayList4.get(i12)).user_id));
                            if (lz9Var.w || !b22.self) {
                                String[] strArr3 = new String[3];
                                strArr = strArr2;
                                strArr3[z ? 1 : 0] = uv2.m(z ? 1 : 0, b22.first_name, b22.last_name).toLowerCase();
                                String S02 = rf6.D0().S0(strArr3[z ? 1 : 0], true, z);
                                strArr3[1] = S02;
                                if (strArr3[z ? 1 : 0].equals(S02)) {
                                    strArr3[1] = str2;
                                }
                                if (iif.B(b22)) {
                                    strArr3[2] = rf6.M0(2131745795, str2).toLowerCase();
                                } else if (b22.self) {
                                    strArr3[2] = rf6.M0(2131745430, str2).toLowerCase();
                                }
                                int i15 = z ? 1 : 0;
                                int i16 = i15;
                                boolean z3 = z;
                                while (true) {
                                    if (i16 < i11) {
                                        String str3 = strArr[i16];
                                        i = i11;
                                        for (?? r9 = z3; r9 < 3; r9++) {
                                            String str4 = strArr3[r9];
                                            if (str4 != null && (str4.startsWith(str3) || dd8.t(" ", str3, str4))) {
                                                i15 = 1;
                                                String p = iif.p(b22);
                                                if (i15 == 0 && p != null && p.startsWith(str3)) {
                                                    i15 = 2;
                                                }
                                                if (i15 == 0) {
                                                    if (i15 == 1) {
                                                        arrayList6.add(pm.s0(b22.first_name, b22.last_name, str3));
                                                    } else {
                                                        arrayList6.add(pm.s0("@" + iif.p(b22), null, "@" + str3));
                                                    }
                                                    arrayList5.add(b22);
                                                } else {
                                                    i16++;
                                                    i11 = i;
                                                    z3 = false;
                                                }
                                            }
                                        }
                                        String p2 = iif.p(b22);
                                        if (i15 == 0) {
                                            i15 = 2;
                                        }
                                        if (i15 == 0) {
                                        }
                                    } else {
                                        i = i11;
                                    }
                                }
                            } else {
                                i = i11;
                                strArr = strArr2;
                            }
                            i12++;
                            strArr2 = strArr;
                            i11 = i;
                            str = null;
                            z = false;
                        }
                    }
                }
                break;
            case 9:
                TLRPC.Document document = (TLRPC.Document) obj2;
                ega.g(i3, (s8d) obj3, document, i2, new xfa((ev0) obj, document, b2));
                break;
            case 10:
                TLObject tLObject2 = (TLObject) obj3;
                li9 li9Var = (li9) obj2;
                String str5 = (String) obj;
                if (tLObject2 instanceof uqd) {
                    uqd uqdVar = (uqd) tLObject2;
                    if (!uqdVar.gifts.isEmpty()) {
                        li9Var.a(uqdVar.gifts.get(0));
                        break;
                    }
                }
                int i17 = i3 + 1;
                if (i17 < 6) {
                    pm.i3(new rq1((Object) str5, this.d, (Object) li9Var, i17, (byte) 12), zxa.E3[i17]);
                    break;
                } else {
                    li9Var.a(null);
                    break;
                }
            default:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                int i18 = this.c;
                if (str6.equals(cjf.d(i18, str7))) {
                    o6e o6eVar = new o6e();
                    w0c w0cVar = new w0c();
                    w0cVar.username = str7;
                    o6eVar.collectible = w0cVar;
                    ConnectionsManager.getInstance(i18).sendRequest(o6eVar, new vm3(str6, runnableArr, i18, str7, this.d));
                    break;
                } else {
                    cjf.a.remove(str6);
                    break;
                }
        }
    }

    public /* synthetic */ o01(e11 e11Var, int i, Object obj, int i2, v01 v01Var, byte b) {
        this.a = b;
        this.b = e11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = v01Var;
    }

    public /* synthetic */ o01(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ o01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ o01(TLObject tLObject, li9 li9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = li9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
