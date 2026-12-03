// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b34(Object obj, float f, int i, byte b) {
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
                s44 s44Var = ((c34) obj).G;
                try {
                    y86 y86Var = new y86(s44Var.Q.getContext(), 0, f);
                    y86Var.a = i;
                    s44Var.R.v0(y86Var);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                y6a y6aVar = (y6a) obj;
                try {
                    y86 y86Var2 = new y86(y6aVar.i0.getContext(), 0, f);
                    y86Var2.a = i;
                    y6aVar.s0.v0(y86Var2);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
        }
    }
}
