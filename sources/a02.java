// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a02 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f12 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a02(f12 f12Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = f12Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                f12 f12Var = this.b;
                t15 t15Var = f12Var.f1;
                if (t15Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    f12Var.e4.a(canvas, f12Var.i3);
                    canvas.translate(getLeft(), getTop());
                    t15Var.draw(canvas);
                    f12Var.g1.draw(canvas);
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
                f12 f12Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, f12Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = f12Var.V1;
                int max = Math.max(pm.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), pm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = eve.w5;
                ave aveVar = f12Var.a;
                textPaint.setColor(im2.p(eve.u0(i, aveVar), (int) (((f12Var.h2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = f12Var.X1;
                paint.setColor(eve.u0(eve.b5, aveVar));
                RectF rectF = f12Var.W1;
                int i2 = max / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
                paint.setColor(eve.u0(eve.Q9, aveVar));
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
