// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yfb b;

    public /* synthetic */ k08(yfb yfbVar, byte b) {
        this.a = b;
        this.b = yfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yfb yfbVar = this.b;
        switch (b) {
            case 0:
                a18 a18Var = yfbVar.e2;
                if (a18Var != null) {
                    a18Var.D0();
                    break;
                }
                break;
            default:
                yfbVar.u2.q1.setVisibility(8);
                break;
        }
    }
}
