// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ndc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smc b;
    public final /* synthetic */ String c;

    public /* synthetic */ ndc(smc smcVar, String str, byte b) {
        this.a = b;
        this.b = smcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                smcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                smcVar.a(null, str);
                break;
            case 2:
                smcVar.a(null, str);
                break;
            default:
                smcVar.a(null, str);
                break;
        }
    }
}
