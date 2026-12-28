// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class apf {
    public final bpf a;
    public final Surface b;
    public volatile boolean d;
    public volatile zof e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public apf(bpf bpfVar, Surface surface, int i) {
        this.a = bpfVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
