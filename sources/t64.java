// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class t64 implements e96, kv4, xt2, NativeLifecycleLock.NativePointerCallable, ot4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ t64(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // ot4
    public final w21 a(e31 e31Var) {
        return e31Var.k(this.b);
    }

    @Override // xt2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        qi8 qi8Var = (qi8) obj;
        switch (b) {
            case 3:
                qi8Var.V(z);
                break;
            case 4:
                qi8Var.o0(z);
                break;
            default:
                qi8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // e96
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        di8 di8Var = (di8) obj;
        switch (b) {
            case 0:
                di8Var.v(z);
                break;
            default:
                di8Var.h(z);
                break;
        }
    }

    @Override // kv4
    public final Object j(Object obj) {
        Bundle l = ks2.l("afterSignup", this.b);
        kk6 kk6Var = new kk6();
        kk6Var.r0(l);
        return kk6Var;
    }
}
