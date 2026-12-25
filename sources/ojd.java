// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ojd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv b;

    public /* synthetic */ ojd(vv vvVar, byte b) {
        this.a = b;
        this.b = vvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vv vvVar = this.b;
        switch (b) {
            case 0:
                boolean z = vvVar.d0;
                ad adVar = vvVar.f0;
                if (!z) {
                    adVar.clearFocus();
                    cn.x1(adVar);
                    break;
                } else {
                    adVar.requestFocus();
                    cn.I3(adVar);
                    break;
                }
            default:
                vvVar.E0 = true;
                if (vvVar.getParent() != null) {
                    vvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    vvVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
