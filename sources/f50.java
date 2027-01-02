// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class f50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy6 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ f50(xy6 xy6Var, Exception exc, byte b) {
        this.a = b;
        this.b = xy6Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        xy6 xy6Var = this.b;
        switch (b) {
            case 0:
                k50 k50Var = (k50) xy6Var.c;
                String str = ojf.a;
                p93 p93Var = ((g64) k50Var).a.s;
                cl U = p93Var.U();
                p93Var.V(U, 1029, new l93(U, exc, (byte) 9));
                break;
            default:
                k50 k50Var2 = (k50) xy6Var.c;
                String str2 = ojf.a;
                p93 p93Var2 = ((g64) k50Var2).a.s;
                cl U2 = p93Var2.U();
                p93Var2.V(U2, 1014, new o93(U2, exc, (byte) 1));
                break;
        }
    }
}
