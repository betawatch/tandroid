// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o12 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o22 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o12(o22 o22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = o22Var;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                this.b.V1.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                o22 o22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, o22Var.v2.getSelectedItemsCount())));
                TextPaint textPaint = o22Var.G2;
                int max = Math.max(hm.L(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), hm.L(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                textPaint.setColor(co2.p(brb.v0(brb.C5, o22Var.J0), (int) (((o22Var.S2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = o22Var.I2;
                paint.setColor(brb.v0(brb.h5, o22Var.J0));
                RectF rectF = o22Var.H2;
                int i = max / 2;
                rectF.set(measuredWidth - i, 0.0f, i + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), paint);
                paint.setColor(brb.v0(brb.W9, o22Var.J0));
                rectF.set(hm.L(2.0f) + r8, hm.L(2.0f), r4 - hm.L(2.0f), getMeasuredHeight() - hm.L(2.0f));
                canvas.drawRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), hm.L(16.2f), textPaint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                this.b.V1.setBounds(0, (i2 - hm.n) - hm.L(48.0f), i, i2);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }
}
