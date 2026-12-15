// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pq9(bp9 bp9Var, int i, byte b) {
        this.a = b;
        this.b = bp9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bp9 bp9Var = this.b;
        switch (b) {
            case 0:
                bp9Var.P();
                bp9Var.setSelection(Math.max(0, Math.min(i, bp9Var.length())));
                break;
            case 1:
                bp9Var.P();
                bp9Var.setSelection(Math.max(0, Math.min(i, bp9Var.length())));
                break;
            case 2:
                bp9Var.P();
                bp9Var.setSelection(Math.max(0, Math.min(i, bp9Var.length())));
                break;
            case 3:
                bp9Var.P();
                bp9Var.setSelection(Math.min(i, bp9Var.length()));
                break;
            default:
                bp9Var.P();
                bp9Var.setSelection(Math.max(0, Math.min(i, bp9Var.length())));
                break;
        }
    }
}
