// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o12 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o12(w22 w22Var, Context context, byte b) {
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
                k25 k25Var = w22Var.c1;
                if (k25Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    w22Var.b4.a(canvas, w22Var.f3);
                    canvas.translate(getLeft(), getTop());
                    k25Var.draw(canvas);
                    w22Var.d1.draw(canvas);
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
                String format = String.format("%d", Integer.valueOf(Math.max(1, w22Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = w22Var.S1;
                int max = Math.max(ol.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), ol.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = xtb.C5;
                stb stbVar = w22Var.a;
                textPaint.setColor(lo2.o(xtb.v0(i, stbVar), (int) (((w22Var.e2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = w22Var.U1;
                paint.setColor(xtb.v0(xtb.h5, stbVar));
                RectF rectF = w22Var.T1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), paint);
                paint.setColor(xtb.v0(xtb.W9, stbVar));
                rectF.set(ol.M(2.0f) + r8, ol.M(2.0f), r4 - ol.M(2.0f), getMeasuredHeight() - ol.M(2.0f));
                canvas.drawRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), ol.M(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
