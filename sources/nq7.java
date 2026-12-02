// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nq7 extends View implements ay5 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ xq7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq7(xq7 xq7Var, Context context) {
        super(context);
        this.d = xq7Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(xtb.d6);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, z00.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{lo2.o(themedColor, (alpha * es7.H3) / es7.H4), lo2.o(themedColor, (alpha * es7.F2) / es7.H4), lo2.o(themedColor, (alpha * 96) / es7.H4), lo2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
