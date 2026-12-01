// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohc b;
    public final /* synthetic */ String c;

    public /* synthetic */ k8c(ohc ohcVar, String str, byte b) {
        this.a = b;
        this.b = ohcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                ohcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                ohcVar.a(null, str);
                break;
            case 2:
                ohcVar.a(null, str);
                break;
            default:
                ohcVar.a(null, str);
                break;
        }
    }
}
