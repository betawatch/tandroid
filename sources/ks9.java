// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ks9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ks9(wq9 wq9Var, int i, byte b) {
        this.a = b;
        this.b = wq9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wq9 wq9Var = this.b;
        switch (b) {
            case 0:
                wq9Var.P();
                wq9Var.setSelection(Math.max(0, Math.min(i, wq9Var.length())));
                break;
            case 1:
                wq9Var.P();
                wq9Var.setSelection(Math.max(0, Math.min(i, wq9Var.length())));
                break;
            case 2:
                wq9Var.P();
                wq9Var.setSelection(Math.max(0, Math.min(i, wq9Var.length())));
                break;
            case 3:
                wq9Var.P();
                wq9Var.setSelection(Math.min(i, wq9Var.length()));
                break;
            default:
                wq9Var.P();
                wq9Var.setSelection(Math.max(0, Math.min(i, wq9Var.length())));
                break;
        }
    }
}
