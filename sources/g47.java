// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class g47 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ h47 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g47(h47 h47Var, Context context) {
        super(context);
        this.e = h47Var;
        this.a = new GestureDetector(getContext(), new cn3(this, (byte) 1));
        this.b = new Path();
        this.c = new RectF();
        this.d = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.b);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.e.c.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int height = getHeight();
        h47 h47Var = this.e;
        int i5 = h47Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = h47Var.f;
        int i6 = h47Var.b;
        int c = (height - h47Var.c()) / 2;
        int width = getWidth();
        xx8 xx8Var = h47Var.h;
        int measuredWidth = (width - xx8Var.getMeasuredWidth()) / 2;
        xx8Var.layout(measuredWidth, c, xx8Var.getMeasuredWidth() + measuredWidth, xx8Var.getMeasuredHeight() + c);
        e47 e47Var = h47Var.n;
        e47Var.layout(xx8Var.getLeft(), xx8Var.getTop(), xx8Var.getRight(), e47Var.getMeasuredHeight() + xx8Var.getTop());
        int v = nm9.v(12.0f, xx8Var.getMeasuredHeight(), c);
        TextView textView = h47Var.d;
        textView.layout(gl.M(16.0f) + xx8Var.getLeft(), v, xx8Var.getRight() - gl.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = h47Var.e;
        if (textView2.getVisibility() != 8) {
            int M = gl.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = gl.M(12.0f) + measuredHeight;
        h47Var.c.setBounds(xx8Var.getLeft() - i6, xx8Var.getTop() - i5, xx8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((xx8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, xx8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = gl.M(6.0f);
        float left = xx8Var.getLeft();
        float top = xx8Var.getTop();
        float right = xx8Var.getRight();
        float top2 = xx8Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, xx8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (gl.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        h47 h47Var = this.e;
        xx8 xx8Var = h47Var.h;
        xx8Var.measure(makeMeasureSpec, makeMeasureSpec);
        h47Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (gl.M(16.0f) << 1), TLObject.FLAG_30);
        h47Var.d.measure(makeMeasureSpec2, 0);
        h47Var.e.measure(makeMeasureSpec2, 0);
        h47Var.f.measure(View.MeasureSpec.makeMeasureSpec(xx8Var.getMeasuredWidth() + (h47Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = gl.q;
        int i5 = point.x;
        int i6 = point.y;
        h47 h47Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            h47Var.f();
        }
        this.d = false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e.c || super.verifyDrawable(drawable);
    }
}
