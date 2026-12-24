// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class tm0 implements um0, gf6, h57, cw2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ tm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // cw2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((br8) obj).J(this.b, this.c);
                break;
            default:
                ((br8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // h57
    public final void d(f47 f47Var, int i) {
        f47Var.c(i, this.b, this.c);
    }

    @Override // gf6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((oq8) obj).M(this.b, this.c);
                break;
            default:
                ((oq8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // um0
    public final int m(k0c k0cVar, boolean z) {
        return z ? this.b : this.c;
    }
}
