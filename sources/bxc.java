// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bxc {
    public final cxc a;
    public final Surface b;
    public volatile boolean d;
    public volatile axc e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public bxc(cxc cxcVar, Surface surface, int i) {
        this.a = cxcVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
