// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class p84 implements pc6, ly4, ov2, NativeLifecycleLock.NativePointerCallable, xv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ p84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // xv4
    public final z31 a(h41 h41Var) {
        return h41Var.k(this.b);
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        in8 in8Var = (in8) obj;
        switch (b) {
            case 3:
                in8Var.V(z);
                break;
            case 4:
                in8Var.o0(z);
                break;
            default:
                in8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // pc6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        vm8 vm8Var = (vm8) obj;
        switch (b) {
            case 0:
                vm8Var.v(z);
                break;
            default:
                vm8Var.h(z);
                break;
        }
    }

    @Override // ly4
    public final Object l(Object obj) {
        Bundle k = gu2.k("afterSignup", this.b);
        wn6 wn6Var = new wn6();
        wn6Var.t0(k);
        return wn6Var;
    }
}
