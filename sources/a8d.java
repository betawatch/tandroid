// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu b;

    public /* synthetic */ a8d(tu tuVar, byte b) {
        this.a = b;
        this.b = tuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu tuVar = this.b;
        switch (b) {
            case 0:
                boolean z = tuVar.a0;
                gu0 gu0Var = tuVar.c0;
                if (!z) {
                    gu0Var.clearFocus();
                    bm.w1(gu0Var);
                    break;
                } else {
                    gu0Var.requestFocus();
                    bm.H3(gu0Var);
                    break;
                }
            default:
                tuVar.B0 = true;
                if (tuVar.getParent() != null) {
                    tuVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    tuVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
