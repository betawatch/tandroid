// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lo8 extends FrameLayout implements tqb {
    public static final /* synthetic */ int f = 0;
    public final df0 a;
    public final ko8 b;
    public final Paint c;
    public boolean d;
    public final rc0 e;

    public lo8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new rc0((wqb) null);
        df0 df0Var = new df0(getContext());
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(f2));
        ko8 ko8Var = new ko8(context);
        TextPaint textPaint = new TextPaint(1);
        ko8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = brb.a7;
        textPaint.setColor(brb.w0(null, i, false));
        mk9.p(textPaint, hm.L(11.5f));
        this.b = ko8Var;
        ko8Var.setAlpha(0.0f);
        addView(df0Var, dve.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(ko8Var, dve.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(brb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - hm.L(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.c.setColor(brb.w0(null, brb.a7, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
