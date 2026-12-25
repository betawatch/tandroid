// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q32 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y42 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q32(y42 y42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = y42Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                y42 y42Var = this.b;
                oa5 oa5Var = y42Var.f1;
                if (oa5Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    y42Var.e4.a(canvas, y42Var.i3);
                    canvas.translate(getLeft(), getTop());
                    oa5Var.draw(canvas);
                    y42Var.g1.draw(canvas);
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
                y42 y42Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, y42Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = y42Var.V1;
                int max = Math.max(cn.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), cn.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = d7c.w5;
                z6c z6cVar = y42Var.a;
                textPaint.setColor(mr2.p(d7c.u0(i, z6cVar), (int) (((y42Var.h2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = y42Var.X1;
                paint.setColor(d7c.u0(d7c.b5, z6cVar));
                RectF rectF = y42Var.W1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), paint);
                paint.setColor(d7c.u0(d7c.Q9, z6cVar));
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
