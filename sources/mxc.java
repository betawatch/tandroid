// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rxc b;
    public final /* synthetic */ int c;

    public /* synthetic */ mxc(rxc rxcVar, int i, byte b) {
        this.a = b;
        this.b = rxcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rxc rxcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new mxc(rxcVar, i, (byte) 2));
                break;
            case 1:
                bm.f3(new mxc(rxcVar, i, (byte) 3));
                break;
            case 2:
                rxcVar.c(i);
                break;
            default:
                rxcVar.a(i);
                break;
        }
    }
}
