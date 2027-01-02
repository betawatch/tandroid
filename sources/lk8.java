// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk8 b;

    public /* synthetic */ lk8(tk8 tk8Var, boolean z) {
        this.a = (byte) 0;
        this.b = tk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tk8 tk8Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new lk8(tk8Var, (byte) 3));
                nb2 nb2Var = tk8Var.P;
                if (nb2Var != null) {
                    nb2Var.setVisibility(0);
                    nb2 nb2Var2 = tk8Var.P;
                    nb2Var2.j6 = null;
                    nb2Var2.invalidate();
                }
                nt1 nt1Var = tk8Var.i0;
                if (nt1Var != null) {
                    pm.h3(nt1Var);
                    tk8Var.i0 = null;
                    break;
                }
                break;
            case 1:
                tk8Var.b(false);
                break;
            case 2:
                tk8Var.b(false);
                break;
            default:
                tk8Var.c();
                break;
        }
    }

    public /* synthetic */ lk8(tk8 tk8Var, byte b) {
        this.a = b;
        this.b = tk8Var;
    }
}
