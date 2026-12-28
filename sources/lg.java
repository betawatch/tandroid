// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ long c;

    public /* synthetic */ lg(d8f d8fVar, long j, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(Long.valueOf(j));
                break;
            default:
                d8fVar.a(Long.valueOf(j));
                break;
        }
    }
}
