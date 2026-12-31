// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fn0 implements gn0, mb6, m17, zt2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ fn0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // zt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((yl8) obj).J(this.b, this.c);
                break;
            default:
                ((yl8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // m17
    public final void c(k07 k07Var, int i) {
        k07Var.d(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // gn0
    public final int e(wue wueVar, boolean z) {
        return z ? this.b : this.c;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((ll8) obj).N(this.b, this.c);
                break;
            default:
                ((ll8) obj).N(this.b, this.c);
                break;
        }
    }
}
