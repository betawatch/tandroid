// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class nma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oma b;

    public /* synthetic */ nma(oma omaVar, byte b) {
        this.a = b;
        this.b = omaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oma omaVar = this.b;
        switch (b) {
            case 0:
                if (omaVar.x) {
                    omaVar.d();
                    break;
                }
                break;
            default:
                omaVar.invalidateSelf();
                break;
        }
    }
}
