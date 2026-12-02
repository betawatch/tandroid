// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fs6(hs6 hs6Var, int i, byte b) {
        this.a = b;
        this.b = hs6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hs6 hs6Var = this.b;
        switch (b) {
            case 0:
                try {
                    hs6Var.b.n(i);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                try {
                    hs6Var.b.n(i);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    hs6Var.b.n(i);
                    break;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            default:
                try {
                    hs6Var.b.n(i);
                    break;
                } catch (Exception e4) {
                    ve4.g(e4, true);
                }
        }
    }
}
