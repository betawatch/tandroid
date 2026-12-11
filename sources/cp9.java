// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class cp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cp9(pn9 pn9Var, int i, byte b) {
        this.a = b;
        this.b = pn9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pn9 pn9Var = this.b;
        switch (b) {
            case 0:
                pn9Var.P();
                pn9Var.setSelection(Math.max(0, Math.min(i, pn9Var.length())));
                break;
            case 1:
                pn9Var.P();
                pn9Var.setSelection(Math.max(0, Math.min(i, pn9Var.length())));
                break;
            case 2:
                pn9Var.P();
                pn9Var.setSelection(Math.max(0, Math.min(i, pn9Var.length())));
                break;
            case 3:
                pn9Var.P();
                pn9Var.setSelection(Math.min(i, pn9Var.length()));
                break;
            default:
                pn9Var.P();
                pn9Var.setSelection(Math.max(0, Math.min(i, pn9Var.length())));
                break;
        }
    }
}
