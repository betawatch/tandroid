// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
