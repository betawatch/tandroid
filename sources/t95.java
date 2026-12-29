// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class t95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbf b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ t95(nbf nbfVar, Exception exc, byte b) {
        this.a = b;
        this.b = nbfVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                nbfVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                nbfVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                nbfVar.a(null, exc.getMessage());
                break;
            default:
                nbfVar.a(null, exc.getMessage());
                break;
        }
    }
}
