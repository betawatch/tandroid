// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class hfd {
    public final ifd a;
    public final Surface b;
    public volatile boolean d;
    public volatile gfd e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public hfd(ifd ifdVar, Surface surface, int i) {
        this.a = ifdVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
