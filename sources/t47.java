// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;

    public /* synthetic */ t47(c57 c57Var, byte b) {
        this.a = b;
        this.b = c57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                c57Var.e();
                break;
            case 1:
                c57.k(c57Var.q, true, true);
                break;
            default:
                c57Var.e();
                break;
        }
    }
}
