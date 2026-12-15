// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ a7(t7 t7Var, int i, byte b) {
        this.a = b;
        this.b = t7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t7 t7Var = this.b;
        switch (b) {
            case 0:
                if (t7Var.b.getSwipeBack() != null) {
                    t7Var.b.getSwipeBack().e(i);
                    break;
                }
                break;
            default:
                if (t7Var.b.getSwipeBack() != null) {
                    t7Var.b.getSwipeBack().e(i);
                    break;
                }
                break;
        }
    }
}
