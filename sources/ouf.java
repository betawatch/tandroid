// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ouf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv b;

    public /* synthetic */ ouf(fv fvVar, byte b) {
        this.a = b;
        this.b = fvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fv fvVar = this.b;
        switch (b) {
            case 0:
                boolean z = fvVar.d0;
                wc wcVar = fvVar.f0;
                if (!z) {
                    wcVar.clearFocus();
                    nm.x1(wcVar);
                    break;
                } else {
                    wcVar.requestFocus();
                    nm.J3(wcVar);
                    break;
                }
            default:
                fvVar.E0 = true;
                if (fvVar.getParent() != null) {
                    fvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    fvVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
