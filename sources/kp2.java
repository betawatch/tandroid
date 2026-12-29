// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kp2 implements tbf, rs2, re, NativeLifecycleLock.NativeDisposer, g1f, j55, af6 {
    public final /* synthetic */ byte a;

    @Override // g1f
    public final Object apply(Object obj) {
        qa3.b.getClass();
        return a23.a.r0((y13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // rs2
    public final List b(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // j55
    public final void d(hef hefVar) {
        tgg.e("DebugViewShaderProgram", "Exception caught by errorListener.", hefVar);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // af6
    public final void invoke(Object obj) {
        bl blVar = (bl) obj;
        switch (this.a) {
            case 21:
                blVar.getClass();
                break;
            case 22:
                blVar.getClass();
                break;
            case 23:
                blVar.getClass();
                break;
            case 24:
                blVar.getClass();
                break;
            case 25:
                blVar.getClass();
                break;
            case 26:
                blVar.getClass();
                break;
            case 27:
                blVar.getClass();
                break;
            case 28:
                blVar.getClass();
                break;
            default:
                blVar.getClass();
                break;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        zeVar.dismiss();
    }

    public /* synthetic */ kp2(byte b) {
        this.a = b;
    }

    public /* synthetic */ kp2(al alVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
