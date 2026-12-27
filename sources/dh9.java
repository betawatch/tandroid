// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh9 b;

    public /* synthetic */ dh9(hh9 hh9Var, byte b) {
        this.a = b;
        this.b = hh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh9 hh9Var = this.b;
        switch (b) {
            case 0:
                if (hh9Var.h == null && hh9Var.d != null && !hh9Var.isFinished && hh9Var.getParentActivity() != null) {
                    hh9Var.o0(hh9Var.d.H0(), 0.0f, true);
                    hh9Var.h.setVisibility(4);
                    k54 k54Var = hh9Var.y;
                    if (k54Var != null) {
                        k54Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                k54 k54Var2 = hh9Var.y;
                if (k54Var2 != null) {
                    k54Var2.invalidate();
                }
                hh9Var.v0();
                break;
            default:
                hh9Var.t0();
                break;
        }
    }
}
