// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix9 b;

    public /* synthetic */ dx9(ix9 ix9Var, byte b) {
        this.a = b;
        this.b = ix9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                i0a i0aVar = ix9Var.P2;
                if (i0aVar != null && ix9Var.j2 != null) {
                    ix9Var.Q2 = true;
                    i0aVar.b().a.m(false);
                    try {
                        ix9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((uy9) ix9Var.j2).a(ix9Var, ix9Var.P2, true);
                    break;
                }
                break;
            case 1:
                ix9Var.L();
                break;
            default:
                ix9Var.Q();
                break;
        }
    }
}
