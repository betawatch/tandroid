// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu b;

    public /* synthetic */ m3d(iu iuVar, byte b) {
        this.a = b;
        this.b = iuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iu iuVar = this.b;
        switch (b) {
            case 0:
                boolean z = iuVar.a0;
                vt0 vt0Var = iuVar.c0;
                if (!z) {
                    vt0Var.clearFocus();
                    ol.u1(vt0Var);
                    break;
                } else {
                    vt0Var.requestFocus();
                    ol.F3(vt0Var);
                    break;
                }
            default:
                iuVar.B0 = true;
                if (iuVar.getParent() != null) {
                    iuVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    iuVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
