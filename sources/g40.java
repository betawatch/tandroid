// default package

import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.TimestampAligner;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g40 implements ha6, xt2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;

    public /* synthetic */ g40(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override // xt2
    public final void accept(Object obj) {
        ((yj8) obj).g(this.b);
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

    @Override // ha6
    public final void invoke(Object obj) {
        u30 u30Var;
        ta3 ta3Var = (ta3) obj;
        va3 va3Var = ta3Var.a;
        if (ta3Var != va3Var.j || (u30Var = va3Var.n) == null) {
            return;
        }
        u30Var.n(this.b);
    }
}
