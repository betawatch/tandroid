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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ge7 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ he7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge7(he7 he7Var, Context context) {
        super(context);
        this.e = he7Var;
        this.a = new GestureDetector(getContext(), new ds3(this, (byte) 1));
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
        he7 he7Var = this.e;
        int i5 = he7Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = he7Var.f;
        int i6 = he7Var.b;
        int c = (height - he7Var.c()) / 2;
        int width = getWidth();
        la9 la9Var = he7Var.h;
        int measuredWidth = (width - la9Var.getMeasuredWidth()) / 2;
        la9Var.layout(measuredWidth, c, la9Var.getMeasuredWidth() + measuredWidth, la9Var.getMeasuredHeight() + c);
        ee7 ee7Var = he7Var.n;
        ee7Var.layout(la9Var.getLeft(), la9Var.getTop(), la9Var.getRight(), ee7Var.getMeasuredHeight() + la9Var.getTop());
        int v = de9.v(12.0f, la9Var.getMeasuredHeight(), c);
        TextView textView = he7Var.d;
        textView.layout(an.M(16.0f) + la9Var.getLeft(), v, la9Var.getRight() - an.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = he7Var.e;
        if (textView2.getVisibility() != 8) {
            int M = an.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = an.M(12.0f) + measuredHeight;
        he7Var.c.setBounds(la9Var.getLeft() - i6, la9Var.getTop() - i5, la9Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((la9Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, la9Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = an.M(6.0f);
        float left = la9Var.getLeft();
        float top = la9Var.getTop();
        float right = la9Var.getRight();
        float top2 = la9Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, la9Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (an.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        he7 he7Var = this.e;
        la9 la9Var = he7Var.h;
        la9Var.measure(makeMeasureSpec, makeMeasureSpec);
        he7Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (an.M(16.0f) << 1), TLObject.FLAG_30);
        he7Var.d.measure(makeMeasureSpec2, 0);
        he7Var.e.measure(makeMeasureSpec2, 0);
        he7Var.f.measure(View.MeasureSpec.makeMeasureSpec(la9Var.getMeasuredWidth() + (he7Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = an.q;
        int i5 = point.x;
        int i6 = point.y;
        he7 he7Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            he7Var.f();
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
