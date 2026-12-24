// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq3 b;

    public /* synthetic */ uq3(yq3 yq3Var, byte b) {
        this.a = b;
        this.b = yq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yq3 yq3Var = this.b;
        switch (b) {
            case 0:
                yq3Var.X(false);
                break;
            default:
                yq3Var.O(true);
                break;
        }
    }
}
