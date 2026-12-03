// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rgb b;

    public /* synthetic */ a18(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                q18 q18Var = rgbVar.i2;
                if (q18Var != null) {
                    q18Var.D0();
                    break;
                }
                break;
            default:
                rgbVar.y2.q1.setVisibility(8);
                break;
        }
    }
}
