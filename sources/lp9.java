// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lp9(yn9 yn9Var, int i, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.P();
                yn9Var.setSelection(Math.max(0, Math.min(i, yn9Var.length())));
                break;
            case 1:
                yn9Var.P();
                yn9Var.setSelection(Math.max(0, Math.min(i, yn9Var.length())));
                break;
            case 2:
                yn9Var.P();
                yn9Var.setSelection(Math.max(0, Math.min(i, yn9Var.length())));
                break;
            case 3:
                yn9Var.P();
                yn9Var.setSelection(Math.min(i, yn9Var.length()));
                break;
            default:
                yn9Var.P();
                yn9Var.setSelection(Math.max(0, Math.min(i, yn9Var.length())));
                break;
        }
    }
}
