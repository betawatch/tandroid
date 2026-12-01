// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhc b;
    public final /* synthetic */ String c;

    public /* synthetic */ i8c(lhc lhcVar, String str, byte b) {
        this.a = b;
        this.b = lhcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                lhcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                lhcVar.a(null, str);
                break;
            case 2:
                lhcVar.a(null, str);
                break;
            default:
                lhcVar.a(null, str);
                break;
        }
    }
}
