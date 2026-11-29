// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ rfc c;

    public /* synthetic */ fo3(rfc rfcVar, String str) {
        this.c = rfcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rfc rfcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                rfcVar.a(str);
                break;
            default:
                hm.c3(new d29(rfcVar, h19.c(str, hm.L(240.0f), w54.c, 0.75f, null), (byte) 2));
                break;
        }
    }

    public /* synthetic */ fo3(String str, rfc rfcVar) {
        this.b = str;
        this.c = rfcVar;
    }
}
