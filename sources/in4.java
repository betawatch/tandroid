// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go4 b;

    public /* synthetic */ in4(go4 go4Var, byte b) {
        this.a = b;
        this.b = go4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        go4 go4Var = this.b;
        switch (b) {
            case 0:
                go4Var.x0();
                break;
            default:
                go4Var.w0();
                break;
        }
    }
}
