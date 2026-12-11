// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l67 b;

    public /* synthetic */ c67(l67 l67Var, byte b) {
        this.a = b;
        this.b = l67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l67 l67Var = this.b;
        switch (b) {
            case 0:
                l67Var.e();
                break;
            case 1:
                l67.k(l67Var.q, true, true);
                break;
            default:
                l67Var.e();
                break;
        }
    }
}
