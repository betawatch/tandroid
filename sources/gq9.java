// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr9 b;
    public final /* synthetic */ ng9 c;

    public /* synthetic */ gq9(jr9 jr9Var, ng9 ng9Var, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = ng9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ng9 ng9Var = this.c;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                jr9Var.setItemAnimator(ng9Var);
                break;
            case 1:
                jr9Var.setItemAnimator(ng9Var);
                break;
            default:
                jr9Var.setItemAnimator(ng9Var);
                break;
        }
    }
}
