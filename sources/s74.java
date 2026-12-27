// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s74 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s74(Object obj, float f, int i, byte b) {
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
                i94 i94Var = ((t74) obj).J;
                try {
                    xh6 xh6Var = new xh6(i94Var.T.getContext(), 0, f);
                    xh6Var.a = i;
                    i94Var.U.v0(xh6Var);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            default:
                pia piaVar = (pia) obj;
                try {
                    xh6 xh6Var2 = new xh6(piaVar.l0.getContext(), 0, f);
                    xh6Var2.a = i;
                    piaVar.v0.v0(xh6Var2);
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
        }
    }
}
