// default package

import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.SdpObserver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ua8 implements NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PeerConnection b;
    public final /* synthetic */ SdpObserver c;
    public final /* synthetic */ MediaConstraints d;

    public /* synthetic */ ua8(PeerConnection peerConnection, SdpObserver sdpObserver, MediaConstraints mediaConstraints, byte b) {
        this.a = b;
        this.b = peerConnection;
        this.c = sdpObserver;
        this.d = mediaConstraints;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        byte b = this.a;
        MediaConstraints mediaConstraints = this.d;
        SdpObserver sdpObserver = this.c;
        PeerConnection peerConnection = this.b;
        switch (b) {
            case 0:
                peerConnection.lambda$createOffer$4(sdpObserver, mediaConstraints);
                break;
            default:
                peerConnection.lambda$createAnswer$5(sdpObserver, mediaConstraints);
                break;
        }
    }
}
