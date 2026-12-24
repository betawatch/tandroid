// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c39 extends FrameLayout implements e8c {
    public static final /* synthetic */ int f = 0;
    public final yg0 a;
    public final b39 b;
    public final Paint c;
    public boolean d;
    public final le0 e;

    public c39(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new le0((h8c) null);
        yg0 yg0Var = new yg0(getContext());
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(f2));
        b39 b39Var = new b39(context);
        TextPaint textPaint = new TextPaint(1);
        b39Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = l8c.U6;
        textPaint.setColor(l8c.v0(null, i, false));
        dg9.p(textPaint, cn.M(11.5f));
        this.b = b39Var;
        b39Var.setAlpha(0.0f);
        addView(yg0Var, mgf.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(b39Var, mgf.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(l8c.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - cn.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.c.setColor(l8c.v0(null, l8c.U6, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
