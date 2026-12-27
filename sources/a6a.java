// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d6a b;

    public /* synthetic */ a6a(d6a d6aVar, byte b) {
        this.a = b;
        this.b = d6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d6a d6aVar = this.b;
        switch (b) {
            case 0:
                d6aVar.c();
                break;
            default:
                d6aVar.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(d93.h).setDuration(280L).start();
                d6aVar.c = System.currentTimeMillis();
                d6aVar.invalidate();
                try {
                    d6aVar.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                an.i3(d6aVar.h, 59500L);
                break;
        }
    }
}
