// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class il9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl9 b;

    public /* synthetic */ il9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                mo9 mo9Var = nl9Var.M2;
                if (mo9Var != null && nl9Var.g2 != null) {
                    nl9Var.N2 = true;
                    mo9Var.b().a.m(false);
                    try {
                        nl9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((xm9) nl9Var.g2).a(nl9Var, nl9Var.M2, true);
                    break;
                }
                break;
            case 1:
                nl9Var.L();
                break;
            default:
                nl9Var.Q();
                break;
        }
    }
}
