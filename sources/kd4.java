// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class kd4 implements bl6, g45, fy2, NativeLifecycleLock.NativePointerCallable, t15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ kd4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // t15
    public final q51 a(x51 x51Var) {
        return x51Var.k(this.b);
    }

    @Override // fy2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        kx8 kx8Var = (kx8) obj;
        switch (b) {
            case 3:
                kx8Var.V(z);
                break;
            case 4:
                kx8Var.o0(z);
                break;
            default:
                kx8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // bl6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        xw8 xw8Var = (xw8) obj;
        switch (b) {
            case 0:
                xw8Var.w(z);
                break;
            default:
                xw8Var.k(z);
                break;
        }
    }

    @Override // g45
    public final Object k(Object obj) {
        Bundle m = sw2.m("afterSignup", this.b);
        lw6 lw6Var = new lw6();
        lw6Var.B0(m);
        return lw6Var;
    }
}
