// default package

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public interface g55 {
    EGLContext d(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z);

    n55 j(int i, int i2, int i3);

    EGLSurface o(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void s(EGLDisplay eGLDisplay);
}
