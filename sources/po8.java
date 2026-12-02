// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so8 b;

    public /* synthetic */ po8(so8 so8Var, byte b) {
        this.a = b;
        this.b = so8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        so8 so8Var = this.b;
        switch (b) {
            case 0:
                so8Var.a(true);
                break;
            default:
                so8Var.d();
                break;
        }
    }
}
