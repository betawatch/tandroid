// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv8 b;

    public /* synthetic */ rv8(wv8 wv8Var, byte b) {
        this.a = b;
        this.b = wv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wv8 wv8Var = this.b;
        switch (b) {
            case 0:
                om2 om2Var = wv8Var.h;
                if (om2Var != null) {
                    om2Var.close();
                    break;
                }
                break;
            default:
                wv8Var.a();
                break;
        }
    }
}
