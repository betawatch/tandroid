// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class d6g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv b;

    public /* synthetic */ d6g(gv gvVar, byte b) {
        this.a = b;
        this.b = gvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gv gvVar = this.b;
        switch (b) {
            case 0:
                boolean z = gvVar.d0;
                yc ycVar = gvVar.f0;
                if (!z) {
                    ycVar.clearFocus();
                    pm.x1(ycVar);
                    break;
                } else {
                    ycVar.requestFocus();
                    pm.J3(ycVar);
                    break;
                }
            default:
                gvVar.E0 = true;
                if (gvVar.getParent() != null) {
                    gvVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    gvVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
