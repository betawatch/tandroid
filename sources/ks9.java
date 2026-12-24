// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
