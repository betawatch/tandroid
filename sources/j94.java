// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j94 implements se6, ez4, ew2, NativeLifecycleLock.NativePointerCallable, qw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ j94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // qw4
    public final e41 a(m41 m41Var) {
        return m41Var.k(this.b);
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        jp8 jp8Var = (jp8) obj;
        switch (b) {
            case 3:
                jp8Var.V(z);
                break;
            case 4:
                jp8Var.o0(z);
                break;
            default:
                jp8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // se6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        wo8 wo8Var = (wo8) obj;
        switch (b) {
            case 0:
                wo8Var.v(z);
                break;
            default:
                wo8Var.j(z);
                break;
        }
    }

    @Override // ez4
    public final Object n(Object obj) {
        Bundle j = zu2.j("afterSignup", this.b);
        zp6 zp6Var = new zp6();
        zp6Var.u0(j);
        return zp6Var;
    }
}
