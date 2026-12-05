// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i87 extends em1 {
    public final TextPaint A2;
    public final /* synthetic */ k87 B2;
    public final vm0 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i87(k87 k87Var, Context context, m87 m87Var) {
        super(m87Var, context, false);
        this.B2 = k87Var;
        this.z2 = new vm0(k87Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(Math.max(16, tla.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override // em1
    public final Paint P(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.A2;
        }
        if ("paintChatActionBackground".equals(str)) {
            a38 a38Var = this.B2.h;
            a38Var.x0 = true;
            boolean z = a38Var.D0;
            vm0 vm0Var = this.z2;
            if (vm0Var.r != z) {
                vm0Var.r = z;
                if (vm0Var.i == 10) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    pl.n2(colorMatrix, vm0Var.r ? 0.97f : 0.92f);
                    pl.h(colorMatrix, vm0Var.r ? 0.12f : -0.06f);
                    vm0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    vm0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            Paint c = vm0Var.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.P(str);
    }
}
