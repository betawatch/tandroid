// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class f0d {
    public final g0d a;
    public final Surface b;
    public volatile boolean d;
    public volatile e0d e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public f0d(g0d g0dVar, Surface surface, int i) {
        this.a = g0dVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
