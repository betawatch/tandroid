// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e44 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e44(Object obj, float f, int i, byte b) {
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
                t54 t54Var = ((f44) obj).J;
                try {
                    vb6 vb6Var = new vb6(t54Var.T.getContext(), 0, f);
                    vb6Var.a = i;
                    t54Var.U.v0(vb6Var);
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                v9a v9aVar = (v9a) obj;
                try {
                    vb6 vb6Var2 = new vb6(v9aVar.l0.getContext(), 0, f);
                    vb6Var2.a = i;
                    v9aVar.v0.v0(vb6Var2);
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
        }
    }
}
