// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
