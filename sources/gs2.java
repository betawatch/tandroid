// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class gs2 implements jyc, nv2, we, NativeLifecycleLock.NativeDisposer, xnc, q95, hl6 {
    public final /* synthetic */ byte a;

    @Override // xnc
    public final Object apply(Object obj) {
        ud3.b.getClass();
        return c53.a.H0((a53) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // q95
    public final void c(v0d v0dVar) {
        j3e.e("DebugViewShaderProgram", "Exception caught by errorListener.", v0dVar);
    }

    @Override // nv2
    public final List d(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // jyc
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // hl6
    public final void invoke(Object obj) {
        ql qlVar = (ql) obj;
        switch (this.a) {
            case 21:
                qlVar.getClass();
                break;
            case 22:
                qlVar.getClass();
                break;
            case 23:
                qlVar.getClass();
                break;
            case 24:
                qlVar.getClass();
                break;
            case 25:
                qlVar.getClass();
                break;
            case 26:
                qlVar.getClass();
                break;
            case 27:
                qlVar.getClass();
                break;
            case 28:
                qlVar.getClass();
                break;
            default:
                qlVar.getClass();
                break;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        efVar.dismiss();
    }

    public /* synthetic */ gs2(byte b) {
        this.a = b;
    }

    public /* synthetic */ gs2(pl plVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
