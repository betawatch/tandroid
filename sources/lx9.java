// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lx9(yv9 yv9Var, int i, byte b) {
        this.a = b;
        this.b = yv9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.P();
                yv9Var.setSelection(Math.max(0, Math.min(i, yv9Var.length())));
                break;
            case 1:
                yv9Var.P();
                yv9Var.setSelection(Math.max(0, Math.min(i, yv9Var.length())));
                break;
            case 2:
                yv9Var.P();
                yv9Var.setSelection(Math.max(0, Math.min(i, yv9Var.length())));
                break;
            case 3:
                yv9Var.P();
                yv9Var.setSelection(Math.min(i, yv9Var.length()));
                break;
            default:
                yv9Var.P();
                yv9Var.setSelection(Math.max(0, Math.min(i, yv9Var.length())));
                break;
        }
    }
}
