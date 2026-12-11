// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ iw9(ww9 ww9Var, Exception exc, byte b) {
        this.a = b;
        this.b = ww9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                ww9Var.h(exc);
                break;
            case 1:
                ww9Var.h(exc);
                break;
            case 2:
                ww9Var.h(exc);
                break;
            default:
                ww9Var.h(exc);
                break;
        }
    }
}
