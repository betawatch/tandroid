// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu b;

    public /* synthetic */ e6d(tu tuVar, byte b) {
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
