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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r57 extends ViewGroup {
    public final GestureDetector a;
    private final Path b;
    public final RectF c;
    public boolean d;
    public final /* synthetic */ s57 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r57(s57 s57Var, Context context) {
        super(context);
        this.e = s57Var;
        this.a = new GestureDetector(getContext(), new bo3(this, (byte) 1));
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
        s57 s57Var = this.e;
        int i5 = s57Var.a;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s57Var.f;
        int i6 = s57Var.b;
        int c = (height - s57Var.c()) / 2;
        int width = getWidth();
        g09 g09Var = s57Var.h;
        int measuredWidth = (width - g09Var.getMeasuredWidth()) / 2;
        g09Var.layout(measuredWidth, c, g09Var.getMeasuredWidth() + measuredWidth, g09Var.getMeasuredHeight() + c);
        p57 p57Var = s57Var.n;
        p57Var.layout(g09Var.getLeft(), g09Var.getTop(), g09Var.getRight(), p57Var.getMeasuredHeight() + g09Var.getTop());
        int w = to9.w(12.0f, g09Var.getMeasuredHeight(), c);
        TextView textView = s57Var.d;
        textView.layout(ul.M(16.0f) + g09Var.getLeft(), w, g09Var.getRight() - ul.M(16.0f), textView.getMeasuredHeight() + w);
        int measuredHeight = textView.getMeasuredHeight() + w;
        TextView textView2 = s57Var.e;
        if (textView2.getVisibility() != 8) {
            int M = ul.M(4.0f) + measuredHeight;
            textView2.layout(textView.getLeft(), M, textView.getRight(), textView2.getMeasuredHeight() + M);
            measuredHeight = textView2.getMeasuredHeight() + M;
        }
        int M2 = ul.M(12.0f) + measuredHeight;
        s57Var.c.setBounds(g09Var.getLeft() - i6, g09Var.getTop() - i5, g09Var.getRight() + i6, i5 + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.layout((g09Var.getRight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + i6, M2, g09Var.getRight() + i6, actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() + M2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setVisibility(actionBarPopupWindow$ActionBarPopupWindowLayout.getBottom() < i4 ? 0 : 8);
        int M3 = ul.M(6.0f);
        float left = g09Var.getLeft();
        float top = g09Var.getTop();
        float right = g09Var.getRight();
        float top2 = g09Var.getTop() + (M3 << 1);
        RectF rectF = this.c;
        rectF.set(left, top, right, top2);
        this.b.reset();
        Path path = this.b;
        float f = M3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f, f, direction);
        rectF.set(i, g09Var.getTop() + M3, i3, i4);
        this.b.addRect(rectF, direction);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setWillNotDraw(false);
        super.onMeasure(i, i2);
        int min = Math.min(Math.min(getMeasuredWidth(), getMeasuredHeight()), (int) (getMeasuredHeight() * 0.66d)) - (ul.M(12.0f) << 1);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_31);
        s57 s57Var = this.e;
        g09 g09Var = s57Var.h;
        g09Var.measure(makeMeasureSpec, makeMeasureSpec);
        s57Var.n.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min - (ul.M(16.0f) << 1), TLObject.FLAG_30);
        s57Var.d.measure(makeMeasureSpec2, 0);
        s57Var.e.measure(makeMeasureSpec2, 0);
        s57Var.f.measure(View.MeasureSpec.makeMeasureSpec(g09Var.getMeasuredWidth() + (s57Var.b << 1), TLObject.FLAG_31), 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Point point = ul.q;
        int i5 = point.x;
        int i6 = point.y;
        s57 s57Var = this.e;
        if (i5 > i6) {
            super/*android.app.Dialog*/.dismiss();
        }
        if (i == i3 || i2 == i4) {
            return;
        }
        if (!this.d) {
            s57Var.f();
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
