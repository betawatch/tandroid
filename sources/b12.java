// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b12 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b12(j22 j22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = j22Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                j22 j22Var = this.b;
                q15 q15Var = j22Var.c1;
                if (q15Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    j22Var.b4.a(canvas, j22Var.f3);
                    canvas.translate(getLeft(), getTop());
                    q15Var.draw(canvas);
                    j22Var.d1.draw(canvas);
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
                j22 j22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, j22Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = j22Var.S1;
                int max = Math.max(gl.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), gl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = ctb.C5;
                ysb ysbVar = j22Var.a;
                textPaint.setColor(yn2.o(ctb.v0(i, ysbVar), (int) (((j22Var.e2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = j22Var.U1;
                paint.setColor(ctb.v0(ctb.h5, ysbVar));
                RectF rectF = j22Var.T1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
                paint.setColor(ctb.v0(ctb.W9, ysbVar));
                rectF.set(gl.M(2.0f) + r8, gl.M(2.0f), r4 - gl.M(2.0f), getMeasuredHeight() - gl.M(2.0f));
                canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), gl.M(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
