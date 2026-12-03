// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class er8 extends FrameLayout implements otb {
    public static final /* synthetic */ int f = 0;
    public final af0 a;
    public final dr8 b;
    public final Paint c;
    public boolean d;
    public final oc0 e;

    public er8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new oc0((rtb) null);
        af0 af0Var = new af0(getContext());
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(f2));
        dr8 dr8Var = new dr8(context);
        TextPaint textPaint = new TextPaint(1);
        dr8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = wtb.a7;
        textPaint.setColor(wtb.w0(null, i, false));
        cn9.p(textPaint, ol.M(11.5f));
        this.b = dr8Var;
        dr8Var.setAlpha(0.0f);
        addView(af0Var, sye.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(dr8Var, sye.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(wtb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - ol.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.c.setColor(wtb.w0(null, wtb.a7, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
