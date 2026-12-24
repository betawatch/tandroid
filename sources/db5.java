// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class db5 extends BitmapShader {
    public final Bitmap a;
    public final eb5 b;
    public final Matrix c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public db5(Bitmap bitmap) {
        super(bitmap, r0, r0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new eb5();
        this.c = new Matrix();
        this.a = bitmap;
        if (Build.VERSION.SDK_INT >= 33) {
            setFilterMode(2);
        }
    }
}
