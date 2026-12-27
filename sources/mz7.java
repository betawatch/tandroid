// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz7 b;

    public /* synthetic */ mz7(rz7 rz7Var, byte b) {
        this.a = b;
        this.b = rz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz7 rz7Var = this.b;
        switch (b) {
            case 0:
                an.x1(rz7Var.k1);
                break;
            default:
                an.J3(rz7Var.l1.getEditText());
                break;
        }
    }
}
