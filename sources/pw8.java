// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class pw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nme b;

    public /* synthetic */ pw8(nme nmeVar, byte b) {
        this.a = b;
        this.b = nmeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nme nmeVar = this.b;
        switch (b) {
            case 0:
                nmeVar.u0();
                break;
            case 1:
                nmeVar.l0();
                break;
            default:
                nmeVar.onFirstFrameRendered();
                break;
        }
    }
}
