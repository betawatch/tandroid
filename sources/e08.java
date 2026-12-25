// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e08 extends View implements b76 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ o08 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e08(o08 o08Var, Context context) {
        super(context);
        this.d = o08Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(d7c.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, y50.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{mr2.p(themedColor, (alpha * v28.I3) / v28.H4), mr2.p(themedColor, (alpha * v28.F2) / v28.H4), mr2.p(themedColor, (alpha * 96) / v28.H4), mr2.p(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
