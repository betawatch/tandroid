// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ar7 extends View implements ly5 {
    public final Paint a;
    public int b;
    public int c;
    public final /* synthetic */ lr7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar7(lr7 lr7Var, Context context) {
        super(context);
        this.d = lr7Var;
        this.a = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(lvb.d6);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, a10.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{mo2.o(themedColor, (alpha * rt7.H3) / rt7.H4), mo2.o(themedColor, (alpha * rt7.F2) / rt7.H4), mo2.o(themedColor, (alpha * 96) / rt7.H4), mo2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
