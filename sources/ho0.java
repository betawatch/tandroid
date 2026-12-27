// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ho0 implements io0, zk6, la7, ey2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ho0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // ey2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((kw8) obj).J(this.b, this.c);
                break;
            default:
                ((kw8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // la7
    public final void d(k97 k97Var, int i) {
        k97Var.c(i, this.b, this.c);
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        return z ? this.b : this.c;
    }

    @Override // zk6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((xv8) obj).N(this.b, this.c);
                break;
            default:
                ((xv8) obj).N(this.b, this.c);
                break;
        }
    }
}
