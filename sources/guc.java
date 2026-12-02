// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class guc extends ae6 {
    public final Paint M;
    public final /* synthetic */ iuc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public guc(iuc iucVar, atb atbVar) {
        super(atbVar);
        this.N = iucVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // ae6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        iuc iucVar = this.N;
        RectF rectF = iucVar.f;
        if (iucVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            iucVar.o0.c((gl.M(206.0f) - iucVar.o0.j()) / 2.0f, (rectF.bottom - gl.M(7.0f)) - iucVar.o0.h(), 1.0f, -1, canvas);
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
