// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m12 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m12(u22 u22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = u22Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                u22 u22Var = this.b;
                d55 d55Var = u22Var.c1;
                if (d55Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    u22Var.b4.a(canvas, u22Var.f3);
                    canvas.translate(getLeft(), getTop());
                    d55Var.draw(canvas);
                    u22Var.d1.draw(canvas);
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
                u22 u22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, u22Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = u22Var.S1;
                int max = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = p0c.w5;
                k0c k0cVar = u22Var.a;
                textPaint.setColor(fp2.p(p0c.u0(i, k0cVar), (int) (((u22Var.e2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = u22Var.U1;
                paint.setColor(p0c.u0(p0c.b5, k0cVar));
                RectF rectF = u22Var.T1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(p0c.u0(p0c.Q9, k0cVar));
                rectF.set(bm.M(2.0f) + r8, bm.M(2.0f), r4 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), bm.M(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
