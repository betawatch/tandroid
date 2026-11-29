// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class au5 extends FrameLayout {
    public final jm0 a;
    private final Path b;
    public final RectF c;
    public float d;
    public final /* synthetic */ cu5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au5(cu5 cu5Var, Context context) {
        super(context);
        this.e = cu5Var;
        this.b = new Path();
        this.c = new RectF();
        this.d = -1.0f;
        jm0 c = cu5Var.getBaseSimpleGlass().c.c(this, null, false);
        c.q(swd.l(cu5Var.getResourceProvider()));
        c.r(hm.L(6.0f));
        this.a = c;
        setWillNotDraw(false);
        addView(cu5Var.e, dve.c(-1.0f, -1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.e.a.f;
        if (f < 1.0f) {
            return;
        }
        float min = Math.min(1.0f, f / hm.L(44.0f));
        float L = (1.0f - min) * hm.L(24.0f);
        RectF rectF = this.c;
        rectF.set(L, 0.0f, getWidth() - L, f);
        float min2 = Math.min(f / 2.0f, hm.L(22.0f));
        float abs = Math.abs(min2 - this.d);
        jm0 jm0Var = this.a;
        if (abs > 0.5f) {
            this.d = min2;
            jm0Var.s(min2);
        }
        int L2 = hm.L(6.0f);
        jm0Var.setBounds(((int) rectF.left) - L2, ((int) rectF.top) - L2, ((int) rectF.right) + L2, ((int) rectF.bottom) + L2);
        jm0Var.setAlpha((int) (min * 255.0f));
        jm0Var.draw(canvas);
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
