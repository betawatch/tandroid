// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br9 b;

    public /* synthetic */ ar9(br9 br9Var, byte b) {
        this.a = b;
        this.b = br9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        br9 br9Var = this.b;
        switch (b) {
            case 0:
                dr9 dr9Var = br9Var.b.d;
                if (dr9Var != null) {
                    dr9Var.postRunnable(dr9Var.x);
                    break;
                }
                break;
            case 1:
                dr9 dr9Var2 = br9Var.b.d;
                if (dr9Var2 != null) {
                    dr9Var2.postRunnable(dr9Var2.x);
                    break;
                }
                break;
            default:
                fr9 fr9Var = br9Var.b;
                dr9 dr9Var3 = fr9Var.d;
                dr9Var3.getClass();
                dr9Var3.postRunnable(new cr9(dr9Var3, (byte) 1));
                fr9Var.d = null;
                break;
        }
    }
}
