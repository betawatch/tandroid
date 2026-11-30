// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qn7 extends View implements ev5 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ zn7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn7(zn7 zn7Var, Context context) {
        super(context);
        this.d = zn7Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(pqb.d6);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, b00.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{en2.o(themedColor, (alpha * ep7.H3) / ep7.H4), en2.o(themedColor, (alpha * ep7.F2) / ep7.H4), en2.o(themedColor, (alpha * 96) / ep7.H4), en2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
