// default package

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public interface m25 {
    EGLSurface C(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void M(EGLDisplay eGLDisplay);

    EGLContext m(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface q(EGLDisplay eGLDisplay, Object obj, int i, boolean z);

    t25 z(int i, int i2, int i3);
}
