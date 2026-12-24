// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px9 b;

    public /* synthetic */ kx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                p0a p0aVar = px9Var.P2;
                if (p0aVar != null && px9Var.j2 != null) {
                    px9Var.Q2 = true;
                    p0aVar.b().a.m(false);
                    try {
                        px9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((bz9) px9Var.j2).a(px9Var, px9Var.P2, true);
                    break;
                }
                break;
            case 1:
                px9Var.L();
                break;
            default:
                px9Var.Q();
                break;
        }
    }
}
