// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y6a b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ j6a(y6a y6aVar, Exception exc, byte b) {
        this.a = b;
        this.b = y6aVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        y6a y6aVar = this.b;
        switch (b) {
            case 0:
                y6aVar.l(exc);
                break;
            case 1:
                y6aVar.l(exc);
                break;
            case 2:
                y6aVar.l(exc);
                break;
            default:
                y6aVar.l(exc);
                break;
        }
    }
}
