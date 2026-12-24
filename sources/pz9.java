// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0a b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ pz9(c0a c0aVar, Exception exc, byte b) {
        this.a = b;
        this.b = c0aVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.h(exc);
                break;
            case 1:
                c0aVar.h(exc);
                break;
            case 2:
                c0aVar.h(exc);
                break;
            default:
                c0aVar.h(exc);
                break;
        }
    }
}
