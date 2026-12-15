// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ozc extends qh6 {
    public final Paint M;
    public final /* synthetic */ qzc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ozc(qzc qzcVar, cyb cybVar) {
        super(cybVar);
        this.N = qzcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // qh6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        qzc qzcVar = this.N;
        RectF rectF = qzcVar.f;
        if (qzcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            qzcVar.o0.c((qzcVar.getWidth() - qzcVar.o0.j()) / 2.0f, (rectF.bottom - bm.M(7.0f)) - qzcVar.o0.h(), 1.0f, -1, canvas);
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
