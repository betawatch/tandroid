// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class my4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py4 b;

    public /* synthetic */ my4(py4 py4Var, byte b) {
        this.a = b;
        this.b = py4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        py4 py4Var = this.b;
        switch (b) {
            case 0:
                py4Var.dismiss();
                break;
            default:
                py4Var.A0();
                break;
        }
    }
}
