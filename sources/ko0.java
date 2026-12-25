// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ko0 implements lo0, fl6, sa7, ly2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ko0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // ly2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((pw8) obj).J(this.b, this.c);
                break;
            default:
                ((pw8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // sa7
    public final void e(r97 r97Var, int i) {
        r97Var.c(i, this.b, this.c);
    }

    @Override // fl6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((cw8) obj).N(this.b, this.c);
                break;
            default:
                ((cw8) obj).N(this.b, this.c);
                break;
        }
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        return z ? this.b : this.c;
    }
}
