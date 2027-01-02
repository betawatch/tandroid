// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bd6(md6 md6Var, int i, byte b) {
        this.a = b;
        this.b = md6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        md6 md6Var = this.b;
        switch (b) {
            case 0:
                md6Var.P = false;
                md6Var.j(i);
                break;
            case 1:
                md6Var.P = false;
                md6Var.j(i);
                break;
            case 2:
                md6Var.Z0(i, null, true, null);
                break;
            default:
                md6Var.Z0(i, null, true, null);
                break;
        }
    }
}
