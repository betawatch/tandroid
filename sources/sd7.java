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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sd7 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ td7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd7(td7 td7Var, Context context) {
        super(context);
        this.e = td7Var;
        this.a = new GestureDetector(getContext(), new cs3(this, (byte) 1));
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
        td7 td7Var = this.e;
        int i5 = td7Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = td7Var.f;
        int i6 = td7Var.b;
        int c = (height - td7Var.c()) / 2;
        int width = getWidth();
        m99 m99Var = td7Var.h;
        int measuredWidth = (width - m99Var.getMeasuredWidth()) / 2;
        m99Var.layout(measuredWidth, c, m99Var.getMeasuredWidth() + measuredWidth, m99Var.getMeasuredHeight() + c);
        qd7 qd7Var = td7Var.n;
        qd7Var.layout(m99Var.getLeft(), m99Var.getTop(), m99Var.getRight(), qd7Var.getMeasuredHeight() + m99Var.getTop());
        int v = dd9.v(12.0f, m99Var.getMeasuredHeight(), c);
        TextView textView = td7Var.d;
        textView.layout(an.M(16.0f) + m99Var.getLeft(), v, m99Var.getRight() - an.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = td7Var.e;
        if (textView2.getVisibility() != 8) {
            int M = an.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = an.M(12.0f) + measuredHeight;
        td7Var.c.setBounds(m99Var.getLeft() - i6, m99Var.getTop() - i5, m99Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((m99Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, m99Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = an.M(6.0f);
        float left = m99Var.getLeft();
        float top = m99Var.getTop();
        float right = m99Var.getRight();
        float top2 = m99Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, m99Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (an.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        td7 td7Var = this.e;
        m99 m99Var = td7Var.h;
        m99Var.measure(makeMeasureSpec, makeMeasureSpec);
        td7Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (an.M(16.0f) << 1), TLObject.FLAG_30);
        td7Var.d.measure(makeMeasureSpec2, 0);
        td7Var.e.measure(makeMeasureSpec2, 0);
        td7Var.f.measure(View.MeasureSpec.makeMeasureSpec(m99Var.getMeasuredWidth() + (td7Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = an.q;
        int i5 = point.x;
        int i6 = point.y;
        td7 td7Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            td7Var.f();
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
