// default package

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public interface h95 {
    EGLSurface F(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void H(EGLDisplay eGLDisplay);

    EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface j(EGLDisplay eGLDisplay, Object obj, int i, boolean z);

    o95 u(int i, int i2, int i3);
}
