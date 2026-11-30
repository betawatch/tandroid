// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt b;

    public /* synthetic */ uzc(wt wtVar, byte b) {
        this.a = b;
        this.b = wtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wt wtVar = this.b;
        switch (b) {
            case 0:
                boolean z = wtVar.a0;
                xs0 xs0Var = wtVar.c0;
                if (!z) {
                    xs0Var.clearFocus();
                    gl.u1(xs0Var);
                    break;
                } else {
                    xs0Var.requestFocus();
                    gl.F3(xs0Var);
                    break;
                }
            default:
                wtVar.B0 = true;
                if (wtVar.getParent() != null) {
                    wtVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    wtVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
