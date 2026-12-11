// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class bn0 extends ye9 {
    public int g3;
    public int h3;
    public boolean i3;
    public int j3;
    public boolean k3;

    public int G1() {
        return am.M(203.0f);
    }

    public final void H1() {
        if (getLayoutParams() == null) {
            return;
        }
        if (!uma.f()) {
            this.g3 = 0;
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = 0;
        } else {
            this.g3 = G1();
            ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = -this.g3;
        }
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.g3 == 0 || e1()) {
            super.dispatchDraw(canvas);
        } else {
            canvas.clipRect(0, this.g3, getMeasuredWidth(), getMeasuredHeight() + this.j3);
            super.dispatchDraw(canvas);
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (view.getY() + view.getMeasuredHeight() >= this.g3 || this.k3 || e1()) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override // ye9, ko5
    public final void f(Canvas canvas, RectF rectF) {
        this.k3 = true;
        super.f(canvas, rectF);
        this.k3 = false;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        H1();
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        this.i3 = true;
        H1();
        super.setPadding(getPaddingLeft(), this.h3 + this.g3, getPaddingRight(), getPaddingBottom());
        this.i3 = false;
        super.onMeasure(i, i2);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
