// default package

import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.TimestampAligner;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class d50 implements zb6, kv2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;

    public /* synthetic */ d50(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override // kv2
    public final void accept(Object obj) {
        ((ul8) obj).d(this.b);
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

    @Override // zb6
    public final void invoke(Object obj) {
        r40 r40Var;
        gc3 gc3Var = (gc3) obj;
        ic3 ic3Var = gc3Var.a;
        if (gc3Var != ic3Var.j || (r40Var = ic3Var.n) == null) {
            return;
        }
        r40Var.m(this.b);
    }
}
