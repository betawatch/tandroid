// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class h4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j4a b;

    public /* synthetic */ h4a(j4a j4aVar, byte b) {
        this.a = b;
        this.b = j4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j4a j4aVar = this.b;
        switch (b) {
            case 0:
                j4aVar.g(false);
                break;
            default:
                j38.f(j4aVar.c).k(j38.n5, new Object[0]);
                break;
        }
    }
}
