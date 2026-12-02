// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class bvc extends ve6 {
    public final Paint M;
    public final /* synthetic */ dvc N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvc(dvc dvcVar, stb stbVar) {
        super(stbVar);
        this.N = dvcVar;
        Paint paint = new Paint(1);
        this.M = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // ve6
    public final void b(Canvas canvas, Path path) {
        super.b(canvas, path);
        dvc dvcVar = this.N;
        RectF rectF = dvcVar.f;
        if (dvcVar.o0 != null) {
            canvas.saveLayer(rectF, null);
            dvcVar.o0.c((ol.M(206.0f) - dvcVar.o0.j()) / 2.0f, (rectF.bottom - ol.M(7.0f)) - dvcVar.o0.h(), 1.0f, -1, canvas);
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
