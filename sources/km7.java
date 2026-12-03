// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
