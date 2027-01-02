// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class j01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ j01(int i, w8d w8dVar, dsb dsbVar, int i2, av0 av0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = w8dVar;
        this.f = dsbVar;
        this.d = i2;
        this.e = av0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01fd A[LOOP:1: B:54:0x0193->B:73:0x01fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wp6 wp6Var;
        String[] strArr;
        int i;
        byte b = this.a;
        int i2 = 3;
        String str = null;
        int i3 = this.d;
        int i4 = this.c;
        Object obj = this.e;
        Object obj2 = this.f;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                z01 z01Var = (z01) obj3;
                u01 u01Var = (u01) obj2;
                q01 q01Var = (q01) obj;
                byte b2 = q01Var.a;
                ArrayList arrayList = z01Var.P;
                o01 o01Var = z01Var.a;
                if (i4 == z01Var.b) {
                    int i5 = u01Var.g;
                    v01 v01Var = u01Var.a;
                    if (i5 == i3 && u01Var.e != null && arrayList.contains(u01Var)) {
                        u01Var.e = null;
                        z01Var.v--;
                        if (b2 == 1) {
                            z01Var.A(u01Var.h, o01Var.h(), u01Var.i);
                            u01Var.f = o01Var.j(new d20(z01Var, u01Var, (byte) 27), 100L);
                            break;
                        } else {
                            arrayList.remove(u01Var);
                            if (b2 == 0) {
                                z01Var.x(u01Var.d, q01Var.c);
                                y01 y01Var = new y01(u01Var.b, u01Var.c, u01Var.d, q01Var.b, q01Var.c);
                                ArrayList arrayList2 = v01Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((y01) arrayList2.get(i6)).a.equals(u01Var.b)) {
                                        arrayList2.set(i6, y01Var);
                                    }
                                }
                                v01 v01Var2 = new v01(v01Var.a, 0, null, 0, v01Var.e);
                                v01Var2.f.add(y01Var);
                                o01Var.b(v01Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                z01 z01Var2 = (z01) obj3;
                p01 p01Var = (p01) obj2;
                q01 q01Var2 = (q01) obj;
                if (i4 == z01Var2.b) {
                    int i7 = p01Var.e;
                    long j = p01Var.a;
                    if (i7 == i3 && z01Var2.d.get(Long.valueOf(j)) == p01Var && p01Var.c != null) {
                        boolean z = z01Var2.F;
                        o01 o01Var2 = z01Var2.a;
                        long h = o01Var2.h();
                        p01Var.c = null;
                        z01Var2.v--;
                        byte b3 = q01Var2.a;
                        int i8 = q01Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        o01Var2.d("rejoin needed at " + j);
                                        z01Var2.e(false);
                                        z01Var2.c = (byte) 3;
                                        z01Var2.o = h;
                                        o01Var2.f();
                                        break;
                                    }
                                } else {
                                    z01Var2.A(p01Var.f, h, p01Var.g);
                                    o01Var2.d("resync at " + j);
                                    if (z) {
                                        z01Var2.z(q01Var2.d);
                                        break;
                                    } else {
                                        z01Var2.e(false);
                                        z01.d(z01Var2.l);
                                        z01Var2.l = null;
                                        z01Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                z01Var2.A(p01Var.f, h, p01Var.g);
                                p01Var.d = o01Var2.j(new d20(z01Var2, p01Var, (byte) 26), 100L);
                                break;
                            }
                        } else {
                            p01Var.h = q01Var2.b;
                            p01Var.i = i8;
                            p01Var.j = q01Var2.e;
                            if (z) {
                                p01Var.l += i8;
                                HashMap hashMap = q01Var2.f;
                                if (hashMap != null) {
                                    z01Var2.I = hashMap;
                                    z01Var2.v(p01Var, hashMap);
                                }
                                z01Var2.i(p01Var, h);
                                break;
                            } else {
                                z44 k = z01Var2.k();
                                double max = h - Math.max(p01Var.f, z01Var2.w);
                                if (p01Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                z01Var2.x(p01Var.b, i8);
                                z01Var2.w = h;
                                z01Var2.x = p01Var.b;
                                z01Var2.j();
                                z01Var2.w();
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                MediaController mediaController = (MediaController) obj3;
                bvb bvbVar = (bvb) obj2;
                TLObject tLObject = (TLObject) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ArrayList arrayList3 = mediaController.V0;
                HashMap hashMap2 = mediaController.W0;
                if (mediaController.d1 == i4 && (wp6Var = mediaController.G0) != null && mediaController.y0 != null && bvbVar == null) {
                    mediaController.b1 = false;
                    und undVar = (und) tLObject;
                    wp6Var.h = undVar.next_rate;
                    hg7.c0(i3).s1(undVar.users, undVar.chats, true, true);
                    rd7.w1(i3).o4(undVar.users, false);
                    rd7.w1(i3).h4(undVar.chats, false);
                    int size = undVar.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        n57 n57Var = new n57(i3, undVar.messages.get(i10), false, true);
                        if (!n57Var.g5() && !hashMap2.containsKey(Integer.valueOf(n57Var.j1()))) {
                            arrayList3.add(0, n57Var);
                            hashMap2.put(Integer.valueOf(n57Var.j1()), n57Var);
                            i9++;
                        }
                    }
                    mediaController.s0();
                    mediaController.b1 = false;
                    mediaController.G0.g = arrayList3.size() == mediaController.G0.f;
                    if (yda.J0) {
                        mediaController.a();
                    }
                    if (i9 != 0) {
                        jq7.f(mediaController.y0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                kg9 kg9Var = (kg9) obj2;
                fte fteVar = (fte) obj;
                zf9 zf9Var = (zf9) ((mq6) obj3).b;
                if (kg9Var.length() >= i4 && kg9Var.getSelectionStart() != kg9Var.getSelectionEnd() && fteVar.i0(zf9Var, 0, i3, i4)) {
                    zf9Var.n = true;
                    kg9Var.setSelection(i4);
                    zf9Var.n = false;
                    break;
                }
                break;
            case 4:
                kg9 kg9Var2 = (kg9) obj2;
                fte fteVar2 = (fte) obj;
                hl9 hl9Var = (hl9) ((i88) obj3).b;
                if (kg9Var2.length() >= i4 && kg9Var2.getSelectionStart() != kg9Var2.getSelectionEnd()) {
                    if (fteVar2.w()) {
                        hl9Var.x = true;
                        kg9Var2.setSelection(i4);
                        hl9Var.x = false;
                        break;
                    } else if (fteVar2.i0(hl9Var, 0, i3, i4)) {
                        hl9Var.x = true;
                        kg9Var2.setSelection(i4);
                        hl9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                kg9 kg9Var3 = (kg9) obj2;
                fte fteVar3 = (fte) obj;
                nl9 nl9Var = (nl9) ((dk8) obj3).b;
                if (kg9Var3.length() >= i4 && kg9Var3.getSelectionStart() != kg9Var3.getSelectionEnd() && fteVar3.i0(nl9Var, 0, i3, i4)) {
                    nl9Var.K = true;
                    kg9Var3.setSelection(i4);
                    nl9Var.K = false;
                    break;
                }
                break;
            case 6:
                kg9 kg9Var4 = (kg9) obj2;
                fte fteVar4 = (fte) obj;
                wl9 wl9Var = (wl9) ((vm7) obj3).b;
                if (kg9Var4.length() >= i4 && kg9Var4.getSelectionStart() != kg9Var4.getSelectionEnd()) {
                    if (fteVar4.w()) {
                        wl9Var.J = true;
                        kg9Var4.setSelection(i4);
                        wl9Var.J = false;
                        break;
                    } else if (fteVar4.i0(wl9Var, 0, i3, i4)) {
                        wl9Var.J = true;
                        kg9Var4.setSelection(i4);
                        wl9Var.J = false;
                        break;
                    }
                }
                break;
            case 7:
                kg9 kg9Var5 = (kg9) obj2;
                fte fteVar5 = (fte) obj;
                wl9 wl9Var2 = (wl9) ((mq6) obj3).b;
                if (kg9Var5.length() >= i4 && kg9Var5.getSelectionStart() != kg9Var5.getSelectionEnd()) {
                    if (fteVar5.w()) {
                        wl9Var2.n = true;
                        kg9Var5.setSelection(i4);
                        wl9Var2.n = false;
                        break;
                    } else if (fteVar5.i0(wl9Var2, 1, i3, i4)) {
                        wl9Var2.n = true;
                        kg9Var5.setSelection(i4);
                        wl9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                ut2 ut2Var = (ut2) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ut2Var.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    pm.h3(new h87((Object) ut2Var, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) ut2Var.K, (byte) 25));
                    break;
                } else {
                    String S0 = md6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i12 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr2 = new String[i12];
                    strArr2[0] = lowerCase;
                    if (S0 != null) {
                        strArr2[1] = S0;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    int i13 = 0;
                    while (true) {
                        String str2 = str;
                        if (i13 >= arrayList4.size()) {
                            if (ut2Var.J == null) {
                                ut2Var.J = new ArrayList();
                                ArrayList arrayList8 = wu2.r(i3).e0;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj4 = arrayList8.get(i14);
                                    i14++;
                                    tu2 tu2Var = (tu2) obj4;
                                    cv9 cv9Var = new cv9();
                                    cv9Var.b = tu2Var;
                                    cv9Var.a = (tu2Var.i + " " + tu2Var.j).toLowerCase();
                                    (tu2Var.j + " " + tu2Var.i).toLowerCase();
                                    ut2Var.J.add(cv9Var);
                                }
                            }
                            for (int i15 = 0; i15 < ut2Var.J.size(); i15++) {
                                cv9 cv9Var2 = (cv9) ut2Var.J.get(i15);
                                if ((S0 != null && (cv9Var2.a.toLowerCase().contains(S0) || cv9Var2.a.toLowerCase().contains(S0))) || cv9Var2.a.toLowerCase().contains(lowerCase) || cv9Var2.a.toLowerCase().contains(lowerCase)) {
                                    arrayList7.add(cv9Var2.b);
                                }
                            }
                            pm.h3(new h87((Object) ut2Var, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                            break;
                        } else {
                            ArrayList arrayList9 = arrayList4;
                            w8d b22 = rd7.w1(i3).b2(Long.valueOf(((ppb) arrayList4.get(i13)).user_id));
                            if (ut2Var.w || !b22.self) {
                                String[] strArr3 = new String[i2];
                                strArr3[0] = wu2.m(0, b22.first_name, b22.last_name).toLowerCase();
                                strArr = strArr2;
                                String S02 = md6.D0().S0(strArr3[0], true, false);
                                strArr3[1] = S02;
                                if (strArr3[0].equals(S02)) {
                                    strArr3[1] = str2;
                                }
                                if (hif.B(b22)) {
                                    strArr3[2] = md6.M0(2131745795, str2).toLowerCase();
                                } else if (b22.self) {
                                    strArr3[2] = md6.M0(2131745430, str2).toLowerCase();
                                }
                                boolean z2 = false;
                                int i16 = 0;
                                while (true) {
                                    if (i16 < i12) {
                                        String str3 = strArr[i16];
                                        i = i12;
                                        for (int i17 = 0; i17 < 3; i17++) {
                                            String str4 = strArr3[i17];
                                            if (str4 != null && (str4.startsWith(str3) || sr2.A(" ", str3, str4))) {
                                                z2 = true;
                                                String p = hif.p(b22);
                                                if (!z2 && p != null && p.startsWith(str3)) {
                                                    z2 = 2;
                                                }
                                                if (z2) {
                                                    i16++;
                                                    i12 = i;
                                                } else {
                                                    if (z2) {
                                                        arrayList6.add(pm.s0(b22.first_name, b22.last_name, str3));
                                                    } else {
                                                        arrayList6.add(pm.s0("@" + hif.p(b22), null, "@" + str3));
                                                    }
                                                    arrayList5.add(b22);
                                                }
                                            }
                                        }
                                        String p2 = hif.p(b22);
                                        if (!z2) {
                                            z2 = 2;
                                        }
                                        if (z2) {
                                        }
                                    } else {
                                        i = i12;
                                    }
                                }
                            } else {
                                i = i12;
                                strArr = strArr2;
                            }
                            i13++;
                            strArr2 = strArr;
                            arrayList4 = arrayList9;
                            i12 = i;
                            i2 = 3;
                            str = null;
                        }
                    }
                }
                break;
            case 9:
                dsb dsbVar = (dsb) obj2;
                tai.g(i4, (w8d) obj3, dsbVar, i3, new lba((av0) obj, dsbVar, (byte) 0));
                break;
            case 10:
                TLObject tLObject2 = (TLObject) obj3;
                qe9 qe9Var = (qe9) obj2;
                String str5 = (String) obj;
                if (tLObject2 instanceof zqd) {
                    zqd zqdVar = (zqd) tLObject2;
                    if (!zqdVar.gifts.isEmpty()) {
                        qe9Var.a(zqdVar.gifts.get(0));
                        break;
                    }
                }
                int i18 = i4 + 1;
                if (i18 < 6) {
                    pm.i3(new kq1((Object) str5, this.d, (Object) qe9Var, i18, (byte) 12), bta.E3[i18]);
                    break;
                } else {
                    qe9Var.a(null);
                    break;
                }
            default:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                int i19 = this.c;
                if (str6.equals(bjf.d(i19, str7))) {
                    t6e t6eVar = new t6e();
                    bzb bzbVar = new bzb();
                    bzbVar.username = str7;
                    t6eVar.collectible = bzbVar;
                    ConnectionsManager.getInstance(i19).sendRequest(t6eVar, new pl3(str6, runnableArr, i19, str7, this.d));
                    break;
                } else {
                    bjf.a.remove(str6);
                    break;
                }
        }
    }

    public /* synthetic */ j01(z01 z01Var, int i, Object obj, int i2, q01 q01Var, byte b) {
        this.a = b;
        this.b = z01Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = q01Var;
    }

    public /* synthetic */ j01(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ j01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ j01(TLObject tLObject, qe9 qe9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = qe9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
