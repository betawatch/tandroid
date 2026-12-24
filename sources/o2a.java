// default package

import java.util.List;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtcError;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o2a implements NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ List a;

    public /* synthetic */ o2a(List list) {
        this.a = list;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        RtcError lambda$setCodecPreferences$7;
        lambda$setCodecPreferences$7 = RtpTransceiver.lambda$setCodecPreferences$7(this.a, j);
        return lambda$setCodecPreferences$7;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        RtpSender.lambda$setStreams$2(this.a, j);
    }
}
