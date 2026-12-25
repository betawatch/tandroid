// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class c60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la7 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ c60(la7 la7Var, Exception exc, byte b) {
        this.a = b;
        this.b = la7Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        la7 la7Var = this.b;
        switch (b) {
            case 0:
                h60 h60Var = (h60) la7Var.c;
                String str = swc.a;
                lf3 lf3Var = ((sd4) h60Var).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1029, new hf3(U, exc, (byte) 9));
                break;
            default:
                h60 h60Var2 = (h60) la7Var.c;
                String str2 = swc.a;
                lf3 lf3Var2 = ((sd4) h60Var2).a.s;
                pl U2 = lf3Var2.U();
                lf3Var2.V(U2, 1014, new kf3(U2, exc, (byte) 1));
                break;
        }
    }
}
