// default package

import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j93 implements NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataChannel b;

    public /* synthetic */ j93(DataChannel dataChannel, byte b) {
        this.a = b;
        this.b = dataChannel;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        DataChannel.State lambda$state$4;
        String lambda$label$2;
        Integer lambda$id$3;
        Long lambda$bufferedAmount$5;
        byte b = this.a;
        DataChannel dataChannel = this.b;
        switch (b) {
            case 1:
                lambda$state$4 = dataChannel.lambda$state$4();
                return lambda$state$4;
            case 2:
            default:
                lambda$bufferedAmount$5 = dataChannel.lambda$bufferedAmount$5();
                return lambda$bufferedAmount$5;
            case 3:
                lambda$label$2 = dataChannel.lambda$label$2();
                return lambda$label$2;
            case 4:
                lambda$id$3 = dataChannel.lambda$id$3();
                return lambda$id$3;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        byte b = this.a;
        DataChannel dataChannel = this.b;
        switch (b) {
            case 0:
                dataChannel.lambda$close$6();
                break;
            default:
                dataChannel.lambda$unregisterObserver$1();
                break;
        }
    }
}
