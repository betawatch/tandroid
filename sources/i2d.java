// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i2d {
    public final j2d a;
    public final Surface b;
    public volatile boolean d;
    public volatile h2d e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public i2d(j2d j2dVar, Surface surface, int i) {
        this.a = j2dVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
