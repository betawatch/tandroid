// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v34(Object obj, float f, int i, byte b) {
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
                m54 m54Var = ((w34) obj).G;
                try {
                    nb6 nb6Var = new nb6(m54Var.Q.getContext(), 0, f);
                    nb6Var.a = i;
                    m54Var.R.v0(nb6Var);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                jaa jaaVar = (jaa) obj;
                try {
                    nb6 nb6Var2 = new nb6(jaaVar.i0.getContext(), 0, f);
                    nb6Var2.a = i;
                    jaaVar.s0.v0(nb6Var2);
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
        }
    }
}
