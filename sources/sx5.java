// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sx5 extends FrameLayout {
    public final rm0 a;
    private final Path b;
    public final RectF c;
    public float d;
    public final /* synthetic */ ux5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx5(ux5 ux5Var, Context context) {
        super(context);
        this.e = ux5Var;
        this.b = new Path();
        this.c = new RectF();
        this.d = -1.0f;
        rm0 c = ux5Var.getBaseSimpleGlass().c.c(this, null, false);
        c.q(o2e.l(ux5Var.getResourceProvider()));
        c.r(am.M(6.0f));
        this.a = c;
        setWillNotDraw(false);
        addView(ux5Var.e, b1f.c(-1.0f, -1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.e.a.f;
        if (f < 1.0f) {
            return;
        }
        float min = Math.min(1.0f, f / am.M(44.0f));
        float M = (1.0f - min) * am.M(24.0f);
        RectF rectF = this.c;
        rectF.set(M, 0.0f, getWidth() - M, f);
        float min2 = Math.min(f / 2.0f, am.M(22.0f));
        float abs = Math.abs(min2 - this.d);
        rm0 rm0Var = this.a;
        if (abs > 0.5f) {
            this.d = min2;
            rm0Var.s(min2);
        }
        int M2 = am.M(6.0f);
        rm0Var.setBounds(((int) rectF.left) - M2, ((int) rectF.top) - M2, ((int) rectF.right) + M2, ((int) rectF.bottom) + M2);
        rm0Var.setAlpha((int) (min * 255.0f));
        rm0Var.draw(canvas);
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
