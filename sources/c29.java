// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c29 extends FrameLayout implements w6c {
    public static final /* synthetic */ int f = 0;
    public final yg0 a;
    public final b29 b;
    public final Paint c;
    public boolean d;
    public final le0 e;

    public c29(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new le0((z6c) null);
        yg0 yg0Var = new yg0(getContext());
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(f2));
        b29 b29Var = new b29(context);
        TextPaint textPaint = new TextPaint(1);
        b29Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = d7c.U6;
        textPaint.setColor(d7c.v0(null, i, false));
        hd9.o(textPaint, cn.M(11.5f));
        this.b = b29Var;
        b29Var.setAlpha(0.0f);
        addView(yg0Var, eff.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(b29Var, eff.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(d7c.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - cn.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            this.c.setColor(d7c.v0(null, d7c.U6, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
