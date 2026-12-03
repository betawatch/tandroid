// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class p12 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p12(x22 x22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = x22Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                x22 x22Var = this.b;
                l25 l25Var = x22Var.c1;
                if (l25Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    x22Var.b4.a(canvas, x22Var.f3);
                    canvas.translate(getLeft(), getTop());
                    l25Var.draw(canvas);
                    x22Var.d1.draw(canvas);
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
                x22 x22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, x22Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = x22Var.S1;
                int max = Math.max(pl.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), pl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = wtb.C5;
                stb stbVar = x22Var.a;
                textPaint.setColor(mo2.o(wtb.v0(i, stbVar), (int) (((x22Var.e2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = x22Var.U1;
                paint.setColor(wtb.v0(wtb.h5, stbVar));
                RectF rectF = x22Var.T1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), paint);
                paint.setColor(wtb.v0(wtb.W9, stbVar));
                rectF.set(pl.M(2.0f) + r8, pl.M(2.0f), r4 - pl.M(2.0f), getMeasuredHeight() - pl.M(2.0f));
                canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), pl.M(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
