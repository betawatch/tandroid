// default package

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class d64 implements j96, wv4, ct2, NativeLifecycleLock.NativePointerCallable, kt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ d64(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // kt4
    public final w31 a(d41 d41Var) {
        return d41Var.k(this.b);
    }

    @Override // ct2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        ej8 ej8Var = (ej8) obj;
        switch (b) {
            case 3:
                ej8Var.V(z);
                break;
            case 4:
                ej8Var.o0(z);
                break;
            default:
                ej8Var.v(z);
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override // j96
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        ri8 ri8Var = (ri8) obj;
        switch (b) {
            case 0:
                ri8Var.v(z);
                break;
            default:
                ri8Var.j(z);
                break;
        }
    }

    @Override // wv4
    public final Object j(Object obj) {
        Bundle m = sr2.m("afterSignup", this.b);
        dl6 dl6Var = new dl6();
        dl6Var.B0(m);
        return dl6Var;
    }
}
