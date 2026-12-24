// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class uw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3d b;

    public /* synthetic */ uw8(h3d h3dVar, byte b) {
        this.a = b;
        this.b = h3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h3d h3dVar = this.b;
        switch (b) {
            case 0:
                h3dVar.m0();
                break;
            case 1:
                h3dVar.g0();
                break;
            default:
                h3dVar.onFirstFrameRendered();
                break;
        }
    }
}
