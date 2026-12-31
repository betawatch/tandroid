// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n02 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n02(s12 s12Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s12Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                s12 s12Var = this.b;
                p35 p35Var = s12Var.f1;
                if (p35Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    s12Var.e4.a(canvas, s12Var.i3);
                    canvas.translate(getLeft(), getTop());
                    p35Var.draw(canvas);
                    s12Var.g1.draw(canvas);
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
                s12 s12Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, s12Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = s12Var.V1;
                int max = Math.max(pm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), pm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = ave.w5;
                wue wueVar = s12Var.a;
                textPaint.setColor(en2.p(ave.u0(i, wueVar), (int) (((s12Var.h2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = s12Var.X1;
                paint.setColor(ave.u0(ave.b5, wueVar));
                RectF rectF = s12Var.W1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
                paint.setColor(ave.u0(ave.Q9, wueVar));
                rectF.set(pm.M(2.0f) + r8, pm.M(2.0f), r4 - pm.M(2.0f), getMeasuredHeight() - pm.M(2.0f));
                canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), pm.M(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }
}
