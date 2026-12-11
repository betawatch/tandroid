// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g97 extends mm1 {
    public final /* synthetic */ i97 A2;
    public final gn0 y2;
    public final TextPaint z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g97(i97 i97Var, Context context, k97 k97Var) {
        super(k97Var, context, false);
        this.A2 = i97Var;
        this.y2 = new gn0(i97Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.z2 = textPaint;
        textPaint.setTypeface(am.o());
        textPaint.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override // mm1
    public final Paint N(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.z2;
        }
        if ("paintChatActionBackground".equals(str)) {
            c48 c48Var = this.A2.h;
            c48Var.x0 = true;
            boolean z = c48Var.D0;
            gn0 gn0Var = this.y2;
            if (gn0Var.r != z) {
                gn0Var.r = z;
                if (gn0Var.i == 10) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    am.o2(colorMatrix, gn0Var.r ? 0.97f : 0.92f);
                    am.h(colorMatrix, gn0Var.r ? 0.12f : -0.06f);
                    gn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    gn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            Paint c = gn0Var.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.N(str);
    }
}
