// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kfc b;
    public final /* synthetic */ String c;

    public /* synthetic */ g6c(kfc kfcVar, String str, byte b) {
        this.a = b;
        this.b = kfcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                kfcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                kfcVar.a(null, str);
                break;
            case 2:
                kfcVar.a(null, str);
                break;
            default:
                kfcVar.a(null, str);
                break;
        }
    }
}
