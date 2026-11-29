// default package

import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.TimestampAligner;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class g50 implements z96, tu2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;

    public /* synthetic */ g50(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override // tu2
    public final void accept(Object obj) {
        ((zi8) obj).g(this.b);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$removeMediaStreamTrack$12;
        Boolean lambda$removeTrack$8;
        Boolean lambda$removeTrack$6;
        Boolean lambda$setTrack$0;
        Long lambda$translateTimestamp$0;
        switch (this.a) {
            case 2:
                lambda$removeMediaStreamTrack$12 = MediaStream.lambda$removeMediaStreamTrack$12(this.b, j);
                return lambda$removeMediaStreamTrack$12;
            case 3:
                lambda$removeTrack$8 = MediaStream.lambda$removeTrack$8(this.b, j);
                return lambda$removeTrack$8;
            case 4:
                lambda$removeTrack$6 = MediaStream.lambda$removeTrack$6(this.b, j);
                return lambda$removeTrack$6;
            case 5:
                lambda$setTrack$0 = RtpSender.lambda$setTrack$0(this.b, j);
                return lambda$setTrack$0;
            default:
                lambda$translateTimestamp$0 = TimestampAligner.lambda$translateTimestamp$0(this.b, j);
                return lambda$translateTimestamp$0;
        }
    }

    @Override // z96
    public final void invoke(Object obj) {
        u40 u40Var;
        pb3 pb3Var = (pb3) obj;
        rb3 rb3Var = pb3Var.a;
        if (pb3Var != rb3Var.j || (u40Var = rb3Var.n) == null) {
            return;
        }
        u40Var.n(this.b);
    }
}
