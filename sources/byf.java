// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class byf extends ge6 {
    public final Paint M;
    public final /* synthetic */ dyf N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byf(dyf dyfVar, wue wueVar) {
        super(wueVar);
        this.N = dyfVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // ge6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        dyf dyfVar = this.N;
        RectF rectF = dyfVar.f;
        if (dyfVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            dyfVar.o0.c((dyfVar.getWidth() - dyfVar.o0.j()) / 2.0f, (rectF.bottom - pm.M(7.0f)) - dyfVar.o0.h(), 1.0f, -1, canvas);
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
