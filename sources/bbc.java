// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tbc b;

    public /* synthetic */ bbc(tbc tbcVar, byte b) {
        this.a = b;
        this.b = tbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tbc tbcVar = this.b;
        switch (b) {
            case 0:
                if (tbcVar.i()) {
                    tbcVar.j();
                    break;
                }
                break;
            default:
                jbc jbcVar = tbcVar.K;
                jbcVar.G1(true);
                hbc hbcVar = tbcVar.y;
                hbcVar.G1(true);
                tbcVar.N.a(true, true);
                bm.Y3(hbcVar);
                bm.Y3(jbcVar);
                break;
        }
    }
}
