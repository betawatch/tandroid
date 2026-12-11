// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class iu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru7 b;

    public /* synthetic */ iu7(ru7 ru7Var, byte b) {
        this.a = b;
        this.b = ru7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ru7 ru7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                ru7Var.c();
                break;
            case 1:
                ru7Var.getClass();
                ru7Var.i = new iu7(ru7Var, (byte) 2);
                break;
            default:
                ru7Var.o();
                break;
        }
    }
}
