// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5a b;

    public /* synthetic */ b5a(e5a e5aVar, byte b) {
        this.a = b;
        this.b = e5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e5a e5aVar = this.b;
        switch (b) {
            case 0:
                e5aVar.c();
                break;
            default:
                e5aVar.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(c93.h).setDuration(280L).start();
                e5aVar.c = System.currentTimeMillis();
                e5aVar.invalidate();
                try {
                    e5aVar.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                an.i3(e5aVar.h, 59500L);
                break;
        }
    }
}
