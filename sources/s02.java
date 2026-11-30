// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s02 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s02(s12 s12Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s12Var;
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
                s12 s12Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, s12Var.v2.getSelectedItemsCount())));
                TextPaint textPaint = s12Var.G2;
                int max = Math.max(hl.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), hl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                textPaint.setColor(fn2.o(xrb.v0(xrb.C5, s12Var.J0), (int) (((s12Var.S2 * 0.42d) + 0.58d) * Color.alpha(r6))));
                Paint paint = s12Var.I2;
                paint.setColor(xrb.v0(xrb.h5, s12Var.J0));
                RectF rectF = s12Var.H2;
                int i = max / 2;
                rectF.set(measuredWidth - i, 0.0f, i + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paint);
                paint.setColor(xrb.v0(xrb.W9, s12Var.J0));
                rectF.set(hl.M(2.0f) + r8, hl.M(2.0f), r4 - hl.M(2.0f), getMeasuredHeight() - hl.M(2.0f));
                canvas.drawRoundRect(rectF, hl.M(10.0f), hl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r3 / 2), hl.M(16.2f), textPaint);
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
                this.b.V1.setBounds(0, (i2 - hl.n) - hl.M(48.0f), i, i2);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }
}
