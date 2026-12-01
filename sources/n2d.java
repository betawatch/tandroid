// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt b;

    public /* synthetic */ n2d(vt vtVar, byte b) {
        this.a = b;
        this.b = vtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vt vtVar = this.b;
        switch (b) {
            case 0:
                boolean z = vtVar.a0;
                jt0 jt0Var = vtVar.c0;
                if (!z) {
                    jt0Var.clearFocus();
                    gl.u1(jt0Var);
                    break;
                } else {
                    jt0Var.requestFocus();
                    gl.F3(jt0Var);
                    break;
                }
            default:
                vtVar.B0 = true;
                if (vtVar.getParent() != null) {
                    vtVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    vtVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
