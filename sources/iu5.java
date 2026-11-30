// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class iu5 extends FrameLayout {
    public final jl0 a;
    private final Path b;
    public final RectF c;
    public float d;
    public final /* synthetic */ ku5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu5(ku5 ku5Var, Context context) {
        super(context);
        this.e = ku5Var;
        this.b = new Path();
        this.c = new RectF();
        this.d = -1.0f;
        jl0 c = ku5Var.getBaseSimpleGlass().c.c(this, null, false);
        c.q(cyd.l(ku5Var.getResourceProvider()));
        c.r(hl.M(6.0f));
        this.a = c;
        setWillNotDraw(false);
        addView(ku5Var.e, rwe.c(-1.0f, -1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.e.a.f;
        if (f < 1.0f) {
            return;
        }
        float min = Math.min(1.0f, f / hl.M(44.0f));
        float M = (1.0f - min) * hl.M(24.0f);
        RectF rectF = this.c;
        rectF.set(M, 0.0f, getWidth() - M, f);
        float min2 = Math.min(f / 2.0f, hl.M(22.0f));
        float abs = Math.abs(min2 - this.d);
        jl0 jl0Var = this.a;
        if (abs > 0.5f) {
            this.d = min2;
            jl0Var.s(min2);
        }
        int M2 = hl.M(6.0f);
        jl0Var.setBounds(((int) rectF.left) - M2, ((int) rectF.top) - M2, ((int) rectF.right) + M2, ((int) rectF.bottom) + M2);
        jl0Var.setAlpha((int) (min * 255.0f));
        jl0Var.draw(canvas);
        canvas.save();
        this.b.rewind();
        this.b.addRoundRect(rectF, min2, min2, Path.Direction.CW);
        canvas.clipPath(this.b);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() <= this.e.a.f) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.e.x, TLObject.FLAG_30));
    }
}
