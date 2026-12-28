// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pp9(do9 do9Var, int i, byte b) {
        this.a = b;
        this.b = do9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        do9 do9Var = this.b;
        switch (b) {
            case 0:
                do9Var.P();
                do9Var.setSelection(Math.max(0, Math.min(i, do9Var.length())));
                break;
            case 1:
                do9Var.P();
                do9Var.setSelection(Math.max(0, Math.min(i, do9Var.length())));
                break;
            case 2:
                do9Var.P();
                do9Var.setSelection(Math.max(0, Math.min(i, do9Var.length())));
                break;
            case 3:
                do9Var.P();
                do9Var.setSelection(Math.min(i, do9Var.length()));
                break;
            default:
                do9Var.P();
                do9Var.setSelection(Math.max(0, Math.min(i, do9Var.length())));
                break;
        }
    }
}
