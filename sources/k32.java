// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k32 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s42 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k32(s42 s42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s42Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                s42 s42Var = this.b;
                ja5 ja5Var = s42Var.f1;
                if (ja5Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    s42Var.e4.a(canvas, s42Var.i3);
                    canvas.translate(getLeft(), getTop());
                    ja5Var.draw(canvas);
                    s42Var.g1.draw(canvas);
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
                s42 s42Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, s42Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = s42Var.V1;
                int max = Math.max(an.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), an.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = fqd.w5;
                bqd bqdVar = s42Var.a;
                textPaint.setColor(fr2.p(fqd.u0(i, bqdVar), (int) (((s42Var.h2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = s42Var.X1;
                paint.setColor(fqd.u0(fqd.b5, bqdVar));
                RectF rectF = s42Var.W1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
                paint.setColor(fqd.u0(fqd.Q9, bqdVar));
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
