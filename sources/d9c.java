// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
