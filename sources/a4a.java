// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class a4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c4a b;

    public /* synthetic */ a4a(c4a c4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c4a c4aVar = this.b;
        switch (b) {
            case 0:
                c4aVar.g(false);
                break;
            default:
                e38.f(c4aVar.c).k(e38.n5, new Object[0]);
                break;
        }
    }
}
