// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class j26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l26 b;
    public final /* synthetic */ fh8 c;

    public /* synthetic */ j26(l26 l26Var, fh8 fh8Var, byte b) {
        this.a = b;
        this.b = l26Var;
        this.c = fh8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fh8 fh8Var = this.c;
        l26 l26Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new j26(l26Var, fh8Var, (byte) 1));
                break;
            default:
                l26Var.i = fh8Var.a;
                break;
        }
    }
}
