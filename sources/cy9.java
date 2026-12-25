// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class cy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cy9(pw9 pw9Var, int i, byte b) {
        this.a = b;
        this.b = pw9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                pw9Var.P();
                pw9Var.setSelection(Math.max(0, Math.min(i, pw9Var.length())));
                break;
            case 1:
                pw9Var.P();
                pw9Var.setSelection(Math.max(0, Math.min(i, pw9Var.length())));
                break;
            case 2:
                pw9Var.P();
                pw9Var.setSelection(Math.max(0, Math.min(i, pw9Var.length())));
                break;
            case 3:
                pw9Var.P();
                pw9Var.setSelection(Math.min(i, pw9Var.length()));
                break;
            default:
                pw9Var.P();
                pw9Var.setSelection(Math.max(0, Math.min(i, pw9Var.length())));
                break;
        }
    }
}
