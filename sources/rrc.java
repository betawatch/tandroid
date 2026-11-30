// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class rrc extends zb6 {
    public final Paint M;
    public final /* synthetic */ trc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rrc(trc trcVar, kqb kqbVar) {
        super(kqbVar);
        this.N = trcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // zb6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        trc trcVar = this.N;
        RectF rectF = trcVar.f;
        if (trcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            trcVar.o0.c((gl.M(206.0f) - trcVar.o0.j()) / 2.0f, (rectF.bottom - gl.M(7.0f)) - trcVar.o0.h(), 1.0f, -1, canvas);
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
