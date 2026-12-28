// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class jp2 implements c8f, qs2, re, NativeLifecycleLock.NativeDisposer, dye, i55, we6 {
    public final /* synthetic */ byte a;

    @Override // dye
    public final Object apply(Object obj) {
        pa3.b.getClass();
        return z13.a.t0((x13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // qs2
    public final List b(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // i55
    public final void d(laf lafVar) {
        cdg.e("DebugViewShaderProgram", "Exception caught by errorListener.", lafVar);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // we6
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

    public /* synthetic */ jp2(byte b) {
        this.a = b;
    }

    public /* synthetic */ jp2(al alVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
