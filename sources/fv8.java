// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv8 b;

    public /* synthetic */ fv8(kv8 kv8Var, byte b) {
        this.a = b;
        this.b = kv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kv8 kv8Var = this.b;
        switch (b) {
            case 0:
                wl2 wl2Var = kv8Var.h;
                if (wl2Var != null) {
                    wl2Var.close();
                    break;
                }
                break;
            default:
                kv8Var.a();
                break;
        }
    }
}
