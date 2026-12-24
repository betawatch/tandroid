// default package

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public interface n95 {
    u95 B(int i, int i2, int i3);

    EGLSurface D(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void N(EGLDisplay eGLDisplay);

    EGLContext n(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface s(EGLDisplay eGLDisplay, Object obj, int i, boolean z);
}
