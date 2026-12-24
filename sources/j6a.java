// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m6a b;

    public /* synthetic */ j6a(m6a m6aVar, byte b) {
        this.a = b;
        this.b = m6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m6a m6aVar = this.b;
        switch (b) {
            case 0:
                m6aVar.c();
                break;
            default:
                m6aVar.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(m93.h).setDuration(280L).start();
                m6aVar.c = System.currentTimeMillis();
                m6aVar.invalidate();
                try {
                    m6aVar.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                cn.h3(m6aVar.h, 59500L);
                break;
        }
    }
}
