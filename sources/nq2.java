// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class nq2 extends kq2 {
    public final sba d;
    public final sba e;

    public nq2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new sba(tileMode);
        this.e = new sba(tileMode);
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        Paint paint = (Paint) this.a;
        boolean s = s(i4gVar.k, i4gVar);
        Bitmap bitmap = i4gVar.h;
        sba sbaVar = this.d;
        boolean c = s | sbaVar.c(bitmap);
        Bitmap d = i4gVar.d();
        sba sbaVar2 = this.e;
        boolean c2 = c | sbaVar2.c(d);
        BitmapShader bitmapShader = sbaVar.d;
        Matrix matrix = i4gVar.c;
        bitmapShader.setLocalMatrix(matrix);
        sbaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(sbaVar.d, new ComposeShader(sbaVar2.d, ((sba) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, i4gVar);
    }
}
