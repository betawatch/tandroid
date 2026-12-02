// default package

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
