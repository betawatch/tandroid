// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class emf extends qh6 {
    public final Paint M;
    public final /* synthetic */ gmf N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emf(gmf gmfVar, wie wieVar) {
        super(wieVar);
        this.N = gmfVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // qh6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        gmf gmfVar = this.N;
        RectF rectF = gmfVar.f;
        if (gmfVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            gmfVar.o0.c((gmfVar.getWidth() - gmfVar.o0.j()) / 2.0f, (rectF.bottom - nm.M(7.0f)) - gmfVar.o0.h(), 1.0f, -1, canvas);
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
