// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class bh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bh7(fw2 fw2Var, int i, byte b) {
        this.a = b;
        this.b = fw2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                fw2Var.accept(Integer.valueOf(i));
                break;
            default:
                fw2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
