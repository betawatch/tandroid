// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class jd4 implements zk6, f45, ey2, NativeLifecycleLock.NativePointerCallable, s15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ jd4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // s15
    public final p51 a(w51 w51Var) {
        return w51Var.k(this.b);
    }

    @Override // ey2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        kw8 kw8Var = (kw8) obj;
        switch (b) {
            case 3:
                kw8Var.V(z);
                break;
            case 4:
                kw8Var.o0(z);
                break;
            default:
                kw8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // zk6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        xv8 xv8Var = (xv8) obj;
        switch (b) {
            case 0:
                xv8Var.w(z);
                break;
            default:
                xv8Var.k(z);
                break;
        }
    }

    @Override // f45
    public final Object k(Object obj) {
        Bundle m = rw2.m("afterSignup", this.b);
        jw6 jw6Var = new jw6();
        jw6Var.B0(m);
        return jw6Var;
    }
}
