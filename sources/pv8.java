// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv8 b;

    public /* synthetic */ pv8(uv8 uv8Var, byte b) {
        this.a = b;
        this.b = uv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv8 uv8Var = this.b;
        switch (b) {
            case 0:
                om2 om2Var = uv8Var.h;
                if (om2Var != null) {
                    om2Var.close();
                    break;
                }
                break;
            default:
                uv8Var.a();
                break;
        }
    }
}
