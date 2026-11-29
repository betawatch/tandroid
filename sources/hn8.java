// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hn8 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ ScrollView b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ jn8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn8(jn8 jn8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = jn8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jn8 jn8Var = this.d;
        jn8Var.s0.setBounds(0, b10.A(2.0f, jn8Var.G1 + jn8Var.t0, 1), getMeasuredWidth(), getMeasuredHeight());
        jn8Var.s0.draw(canvas);
        super.dispatchDraw(canvas);
        x20 x20Var = jn8Var.H1;
        if (x20Var == null || x20Var.getVisibility() != 0 || jn8Var.H1.getAlpha() == 0.0f) {
            return;
        }
        int bottom = jn8Var.H1.getBottom();
        int measuredWidth = getMeasuredWidth();
        int bottom2 = jn8Var.H1.getBottom();
        Drawable drawable = this.c;
        drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
        drawable.setAlpha((int) (jn8Var.H1.getAlpha() * 255.0f));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            jn8 jn8Var = this.d;
            if (y < hm.L(2.0f) + (jn8Var.G1 - jn8Var.t0)) {
                jn8Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.b) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        RectF rectF = hm.P;
        rectF.set(getPaddingLeft(), hm.L(18.0f) + this.d.G1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        this.a.addRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), Path.Direction.CW);
        canvas.clipPath(this.a);
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        jn8 jn8Var = this.d;
        jn8Var.F1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_31);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        jn8Var.F1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + jn8Var.t0;
        super.onMeasure(i, i2);
        jn8Var.E0();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.e0(f);
    }
}
