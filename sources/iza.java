// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kza b;
    public final /* synthetic */ int c;

    public /* synthetic */ iza(kza kzaVar, int i, byte b) {
        this.a = b;
        this.b = kzaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        kza kzaVar = this.b;
        switch (b) {
            case 0:
                kzaVar.post(new iza(kzaVar, i, b2));
                break;
            default:
                if (i == kzaVar.h) {
                    kzaVar.f = false;
                    kzaVar.d = true;
                    kzaVar.b();
                    break;
                }
                break;
        }
    }
}
