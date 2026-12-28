// default package

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public interface f55 {
    EGLContext d(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z);

    m55 j(int i, int i2, int i3);

    EGLSurface o(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void s(EGLDisplay eGLDisplay);
}
