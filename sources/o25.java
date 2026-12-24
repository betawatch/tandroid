// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p25 b;

    public /* synthetic */ o25(p25 p25Var, byte b) {
        this.a = b;
        this.b = p25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p25 p25Var = this.b;
        switch (b) {
            case 0:
                if (p25Var.d.N == p25Var) {
                    p25Var.d.d0 = false;
                    p25Var.d.e0 = null;
                    p25Var.d.h();
                    break;
                }
                break;
            default:
                if (p25Var.d.N == p25Var && !p25Var.b) {
                    p25Var.d.d0 = true;
                    Runnable runnable = p25Var.d.e0;
                    p25Var.d.e0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
