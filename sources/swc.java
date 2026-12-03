// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                pl.e3(new swc(twcVar, (byte) 1));
                break;
            default:
                twcVar.a();
                break;
        }
    }
}
