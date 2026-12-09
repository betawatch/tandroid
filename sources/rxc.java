// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class rxc extends qg6 {
    public final Paint M;
    public final /* synthetic */ txc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rxc(txc txcVar, iwb iwbVar) {
        super(iwbVar);
        this.N = txcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // qg6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        txc txcVar = this.N;
        RectF rectF = txcVar.f;
        if (txcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            txcVar.o0.c((bm.M(206.0f) - txcVar.o0.j()) / 2.0f, (rectF.bottom - bm.M(7.0f)) - txcVar.o0.h(), 1.0f, -1, canvas);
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
