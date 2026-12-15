// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uu8 extends FrameLayout implements vxb {
    public static final /* synthetic */ int f = 0;
    public final mf0 a;
    public final tu8 b;
    public final Paint c;
    public boolean d;
    public final ad0 e;

    public uu8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new ad0((yxb) null);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(f2));
        tu8 tu8Var = new tu8(context);
        TextPaint textPaint = new TextPaint(1);
        tu8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = cyb.U6;
        textPaint.setColor(cyb.v0(null, i, false));
        ps9.o(textPaint, bm.M(11.5f));
        this.b = tu8Var;
        tu8Var.setAlpha(0.0f);
        addView(mf0Var, h3f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(tu8Var, h3f.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(cyb.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // vxb
    public final void updateColors() {
        try {
            this.c.setColor(cyb.v0(null, cyb.U6, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
