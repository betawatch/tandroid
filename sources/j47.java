// default package

import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j47 implements NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaStream b;
    public final /* synthetic */ AudioTrack c;

    public /* synthetic */ j47(MediaStream mediaStream, AudioTrack audioTrack, byte b) {
        this.a = b;
        this.b = mediaStream;
        this.c = audioTrack;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$addTrack$1;
        Boolean lambda$removeTrack$7;
        byte b = this.a;
        AudioTrack audioTrack = this.c;
        MediaStream mediaStream = this.b;
        switch (b) {
            case 0:
                lambda$addTrack$1 = mediaStream.lambda$addTrack$1(audioTrack, j);
                return lambda$addTrack$1;
            default:
                lambda$removeTrack$7 = mediaStream.lambda$removeTrack$7(audioTrack, j);
                return lambda$removeTrack$7;
        }
    }
}
