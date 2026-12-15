// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class edc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jmc b;
    public final /* synthetic */ String c;

    public /* synthetic */ edc(jmc jmcVar, String str, byte b) {
        this.a = b;
        this.b = jmcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                jmcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                jmcVar.a(null, str);
                break;
            case 2:
                jmcVar.a(null, str);
                break;
            default:
                jmcVar.a(null, str);
                break;
        }
    }
}
