// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byb b;

    public /* synthetic */ cp4(byb bybVar, byte b) {
        this.a = b;
        this.b = bybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byb bybVar = this.b;
        switch (b) {
            case 0:
                rv7.e().k(rv7.y4, bybVar, Boolean.TRUE, null, -1);
                break;
            default:
                bybVar.r();
                break;
        }
    }
}
