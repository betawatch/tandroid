// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u46 extends FrameLayout {
    public final eo0 a;
    private final Path b;
    public final RectF c;
    public float d;
    public final /* synthetic */ w46 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u46(w46 w46Var, Context context) {
        super(context);
        this.e = w46Var;
        this.b = new Path();
        this.c = new RectF();
        this.d = -1.0f;
        eo0 c = w46Var.getBaseSimpleGlass().c.c(this, null, false);
        c.q(d0g.m(w46Var.getResourceProvider()));
        c.r(an.M(6.0f));
        this.a = c;
        setWillNotDraw(false);
        addView(w46Var.e, hyg.c(-1.0f, -1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.e.a.f;
        if (f < 1.0f) {
            return;
        }
        float min = Math.min(1.0f, f / an.M(44.0f));
        float M = (1.0f - min) * an.M(24.0f);
        RectF rectF = this.c;
        rectF.set(M, 0.0f, getWidth() - M, f);
        float min2 = Math.min(f / 2.0f, an.M(22.0f));
        float abs = Math.abs(min2 - this.d);
        eo0 eo0Var = this.a;
        if (abs > 0.5f) {
            this.d = min2;
            eo0Var.s(min2);
        }
        int M2 = an.M(6.0f);
        eo0Var.setBounds(((int) rectF.left) - M2, ((int) rectF.top) - M2, ((int) rectF.right) + M2, ((int) rectF.bottom) + M2);
        eo0Var.setAlpha((int) (min * 255.0f));
        eo0Var.draw(canvas);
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
