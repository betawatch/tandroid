// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class bb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb7 b;

    public /* synthetic */ bb7(sb7 sb7Var, byte b) {
        this.a = b;
        this.b = sb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                sb7Var.m0(new bb7(sb7Var, (byte) 1));
                break;
            default:
                sb7Var.p0();
                break;
        }
    }
}
