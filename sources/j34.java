// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j34(Object obj, float f, int i, byte b) {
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
                a54 a54Var = ((k34) obj).G;
                try {
                    ta6 ta6Var = new ta6(a54Var.Q.getContext(), 0, f);
                    ta6Var.a = i;
                    a54Var.R.v0(ta6Var);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                m9a m9aVar = (m9a) obj;
                try {
                    ta6 ta6Var2 = new ta6(m9aVar.i0.getContext(), 0, f);
                    ta6Var2.a = i;
                    m9aVar.s0.v0(ta6Var2);
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
        }
    }
}
