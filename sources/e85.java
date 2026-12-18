// default package

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public interface e85 {
    void A(EGLDisplay eGLDisplay);

    EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z);

    l85 w(int i, int i2, int i3);

    EGLSurface z(EGLContext eGLContext, EGLDisplay eGLDisplay);
}
