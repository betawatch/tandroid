// default package

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public interface l95 {
    s95 B(int i, int i2, int i3);

    EGLSurface D(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void N(EGLDisplay eGLDisplay);

    EGLContext n(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface s(EGLDisplay eGLDisplay, Object obj, int i, boolean z);
}
