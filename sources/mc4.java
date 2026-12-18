// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mc4 implements yj6, h35, kx2, NativeLifecycleLock.NativePointerCallable, u05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ mc4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // u05
    public final w41 a(d51 d51Var) {
        return d51Var.k(this.b);
    }

    @Override // kx2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 3:
                cw8Var.V(z);
                break;
            case 4:
                cw8Var.o0(z);
                break;
            default:
                cw8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // yj6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        pv8 pv8Var = (pv8) obj;
        switch (b) {
            case 0:
                pv8Var.w(z);
                break;
            default:
                pv8Var.j(z);
                break;
        }
    }

    @Override // h35
    public final Object m(Object obj) {
        Bundle m = xv2.m("afterSignup", this.b);
        iv6 iv6Var = new iv6();
        iv6Var.B0(m);
        return iv6Var;
    }
}
