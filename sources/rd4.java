// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd4 implements hl6, l45, ny2, NativeLifecycleLock.NativePointerCallable, z15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ rd4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // z15
    public final w51 a(d61 d61Var) {
        return d61Var.k(this.b);
    }

    @Override // ny2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        px8 px8Var = (px8) obj;
        switch (b) {
            case 3:
                px8Var.V(z);
                break;
            case 4:
                px8Var.o0(z);
                break;
            default:
                px8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // hl6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        cx8 cx8Var = (cx8) obj;
        switch (b) {
            case 0:
                cx8Var.w(z);
                break;
            default:
                cx8Var.j(z);
                break;
        }
    }

    @Override // l45
    public final Object l(Object obj) {
        Bundle m = ax2.m("afterSignup", this.b);
        sw6 sw6Var = new sw6();
        sw6Var.B0(m);
        return sw6Var;
    }
}
