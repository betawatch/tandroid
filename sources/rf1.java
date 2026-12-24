// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf1 b;

    public /* synthetic */ rf1(sf1 sf1Var, byte b) {
        this.a = b;
        this.b = sf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sf1 sf1Var = this.b;
        switch (b) {
            case 0:
                k51 k51Var = sf1Var.a;
                if (k51Var != null) {
                    k51Var.d.requestFocus();
                    bm.I3(sf1Var.a.d);
                    break;
                }
                break;
            default:
                sf1Var.Z();
                break;
        }
    }
}
