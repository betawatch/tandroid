// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o87 extends km1 {
    public final /* synthetic */ q87 A2;
    public final an0 y2;
    public final TextPaint z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o87(q87 q87Var, Context context, s87 s87Var) {
        super(s87Var, context, false);
        this.A2 = q87Var;
        this.y2 = new an0(q87Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.z2 = textPaint;
        textPaint.setTypeface(ul.o());
        textPaint.setTextSize(ul.M(Math.max(16, fma.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override // km1
    public final Paint Q(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.z2;
        }
        if ("paintChatActionBackground".equals(str)) {
            h38 h38Var = this.A2.h;
            h38Var.x0 = true;
            boolean z = h38Var.D0;
            an0 an0Var = this.y2;
            if (an0Var.r != z) {
                an0Var.r = z;
                if (an0Var.i == 10) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    ul.n2(colorMatrix, an0Var.r ? 0.97f : 0.92f);
                    ul.h(colorMatrix, an0Var.r ? 0.12f : -0.06f);
                    an0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    an0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            Paint c = an0Var.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.Q(str);
    }
}
