// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class lo0 implements mo0, hl6, hb7, ny2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ lo0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // ny2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((px8) obj).J(this.b, this.c);
                break;
            default:
                ((px8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // hb7
    public final void f(ga7 ga7Var, int i) {
        ga7Var.c(i, this.b, this.c);
    }

    @Override // hl6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((cx8) obj).N(this.b, this.c);
                break;
            default:
                ((cx8) obj).N(this.b, this.c);
                break;
        }
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        return z ? this.b : this.c;
    }
}
