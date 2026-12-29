// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class prf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qrf b;

    public /* synthetic */ prf(qrf qrfVar, byte b) {
        this.a = b;
        this.b = qrfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qrf qrfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new prf(qrfVar, (byte) 1));
                break;
            default:
                qrfVar.a();
                break;
        }
    }
}
