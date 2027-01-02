// default package

import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class bfi {
    public static zbi a;

    public static void a() {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Log.d("Paint", GLUtils.getEGLErrorString(glGetError));
        }
    }

    public static synchronized hei b(mdi mdiVar) {
        hei heiVar;
        synchronized (bfi.class) {
            zbi zbiVar = a;
            if (zbiVar == null) {
                zbiVar = new zbi((byte) 1);
                a = zbiVar;
            }
            heiVar = (hei) zbiVar.d(mdiVar);
        }
        return heiVar;
    }
}
