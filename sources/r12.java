// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r12 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r12(w22 w22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = w22Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                w22 w22Var = this.b;
                j65 j65Var = w22Var.f1;
                if (j65Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    w22Var.e4.a(canvas, w22Var.i3);
                    canvas.translate(getLeft(), getTop());
                    j65Var.draw(canvas);
                    w22Var.g1.draw(canvas);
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
                w22 w22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, w22Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = w22Var.V1;
                int max = Math.max(nm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), nm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = yle.w5;
                ule uleVar = w22Var.a;
                textPaint.setColor(so2.p(yle.u0(i, uleVar), (int) (((w22Var.h2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = w22Var.X1;
                paint.setColor(yle.u0(yle.b5, uleVar));
                RectF rectF = w22Var.W1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), paint);
                paint.setColor(yle.u0(yle.Q9, uleVar));
                rectF.set(nm.M(2.0f) + r8, nm.M(2.0f), r4 - nm.M(2.0f), getMeasuredHeight() - nm.M(2.0f));
                canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), nm.M(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
