// default package

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c57 extends fl1 {
    public final TextPaint A2;
    public final /* synthetic */ e57 B2;
    public final xl0 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c57(e57 e57Var, Context context, g57 g57Var) {
        super(g57Var, context, false);
        this.B2 = e57Var;
        this.z2 = new xl0(e57Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(Math.max(16, kha.S0) - 2));
        textPaint.setColor(-1);
    }

    @Override // fl1
    public final Paint Q(String str) {
        if ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) {
            return this.A2;
        }
        if ("paintChatActionBackground".equals(str)) {
            ry7 ry7Var = this.B2.h;
            ry7Var.x0 = true;
            boolean z = ry7Var.D0;
            xl0 xl0Var = this.z2;
            if (xl0Var.r != z) {
                xl0Var.r = z;
                if (xl0Var.i == 10) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    gl.m2(colorMatrix, xl0Var.r ? 0.97f : 0.92f);
                    gl.h(colorMatrix, xl0Var.r ? 0.12f : -0.06f);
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
