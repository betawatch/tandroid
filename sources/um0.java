// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class um0 implements vm0, ud6, p37, uv2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ um0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // uv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((po8) obj).J(this.b, this.c);
                break;
            default:
                ((po8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // p37
    public final void e(o27 o27Var, int i) {
        o27Var.c(i, this.b, this.c);
    }

    @Override // ud6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((co8) obj).M(this.b, this.c);
                break;
            default:
                ((co8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // vm0
    public final int l(iwb iwbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
