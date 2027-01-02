// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class jn0 extends a89 {
    public int i3;
    public int j3;
    public boolean k3;
    public int l3;
    public boolean m3;

    public int I1() {
        return pm.M(203.0f);
    }

    public final void J1() {
        if (getLayoutParams() == null) {
            return;
        }
        if (!yda.f()) {
            this.i3 = 0;
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = 0;
        } else {
            this.i3 = I1();
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = -this.i3;
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.i3 == 0 || f1()) {
            super.dispatchDraw(canvas);
        } else {
            canvas.clipRect(0, this.i3, getMeasuredWidth(), getMeasuredHeight() + this.l3);
            super.dispatchDraw(canvas);
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (view.getY() + view.getMeasuredHeight() >= this.i3 || this.m3 || f1()) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override // a89, jk5
    public final void e(Canvas canvas, RectF rectF) {
        this.m3 = true;
        super.e(canvas, rectF);
        this.m3 = false;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        J1();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        this.k3 = true;
        J1();
        super.setPadding(getPaddingLeft(), this.j3 + this.i3, getPaddingRight(), getPaddingBottom());
        this.k3 = false;
        super.onMeasure(i, i2);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.k3) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.j3 = i2;
        super.setPadding(i, i2 + this.i3, i3, i4);
    }
}
