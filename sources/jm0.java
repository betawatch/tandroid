// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class jm0 implements km0, yb6, t17, kv2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ jm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // kv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((tl8) obj).J(this.b, this.c);
                break;
            default:
                ((tl8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // t17
    public final void b(s07 s07Var, int i) {
        s07Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // yb6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((gl8) obj).M(this.b, this.c);
                break;
            default:
                ((gl8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // km0
    public final int l(rtb rtbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
