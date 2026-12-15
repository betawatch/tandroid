// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class mzc extends oh6 {
    public final Paint M;
    public final /* synthetic */ ozc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mzc(ozc ozcVar, ayb aybVar) {
        super(aybVar);
        this.N = ozcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // oh6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        ozc ozcVar = this.N;
        RectF rectF = ozcVar.f;
        if (ozcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            ozcVar.o0.c((ozcVar.getWidth() - ozcVar.o0.j()) / 2.0f, (rectF.bottom - bm.M(7.0f)) - ozcVar.o0.h(), 1.0f, -1, canvas);
            Shader shader = this.x.getShader();
            Paint paint = this.M;
            paint.setShader(shader);
            canvas.drawRect(rectF, paint);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.N.a.invalidate();
    }
}
