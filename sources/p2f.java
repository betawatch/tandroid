// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p2f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv b;

    public /* synthetic */ p2f(tv tvVar, byte b) {
        this.a = b;
        this.b = tvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tv tvVar = this.b;
        switch (b) {
            case 0:
                boolean z = tvVar.d0;
                ad adVar = tvVar.f0;
                if (!z) {
                    adVar.clearFocus();
                    an.x1(adVar);
                    break;
                } else {
                    adVar.requestFocus();
                    an.J3(adVar);
                    break;
                }
            default:
                tvVar.E0 = true;
                if (tvVar.getParent() != null) {
                    tvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    tvVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
