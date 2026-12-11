// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class s84 implements td6, ny4, sv2, NativeLifecycleLock.NativePointerCallable, aw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ s84(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // aw4
    public final e41 a(m41 m41Var) {
        return m41Var.k(this.b);
    }

    @Override // sv2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        fo8 fo8Var = (fo8) obj;
        switch (b) {
            case 3:
                fo8Var.V(z);
                break;
            case 4:
                fo8Var.o0(z);
                break;
            default:
                fo8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // td6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        sn8 sn8Var = (sn8) obj;
        switch (b) {
            case 0:
                sn8Var.v(z);
                break;
            default:
                sn8Var.h(z);
                break;
        }
    }

    @Override // ny4
    public final Object j(Object obj) {
        Bundle k = ku2.k("afterSignup", this.b);
        bp6 bp6Var = new bp6();
        bp6Var.u0(k);
        return bp6Var;
    }
}
