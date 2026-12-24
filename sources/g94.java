// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class g94 implements gf6, kz4, cw2, NativeLifecycleLock.NativePointerCallable, xw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ g94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // xw4
    public final b41 a(j41 j41Var) {
        return j41Var.k(this.b);
    }

    @Override // cw2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        br8 br8Var = (br8) obj;
        switch (b) {
            case 3:
                br8Var.V(z);
                break;
            case 4:
                br8Var.o0(z);
                break;
            default:
                br8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // gf6
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        oq8 oq8Var = (oq8) obj;
        switch (b) {
            case 0:
                oq8Var.v(z);
                break;
            default:
                oq8Var.h(z);
                break;
        }
    }

    @Override // kz4
    public final Object k(Object obj) {
        Bundle j = xu2.j("afterSignup", this.b);
        qq6 qq6Var = new qq6();
        qq6Var.u0(j);
        return qq6Var;
    }
}
