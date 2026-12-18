// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x0d b;

    public /* synthetic */ hv8(x0d x0dVar, byte b) {
        this.a = b;
        this.b = x0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x0d x0dVar = this.b;
        switch (b) {
            case 0:
                x0dVar.l0();
                break;
            case 1:
                x0dVar.c0();
                break;
            default:
                x0dVar.onFirstFrameRendered();
                break;
        }
    }
}
