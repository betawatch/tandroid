// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class j94 implements ue6, gz4, ew2, NativeLifecycleLock.NativePointerCallable, sw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ j94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // sw4
    public final e41 a(m41 m41Var) {
        return m41Var.k(this.b);
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        lp8 lp8Var = (lp8) obj;
        switch (b) {
            case 3:
                lp8Var.V(z);
                break;
            case 4:
                lp8Var.o0(z);
                break;
            default:
                lp8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // ue6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        yo8 yo8Var = (yo8) obj;
        switch (b) {
            case 0:
                yo8Var.v(z);
                break;
            default:
                yo8Var.j(z);
                break;
        }
    }

    @Override // gz4
    public final Object n(Object obj) {
        Bundle j = zu2.j("afterSignup", this.b);
        bq6 bq6Var = new bq6();
        bq6Var.u0(j);
        return bq6Var;
    }
}
