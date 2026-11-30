// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class si0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj0 b;

    public /* synthetic */ si0(bj0 bj0Var, byte b) {
        this.a = b;
        this.b = bj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bj0 bj0Var = this.b;
        switch (b) {
            case 0:
                mj0 mj0Var = bj0Var.m0;
                ovd ovdVar = mj0Var.c;
                if (ovdVar == null) {
                    ovdVar = new jj0();
                    mj0Var.c = ovdVar;
                }
                ovdVar.b();
                break;
            default:
                bj0Var.m0.u = false;
                break;
        }
    }
}
