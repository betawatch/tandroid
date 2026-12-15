// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t12 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t12(b32 b32Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = b32Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                b32 b32Var = this.b;
                r45 r45Var = b32Var.c1;
                if (r45Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    b32Var.b4.a(canvas, b32Var.f3);
                    canvas.translate(getLeft(), getTop());
                    r45Var.draw(canvas);
                    b32Var.d1.draw(canvas);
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
                b32 b32Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, b32Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = b32Var.S1;
                int max = Math.max(bm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = cyb.w5;
                yxb yxbVar = b32Var.a;
                textPaint.setColor(hp2.o(cyb.u0(i, yxbVar), (int) (((b32Var.e2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = b32Var.U1;
                paint.setColor(cyb.u0(cyb.b5, yxbVar));
                RectF rectF = b32Var.T1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(cyb.u0(cyb.Q9, yxbVar));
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
