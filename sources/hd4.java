// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md4 b;

    public /* synthetic */ hd4(md4 md4Var, byte b) {
        this.a = b;
        this.b = md4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        md4 md4Var = this.b;
        switch (b) {
            case 0:
                md4Var.U = false;
                md4Var.T = true;
                md4Var.g();
                break;
            default:
                md4Var.post(new hd4(md4Var, b2));
                break;
        }
    }
}
