// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd7 b;

    public /* synthetic */ mc7(bd7 bd7Var, byte b) {
        this.a = b;
        this.b = bd7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        bd7 bd7Var = this.b;
        switch (b) {
            case 0:
                bd7Var.l();
                break;
            case 1:
                bd7Var.getClass();
                bza.f(false);
                bza bzaVar = bd7Var.i0;
                if (bzaVar != null) {
                    bzaVar.b(bd7Var.F);
                }
                bm.f3(new mc7(bd7Var, b2));
                break;
            case 2:
                bza.f(false);
                bza bzaVar2 = bd7Var.i0;
                if (bzaVar2 != null) {
                    bzaVar2.b(bd7Var.F);
                }
                bm.f3(new mc7(bd7Var, (byte) 3));
                break;
            default:
                bd7Var.k();
                break;
        }
    }
}
