// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dz9(px9 px9Var, int i, byte b) {
        this.a = b;
        this.b = px9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                px9Var.P();
                px9Var.setSelection(Math.max(0, Math.min(i, px9Var.length())));
                break;
            case 1:
                px9Var.P();
                px9Var.setSelection(Math.max(0, Math.min(i, px9Var.length())));
                break;
            case 2:
                px9Var.P();
                px9Var.setSelection(Math.max(0, Math.min(i, px9Var.length())));
                break;
            case 3:
                px9Var.P();
                px9Var.setSelection(Math.min(i, px9Var.length()));
                break;
            default:
                px9Var.P();
                px9Var.setSelection(Math.max(0, Math.min(i, px9Var.length())));
                break;
        }
    }
}
