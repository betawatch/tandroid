// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class snb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ unb b;

    public /* synthetic */ snb(unb unbVar, byte b) {
        this.a = b;
        this.b = unbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        unb unbVar = this.b;
        switch (b) {
            case 0:
                unbVar.e();
                break;
            default:
                unbVar.b();
                break;
        }
    }
}
