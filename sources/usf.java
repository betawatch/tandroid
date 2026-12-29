// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class usf {
    public final vsf a;
    public final Surface b;
    public volatile boolean d;
    public volatile tsf e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public usf(vsf vsfVar, Surface surface, int i) {
        this.a = vsfVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
