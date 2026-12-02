// default package

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jm0 implements km0, zb6, u17, kv2, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ jm0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override // kv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((ul8) obj).J(this.b, this.c);
                break;
            default:
                ((ul8) obj).s0(this.b, this.c);
                break;
        }
    }

    @Override // u17
    public final void b(t07 t07Var, int i) {
        t07Var.c(i, this.b, this.c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override // zb6
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((hl8) obj).M(this.b, this.c);
                break;
            default:
                ((hl8) obj).M(this.b, this.c);
                break;
        }
    }

    @Override // km0
    public final int l(stb stbVar, boolean z) {
        return z ? this.b : this.c;
    }
}
