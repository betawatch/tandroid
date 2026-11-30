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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g27 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ h27 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g27(h27 h27Var, Context context) {
        super(context);
        this.e = h27Var;
        this.a = new GestureDetector(getContext(), new im3(this, (byte) 1));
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
        h27 h27Var = this.e;
        int i5 = h27Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = h27Var.f;
        int i6 = h27Var.b;
        int c = (height - h27Var.c()) / 2;
        int width = getWidth();
        kv8 kv8Var = h27Var.h;
        int measuredWidth = (width - kv8Var.getMeasuredWidth()) / 2;
        kv8Var.layout(measuredWidth, c, kv8Var.getMeasuredWidth() + measuredWidth, kv8Var.getMeasuredHeight() + c);
        e27 e27Var = h27Var.n;
        e27Var.layout(kv8Var.getLeft(), kv8Var.getTop(), kv8Var.getRight(), e27Var.getMeasuredHeight() + kv8Var.getTop());
        int w = ck9.w(12.0f, kv8Var.getMeasuredHeight(), c);
        TextView textView = h27Var.d;
        textView.layout(gl.M(16.0f) + kv8Var.getLeft(), w, kv8Var.getRight() - gl.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = h27Var.e;
        if (textView2.getVisibility() != 8) {
            int M = gl.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = gl.M(12.0f) + measuredHeight;
        h27Var.c.setBounds(kv8Var.getLeft() - i6, kv8Var.getTop() - i5, kv8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((kv8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, kv8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = gl.M(6.0f);
        float left = kv8Var.getLeft();
        float top = kv8Var.getTop();
        float right = kv8Var.getRight();
        float top2 = kv8Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, kv8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (gl.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        h27 h27Var = this.e;
        kv8 kv8Var = h27Var.h;
        kv8Var.measure(makeMeasureSpec, makeMeasureSpec);
        h27Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (gl.M(16.0f) << 1), TLObject.FLAG_30);
        h27Var.d.measure(makeMeasureSpec2, 0);
        h27Var.e.measure(makeMeasureSpec2, 0);
        h27Var.f.measure(View.MeasureSpec.makeMeasureSpec(kv8Var.getMeasuredWidth() + (h27Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = gl.q;
        int i5 = point.x;
        int i6 = point.y;
        h27 h27Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            h27Var.f();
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
