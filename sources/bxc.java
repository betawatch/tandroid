// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
