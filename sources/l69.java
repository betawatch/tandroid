// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o69 b;

    public /* synthetic */ l69(o69 o69Var, byte b) {
        this.a = b;
        this.b = o69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().y() != null && !this.b.a.getImageReceiver().y().l0 && !this.b.a.getImageReceiver().y().t()) {
                    this.b.a.getImageReceiver().y().start();
                }
                this.b.F = false;
                break;
            default:
                o69 o69Var = this.b;
                q69 q69Var = o69Var.Q;
                try {
                    o69Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                q69Var.n0 = q69Var.U.indexOf(o69Var.e);
                q69Var.m0 = o69Var.e;
                q69Var.invalidate();
                break;
        }
    }
}
