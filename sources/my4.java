// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
