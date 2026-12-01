// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class r74 implements fb6, cx4, ru2, NativeLifecycleLock.NativePointerCallable, qu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ r74(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // qu4
    public final h31 a(p31 p31Var) {
        return p31Var.k(this.b);
    }

    @Override // ru2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        cl8 cl8Var = (cl8) obj;
        switch (b) {
            case 3:
                cl8Var.V(z);
                break;
            case 4:
                cl8Var.o0(z);
                break;
            default:
                cl8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // cx4
    public final Object i(Object obj) {
        Bundle l = et2.l("afterSignup", this.b);
        mm6 mm6Var = new mm6();
        mm6Var.s0(l);
        return mm6Var;
    }

    @Override // fb6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        pk8 pk8Var = (pk8) obj;
        switch (b) {
            case 0:
                pk8Var.v(z);
                break;
            default:
                pk8Var.i(z);
                break;
        }
    }
}
