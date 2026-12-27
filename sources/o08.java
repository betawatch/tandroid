// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o08 extends View implements w66 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ y08 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o08(y08 y08Var, Context context) {
        super(context);
        this.d = y08Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(ord.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, w50.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{gr2.p(themedColor, (alpha * e38.I3) / e38.H4), gr2.p(themedColor, (alpha * e38.F2) / e38.H4), gr2.p(themedColor, (alpha * 96) / e38.H4), gr2.p(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
