// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class iv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv9 b;

    public /* synthetic */ iv9(lv9 lv9Var, byte b) {
        this.a = b;
        this.b = lv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lv9 lv9Var = this.b;
        switch (b) {
            case 0:
                if (lv9Var.W != 0) {
                    lv9Var.V = true;
                    break;
                }
                break;
            default:
                lv9Var.c();
                break;
        }
    }
}
