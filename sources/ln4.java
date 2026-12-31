// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zue b;

    public /* synthetic */ ln4(zue zueVar, byte b) {
        this.a = b;
        this.b = zueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zue zueVar = this.b;
        switch (b) {
            case 0:
                ws7.e().k(ws7.C4, zueVar, Boolean.TRUE, null, -1);
                break;
            default:
                zueVar.r();
                break;
        }
    }
}
