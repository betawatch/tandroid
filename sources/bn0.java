// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class bn0 extends dg9 {
    public int g3;
    public int h3;
    public boolean i3;
    public int j3;
    public boolean k3;

    public int G1() {
        return bm.M(203.0f);
    }

    public final void H1() {
        if (getLayoutParams() == null) {
            return;
        }
        if (!goa.f()) {
            this.g3 = 0;
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = 0;
        } else {
            this.g3 = G1();
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = -this.g3;
        }
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.g3 == 0 || e1()) {
            super.dispatchDraw(canvas);
        } else {
            canvas.clipRect(0, this.g3, getMeasuredWidth(), getMeasuredHeight() + this.j3);
            super.dispatchDraw(canvas);
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (view.getY() + view.getMeasuredHeight() >= this.g3 || this.k3 || e1()) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override // dg9, hp5
    public final void e(Canvas canvas, RectF rectF) {
        this.k3 = true;
        super.e(canvas, rectF);
        this.k3 = false;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        H1();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        this.i3 = true;
        H1();
        super.setPadding(getPaddingLeft(), this.h3 + this.g3, getPaddingRight(), getPaddingBottom());
        this.i3 = false;
        super.onMeasure(i, i2);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.h3 = i2;
        super.setPadding(i, i2 + this.g3, i3, i4);
    }
}
