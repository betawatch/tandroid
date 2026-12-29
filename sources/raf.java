// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class raf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xaf b;

    public /* synthetic */ raf(xaf xafVar, byte b) {
        this.a = b;
        this.b = xafVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xaf xafVar = this.b;
        switch (b) {
            case 0:
                xafVar.S1.O(true);
                break;
            default:
                xafVar.S1.O(false);
                break;
        }
    }
}
