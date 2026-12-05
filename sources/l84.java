// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class l84 implements kc6, fy4, kv2, NativeLifecycleLock.NativePointerCallable, sv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ l84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // sv4
    public final u31 a(c41 c41Var) {
        return c41Var.k(this.b);
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        bn8 bn8Var = (bn8) obj;
        switch (b) {
            case 3:
                bn8Var.V(z);
                break;
            case 4:
                bn8Var.o0(z);
                break;
            default:
                bn8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // kc6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        om8 om8Var = (om8) obj;
        switch (b) {
            case 0:
                om8Var.v(z);
                break;
            default:
                om8Var.i(z);
                break;
        }
    }

    @Override // fy4
    public final Object m(Object obj) {
        Bundle l = zt2.l("afterSignup", this.b);
        qn6 qn6Var = new qn6();
        qn6Var.t0(l);
        return qn6Var;
    }
}
