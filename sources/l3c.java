// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s3c b;

    public /* synthetic */ l3c(s3c s3cVar, byte b) {
        this.a = b;
        this.b = s3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s3c s3cVar = this.b;
        switch (b) {
            case 0:
                s3cVar.b(false);
                break;
            case 1:
                s3cVar.c();
                break;
            default:
                s3cVar.b(false);
                break;
        }
    }
}
