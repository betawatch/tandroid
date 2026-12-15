// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class se8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjb b;

    public /* synthetic */ se8(yjb yjbVar, byte b) {
        this.a = b;
        this.b = yjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjb yjbVar = this.b;
        switch (b) {
            case 0:
                yjbVar.dismiss();
                break;
            case 1:
                yjbVar.dismiss();
                break;
            default:
                yjbVar.onBackPressed();
                break;
        }
    }
}
