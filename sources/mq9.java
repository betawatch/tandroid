// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mq9(yo9 yo9Var, int i, byte b) {
        this.a = b;
        this.b = yo9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yo9 yo9Var = this.b;
        switch (b) {
            case 0:
                yo9Var.P();
                yo9Var.setSelection(Math.max(0, Math.min(i, yo9Var.length())));
                break;
            case 1:
                yo9Var.P();
                yo9Var.setSelection(Math.max(0, Math.min(i, yo9Var.length())));
                break;
            case 2:
                yo9Var.P();
                yo9Var.setSelection(Math.max(0, Math.min(i, yo9Var.length())));
                break;
            case 3:
                yo9Var.P();
                yo9Var.setSelection(Math.min(i, yo9Var.length()));
                break;
            default:
                yo9Var.P();
                yo9Var.setSelection(Math.max(0, Math.min(i, yo9Var.length())));
                break;
        }
    }
}
