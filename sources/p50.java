// default package

import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.TimestampAligner;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class p50 implements re6, ew2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;

    public /* synthetic */ p50(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override // ew2
    public final void accept(Object obj) {
        ((ip8) obj).g(this.b);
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

    @Override // re6
    public final void invoke(Object obj) {
        d50 d50Var;
        cd3 cd3Var = (cd3) obj;
        ed3 ed3Var = cd3Var.a;
        if (cd3Var != ed3Var.j || (d50Var = ed3Var.n) == null) {
            return;
        }
        d50Var.p(this.b);
    }
}
