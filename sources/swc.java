// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
