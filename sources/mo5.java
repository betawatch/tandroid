// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mo5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po5 b;

    public /* synthetic */ mo5(po5 po5Var, byte b) {
        this.a = b;
        this.b = po5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        po5 po5Var = this.b;
        switch (b) {
            case 0:
                uo5 uo5Var = po5Var.h;
                ThreadLocal threadLocal = uo5.I;
                uo5Var.R(true);
                break;
            case 1:
                po5Var.h.u.remove(po5Var.a.e);
                pm.h3(new mo5(po5Var, (byte) 3));
                break;
            case 2:
                uo5 uo5Var2 = po5Var.h;
                ThreadLocal threadLocal2 = uo5.I;
                uo5Var2.R(true);
                break;
            default:
                io5 io5Var = po5Var.a;
                jq7.f(io5Var.o).k(jq7.b2, io5Var.e, 1);
                break;
        }
    }
}
