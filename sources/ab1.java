// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb1 b;

    public /* synthetic */ ab1(cb1 cb1Var, byte b) {
        this.a = b;
        this.b = cb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cb1 cb1Var = this.b;
        switch (b) {
            case 0:
                cb1Var.x = false;
                cb1Var.c();
                break;
            default:
                cb1Var.a.setVisibility(4);
                break;
        }
    }
}
