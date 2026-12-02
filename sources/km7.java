// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm7 b;

    public /* synthetic */ km7(rm7 rm7Var, byte b) {
        this.a = b;
        this.b = rm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rm7 rm7Var = this.b;
        switch (b) {
            case 0:
                rm7Var.dismiss();
                break;
            case 1:
                rm7Var.W0(true, false);
                break;
            default:
                rm7Var.W0(true, false);
                break;
        }
    }
}
