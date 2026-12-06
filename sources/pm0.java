// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class pm0 implements qm0, pc6, l27, ov2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ pm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // ov2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((in8) obj).J(this.b, this.c);
                break;
            default:
                ((in8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // l27
    public final void b(k17 k17Var, int i) {
        k17Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // pc6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((vm8) obj).M(this.b, this.c);
                break;
            default:
                ((vm8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // qm0
    public final int l(nvb nvbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
