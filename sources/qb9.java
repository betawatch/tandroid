// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;
    public final /* synthetic */ gb9 c;

    public /* synthetic */ qb9(sp0 sp0Var, gb9 gb9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = gb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gb9 gb9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new qb9(sp0Var, gb9Var, (byte) 1));
                break;
            default:
                sp0Var.removeView(gb9Var);
                break;
        }
    }
}
