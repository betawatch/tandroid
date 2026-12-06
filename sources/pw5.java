// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pw5 extends FrameLayout {
    public final lm0 a;
    private final Path b;
    public final RectF c;
    public float d;
    public final /* synthetic */ rw5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw5(rw5 rw5Var, Context context) {
        super(context);
        this.e = rw5Var;
        this.b = new Path();
        this.c = new RectF();
        this.d = -1.0f;
        lm0 c = rw5Var.getBaseSimpleGlass().c.c(this, null, false);
        c.q(c2e.l(rw5Var.getResourceProvider()));
        c.r(ul.M(6.0f));
        this.a = c;
        setWillNotDraw(false);
        addView(rw5Var.e, n0f.c(-1.0f, -1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.e.a.f;
        if (f < 1.0f) {
            return;
        }
        float min = Math.min(1.0f, f / ul.M(44.0f));
        float M = (1.0f - min) * ul.M(24.0f);
        RectF rectF = this.c;
        rectF.set(M, 0.0f, getWidth() - M, f);
        float min2 = Math.min(f / 2.0f, ul.M(22.0f));
        float abs = Math.abs(min2 - this.d);
        lm0 lm0Var = this.a;
        if (abs > 0.5f) {
            this.d = min2;
            lm0Var.s(min2);
        }
        int M2 = ul.M(6.0f);
        lm0Var.setBounds(((int) rectF.left) - M2, ((int) rectF.top) - M2, ((int) rectF.right) + M2, ((int) rectF.bottom) + M2);
        lm0Var.setAlpha((int) (min * 255.0f));
        lm0Var.draw(canvas);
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
