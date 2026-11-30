// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class muc {
    public final nuc a;
    public final Surface b;
    public volatile boolean d;
    public volatile luc e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public muc(nuc nucVar, Surface surface, int i) {
        this.a = nucVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
