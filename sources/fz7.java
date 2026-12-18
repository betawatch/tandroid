// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fz7 extends View implements w56 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ pz7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz7(pz7 pz7Var, Context context) {
        super(context);
        this.d = pz7Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(j6c.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, y40.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{lq2.o(themedColor, (alpha * v18.H3) / v18.H4), lq2.o(themedColor, (alpha * v18.F2) / v18.H4), lq2.o(themedColor, (alpha * 96) / v18.H4), lq2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
