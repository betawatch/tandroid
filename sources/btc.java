// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class btc extends dd6 {
    public final Paint M;
    public final /* synthetic */ dtc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public btc(dtc dtcVar, trb trbVar) {
        super(trbVar);
        this.N = dtcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // dd6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        dtc dtcVar = this.N;
        RectF rectF = dtcVar.f;
        if (dtcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            dtcVar.o0.c((hl.M(206.0f) - dtcVar.o0.j()) / 2.0f, (rectF.bottom - hl.M(7.0f)) - dtcVar.o0.h(), 1.0f, -1, canvas);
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
