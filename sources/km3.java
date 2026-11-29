// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a0a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ km3(a0a a0aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = a0aVar;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        String str;
        int i2;
        byte b = this.a;
        String str2 = this.e;
        switch (b) {
            case 0:
                a0a a0aVar = this.b;
                a0aVar.f = null;
                byte b2 = a0aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        nh7.a0(a0aVar.t0).a.c(new km3(a0aVar, lowerCase, i, str, (byte) 2));
                        if (a0aVar.i0 == 15) {
                            km3 km3Var = new km3(a0aVar, i, str, str2);
                            a0aVar.h = km3Var;
                            hm.c3(km3Var);
                            break;
                        } else {
                            a0aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        a0aVar.e0 = 0;
                        hm.c3(new o97((Object) a0aVar, a0aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (a0aVar.i0 == 15) {
                }
            case 1:
                a0a a0aVar2 = this.b;
                byte b3 = a0aVar2.W;
                int i4 = a0aVar2.i0;
                a0aVar2.h = null;
                int i5 = a0aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || a0aVar2.V.a() != 0) {
                        i2 = i6;
                        a0aVar2.E0 -= 2;
                    } else {
                        tm3 tm3Var = a0aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        jk3 jk3Var = a0aVar2.V;
                        tm3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, jk3Var != null ? jk3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        a0aVar2.W(str2);
                        a0aVar2.V(i2, str2);
                        a0aVar2.U(i2, str2);
                        break;
                    } else {
                        a0aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                a0a a0aVar3 = this.b;
                a0aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                nh7 a0 = nh7.a0(a0aVar3.t0);
                int i7 = a0aVar3.i0;
                ArrayList arrayList4 = a0aVar3.r0;
                String str4 = this.d;
                a0.M0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                hm.c3(new o97((Object) a0aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                xi4.D1(str4, a0aVar3.z0);
                a0aVar3.A0 = false;
                if (str4.length() >= 3 && (nd6.M0(2131754111, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    a0aVar3.A0 = true;
                }
                hm.c3(new ke3(a0aVar3, (byte) 13));
                break;
        }
    }

    public /* synthetic */ km3(a0a a0aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = a0aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
