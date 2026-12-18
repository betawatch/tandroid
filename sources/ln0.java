// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ln0 implements mn0, yj6, v97, kx2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ln0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // kx2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((cw8) obj).J(this.b, this.c);
                break;
            default:
                ((cw8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // v97
    public final void f(u87 u87Var, int i) {
        u87Var.c(i, this.b, this.c);
    }

    @Override // yj6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((pv8) obj).N(this.b, this.c);
                break;
            default:
                ((pv8) obj).N(this.b, this.c);
                break;
        }
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        return z ? this.b : this.c;
    }
}
