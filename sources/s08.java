// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s08 extends View implements e76 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ c18 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s08(c18 c18Var, Context context) {
        super(context);
        this.d = c18Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(l8c.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, y50.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{or2.p(themedColor, (alpha * j38.I3) / j38.H4), or2.p(themedColor, (alpha * j38.F2) / j38.H4), or2.p(themedColor, (alpha * 96) / j38.H4), or2.p(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
