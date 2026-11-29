// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class edb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ edb(seb sebVar, boolean z, byte b) {
        this.a = b;
        this.b = sebVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.S = null;
                sebVar.e = false;
                sebVar.p(z);
                break;
            case 1:
                sebVar.d(z);
                break;
            default:
                if (!z) {
                    sebVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
