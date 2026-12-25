// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class uv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w1d b;

    public /* synthetic */ uv8(w1d w1dVar, byte b) {
        this.a = b;
        this.b = w1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w1d w1dVar = this.b;
        switch (b) {
            case 0:
                w1dVar.l0();
                break;
            case 1:
                w1dVar.h0();
                break;
            default:
                w1dVar.onFirstFrameRendered();
                break;
        }
    }
}
