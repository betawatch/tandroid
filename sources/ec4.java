// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ec4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc4 b;

    public /* synthetic */ ec4(jc4 jc4Var, byte b) {
        this.a = b;
        this.b = jc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jc4 jc4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = jc4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = jc4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
