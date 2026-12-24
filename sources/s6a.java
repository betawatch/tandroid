// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7a b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ s6a(f7a f7aVar, Exception exc, byte b) {
        this.a = b;
        this.b = f7aVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        f7a f7aVar = this.b;
        switch (b) {
            case 0:
                f7aVar.k(exc);
                break;
            case 1:
                f7aVar.k(exc);
                break;
            case 2:
                f7aVar.k(exc);
                break;
            default:
                f7aVar.k(exc);
                break;
        }
    }
}
