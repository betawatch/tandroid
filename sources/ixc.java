// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ixc extends pg6 {
    public final Paint M;
    public final /* synthetic */ kxc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ixc(kxc kxcVar, ewb ewbVar) {
        super(ewbVar);
        this.N = kxcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // pg6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        kxc kxcVar = this.N;
        RectF rectF = kxcVar.f;
        if (kxcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            kxcVar.o0.c((am.M(206.0f) - kxcVar.o0.j()) / 2.0f, (rectF.bottom - am.M(7.0f)) - kxcVar.o0.h(), 1.0f, -1, canvas);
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
