// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class q74 implements fb6, bx4, ru2, NativeLifecycleLock.NativePointerCallable, pu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ q74(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // pu4
    public final h31 a(p31 p31Var) {
        return p31Var.k(this.b);
    }

    @Override // ru2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        el8 el8Var = (el8) obj;
        switch (b) {
            case 3:
                el8Var.V(z);
                break;
            case 4:
                el8Var.o0(z);
                break;
            default:
                el8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // fb6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        rk8 rk8Var = (rk8) obj;
        switch (b) {
            case 0:
                rk8Var.v(z);
                break;
            default:
                rk8Var.i(z);
                break;
        }
    }

    @Override // bx4
    public final Object j(Object obj) {
        Bundle l = et2.l("afterSignup", this.b);
        lm6 lm6Var = new lm6();
        lm6Var.t0(l);
        return lm6Var;
    }
}
