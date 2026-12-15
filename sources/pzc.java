// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i1d b;

    public /* synthetic */ pzc(i1d i1dVar, byte b) {
        this.a = b;
        this.b = i1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t85 t85Var;
        t85 t85Var2;
        byte b = this.a;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                i1dVar.presentFragment(new x3d());
                break;
            case 1:
                i1dVar.presentFragment(new urb());
                break;
            case 2:
                i1dVar.B0();
                break;
            case 3:
                i1dVar.C0();
                break;
            case 4:
                i1dVar.L0(false);
                break;
            case 5:
                i1dVar.m1();
                break;
            case 6:
                n3d n3dVar = i1dVar.p0;
                if (n3dVar != null && (t85Var = i1dVar.M0) != null) {
                    n3dVar.a0(t85Var);
                }
                t85 t85Var3 = i1dVar.M0;
                boolean z = (t85Var3 == null || t85Var3.a.isEmpty()) ? false : true;
                if (i1dVar.l0 != z) {
                    i1dVar.S0(z);
                }
                if (z && i1dVar.N0) {
                    c4d c4dVar = i1dVar.o0;
                    if (c4dVar != null) {
                        c4dVar.b(false);
                    }
                    if (i1dVar.l0) {
                        i1dVar.N0 = false;
                        i1dVar.k0 = 1;
                        rs1 rs1Var = i1dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    } else {
                        i1dVar.N0 = true;
                    }
                }
                za zaVar = i1dVar.a;
                if (zaVar != null && zaVar.h3 != null) {
                    i1dVar.g1(true);
                    break;
                }
                break;
            case 7:
                i1dVar.j0(false);
                break;
            case 8:
                i1dVar.J0();
                break;
            case 9:
                wjc wjcVar = i1dVar.z0[1];
                if (i1dVar.k0 == 1 && wjcVar != null && wjcVar.H && (t85Var2 = i1dVar.M0) != null && !t85Var2.i && !t85Var2.g && t85Var2.m == null && wjcVar.g3.M0() >= wjcVar.h3.E.size() - 3) {
                    i1dVar.M0.e();
                    break;
                }
                break;
            case 10:
                i1dVar.L0(true);
                break;
            case 11:
                i1dVar.L0(false);
                break;
            case 12:
                i1dVar.L0(false);
                break;
            case 13:
                if (i1dVar.S.isAttachedToWindow()) {
                    if (!i1dVar.a.canScrollVertically(-1)) {
                        i1dVar.a.g3.g1(0, 0);
                    }
                    i1dVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                i1dVar.V0 = null;
                break;
            case 15:
                i1dVar.k0();
                break;
            case 16:
                i1dVar.c1();
                break;
            case 17:
                m41.b0(i1dVar).N(hi6.M0(2131745501, null), hi6.M0(2131751064, null)).j();
                break;
            case 18:
                i1dVar.S.post(new pzc(i1dVar, (byte) 13));
                break;
            default:
                i1dVar.A0();
                break;
        }
    }
}
