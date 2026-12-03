// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class km0 implements lm0, ac6, v17, lv2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ km0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // lv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((ul8) obj).J(this.b, this.c);
                break;
            default:
                ((ul8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // v17
    public final void b(t07 t07Var, int i) {
        t07Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // ac6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((hl8) obj).M(this.b, this.c);
                break;
            default:
                ((hl8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // lm0
    public final int l(stb stbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
