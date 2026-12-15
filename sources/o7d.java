// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu b;

    public /* synthetic */ o7d(tu tuVar, byte b) {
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
