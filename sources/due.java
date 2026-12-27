// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class due extends un6 {
    public final Paint M;
    public final /* synthetic */ fue N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public due(fue fueVar, bqd bqdVar) {
        super(bqdVar);
        this.N = fueVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // un6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        fue fueVar = this.N;
        RectF rectF = fueVar.f;
        if (fueVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            fueVar.o0.c((fueVar.getWidth() - fueVar.o0.j()) / 2.0f, (rectF.bottom - an.M(7.0f)) - fueVar.o0.h(), 1.0f, -1, canvas);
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
