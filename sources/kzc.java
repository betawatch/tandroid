// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class kzc extends nh6 {
    public final Paint M;
    public final /* synthetic */ mzc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kzc(mzc mzcVar, yxb yxbVar) {
        super(yxbVar);
        this.N = mzcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // nh6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        mzc mzcVar = this.N;
        RectF rectF = mzcVar.f;
        if (mzcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            mzcVar.o0.c((mzcVar.getWidth() - mzcVar.o0.j()) / 2.0f, (rectF.bottom - bm.M(7.0f)) - mzcVar.o0.h(), 1.0f, -1, canvas);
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
