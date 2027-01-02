// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class g50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy6 b;
    public final /* synthetic */ a93 c;

    public /* synthetic */ g50(xy6 xy6Var, a93 a93Var, byte b) {
        this.a = b;
        this.b = xy6Var;
        this.c = a93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xy6 xy6Var = this.b;
                a93 a93Var = this.c;
                synchronized (a93Var) {
                }
                k50 k50Var = (k50) xy6Var.c;
                String str = ojf.a;
                p93 p93Var = ((g64) k50Var).a.s;
                cl R = p93Var.R((c17) p93Var.d.e);
                p93Var.V(R, 1013, new l93(R, a93Var, (byte) 19));
                break;
            default:
                xy6 xy6Var2 = this.b;
                a93 a93Var2 = this.c;
                k50 k50Var2 = (k50) xy6Var2.c;
                String str2 = ojf.a;
                p93 p93Var2 = ((g64) k50Var2).a.s;
                cl U = p93Var2.U();
                p93Var2.V(U, 1007, new l93(U, a93Var2, (byte) 14));
                break;
        }
    }
}
