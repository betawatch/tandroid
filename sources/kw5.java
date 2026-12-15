// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw5 b;

    public /* synthetic */ kw5(nw5 nw5Var, byte b) {
        this.a = b;
        this.b = nw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nw5 nw5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = nw5Var.A;
                if (e21Var != null) {
                    nw5Var.a.g(e21Var);
                    nw5Var.A = null;
                    break;
                }
                break;
            default:
                nw5Var.a(null, true, null);
                break;
        }
    }
}
