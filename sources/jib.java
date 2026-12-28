// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ jib(xjb xjbVar, boolean z, byte b) {
        this.a = b;
        this.b = xjbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.V = null;
                xjbVar.e = false;
                xjbVar.p(z);
                break;
            case 1:
                xjbVar.d(z);
                break;
            default:
                if (!z) {
                    xjbVar.N0.b(false, false);
                    break;
                }
                break;
        }
    }
}
