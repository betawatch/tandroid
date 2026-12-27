// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ho0 implements io0, bl6, za7, fy2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ho0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // fy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((kx8) obj).J(this.b, this.c);
                break;
            default:
                ((kx8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // za7
    public final void d(y97 y97Var, int i) {
        y97Var.c(i, this.b, this.c);
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        return z ? this.b : this.c;
    }

    @Override // bl6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((xw8) obj).N(this.b, this.c);
                break;
            default:
                ((xw8) obj).N(this.b, this.c);
                break;
        }
    }
}
