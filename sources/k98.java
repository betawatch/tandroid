// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class k98 implements NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PeerConnection b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ k98(PeerConnection peerConnection, boolean z, byte b) {
        this.a = b;
        this.b = peerConnection;
        this.c = z;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        PeerConnection peerConnection = this.b;
        switch (b) {
            case 0:
                peerConnection.lambda$setAudioRecording$11(z);
                break;
            default:
                peerConnection.lambda$setAudioPlayout$10(z);
                break;
        }
    }
}
