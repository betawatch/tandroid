// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z3a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ an3(z3a z3aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = z3aVar;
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
                z3a z3aVar = this.b;
                z3aVar.f = null;
                byte b2 = z3aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        ak7.a0(z3aVar.t0).a.b(new an3(z3aVar, lowerCase, i, str, (byte) 2));
                        if (z3aVar.i0 == 15) {
                            an3 an3Var = new an3(z3aVar, i, str, str2);
                            z3aVar.h = an3Var;
                            pl.e3(an3Var);
                            break;
                        } else {
                            z3aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        z3aVar.e0 = 0;
                        pl.e3(new zb7((Object) z3aVar, z3aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (z3aVar.i0 == 15) {
                }
            case 1:
                z3a z3aVar2 = this.b;
                byte b3 = z3aVar2.W;
                int i4 = z3aVar2.i0;
                z3aVar2.h = null;
                int i5 = z3aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || z3aVar2.V.a() != 0) {
                        i2 = i6;
                        z3aVar2.E0 -= 2;
                    } else {
                        jn3 jn3Var = z3aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        al3 al3Var = z3aVar2.V;
                        jn3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, al3Var != null ? al3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        z3aVar2.W(str2);
                        z3aVar2.V(i2, str2);
                        z3aVar2.U(i2, str2);
                        break;
                    } else {
                        z3aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                z3a z3aVar3 = this.b;
                z3aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ak7 a0 = ak7.a0(z3aVar3.t0);
                int i7 = z3aVar3.i0;
                ArrayList arrayList4 = z3aVar3.r0;
                String str4 = this.d;
                a0.N0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                pl.e3(new zb7((Object) z3aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                xk4.H1(str4, z3aVar3.z0);
                z3aVar3.A0 = false;
                if (str4.length() >= 3 && (ag6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    z3aVar3.A0 = true;
                }
                pl.e3(new bf3(z3aVar3, (byte) 13));
                break;
        }
    }

    public /* synthetic */ an3(z3a z3aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = z3aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
