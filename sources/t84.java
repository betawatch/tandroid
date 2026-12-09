// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class t84 implements ud6, py4, uv2, NativeLifecycleLock.NativePointerCallable, cw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ t84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // cw4
    public final e41 a(m41 m41Var) {
        return m41Var.k(this.b);
    }

    @Override // uv2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        po8 po8Var = (po8) obj;
        switch (b) {
            case 3:
                po8Var.V(z);
                break;
            case 4:
                po8Var.o0(z);
                break;
            default:
                po8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // py4
    public final Object h(Object obj) {
        Bundle k = lu2.k("afterSignup", this.b);
        cp6 cp6Var = new cp6();
        cp6Var.t0(k);
        return cp6Var;
    }

    @Override // ud6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        co8 co8Var = (co8) obj;
        switch (b) {
            case 0:
                co8Var.v(z);
                break;
            default:
                co8Var.h(z);
                break;
        }
    }
}
