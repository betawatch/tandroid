// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gl8 b;

    public /* synthetic */ cl8(gl8 gl8Var, byte b) {
        this.a = b;
        this.b = gl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gl8 gl8Var = this.b;
        switch (b) {
            case 0:
                gl8Var.d();
                break;
            default:
                gl8Var.f();
                break;
        }
    }
}
