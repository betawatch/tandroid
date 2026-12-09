// default package

import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpCapabilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kc8 implements NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaStreamTrack.MediaType b;

    public /* synthetic */ kc8(MediaStreamTrack.MediaType mediaType, byte b) {
        this.a = b;
        this.b = mediaType;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        RtpCapabilities lambda$getRtpReceiverCapabilities$8;
        RtpCapabilities lambda$getRtpSenderCapabilities$9;
        byte b = this.a;
        MediaStreamTrack.MediaType mediaType = this.b;
        switch (b) {
            case 0:
                lambda$getRtpReceiverCapabilities$8 = PeerConnectionFactory.lambda$getRtpReceiverCapabilities$8(mediaType, j);
                return lambda$getRtpReceiverCapabilities$8;
            default:
                lambda$getRtpSenderCapabilities$9 = PeerConnectionFactory.lambda$getRtpSenderCapabilities$9(mediaType, j);
                return lambda$getRtpSenderCapabilities$9;
        }
    }
}
