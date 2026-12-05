// default package

import org.webrtc.EglThread;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EglThread b;

    public /* synthetic */ dx3(EglThread eglThread, byte b) {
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
