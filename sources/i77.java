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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i77 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ j77 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i77(j77 j77Var, Context context) {
        super(context);
        this.e = j77Var;
        this.a = new GestureDetector(getContext(), new qo3(this, (byte) 1));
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
        j77 j77Var = this.e;
        int i5 = j77Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = j77Var.f;
        int i6 = j77Var.b;
        int c = (height - j77Var.c()) / 2;
        int width = getWidth();
        l29 l29Var = j77Var.h;
        int measuredWidth = (width - l29Var.getMeasuredWidth()) / 2;
        l29Var.layout(measuredWidth, c, l29Var.getMeasuredWidth() + measuredWidth, l29Var.getMeasuredHeight() + c);
        g77 g77Var = j77Var.n;
        g77Var.layout(l29Var.getLeft(), l29Var.getTop(), l29Var.getRight(), g77Var.getMeasuredHeight() + l29Var.getTop());
        int v = qs9.v(12.0f, l29Var.getMeasuredHeight(), c);
        TextView textView = j77Var.d;
        textView.layout(bm.M(16.0f) + l29Var.getLeft(), v, l29Var.getRight() - bm.M(16.0f), textView.getMeasuredHeight() + v);
        int measuredHeight = textView.getMeasuredHeight() + v;
        TextView textView2 = j77Var.e;
        if (textView2.getVisibility() != 8) {
            int M = bm.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = bm.M(12.0f) + measuredHeight;
        j77Var.c.setBounds(l29Var.getLeft() - i6, l29Var.getTop() - i5, l29Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((l29Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, l29Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = bm.M(6.0f);
        float left = l29Var.getLeft();
        float top = l29Var.getTop();
        float right = l29Var.getRight();
        float top2 = l29Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, l29Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (bm.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        j77 j77Var = this.e;
        l29 l29Var = j77Var.h;
        l29Var.measure(makeMeasureSpec, makeMeasureSpec);
        j77Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (bm.M(16.0f) << 1), TLObject.FLAG_30);
        j77Var.d.measure(makeMeasureSpec2, 0);
        j77Var.e.measure(makeMeasureSpec2, 0);
        j77Var.f.measure(View.MeasureSpec.makeMeasureSpec(l29Var.getMeasuredWidth() + (j77Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = bm.q;
        int i5 = point.x;
        int i6 = point.y;
        j77 j77Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            j77Var.f();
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
