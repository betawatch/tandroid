// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e4f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv b;

    public /* synthetic */ e4f(tv tvVar, byte b) {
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
