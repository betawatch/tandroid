// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jic b;
    public final /* synthetic */ String c;

    public /* synthetic */ d9c(jic jicVar, String str, byte b) {
        this.a = b;
        this.b = jicVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                jicVar.a(str, Boolean.FALSE);
                break;
            case 1:
                jicVar.a(null, str);
                break;
            case 2:
                jicVar.a(null, str);
                break;
            default:
                jicVar.a(null, str);
                break;
        }
    }
}
