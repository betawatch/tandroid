// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ft7 extends View implements t06 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ pt7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft7(pt7 pt7Var, Context context) {
        super(context);
        this.d = pt7Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(gyb.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, o40.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{hp2.o(themedColor, (alpha * uv7.H3) / uv7.H4), hp2.o(themedColor, (alpha * uv7.F2) / uv7.H4), hp2.o(themedColor, (alpha * 96) / uv7.H4), hp2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
