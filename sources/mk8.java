// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk8 b;

    public /* synthetic */ mk8(wk8 wk8Var, byte b) {
        this.a = b;
        this.b = wk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wk8 wk8Var = this.b;
        switch (b) {
            case 0:
                if (wk8Var.K) {
                    wk8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                wk8Var.h();
                break;
            default:
                int i = wk8.u0;
                wk8Var.h();
                break;
        }
    }
}
