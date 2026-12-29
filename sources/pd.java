// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd b;

    public /* synthetic */ pd(qd qdVar, byte b) {
        this.a = b;
        this.b = qdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd qdVar = this.b;
        switch (b) {
            case 0:
                qdVar.invalidateSelf();
                break;
            case 1:
            default:
                qdVar.a();
                break;
        }
    }
}
