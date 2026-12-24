// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b00 b;

    public /* synthetic */ rp1(b00 b00Var, byte b) {
        this.a = b;
        this.b = b00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b00 b00Var = this.b;
        switch (b) {
            case 0:
                bm.I3(b00Var);
                break;
            default:
                kr8 kr8Var = (kr8) b00Var.g2;
                yd2 yd2Var = kr8Var.n;
                if (yd2Var != null && yd2Var.getDelegate() != null) {
                    kr8Var.n.getDelegate().t1(kr8Var.n, false);
                    break;
                }
                break;
        }
    }
}
