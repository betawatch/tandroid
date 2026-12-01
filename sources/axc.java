// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class axc {
    public final bxc a;
    public final Surface b;
    public volatile boolean d;
    public volatile zwc e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public axc(bxc bxcVar, Surface surface, int i) {
        this.a = bxcVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
