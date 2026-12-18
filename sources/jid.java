// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jid implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu b;

    public /* synthetic */ jid(vu vuVar, byte b) {
        this.a = b;
        this.b = vuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vu vuVar = this.b;
        switch (b) {
            case 0:
                boolean z = vuVar.d0;
                uu0 uu0Var = vuVar.f0;
                if (!z) {
                    uu0Var.clearFocus();
                    cm.w1(uu0Var);
                    break;
                } else {
                    uu0Var.requestFocus();
                    cm.H3(uu0Var);
                    break;
                }
            default:
                vuVar.E0 = true;
                if (vuVar.getParent() != null) {
                    vuVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    vuVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
