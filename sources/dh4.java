// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh4 b;

    public /* synthetic */ dh4(qh4 qh4Var, byte b) {
        this.a = b;
        this.b = qh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qh4 qh4Var = this.b;
        switch (b) {
            case 0:
                qh4Var.C();
                break;
            default:
                qh4Var.requestLayout();
                break;
        }
    }
}
