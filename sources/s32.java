// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s32 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a52 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s32(a52 a52Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = a52Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                a52 a52Var = this.b;
                qa5 qa5Var = a52Var.f1;
                if (qa5Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    a52Var.e4.a(canvas, a52Var.i3);
                    canvas.translate(getLeft(), getTop());
                    qa5Var.draw(canvas);
                    a52Var.g1.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 0:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                a52 a52Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, a52Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = a52Var.V1;
                int max = Math.max(cn.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), cn.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = l8c.w5;
                h8c h8cVar = a52Var.a;
                textPaint.setColor(or2.p(l8c.u0(i, h8cVar), (int) (((a52Var.h2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = a52Var.X1;
                paint.setColor(l8c.u0(l8c.b5, h8cVar));
                RectF rectF = a52Var.W1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), paint);
                paint.setColor(l8c.u0(l8c.Q9, h8cVar));
                rectF.set(cn.M(2.0f) + r8, cn.M(2.0f), r4 - cn.M(2.0f), getMeasuredHeight() - cn.M(2.0f));
                canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), cn.M(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
