// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dr2 implements xvc, ku2, wd, NativeLifecycleLock.NativeDisposer, tlc, h85, yj6 {
    public final /* synthetic */ byte a;

    @Override // tlc
    public final Object apply(Object obj) {
        qc3.b.getClass();
        return z33.a.B0((x33) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // h85
    public final void c(kyc kycVar) {
        v0e.e("DebugViewShaderProgram", "Exception caught by errorListener.", kycVar);
    }

    @Override // ku2
    public final List d(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // yj6
    public final void invoke(Object obj) {
        qk qkVar = (qk) obj;
        switch (this.a) {
            case 21:
                qkVar.getClass();
                break;
            case 22:
                qkVar.getClass();
                break;
            case 23:
                qkVar.getClass();
                break;
            case 24:
                qkVar.getClass();
                break;
            case 25:
                qkVar.getClass();
                break;
            case 26:
                qkVar.getClass();
                break;
            case 27:
                qkVar.getClass();
                break;
            case 28:
                qkVar.getClass();
                break;
            default:
                qkVar.getClass();
                break;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        eeVar.dismiss();
    }

    public /* synthetic */ dr2(byte b) {
        this.a = b;
    }

    public /* synthetic */ dr2(pk pkVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
