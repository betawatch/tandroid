// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class pd4 implements fl6, j45, ly2, NativeLifecycleLock.NativePointerCallable, x15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ pd4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // x15
    public final u51 a(b61 b61Var) {
        return b61Var.k(this.b);
    }

    @Override // ly2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        pw8 pw8Var = (pw8) obj;
        switch (b) {
            case 3:
                pw8Var.V(z);
                break;
            case 4:
                pw8Var.o0(z);
                break;
            default:
                pw8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // fl6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 0:
                cw8Var.w(z);
                break;
            default:
                cw8Var.j(z);
                break;
        }
    }

    @Override // j45
    public final Object l(Object obj) {
        Bundle m = yw2.m("afterSignup", this.b);
        pw6 pw6Var = new pw6();
        pw6Var.B0(m);
        return pw6Var;
    }
}
