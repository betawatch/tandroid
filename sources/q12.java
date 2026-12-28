// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q12 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q12(v22 v22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = v22Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                v22 v22Var = this.b;
                i65 i65Var = v22Var.f1;
                if (i65Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    v22Var.e4.a(canvas, v22Var.i3);
                    canvas.translate(getLeft(), getTop());
                    i65Var.draw(canvas);
                    v22Var.g1.draw(canvas);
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
                v22 v22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, v22Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = v22Var.V1;
                int max = Math.max(nm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), nm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = aje.w5;
                wie wieVar = v22Var.a;
                textPaint.setColor(ro2.p(aje.u0(i, wieVar), (int) (((v22Var.h2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = v22Var.X1;
                paint.setColor(aje.u0(aje.b5, wieVar));
                RectF rectF = v22Var.W1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), paint);
                paint.setColor(aje.u0(aje.Q9, wieVar));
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
