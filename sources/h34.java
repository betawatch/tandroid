// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h34(Object obj, float f, int i, byte b) {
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
                y44 y44Var = ((i34) obj).G;
                try {
                    ra6 ra6Var = new ra6(y44Var.Q.getContext(), 0, f);
                    ra6Var.a = i;
                    y44Var.R.v0(ra6Var);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            default:
                e9a e9aVar = (e9a) obj;
                try {
                    ra6 ra6Var2 = new ra6(e9aVar.i0.getContext(), 0, f);
                    ra6Var2.a = i;
                    e9aVar.s0.v0(ra6Var2);
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
        }
    }
}
