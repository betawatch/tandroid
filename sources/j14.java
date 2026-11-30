// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j14(Object obj, float f, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                a34 a34Var = ((k14) obj).G;
                try {
                    g76 g76Var = new g76(a34Var.Q.getContext(), 0, f);
                    g76Var.a = i;
                    a34Var.R.v0(g76Var);
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            default:
                f5a f5aVar = (f5a) obj;
                try {
                    g76 g76Var2 = new g76(f5aVar.i0.getContext(), 0, f);
                    g76Var2.a = i;
                    f5aVar.s0.v0(g76Var2);
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
        }
    }
}
