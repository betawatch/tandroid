// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class do8 extends FrameLayout implements hqb {
    public static final /* synthetic */ int f = 0;
    public final de0 a;
    public final co8 b;
    public final Paint c;
    public boolean d;
    public final rb0 e;

    public do8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new rb0((kqb) null);
        de0 de0Var = new de0(getContext());
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(f2));
        co8 co8Var = new co8(context);
        TextPaint textPaint = new TextPaint(1);
        co8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = pqb.a7;
        textPaint.setColor(pqb.w0(null, i, false));
        ck9.p(textPaint, gl.M(11.5f));
        this.b = co8Var;
        co8Var.setAlpha(0.0f);
        addView(de0Var, que.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(co8Var, que.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(pqb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - gl.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            this.c.setColor(pqb.w0(null, pqb.a7, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
