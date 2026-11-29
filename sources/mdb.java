// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ mdb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.j0(false);
                sebVar.f2 = null;
                break;
            case 1:
                sebVar.j0(false);
                sebVar.f2 = null;
                break;
            default:
                sebVar.T();
                break;
        }
    }
}
