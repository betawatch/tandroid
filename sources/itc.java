// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class itc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jtc b;

    public /* synthetic */ itc(jtc jtcVar, byte b) {
        this.a = b;
        this.b = jtcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jtc jtcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new itc(jtcVar, (byte) 1));
                break;
            default:
                jtcVar.a();
                break;
        }
    }
}
