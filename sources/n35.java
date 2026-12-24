// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q35 b;

    public /* synthetic */ n35(q35 q35Var, byte b) {
        this.a = b;
        this.b = q35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q35 q35Var = this.b;
        switch (b) {
            case 0:
                q35Var.dismiss();
                break;
            default:
                q35Var.A0();
                break;
        }
    }
}
