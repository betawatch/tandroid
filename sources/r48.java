// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ blb b;

    public /* synthetic */ r48(blb blbVar, byte b) {
        this.a = b;
        this.b = blbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        blb blbVar = this.b;
        switch (b) {
            case 0:
                h58 h58Var = blbVar.P1;
                if (h58Var != null) {
                    h58Var.D0();
                    break;
                }
                break;
            default:
                blbVar.f2.q1.setVisibility(8);
                break;
        }
    }
}
