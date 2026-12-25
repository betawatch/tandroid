// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class es2 implements bxc, lv2, we, NativeLifecycleLock.NativeDisposer, pmc, o95, fl6 {
    public final /* synthetic */ byte a;

    @Override // pmc
    public final Object apply(Object obj) {
        sd3.b.getClass();
        return a53.a.H0((y43) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // o95
    public final void c(jzc jzcVar) {
        b2e.e("DebugViewShaderProgram", "Exception caught by errorListener.", jzcVar);
    }

    @Override // lv2
    public final List d(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // fl6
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

    public /* synthetic */ es2(byte b) {
        this.a = b;
    }

    public /* synthetic */ es2(pl plVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
