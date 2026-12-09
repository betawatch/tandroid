// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t97 extends pm1 {
    public final /* synthetic */ v97 A2;
    public final fn0 y2;
    public final TextPaint z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t97(v97 v97Var, Context context, x97 x97Var) {
        super(x97Var, context, false);
        this.A2 = v97Var;
        this.y2 = new fn0(v97Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.z2 = textPaint;
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(Math.max(16, bna.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override // pm1
    public final Paint N(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.z2;
        }
        if ("paintChatActionBackground".equals(str)) {
            o48 o48Var = this.A2.h;
            o48Var.x0 = true;
            boolean z = o48Var.D0;
            fn0 fn0Var = this.y2;
            if (fn0Var.r != z) {
                fn0Var.r = z;
                if (fn0Var.i == 10) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    bm.o2(colorMatrix, fn0Var.r ? 0.97f : 0.92f);
                    bm.h(colorMatrix, fn0Var.r ? 0.12f : -0.06f);
                    fn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    fn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            Paint c = fn0Var.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.N(str);
    }
}
