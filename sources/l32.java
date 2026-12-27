// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l32 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t42 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l32(t42 t42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = t42Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                t42 t42Var = this.b;
                ka5 ka5Var = t42Var.f1;
                if (ka5Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    t42Var.e4.a(canvas, t42Var.i3);
                    canvas.translate(getLeft(), getTop());
                    ka5Var.draw(canvas);
                    t42Var.g1.draw(canvas);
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
                t42 t42Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, t42Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = t42Var.V1;
                int max = Math.max(an.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), an.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = ord.w5;
                krd krdVar = t42Var.a;
                textPaint.setColor(gr2.p(ord.u0(i, krdVar), (int) (((t42Var.h2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = t42Var.X1;
                paint.setColor(ord.u0(ord.b5, krdVar));
                RectF rectF = t42Var.W1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
                paint.setColor(ord.u0(ord.Q9, krdVar));
                rectF.set(an.M(2.0f) + r8, an.M(2.0f), r4 - an.M(2.0f), getMeasuredHeight() - an.M(2.0f));
                canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), an.M(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
