// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei2 implements wq6, qya {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi2 b;

    public /* synthetic */ ei2(fi2 fi2Var, byte b) {
        this.a = b;
        this.b = fi2Var;
    }

    @Override // wq6
    public final boolean c(xq6 xq6Var, boolean z) {
        ji2 ji2Var = this.b.d;
        return ji2Var.i0(ji2Var.a.E(((Integer) xq6Var.getTag()).intValue()), !z, xq6Var);
    }

    @Override // qya
    public final void l(int i) {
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

    @Override // qya
    public final void p() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
