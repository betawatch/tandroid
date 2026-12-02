// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu b;

    public /* synthetic */ n3d(iu iuVar, byte b) {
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
