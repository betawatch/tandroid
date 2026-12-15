// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dt7 extends View implements r06 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ nt7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt7(nt7 nt7Var, Context context) {
        super(context);
        this.d = nt7Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(eyb.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, o40.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{hp2.o(themedColor, (alpha * sv7.H3) / sv7.H4), hp2.o(themedColor, (alpha * sv7.F2) / sv7.H4), hp2.o(themedColor, (alpha * 96) / sv7.H4), hp2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
