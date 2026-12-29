// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ln0 implements mn0, af6, k57, ov2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ln0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // ov2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((sq8) obj).J(this.b, this.c);
                break;
            default:
                ((sq8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // k57
    public final void c(i47 i47Var, int i) {
        i47Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // mn0
    public final int e(ule uleVar, boolean z) {
        return z ? this.b : this.c;
    }

    @Override // af6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((fq8) obj).N(this.b, this.c);
                break;
            default:
                ((fq8) obj).N(this.b, this.c);
                break;
        }
    }
}
