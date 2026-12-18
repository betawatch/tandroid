// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5a b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ e5a(r5a r5aVar, Exception exc, byte b) {
        this.a = b;
        this.b = r5aVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        r5a r5aVar = this.b;
        switch (b) {
            case 0:
                r5aVar.k(exc);
                break;
            case 1:
                r5aVar.k(exc);
                break;
            case 2:
                r5aVar.k(exc);
                break;
            default:
                r5aVar.k(exc);
                break;
        }
    }
}
