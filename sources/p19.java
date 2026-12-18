// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p19 extends FrameLayout implements c6c {
    public static final /* synthetic */ int f = 0;
    public final xf0 a;
    public final o19 b;
    public final Paint c;
    public boolean d;
    public final ld0 e;

    public p19(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new ld0((f6c) null);
        xf0 xf0Var = new xf0(getContext());
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(f2));
        o19 o19Var = new o19(context);
        TextPaint textPaint = new TextPaint(1);
        o19Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = j6c.U6;
        textPaint.setColor(j6c.v0(null, i, false));
        le9.p(textPaint, cm.M(11.5f));
        this.b = o19Var;
        o19Var.setAlpha(0.0f);
        addView(xf0Var, zdf.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(o19Var, zdf.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(j6c.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - cm.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.c.setColor(j6c.v0(null, j6c.U6, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
