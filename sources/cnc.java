// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class cnc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwc b;
    public final /* synthetic */ String c;

    public /* synthetic */ cnc(vwc vwcVar, String str, byte b) {
        this.a = b;
        this.b = vwcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                vwcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                vwcVar.a(null, str);
                break;
            case 2:
                vwcVar.a(null, str);
                break;
            default:
                vwcVar.a(null, str);
                break;
        }
    }
}
