// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;
    public final /* synthetic */ xc9 c;

    public /* synthetic */ tm9(yn9 yn9Var, xc9 xc9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = xc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xc9 xc9Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.setItemAnimator(xc9Var);
                break;
            case 1:
                yn9Var.setItemAnimator(xc9Var);
                break;
            default:
                yn9Var.setItemAnimator(xc9Var);
                break;
        }
    }
}
