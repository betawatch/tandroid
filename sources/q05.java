// default package

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public interface q05 {
    EGLSurface C(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void E(EGLDisplay eGLDisplay);

    EGLContext k(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface n(EGLDisplay eGLDisplay, Object obj, int i, boolean z);

    x05 v(int i, int i2, int i3);
}
