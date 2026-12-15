// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class g94 implements pe6, bz4, ew2, NativeLifecycleLock.NativePointerCallable, nw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ g94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // nw4
    public final e41 a(m41 m41Var) {
        return m41Var.k(this.b);
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        fp8 fp8Var = (fp8) obj;
        switch (b) {
            case 3:
                fp8Var.V(z);
                break;
            case 4:
                fp8Var.o0(z);
                break;
            default:
                fp8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // pe6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        so8 so8Var = (so8) obj;
        switch (b) {
            case 0:
                so8Var.v(z);
                break;
            default:
                so8Var.j(z);
                break;
        }
    }

    @Override // bz4
    public final Object n(Object obj) {
        Bundle j = zu2.j("afterSignup", this.b);
        wp6 wp6Var = new wp6();
        wp6Var.u0(j);
        return wp6Var;
    }
}
