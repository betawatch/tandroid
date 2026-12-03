// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class l84 implements zb6, wx4, kv2, NativeLifecycleLock.NativePointerCallable, jv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ l84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // jv4
    public final t31 a(b41 b41Var) {
        return b41Var.k(this.b);
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        ul8 ul8Var = (ul8) obj;
        switch (b) {
            case 3:
                ul8Var.V(z);
                break;
            case 4:
                ul8Var.o0(z);
                break;
            default:
                ul8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // zb6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        hl8 hl8Var = (hl8) obj;
        switch (b) {
            case 0:
                hl8Var.v(z);
                break;
            default:
                hl8Var.i(z);
                break;
        }
    }

    @Override // wx4
    public final Object j(Object obj) {
        Bundle l = wt2.l("afterSignup", this.b);
        fn6 fn6Var = new fn6();
        fn6Var.t0(l);
        return fn6Var;
    }
}
