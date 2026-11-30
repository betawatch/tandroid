// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class beb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ beb(qfb qfbVar, boolean z, byte b) {
        this.a = b;
        this.b = qfbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.S = null;
                qfbVar.e = false;
                qfbVar.p(z);
                break;
            case 1:
                qfbVar.d(z);
                break;
            default:
                if (!z) {
                    qfbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
