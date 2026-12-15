// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ct7 extends View implements q06 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ mt7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct7(mt7 mt7Var, Context context) {
        super(context);
        this.d = mt7Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(cyb.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, o40.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{hp2.o(themedColor, (alpha * rv7.H3) / rv7.H4), hp2.o(themedColor, (alpha * rv7.F2) / rv7.H4), hp2.o(themedColor, (alpha * 96) / rv7.H4), hp2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
