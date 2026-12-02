// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt b;

    public /* synthetic */ o2d(vt vtVar, byte b) {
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
