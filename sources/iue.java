// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jue b;

    public /* synthetic */ iue(jue jueVar, byte b) {
        this.a = b;
        this.b = jueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jue jueVar = this.b;
        switch (b) {
            case 0:
                jueVar.F = null;
                if (jueVar.G != -1) {
                    jueVar.H.getNotificationCenter().j(jueVar.G);
                    jueVar.G = -1;
                    break;
                }
                break;
            default:
                jueVar.F = null;
                if (jueVar.G != -1) {
                    jueVar.H.getNotificationCenter().j(jueVar.G);
                    jueVar.G = -1;
                    break;
                }
                break;
        }
    }
}
