// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e6f b;

    public /* synthetic */ d6f(e6f e6fVar, byte b) {
        this.a = b;
        this.b = e6fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e6f e6fVar = this.b;
        switch (b) {
            case 0:
                e6fVar.F = null;
                if (e6fVar.G != -1) {
                    e6fVar.H.getNotificationCenter().j(e6fVar.G);
                    e6fVar.G = -1;
                    break;
                }
                break;
            default:
                e6fVar.F = null;
                if (e6fVar.G != -1) {
                    e6fVar.H.getNotificationCenter().j(e6fVar.G);
                    e6fVar.G = -1;
                    break;
                }
                break;
        }
    }
}
