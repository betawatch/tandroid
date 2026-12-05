// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class km0 implements lm0, kc6, f27, kv2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ km0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // kv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((bn8) obj).J(this.b, this.c);
                break;
            default:
                ((bn8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // f27
    public final void b(e17 e17Var, int i) {
        e17Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // kc6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((om8) obj).M(this.b, this.c);
                break;
            default:
                ((om8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // lm0
    public final int k(hvb hvbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
