// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jbd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu b;

    public /* synthetic */ jbd(tu tuVar, byte b) {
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
                cu0 cu0Var = tuVar.c0;
                if (!z) {
                    cu0Var.clearFocus();
                    bm.x1(cu0Var);
                    break;
                } else {
                    cu0Var.requestFocus();
                    bm.I3(cu0Var);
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
