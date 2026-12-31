// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k24(Object obj, float f, int i, byte b) {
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
                w34 w34Var = ((l24) obj).J;
                try {
                    n86 n86Var = new n86(w34Var.T.getContext(), 0, f);
                    n86Var.a = i;
                    w34Var.U.v0(n86Var);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                q5a q5aVar = (q5a) obj;
                try {
                    n86 n86Var2 = new n86(q5aVar.l0.getContext(), 0, f);
                    n86Var2.a = i;
                    q5aVar.v0.v0(n86Var2);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
        }
    }
}
