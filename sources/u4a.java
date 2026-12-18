// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4a b;

    public /* synthetic */ u4a(x4a x4aVar, byte b) {
        this.a = b;
        this.b = x4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x4a x4aVar = this.b;
        switch (b) {
            case 0:
                x4aVar.c();
                break;
            default:
                x4aVar.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(i83.h).setDuration(280L).start();
                x4aVar.c = System.currentTimeMillis();
                x4aVar.invalidate();
                try {
                    x4aVar.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                cm.g3(x4aVar.h, 59500L);
                break;
        }
    }
}
