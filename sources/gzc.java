// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z0d b;

    public /* synthetic */ gzc(z0d z0dVar, byte b) {
        this.a = b;
        this.b = z0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r85 r85Var;
        r85 r85Var2;
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                z0dVar.presentFragment(new n3d());
                break;
            case 1:
                z0dVar.presentFragment(new nrb());
                break;
            case 2:
                z0dVar.B0();
                break;
            case 3:
                z0dVar.C0();
                break;
            case 4:
                z0dVar.L0(false);
                break;
            case 5:
                z0dVar.m1();
                break;
            case 6:
                e3d e3dVar = z0dVar.p0;
                if (e3dVar != null && (r85Var = z0dVar.M0) != null) {
                    e3dVar.a0(r85Var);
                }
                r85 r85Var3 = z0dVar.M0;
                boolean z = (r85Var3 == null || r85Var3.a.isEmpty()) ? false : true;
                if (z0dVar.l0 != z) {
                    z0dVar.S0(z);
                }
                if (z && z0dVar.N0) {
                    s3d s3dVar = z0dVar.o0;
                    if (s3dVar != null) {
                        s3dVar.b(false);
                    }
                    if (z0dVar.l0) {
                        z0dVar.N0 = false;
                        z0dVar.k0 = 1;
                        rs1 rs1Var = z0dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    } else {
                        z0dVar.N0 = true;
                    }
                }
                za zaVar = z0dVar.a;
                if (zaVar != null && zaVar.h3 != null) {
                    z0dVar.g1(true);
                    break;
                }
                break;
            case 7:
                z0dVar.j0(false);
                break;
            case 8:
                z0dVar.J0();
                break;
            case 9:
                pjc pjcVar = z0dVar.z0[1];
                if (z0dVar.k0 == 1 && pjcVar != null && pjcVar.H && (r85Var2 = z0dVar.M0) != null && !r85Var2.i && !r85Var2.g && r85Var2.m == null && pjcVar.g3.M0() >= pjcVar.h3.E.size() - 3) {
                    z0dVar.M0.e();
                    break;
                }
                break;
            case 10:
                z0dVar.L0(true);
                break;
            case 11:
                z0dVar.L0(false);
                break;
            case 12:
                z0dVar.L0(false);
                break;
            case 13:
                if (z0dVar.S.isAttachedToWindow()) {
                    if (!z0dVar.a.canScrollVertically(-1)) {
                        z0dVar.a.g3.g1(0, 0);
                    }
                    z0dVar.S.requestLayout();
                    break;
                }
                break;
            case 14:
                z0dVar.V0 = null;
                break;
            case 15:
                z0dVar.k0();
                break;
            case 16:
                z0dVar.c1();
                break;
            case 17:
                m41.b0(z0dVar).N(fi6.M0(2131745501, null), fi6.M0(2131751064, null)).j();
                break;
            case 18:
                z0dVar.S.post(new gzc(z0dVar, (byte) 13));
                break;
            default:
                z0dVar.A0();
                break;
        }
    }
}
