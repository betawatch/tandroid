// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a08 extends View implements u66 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ k08 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a08(k08 k08Var, Context context) {
        super(context);
        this.d = k08Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(fqd.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, w50.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{fr2.p(themedColor, (alpha * q28.I3) / q28.H4), fr2.p(themedColor, (alpha * q28.F2) / q28.H4), fr2.p(themedColor, (alpha * 96) / q28.H4), fr2.p(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
