// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi8 b;

    public /* synthetic */ mi8(oi8 oi8Var, byte b) {
        this.a = b;
        this.b = oi8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oi8 oi8Var = this.b;
        switch (b) {
            case 0:
                oi8Var.d.a(false);
                break;
            default:
                Runnable runnable = oi8Var.I;
                oi8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = oi8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
