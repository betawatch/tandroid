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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class mp8 extends FrameLayout {
    private final Path a;
    public final /* synthetic */ ScrollView b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ op8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp8(op8 op8Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = op8Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        op8 op8Var = this.d;
        op8Var.q0.setBounds(0, m00.A(2.0f, op8Var.C1 + op8Var.r0, 1), getMeasuredWidth(), getMeasuredHeight());
        op8Var.q0.draw(canvas);
        super.dispatchDraw(canvas);
        h20 h20Var = op8Var.D1;
        if (h20Var == null || h20Var.getVisibility() != 0 || op8Var.D1.getAlpha() == 0.0f) {
            return;
        }
        int bottom = op8Var.D1.getBottom();
        int measuredWidth = getMeasuredWidth();
        int bottom2 = op8Var.D1.getBottom();
        Drawable drawable = this.c;
        drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
        drawable.setAlpha((int) (op8Var.D1.getAlpha() * 255.0f));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            op8 op8Var = this.d;
            if (y < gl.M(2.0f) + (op8Var.C1 - op8Var.r0)) {
                op8Var.dismiss();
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
        RectF rectF = gl.P;
        rectF.set(getPaddingLeft(), gl.M(18.0f) + this.d.C1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
        this.a.addRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), Path.Direction.CW);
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
        op8 op8Var = this.d;
        op8Var.B1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_31);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        op8Var.B1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + op8Var.r0;
        super.onMeasure(i, i2);
        op8Var.y0();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
