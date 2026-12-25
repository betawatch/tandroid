// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class d60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la7 b;
    public final /* synthetic */ we3 c;

    public /* synthetic */ d60(la7 la7Var, we3 we3Var, byte b) {
        this.a = b;
        this.b = la7Var;
        this.c = we3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                la7 la7Var = this.b;
                we3 we3Var = this.c;
                synchronized (we3Var) {
                }
                h60 h60Var = (h60) la7Var.c;
                String str = swc.a;
                lf3 lf3Var = ((sd4) h60Var).a.s;
                pl R = lf3Var.R((qc7) lf3Var.d.e);
                lf3Var.V(R, 1013, new hf3(R, we3Var, (byte) 19));
                break;
            default:
                la7 la7Var2 = this.b;
                we3 we3Var2 = this.c;
                h60 h60Var2 = (h60) la7Var2.c;
                String str2 = swc.a;
                lf3 lf3Var2 = ((sd4) h60Var2).a.s;
                pl U = lf3Var2.U();
                lf3Var2.V(U, 1007, new hf3(U, we3Var2, (byte) 14));
                break;
        }
    }
}
