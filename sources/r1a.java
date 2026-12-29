// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class r1a implements NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativeDisposer {
    public final /* synthetic */ RtpReceiver a;

    public /* synthetic */ r1a(RtpReceiver rtpReceiver) {
        this.a = rtpReceiver;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        this.a.lambda$dispose$2(j);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        this.a.lambda$SetObserver$3(j);
    }
}
