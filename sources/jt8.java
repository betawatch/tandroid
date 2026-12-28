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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jt8 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ ScrollView b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ lt8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt8(lt8 lt8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = lt8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lt8 lt8Var = this.d;
        lt8Var.t0.setBounds(0, mq1.h(2.0f, lt8Var.F1 + lt8Var.u0, 1), getMeasuredWidth(), getMeasuredHeight());
        lt8Var.t0.draw(canvas);
        super.dispatchDraw(canvas);
        y30 y30Var = lt8Var.G1;
        if (y30Var == null || y30Var.getVisibility() != 0 || lt8Var.G1.getAlpha() == 0.0f) {
            return;
        }
        int bottom = lt8Var.G1.getBottom();
        int measuredWidth = getMeasuredWidth();
        int bottom2 = lt8Var.G1.getBottom();
        Drawable drawable = this.c;
        drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
        drawable.setAlpha((int) (lt8Var.G1.getAlpha() * 255.0f));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            lt8 lt8Var = this.d;
            if (y < nm.M(2.0f) + (lt8Var.F1 - lt8Var.u0)) {
                lt8Var.dismiss();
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
        RectF rectF = nm.P;
        rectF.set(getPaddingLeft(), nm.M(18.0f) + this.d.F1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        this.a.addRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), Path.Direction.CW);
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
        lt8 lt8Var = this.d;
        lt8Var.E1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_31);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        lt8Var.E1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + lt8Var.u0;
        super.onMeasure(i, i2);
        lt8Var.z0();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.b0(f);
    }
}
