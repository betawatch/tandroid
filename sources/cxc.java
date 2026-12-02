// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fxc b;

    public /* synthetic */ cxc(fxc fxcVar, byte b) {
        this.a = b;
        this.b = fxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fxc fxcVar = this.b;
        switch (b) {
            case 0:
                fxcVar.performClick();
                break;
            default:
                fxcVar.h.invalidate();
                fxcVar.n.invalidate();
                fxcVar.e.invalidate();
                break;
        }
    }
}
