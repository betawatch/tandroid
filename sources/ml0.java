// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ml0 implements nl0, ha6, c07, xt2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ml0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // xt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((yj8) obj).J(this.b, this.c);
                break;
            default:
                ((yj8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // c07
    public final void b(bz6 bz6Var, int i) {
        bz6Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // ha6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((lj8) obj).M(this.b, this.c);
                break;
            default:
                ((lj8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // nl0
    public final int k(trb trbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
