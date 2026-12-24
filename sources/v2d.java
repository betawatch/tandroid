// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class v2d extends ci6 {
    public final Paint M;
    public final /* synthetic */ x2d N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2d(x2d x2dVar, k0c k0cVar) {
        super(k0cVar);
        this.N = x2dVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // ci6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        x2d x2dVar = this.N;
        RectF rectF = x2dVar.f;
        if (x2dVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            x2dVar.o0.c((x2dVar.getWidth() - x2dVar.o0.j()) / 2.0f, (rectF.bottom - bm.M(7.0f)) - x2dVar.o0.h(), 1.0f, -1, canvas);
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
