// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k1d b;

    public /* synthetic */ rzc(k1d k1dVar, byte b) {
        this.a = b;
        this.b = k1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u85 u85Var;
        u85 u85Var2;
        byte b = this.a;
        k1d k1dVar = this.b;
        switch (b) {
            case 0:
                k1dVar.presentFragment(new z3d());
                break;
            case 1:
                k1dVar.presentFragment(new yrb());
                break;
            case 2:
                k1dVar.B0();
                break;
            case 3:
                k1dVar.C0();
                break;
            case 4:
                k1dVar.L0(false);
                break;
            case 5:
                k1dVar.m1();
                break;
            case 6:
                p3d p3dVar = k1dVar.p0;
                if (p3dVar != null && (u85Var = k1dVar.M0) != null) {
                    p3dVar.a0(u85Var);
                }
                u85 u85Var3 = k1dVar.M0;
                boolean z = (u85Var3 == null || u85Var3.a.isEmpty()) ? false : true;
                if (k1dVar.l0 != z) {
                    k1dVar.S0(z);
                }
                if (z && k1dVar.N0) {
                    e4d e4dVar = k1dVar.o0;
                    if (e4dVar != null) {
                        e4dVar.b(false);
                    }
                    if (k1dVar.l0) {
                        k1dVar.N0 = false;
                        k1dVar.k0 = 1;
                        rs1 rs1Var = k1dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    } else {
                        k1dVar.N0 = true;
                    }
                }
                za zaVar = k1dVar.a;
                if (zaVar != null && zaVar.h3 != null) {
                    k1dVar.g1(true);
                    break;
                }
                break;
            case 7:
                k1dVar.j0(false);
                break;
            case 8:
                k1dVar.J0();
                break;
            case 9:
                yjc yjcVar = k1dVar.z0[1];
                if (k1dVar.k0 == 1 && yjcVar != null && yjcVar.H && (u85Var2 = k1dVar.M0) != null && !u85Var2.i && !u85Var2.g && u85Var2.m == null && yjcVar.g3.M0() >= yjcVar.h3.E.size() - 3) {
                    k1dVar.M0.e();
                    break;
                }
                break;
            case 10:
                k1dVar.L0(true);
                break;
            case 11:
                k1dVar.L0(false);
                break;
            case 12:
                k1dVar.L0(false);
                break;
            case 13:
                if (k1dVar.S.isAttachedToWindow()) {
                    if (!k1dVar.a.canScrollVertically(-1)) {
                        k1dVar.a.g3.g1(0, 0);
                    }
                    k1dVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                k1dVar.V0 = null;
                break;
            case 15:
                k1dVar.k0();
                break;
            case 16:
                k1dVar.c1();
                break;
            case 17:
                m41.b0(k1dVar).N(ii6.M0(2131745501, null), ii6.M0(2131751064, null)).j();
                break;
            case 18:
                k1dVar.S.post(new rzc(k1dVar, (byte) 13));
                break;
            default:
                k1dVar.A0();
                break;
        }
    }
}
