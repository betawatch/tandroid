// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bzb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jzb b;

    public /* synthetic */ bzb(jzb jzbVar, byte b) {
        this.a = b;
        this.b = jzbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jzb jzbVar = this.b;
        switch (b) {
            case 0:
                jzbVar.b(false);
                break;
            case 1:
                jzbVar.c();
                break;
            default:
                jzbVar.b(false);
                break;
        }
    }
}
