// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kva b;

    public /* synthetic */ ky0(kva kvaVar, byte b) {
        this.a = b;
        this.b = kvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kva kvaVar = this.b;
        switch (b) {
            case 0:
                kvaVar.a(true);
                break;
            case 1:
                kvaVar.a(true);
                break;
            case 2:
                kvaVar.a(true);
                break;
            case 3:
                if (!kvaVar.I && kvaVar.W) {
                    kvaVar.c();
                    break;
                }
                break;
            default:
                kvaVar.a(true);
                break;
        }
    }
}
