// default package

import android.opengl.EGLContext;
import org.webrtc.EglBase14;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class dsc implements EglBase14.Context {
    public final EGLContext a;

    public dsc(EGLContext eGLContext) {
        this.a = eGLContext;
    }

    @Override // org.webrtc.EglBase.Context
    public final long getNativeEglContext() {
        return this.a.getNativeHandle();
    }

    @Override // org.webrtc.EglBase14.Context
    public final EGLContext getRawContext() {
        return this.a;
    }
}
