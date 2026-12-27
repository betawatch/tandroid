// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x41 b;

    public /* synthetic */ r51(x41 x41Var, byte b) {
        this.a = b;
        this.b = x41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x41 x41Var = this.b;
        switch (b) {
            case 0:
                x41Var.performHapticFeedback(3, 2);
                break;
            default:
                x41Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
