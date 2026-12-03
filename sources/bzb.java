// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
