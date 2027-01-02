// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cn0 implements dn0, j96, fz6, ct2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ cn0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // ct2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((ej8) obj).J(this.b, this.c);
                break;
            default:
                ((ej8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // fz6
    public final void c(dy6 dy6Var, int i) {
        dy6Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        return z ? this.b : this.c;
    }

    @Override // j96
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((ri8) obj).N(this.b, this.c);
                break;
            default:
                ((ri8) obj).N(this.b, this.c);
                break;
        }
    }
}
