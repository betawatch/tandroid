// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class i94 implements re6, dz4, ew2, NativeLifecycleLock.NativePointerCallable, pw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ i94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // pw4
    public final e41 a(m41 m41Var) {
        return m41Var.k(this.b);
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        ip8 ip8Var = (ip8) obj;
        switch (b) {
            case 3:
                ip8Var.V(z);
                break;
            case 4:
                ip8Var.o0(z);
                break;
            default:
                ip8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // re6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        vo8 vo8Var = (vo8) obj;
        switch (b) {
            case 0:
                vo8Var.v(z);
                break;
            default:
                vo8Var.j(z);
                break;
        }
    }

    @Override // dz4
    public final Object n(Object obj) {
        Bundle j = zu2.j("afterSignup", this.b);
        yp6 yp6Var = new yp6();
        yp6Var.u0(j);
        return yp6Var;
    }
}
