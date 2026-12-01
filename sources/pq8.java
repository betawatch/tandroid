// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pq8 extends FrameLayout implements vsb {
    public static final /* synthetic */ int f = 0;
    public final ne0 a;
    public final oq8 b;
    public final Paint c;
    public boolean d;
    public final bc0 e;

    public pq8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new bc0((ysb) null);
        ne0 ne0Var = new ne0(getContext());
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(f2));
        oq8 oq8Var = new oq8(context);
        TextPaint textPaint = new TextPaint(1);
        oq8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = ctb.a7;
        textPaint.setColor(ctb.w0(null, i, false));
        mm9.o(textPaint, gl.M(11.5f));
        this.b = oq8Var;
        oq8Var.setAlpha(0.0f);
        addView(ne0Var, uxe.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(oq8Var, uxe.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(ctb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - gl.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // vsb
    public final void updateColors() {
        try {
            this.c.setColor(ctb.w0(null, ctb.a7, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
