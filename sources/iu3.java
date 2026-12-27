// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru3 b;

    public /* synthetic */ iu3(ru3 ru3Var, byte b) {
        this.a = b;
        this.b = ru3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ru3 ru3Var = this.b;
        switch (b) {
            case 0:
                ru3Var.h = true;
                ru3Var.d(null);
                break;
            case 1:
                ru3Var.d(null);
                break;
            case 2:
                ru3Var.d(null);
                break;
            default:
                ru3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
