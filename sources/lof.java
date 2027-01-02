// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class lof implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq8 b;
    public final /* synthetic */ a93 c;

    public /* synthetic */ lof(lq8 lq8Var, a93 a93Var, byte b) {
        this.a = b;
        this.b = lq8Var;
        this.c = a93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                lq8 lq8Var = this.b;
                a93 a93Var = this.c;
                mof mofVar = (mof) lq8Var.c;
                String str = ojf.a;
                p93 p93Var = ((g64) mofVar).a.s;
                cl U = p93Var.U();
                p93Var.V(U, 1015, new l93(U, a93Var, (byte) 28));
                break;
            default:
                lq8 lq8Var2 = this.b;
                a93 a93Var2 = this.c;
                synchronized (a93Var2) {
                }
                mof mofVar2 = (mof) lq8Var2.c;
                String str2 = ojf.a;
                m64 m64Var = ((g64) mofVar2).a;
                p93 p93Var2 = m64Var.s;
                cl R = p93Var2.R((c17) p93Var2.d.e);
                p93Var2.V(R, 1020, new ql2(R, a93Var2, (byte) 18));
                m64Var.S = null;
                break;
        }
    }
}
