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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rr8 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ ScrollView b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ tr8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr8(tr8 tr8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = tr8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tr8 tr8Var = this.d;
        tr8Var.q0.setBounds(0, f10.A(2.0f, tr8Var.C1 + tr8Var.r0, 1), getMeasuredWidth(), getMeasuredHeight());
        tr8Var.q0.draw(canvas);
        super.dispatchDraw(canvas);
        a30 a30Var = tr8Var.D1;
        if (a30Var == null || a30Var.getVisibility() != 0 || tr8Var.D1.getAlpha() == 0.0f) {
            return;
        }
        int bottom = tr8Var.D1.getBottom();
        int measuredWidth = getMeasuredWidth();
        int bottom2 = tr8Var.D1.getBottom();
        Drawable drawable = this.c;
        drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
        drawable.setAlpha((int) (tr8Var.D1.getAlpha() * 255.0f));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            tr8 tr8Var = this.d;
            if (y < ul.M(2.0f) + (tr8Var.C1 - tr8Var.r0)) {
                tr8Var.dismiss();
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
        RectF rectF = ul.P;
        rectF.set(getPaddingLeft(), ul.M(18.0f) + this.d.C1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        this.a.addRoundRect(rectF, ul.M(18.0f), ul.M(18.0f), Path.Direction.CW);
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
        tr8 tr8Var = this.d;
        tr8Var.B1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_31);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        tr8Var.B1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + tr8Var.r0;
        super.onMeasure(i, i2);
        tr8Var.y0();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
