// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ru9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu9 b;

    public /* synthetic */ ru9(tu9 tu9Var, byte b) {
        this.a = b;
        this.b = tu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu9 tu9Var = this.b;
        switch (b) {
            case 0:
                tu9Var.g(false);
                break;
            default:
                dv7.f(tu9Var.c).k(dv7.j5, new Object[0]);
                break;
        }
    }
}
