// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qw2 b;

    public /* synthetic */ ew2(qw2 qw2Var, byte b) {
        this.a = b;
        this.b = qw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qw2 qw2Var = this.b;
        switch (b) {
            case 0:
                qw2Var.e0();
                break;
            case 1:
                if (qw2Var.K) {
                    qw2Var.d.d.requestFocus();
                    bm.I3(qw2Var.d.d);
                    break;
                }
                break;
            default:
                qw2Var.presentFragment(zv1.fa(qw2Var.I), true);
                break;
        }
    }
}
