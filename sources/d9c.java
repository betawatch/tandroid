// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
