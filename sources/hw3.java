// default package

import org.webrtc.EglThread;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EglThread b;

    public /* synthetic */ hw3(EglThread eglThread, byte b) {
        this.a = b;
        this.b = eglThread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EglThread eglThread = this.b;
        switch (b) {
            case 0:
                eglThread.lambda$onRenderWindowOpen$2();
                break;
            default:
                eglThread.lambda$onRenderWindowClose$3();
                break;
        }
    }
}
