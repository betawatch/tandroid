// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class tcd {
    public final ucd a;
    public final Surface b;
    public volatile boolean d;
    public volatile scd e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public tcd(ucd ucdVar, Surface surface, int i) {
        this.a = ucdVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
