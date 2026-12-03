// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class l84 implements yb6, vx4, kv2, NativeLifecycleLock.NativePointerCallable, iv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ l84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // iv4
    public final t31 a(b41 b41Var) {
        return b41Var.k(this.b);
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        tl8 tl8Var = (tl8) obj;
        switch (b) {
            case 3:
                tl8Var.V(z);
                break;
            case 4:
                tl8Var.o0(z);
                break;
            default:
                tl8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // yb6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        gl8 gl8Var = (gl8) obj;
        switch (b) {
            case 0:
                gl8Var.v(z);
                break;
            default:
                gl8Var.i(z);
                break;
        }
    }

    @Override // vx4
    public final Object j(Object obj) {
        Bundle l = wt2.l("afterSignup", this.b);
        en6 en6Var = new en6();
        en6Var.t0(l);
        return en6Var;
    }
}
