// default package

import android.opengl.EGLContext;
import org.webrtc.EglBase14;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class krc implements EglBase14.Context {
    public final EGLContext a;

    public krc(EGLContext eGLContext) {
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
