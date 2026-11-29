// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu b;

    public /* synthetic */ e0d(wu wuVar, byte b) {
        this.a = b;
        this.b = wuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wu wuVar = this.b;
        switch (b) {
            case 0:
                boolean z = wuVar.a0;
                wc wcVar = wuVar.c0;
                if (!z) {
                    wcVar.clearFocus();
                    hm.t1(wcVar);
                    break;
                } else {
                    wcVar.requestFocus();
                    hm.E3(wcVar);
                    break;
                }
            default:
                wuVar.B0 = true;
                if (wuVar.getParent() != null) {
                    wuVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    wuVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
