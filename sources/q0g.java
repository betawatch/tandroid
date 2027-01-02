// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q0g {
    public final r0g a;
    public final Surface b;
    public volatile boolean d;
    public volatile p0g e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public q0g(r0g r0gVar, Surface surface, int i) {
        this.a = r0gVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
