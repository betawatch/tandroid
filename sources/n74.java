// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class n74 implements z96, fw4, tu2, NativeLifecycleLock.NativePointerCallable, tt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ n74(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // tt4
    public final v31 a(d41 d41Var) {
        return d41Var.k(this.b);
    }

    @Override // tu2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        zi8 zi8Var = (zi8) obj;
        switch (b) {
            case 3:
                zi8Var.V(z);
                break;
            case 4:
                zi8Var.o0(z);
                break;
            default:
                zi8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // z96
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        mi8 mi8Var = (mi8) obj;
        switch (b) {
            case 0:
                mi8Var.v(z);
                break;
            default:
                mi8Var.h(z);
                break;
        }
    }

    @Override // fw4
    public final Object j(Object obj) {
        Bundle l = ht2.l("afterSignup", this.b);
        fl6 fl6Var = new fl6();
        fl6Var.t0(l);
        return fl6Var;
    }
}
