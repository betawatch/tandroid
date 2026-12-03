// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class swc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twc b;

    public /* synthetic */ swc(twc twcVar, byte b) {
        this.a = b;
        this.b = twcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        twc twcVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new swc(twcVar, (byte) 1));
                break;
            default:
                twcVar.a();
                break;
        }
    }
}
