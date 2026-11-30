// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lp8 extends FrameLayout implements qrb {
    public static final /* synthetic */ int f = 0;
    public final de0 a;
    public final kp8 b;
    public final Paint c;
    public boolean d;
    public final rb0 e;

    public lp8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new rb0((trb) null);
        de0 de0Var = new de0(getContext());
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(f2));
        kp8 kp8Var = new kp8(context);
        TextPaint textPaint = new TextPaint(1);
        kp8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = xrb.a7;
        textPaint.setColor(xrb.w0(null, i, false));
        jl9.o(textPaint, hl.M(11.5f));
        this.b = kp8Var;
        kp8Var.setAlpha(0.0f);
        addView(de0Var, rwe.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(kp8Var, rwe.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(xrb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - hl.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.c.setColor(xrb.w0(null, xrb.a7, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
