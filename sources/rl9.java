// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class rl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rl9(gk9 gk9Var, int i, byte b) {
        this.a = b;
        this.b = gk9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gk9 gk9Var = this.b;
        switch (b) {
            case 0:
                gk9Var.P();
                gk9Var.setSelection(Math.max(0, Math.min(i, gk9Var.length())));
                break;
            case 1:
                gk9Var.P();
                gk9Var.setSelection(Math.max(0, Math.min(i, gk9Var.length())));
                break;
            case 2:
                gk9Var.P();
                gk9Var.setSelection(Math.max(0, Math.min(i, gk9Var.length())));
                break;
            case 3:
                gk9Var.P();
                gk9Var.setSelection(Math.min(i, gk9Var.length()));
                break;
            default:
                gk9Var.P();
                gk9Var.setSelection(Math.max(0, Math.min(i, gk9Var.length())));
                break;
        }
    }
}
