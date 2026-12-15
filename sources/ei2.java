// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei2 implements bq6, lwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi2 b;

    public /* synthetic */ ei2(fi2 fi2Var, byte b) {
        this.a = b;
        this.b = fi2Var;
    }

    @Override // bq6
    public final boolean d(cq6 cq6Var, boolean z) {
        ji2 ji2Var = this.b.d;
        return ji2Var.j0(ji2Var.a.E(((Integer) cq6Var.getTag()).intValue()), !z, cq6Var);
    }

    @Override // lwa
    public final void k(int i) {
        byte b = this.a;
        boolean z = true;
        fi2 fi2Var = this.b;
        switch (b) {
            case 1:
                ji2 ji2Var = fi2Var.d;
                if (ji2Var.r != null) {
                    int i2 = ji2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    ji2Var.p1 = i;
                    if (z) {
                        di2 B0 = ji2Var.B0();
                        ji2Var.G0();
                        ji2Var.E0(B0);
                    }
                    ji2Var.a.g(ji2Var.P0);
                    break;
                }
                break;
            default:
                fi2Var.d.s1 = i + 1;
                break;
        }
    }

    @Override // lwa
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
