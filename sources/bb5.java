// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class bb5 extends BitmapShader {
    public final Bitmap a;
    public final cb5 b;
    public final Matrix c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bb5(Bitmap bitmap) {
        super(bitmap, r0, r0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new cb5();
        this.c = new Matrix();
        this.a = bitmap;
        if (Build.VERSION.SDK_INT >= 33) {
            setFilterMode(2);
        }
    }
}
