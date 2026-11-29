// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class stc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ttc b;

    public /* synthetic */ stc(ttc ttcVar, byte b) {
        this.a = b;
        this.b = ttcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ttc ttcVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new stc(ttcVar, (byte) 1));
                break;
            default:
                ttcVar.a();
                break;
        }
    }
}
