// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu8 b;

    public /* synthetic */ lu8(qu8 qu8Var, byte b) {
        this.a = b;
        this.b = qu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qu8 qu8Var = this.b;
        switch (b) {
            case 0:
                cm2 cm2Var = qu8Var.h;
                if (cm2Var != null) {
                    cm2Var.close();
                    break;
                }
                break;
            default:
                qu8Var.a();
                break;
        }
    }
}
