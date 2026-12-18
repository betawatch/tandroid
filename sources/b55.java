// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b55 extends View {
    public final Paint a;
    public final RectF b;
    public TL_stars.starGiftAttributeBackdrop c;

    public b55(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        Paint paint = this.a;
        if (paint.getShader() == null && getWidth() > 0) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c;
            paint.setShader(new RadialGradient(getWidth() / 2.0f, getHeight() / 2.0f, 0.7f * getWidth(), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
    }
}
