// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class lq2 extends kq2 {
    public final sba d;

    public lq2() {
        super((byte) 0);
        this.d = new sba(Shader.TileMode.CLAMP);
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        Paint paint = (Paint) this.a;
        boolean s = s(i4gVar.c(), i4gVar);
        Bitmap a = i4gVar.a();
        sba sbaVar = this.d;
        boolean c = s | sbaVar.c(a);
        sbaVar.d.setLocalMatrix(i4gVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(sbaVar.d, ((sba) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, i4gVar);
    }
}
