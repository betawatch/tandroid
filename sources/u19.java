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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u19 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ ScrollView b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ w19 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u19(w19 w19Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = w19Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        w19 w19Var = this.d;
        w19Var.t0.setBounds(0, xr1.h(2.0f, w19Var.F1 + w19Var.u0, 1), getMeasuredWidth(), getMeasuredHeight());
        w19Var.t0.draw(canvas);
        super.dispatchDraw(canvas);
        n40 n40Var = w19Var.G1;
        if (n40Var == null || n40Var.getVisibility() != 0 || w19Var.G1.getAlpha() == 0.0f) {
            return;
        }
        int bottom = w19Var.G1.getBottom();
        int measuredWidth = getMeasuredWidth();
        int bottom2 = w19Var.G1.getBottom();
        Drawable drawable = this.c;
        drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
        drawable.setAlpha((int) (w19Var.G1.getAlpha() * 255.0f));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            w19 w19Var = this.d;
            if (y < an.M(2.0f) + (w19Var.F1 - w19Var.u0)) {
                w19Var.dismiss();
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
        RectF rectF = an.P;
        rectF.set(getPaddingLeft(), an.M(18.0f) + this.d.F1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        this.a.addRoundRect(rectF, an.M(18.0f), an.M(18.0f), Path.Direction.CW);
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
        w19 w19Var = this.d;
        w19Var.E1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_31);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        w19Var.E1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + w19Var.u0;
        super.onMeasure(i, i2);
        w19Var.z0();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
