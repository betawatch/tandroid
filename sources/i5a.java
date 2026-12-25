// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class i5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5a b;

    public /* synthetic */ i5a(l5a l5aVar, byte b) {
        this.a = b;
        this.b = l5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.c();
                break;
            default:
                l5aVar.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(k93.h).setDuration(280L).start();
                l5aVar.c = System.currentTimeMillis();
                l5aVar.invalidate();
                try {
                    l5aVar.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                cn.h3(l5aVar.h, 59500L);
                break;
        }
    }
}
