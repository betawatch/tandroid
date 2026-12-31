// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv4 b;

    public /* synthetic */ tv4(uv4 uv4Var, byte b) {
        this.a = b;
        this.b = uv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv4 uv4Var = this.b;
        switch (b) {
            case 0:
                if (uv4Var.d.N == uv4Var) {
                    uv4Var.d.d0 = false;
                    uv4Var.d.e0 = null;
                    uv4Var.d.h();
                    break;
                }
                break;
            default:
                if (uv4Var.d.N == uv4Var && !uv4Var.b) {
                    uv4Var.d.d0 = true;
                    Runnable runnable = uv4Var.d.e0;
                    uv4Var.d.e0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
