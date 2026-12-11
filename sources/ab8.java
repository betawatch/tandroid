// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb8 b;

    public /* synthetic */ ab8(lb8 lb8Var, byte b) {
        this.a = b;
        this.b = lb8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lb8 lb8Var = this.b;
        switch (b) {
            case 0:
                if (lb8Var.H) {
                    lb8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                lb8Var.h();
                break;
            default:
                int i = lb8.r0;
                lb8Var.h();
                break;
        }
    }
}
