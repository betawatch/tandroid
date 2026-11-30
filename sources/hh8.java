// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh8 b;

    public /* synthetic */ hh8(jh8 jh8Var, byte b) {
        this.a = b;
        this.b = jh8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jh8 jh8Var = this.b;
        switch (b) {
            case 0:
                jh8Var.d.a(false);
                break;
            default:
                Runnable runnable = jh8Var.I;
                jh8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = jh8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
