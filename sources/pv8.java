// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yke b;

    public /* synthetic */ pv8(yke ykeVar, byte b) {
        this.a = b;
        this.b = ykeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yke ykeVar = this.b;
        switch (b) {
            case 0:
                ykeVar.u0();
                break;
            case 1:
                ykeVar.m0();
                break;
            default:
                ykeVar.onFirstFrameRendered();
                break;
        }
    }
}
