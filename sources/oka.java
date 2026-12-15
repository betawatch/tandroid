// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zka b;

    public /* synthetic */ oka(zka zkaVar, byte b) {
        this.a = b;
        this.b = zkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zka zkaVar = this.b;
        switch (b) {
            case 0:
                zkaVar.d0();
                break;
            case 1:
                v11.u(zkaVar.getParentActivity(), hi6.M0(2131752113, null));
                break;
            default:
                zkaVar.c.h3.O(true);
                break;
        }
    }
}
