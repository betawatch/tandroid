// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku8 b;

    public /* synthetic */ gu8(ku8 ku8Var, byte b) {
        this.a = b;
        this.b = ku8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ku8 ku8Var = this.b;
        switch (b) {
            case 0:
                ku8Var.d();
                break;
            default:
                ku8Var.f();
                break;
        }
    }
}
