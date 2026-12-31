// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class dl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zof b;

    public /* synthetic */ dl8(zof zofVar, byte b) {
        this.a = b;
        this.b = zofVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zof zofVar = this.b;
        switch (b) {
            case 0:
                zofVar.k1();
                break;
            case 1:
                zofVar.O0();
                break;
            default:
                zofVar.onFirstFrameRendered();
                break;
        }
    }
}
