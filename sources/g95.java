// default package

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public interface g95 {
    EGLSurface F(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void H(EGLDisplay eGLDisplay);

    EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface j(EGLDisplay eGLDisplay, Object obj, int i, boolean z);

    n95 u(int i, int i2, int i3);
}
