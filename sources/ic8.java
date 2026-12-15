// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc8 b;

    public /* synthetic */ ic8(tc8 tc8Var, byte b) {
        this.a = b;
        this.b = tc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tc8 tc8Var = this.b;
        switch (b) {
            case 0:
                if (tc8Var.H) {
                    tc8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                tc8Var.h();
                break;
            default:
                int i = tc8.r0;
                tc8Var.h();
                break;
        }
    }
}
