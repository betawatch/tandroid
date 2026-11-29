// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class mm0 implements nm0, z96, uz6, tu2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ mm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // tu2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((zi8) obj).J(this.b, this.c);
                break;
            default:
                ((zi8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // uz6
    public final void c(ty6 ty6Var, int i) {
        ty6Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // nm0
    public final int e(wqb wqbVar, boolean z) {
        return z ? this.b : this.c;
    }

    @Override // z96
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((mi8) obj).M(this.b, this.c);
                break;
            default:
                ((mi8) obj).M(this.b, this.c);
                break;
        }
    }
}
