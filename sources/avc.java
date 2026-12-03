// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class avc extends ue6 {
    public final Paint M;
    public final /* synthetic */ cvc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avc(cvc cvcVar, rtb rtbVar) {
        super(rtbVar);
        this.N = cvcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // ue6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        cvc cvcVar = this.N;
        RectF rectF = cvcVar.f;
        if (cvcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            cvcVar.o0.c((ol.M(206.0f) - cvcVar.o0.j()) / 2.0f, (rectF.bottom - ol.M(7.0f)) - cvcVar.o0.h(), 1.0f, -1, canvas);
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
