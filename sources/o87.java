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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o87 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ p87 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o87(p87 p87Var, Context context) {
        super(context);
        this.e = p87Var;
        this.a = new GestureDetector(getContext(), new dp3(this, (byte) 1));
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
        p87 p87Var = this.e;
        int i5 = p87Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = p87Var.f;
        int i6 = p87Var.b;
        int c = (height - p87Var.c()) / 2;
        int width = getWidth();
        j39 j39Var = p87Var.h;
        int measuredWidth = (width - j39Var.getMeasuredWidth()) / 2;
        j39Var.layout(measuredWidth, c, j39Var.getMeasuredWidth() + measuredWidth, j39Var.getMeasuredHeight() + c);
        m87 m87Var = p87Var.n;
        m87Var.layout(j39Var.getLeft(), j39Var.getTop(), j39Var.getRight(), m87Var.getMeasuredHeight() + j39Var.getTop());
        int v = y69.v(12.0f, j39Var.getMeasuredHeight(), c);
        TextView textView = p87Var.d;
        textView.layout(nm.M(16.0f) + j39Var.getLeft(), v, j39Var.getRight() - nm.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = p87Var.e;
        if (textView2.getVisibility() != 8) {
            int M = nm.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = nm.M(12.0f) + measuredHeight;
        p87Var.c.setBounds(j39Var.getLeft() - i6, j39Var.getTop() - i5, j39Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((j39Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, j39Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = nm.M(6.0f);
        float left = j39Var.getLeft();
        float top = j39Var.getTop();
        float right = j39Var.getRight();
        float top2 = j39Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, j39Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (nm.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        p87 p87Var = this.e;
        j39 j39Var = p87Var.h;
        j39Var.measure(makeMeasureSpec, makeMeasureSpec);
        p87Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (nm.M(16.0f) << 1), TLObject.FLAG_30);
        p87Var.d.measure(makeMeasureSpec2, 0);
        p87Var.e.measure(makeMeasureSpec2, 0);
        p87Var.f.measure(View.MeasureSpec.makeMeasureSpec(j39Var.getMeasuredWidth() + (p87Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = nm.q;
        int i5 = point.x;
        int i6 = point.y;
        p87 p87Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            p87Var.f();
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
