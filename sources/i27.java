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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i27 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ j27 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i27(j27 j27Var, Context context) {
        super(context);
        this.e = j27Var;
        this.a = new GestureDetector(getContext(), new fm3(this, (byte) 1));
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
        j27 j27Var = this.e;
        int i5 = j27Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = j27Var.f;
        int i6 = j27Var.b;
        int c = (height - j27Var.c()) / 2;
        int width = getWidth();
        wu8 wu8Var = j27Var.h;
        int measuredWidth = (width - wu8Var.getMeasuredWidth()) / 2;
        wu8Var.layout(measuredWidth, c, wu8Var.getMeasuredWidth() + measuredWidth, wu8Var.getMeasuredHeight() + c);
        g27 g27Var = j27Var.n;
        g27Var.layout(wu8Var.getLeft(), wu8Var.getTop(), wu8Var.getRight(), g27Var.getMeasuredHeight() + wu8Var.getTop());
        int u = s98.u(12.0f, wu8Var.getMeasuredHeight(), c);
        TextView textView = j27Var.d;
        textView.layout(pm.M(16.0f) + wu8Var.getLeft(), u, wu8Var.getRight() - pm.M(16.0f), textView.getMeasuredHeight() + u);
        int measuredHeight = textView.getMeasuredHeight() + u;
        TextView textView2 = j27Var.e;
        if (textView2.getVisibility() != 8) {
            int M = pm.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = pm.M(12.0f) + measuredHeight;
        j27Var.c.setBounds(wu8Var.getLeft() - i6, wu8Var.getTop() - i5, wu8Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((wu8Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, wu8Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = pm.M(6.0f);
        float left = wu8Var.getLeft();
        float top = wu8Var.getTop();
        float right = wu8Var.getRight();
        float top2 = wu8Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, wu8Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (pm.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        j27 j27Var = this.e;
        wu8 wu8Var = j27Var.h;
        wu8Var.measure(makeMeasureSpec, makeMeasureSpec);
        j27Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (pm.M(16.0f) << 1), TLObject.FLAG_30);
        j27Var.d.measure(makeMeasureSpec2, 0);
        j27Var.e.measure(makeMeasureSpec2, 0);
        j27Var.f.measure(View.MeasureSpec.makeMeasureSpec(wu8Var.getMeasuredWidth() + (j27Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = pm.q;
        int i5 = point.x;
        int i6 = point.y;
        j27 j27Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            j27Var.f();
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
