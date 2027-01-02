// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ji8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xof b;

    public /* synthetic */ ji8(xof xofVar, byte b) {
        this.a = b;
        this.b = xofVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xof xofVar = this.b;
        switch (b) {
            case 0:
                xofVar.U();
                break;
            case 1:
                xofVar.I();
                break;
            default:
                xofVar.onFirstFrameRendered();
                break;
        }
    }
}
