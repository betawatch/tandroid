// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ln0 implements mn0, we6, c47, nv2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ln0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // nv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((ap8) obj).J(this.b, this.c);
                break;
            default:
                ((ap8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // c47
    public final void c(b37 b37Var, int i) {
        b37Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        return z ? this.b : this.c;
    }

    @Override // we6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((no8) obj).N(this.b, this.c);
                break;
            default:
                ((no8) obj).N(this.b, this.c);
                break;
        }
    }
}
