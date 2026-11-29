// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hqc b;
    public final /* synthetic */ int c;

    public /* synthetic */ cqc(hqc hqcVar, int i, byte b) {
        this.a = b;
        this.b = hqcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hqc hqcVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new cqc(hqcVar, i, (byte) 2));
                break;
            case 1:
                hm.c3(new cqc(hqcVar, i, (byte) 3));
                break;
            case 2:
                hqcVar.c(i);
                break;
            default:
                hqcVar.a(i);
                break;
        }
    }
}
