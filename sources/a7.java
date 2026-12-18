// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
