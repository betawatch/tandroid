// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class eb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gb6 b;

    public /* synthetic */ eb6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                gb6Var.u();
                jq7.f(gb6Var.e).k(jq7.H2, Long.valueOf(gb6Var.s.id));
                gb6Var.E(true);
                break;
            case 1:
                gb6Var.A();
                break;
            case 2:
                gb6Var.B();
                break;
            case 3:
                jq7.f(gb6Var.e).k(jq7.H2, Long.valueOf(gb6Var.j()));
                break;
            case 4:
                if (!gb6Var.w) {
                    gb6Var.x();
                    break;
                }
                break;
            case 5:
            case 7:
                gb6Var.G();
                break;
            case 6:
                gb6Var.A();
                break;
            case 8:
                gb6Var.B();
                break;
            default:
                gb6Var.f();
                break;
        }
    }
}
