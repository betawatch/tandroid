// default package

import java.util.List;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtcError;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fx9 implements NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ List a;

    public /* synthetic */ fx9(List list) {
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
