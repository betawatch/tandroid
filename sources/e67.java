// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e67 extends fl1 {
    public final TextPaint A2;
    public final /* synthetic */ g67 B2;
    public final xl0 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e67(g67 g67Var, Context context, i67 i67Var) {
        super(i67Var, context, false);
        this.B2 = g67Var;
        this.z2 = new xl0(g67Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(hl.o());
        textPaint.setTextSize(hl.M(Math.max(16, qia.S0) - 2));
        textPaint.setColor(-1);
    }

    @Override // fl1
    public final Paint Q(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.A2;
        }
        if ("paintChatActionBackground".equals(str)) {
            yz7 yz7Var = this.B2.h;
            yz7Var.x0 = true;
            boolean z = yz7Var.D0;
            xl0 xl0Var = this.z2;
            if (xl0Var.r != z) {
                xl0Var.r = z;
                if (xl0Var.i == 10) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    hl.m2(colorMatrix, xl0Var.r ? 0.97f : 0.92f);
                    hl.h(colorMatrix, xl0Var.r ? 0.12f : -0.06f);
                    xl0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    xl0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            Paint c = xl0Var.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.Q(str);
    }
}
