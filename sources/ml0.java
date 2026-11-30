// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ml0 implements nl0, e96, bz6, xt2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ ml0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // bz6
    public final void a(ay6 ay6Var, int i) {
        ay6Var.c(i, this.b, this.c);
    }

    @Override // xt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((qi8) obj).J(this.b, this.c);
                break;
            default:
                ((qi8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // e96
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((di8) obj).M(this.b, this.c);
                break;
            default:
                ((di8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // nl0
    public final int k(kqb kqbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
