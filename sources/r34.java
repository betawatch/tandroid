// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class r34 extends FrameLayout {
    public boolean a;
    public final q34 b;
    public boolean c;
    public float d;
    public float e;
    public boolean f;

    public r34(Context context, q34 q34Var) {
        super(context);
        this.b = q34Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.a && (view instanceof a59)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (!(view instanceof wse)) {
            super.measureChildWithMargins(view, i, i2, i3, i4);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        q34 q34Var = this.b;
        y34 y = q34Var.y();
        if (y == null) {
            return false;
        }
        if (motionEvent.getPointerCount() != 1) {
            y.n = false;
            y.r = true;
            this.c = false;
            this.f = true;
            invalidate();
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c = false;
            y.n = false;
            y.r = false;
            this.d = motionEvent.getX();
            this.e = motionEvent.getY();
            this.f = false;
            return true;
        }
        if (!this.f && actionMasked == 2) {
            float x = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (this.c || o3i.a(x, y2, this.d, this.e) > pm.e) {
                this.c = true;
                y.n = true;
                y.e(x - this.d, y2 - this.e);
                this.d = x;
                this.e = y2;
                return true;
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            y.n = false;
            y.r = true;
            if (!this.c) {
                q34Var.t();
            }
            invalidate();
            return false;
        }
        return true;
    }
}
