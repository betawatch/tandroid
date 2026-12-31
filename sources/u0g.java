// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u0g {
    public final v0g a;
    public final Surface b;
    public volatile boolean d;
    public volatile t0g e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public u0g(v0g v0gVar, Surface surface, int i) {
        this.a = v0gVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
