// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg9 b;

    public /* synthetic */ gg9(kg9 kg9Var, byte b) {
        this.a = b;
        this.b = kg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kg9 kg9Var = this.b;
        switch (b) {
            case 0:
                zi9 zi9Var = kg9Var.P2;
                if (zi9Var != null && kg9Var.j2 != null) {
                    kg9Var.Q2 = true;
                    zi9Var.b().a.m(false);
                    try {
                        kg9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((rh9) kg9Var.j2).a(kg9Var, kg9Var.P2, true);
                    break;
                }
                break;
            case 1:
                kg9Var.L();
                break;
            default:
                kg9Var.Q();
                break;
        }
    }
}
