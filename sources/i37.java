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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i37 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ j37 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i37(j37 j37Var, Context context) {
        super(context);
        this.e = j37Var;
        this.a = new GestureDetector(getContext(), new km3(this, (byte) 1));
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
        j37 j37Var = this.e;
        int i5 = j37Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = j37Var.f;
        int i6 = j37Var.b;
        int c = (height - j37Var.c()) / 2;
        int width = getWidth();
        tw8 tw8Var = j37Var.h;
        int measuredWidth = (width - tw8Var.getMeasuredWidth()) / 2;
        tw8Var.layout(measuredWidth, c, tw8Var.getMeasuredWidth() + measuredWidth, tw8Var.getMeasuredHeight() + c);
        g37 g37Var = j37Var.n;
        g37Var.layout(tw8Var.getLeft(), tw8Var.getTop(), tw8Var.getRight(), g37Var.getMeasuredHeight() + tw8Var.getTop());
        int v = jl9.v(12.0f, tw8Var.getMeasuredHeight(), c);
        TextView textView = j37Var.d;
        textView.layout(hl.M(16.0f) + tw8Var.getLeft(), v, tw8Var.getRight() - hl.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = j37Var.e;
        if (textView2.getVisibility() != 8) {
            int M = hl.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = hl.M(12.0f) + measuredHeight;
        j37Var.c.setBounds(tw8Var.getLeft() - i6, tw8Var.getTop() - i5, tw8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((tw8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, tw8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = hl.M(6.0f);
        float left = tw8Var.getLeft();
        float top = tw8Var.getTop();
        float right = tw8Var.getRight();
        float top2 = tw8Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, tw8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (hl.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        j37 j37Var = this.e;
        tw8 tw8Var = j37Var.h;
        tw8Var.measure(makeMeasureSpec, makeMeasureSpec);
        j37Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (hl.M(16.0f) << 1), TLObject.FLAG_30);
        j37Var.d.measure(makeMeasureSpec2, 0);
        j37Var.e.measure(makeMeasureSpec2, 0);
        j37Var.f.measure(View.MeasureSpec.makeMeasureSpec(tw8Var.getMeasuredWidth() + (j37Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = hl.q;
        int i5 = point.x;
        int i6 = point.y;
        j37 j37Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            j37Var.f();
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
