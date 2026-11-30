// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g14(Object obj, float f, int i, byte b) {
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
                x24 x24Var = ((h14) obj).G;
                try {
                    c66 c66Var = new c66(x24Var.Q.getContext(), 0, f);
                    c66Var.a = i;
                    x24Var.R.v0(c66Var);
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            default:
                y3a y3aVar = (y3a) obj;
                try {
                    c66 c66Var2 = new c66(y3aVar.i0.getContext(), 0, f);
                    c66Var2.a = i;
                    y3aVar.s0.v0(c66Var2);
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
        }
    }
}
