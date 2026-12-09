// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class n0d {
    public final o0d a;
    public final Surface b;
    public volatile boolean d;
    public volatile m0d e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public n0d(o0d o0dVar, Surface surface, int i) {
        this.a = o0dVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
