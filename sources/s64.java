// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s64 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s64(Object obj, float f, int i, byte b) {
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
                i84 i84Var = ((t64) obj).J;
                try {
                    wg6 wg6Var = new wg6(i84Var.T.getContext(), 0, f);
                    wg6Var.a = i;
                    i84Var.U.v0(wg6Var);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                iia iiaVar = (iia) obj;
                try {
                    wg6 wg6Var2 = new wg6(iiaVar.l0.getContext(), 0, f);
                    wg6Var2.a = i;
                    iiaVar.v0.v0(wg6Var2);
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
        }
    }
}
