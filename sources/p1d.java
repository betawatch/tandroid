// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1d b;

    public /* synthetic */ p1d(s1d s1dVar, byte b) {
        this.a = b;
        this.b = s1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s1d s1dVar = this.b;
        switch (b) {
            case 0:
                s1dVar.performClick();
                break;
            default:
                s1dVar.h.invalidate();
                s1dVar.n.invalidate();
                s1dVar.e.invalidate();
                break;
        }
    }
}
