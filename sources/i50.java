// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy6 b;
    public final /* synthetic */ hjh c;

    public /* synthetic */ i50(xy6 xy6Var, hjh hjhVar, byte b) {
        this.a = b;
        this.b = xy6Var;
        this.c = hjhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hjh hjhVar = this.c;
        xy6 xy6Var = this.b;
        switch (b) {
            case 0:
                k50 k50Var = (k50) xy6Var.c;
                String str = ojf.a;
                p93 p93Var = ((g64) k50Var).a.s;
                cl U = p93Var.U();
                p93Var.V(U, 1032, new o93(U, hjhVar, (byte) 11));
                break;
            default:
                k50 k50Var2 = (k50) xy6Var.c;
                String str2 = ojf.a;
                p93 p93Var2 = ((g64) k50Var2).a.s;
                cl U2 = p93Var2.U();
                p93Var2.V(U2, 1031, new l93(U2, hjhVar, (byte) 24));
                break;
        }
    }
}
