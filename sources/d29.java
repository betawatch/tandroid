// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class d29 extends pn9 implements m28, ja8 {
    public final ArrayList i3;
    public final vh6 j3;
    public boolean k3;
    public boolean l3;
    public final int m3;
    public boolean n3;
    public boolean o3;
    public final mj7 p3;
    public final c93 q3;
    public final ArrayList r3;
    public final ev7 s3;
    public View t3;
    public boolean u3;
    public int v3;
    public int w3;
    public boolean x3;
    public boolean y3;

    public d29(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.i3 = arrayList;
        this.k3 = true;
        this.l3 = true;
        q09 q09Var = (q09) this;
        byte b = 10;
        this.p3 = new mj7(q09Var, b);
        this.q3 = new c93(0.0f, 0.5f, 0.5f, 1.0f);
        this.r3 = new ArrayList();
        this.s3 = new ev7(b);
        this.w3 = -1;
        this.m3 = i;
        vh6 vh6Var = new vh6();
        this.j3 = vh6Var;
        setLayoutManager(vh6Var);
        setAdapter(new a29(q09Var));
        setClipChildren(false);
        setOnScrollListener(new nj7(q09Var, (byte) 8));
        setOnItemClickListener(new to4(q09Var, (byte) 25));
        c57.e0(i).r1();
        arrayList.clear();
        arrayList.addAll(c57.e0(i).F0);
        getAdapter().f();
        invalidate();
    }

    public final void I1(View view, boolean z) {
        this.n3 = view != null;
        for (int i = 0; i < getChildCount(); i++) {
            c29 c29Var = (c29) getChildAt(i);
            if (c29Var == view) {
                c29Var.a(true, true, z);
            } else {
                c29Var.a(!this.n3, false, z);
            }
        }
    }

    public final void J1() {
        if (this.y3) {
            mj7 mj7Var = this.p3;
            an.r(mj7Var);
            an.i3(mj7Var, 2700L);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.u5) {
            ArrayList arrayList = this.i3;
            arrayList.clear();
            arrayList.addAll(c57.e0(this.m3).F0);
            getAdapter().f();
            invalidate();
        }
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.x3) {
            ArrayList arrayList = this.r3;
            arrayList.clear();
            for (int i = 0; i < getChildCount(); i++) {
                c29 c29Var = (c29) getChildAt(i);
                float measuredHeight = ((c29Var.getMeasuredHeight() + c29Var.getTop()) + (c29Var.getMeasuredHeight() >> 1)) / (c29Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                c29Var.a = i2;
                c29Var.b.setTranslationX((1.0f - this.q3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(c29Var);
            }
            Collections.sort(arrayList, this.s3);
            if ((this.l3 || this.u3) && arrayList.size() > 0 && !this.i3.isEmpty()) {
                View view = (View) w50.g(1, arrayList);
                this.t3 = view;
                I1(view, !this.l3);
                this.l3 = false;
                this.u3 = false;
            } else if (this.t3 != w50.g(1, arrayList)) {
                this.t3 = (View) w50.g(1, arrayList);
                if (this.o3) {
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                canvas.save();
                canvas.translate(((c29) arrayList.get(i3)).getX(), ((c29) arrayList.get(i3)).getY());
                ((c29) arrayList.get(i3)).draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return true;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.m3).b(this, q28.u5);
        J1();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.m3).n(this, q28.u5);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.k3 && !this.i3.isEmpty() && getChildCount() > 0) {
            this.k3 = false;
            an.h3(new vo8(this, (byte) 23));
        }
        int i5 = this.w3;
        if (i5 > 0) {
            qo9 N = N(i5);
            if (N != null) {
                I1(N.a, false);
            }
            this.w3 = -1;
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) {
            this.v3 = View.MeasureSpec.getSize(i);
        } else {
            this.v3 = View.MeasureSpec.getSize(i2);
        }
        super.onMeasure(i, i2);
    }

    public void setAutoPlayEnabled(boolean z) {
        if (this.y3 != z) {
            this.y3 = z;
            if (!z) {
                an.r(this.p3);
                I1(null, true);
            } else {
                J1();
                this.u3 = true;
                invalidate();
            }
        }
    }

    @Override // ja8
    public void setOffset(float f) {
        boolean z = Math.abs(f / ((float) getMeasuredWidth())) < 1.0f;
        if (this.x3 != z) {
            this.x3 = z;
            invalidate();
        }
    }
}
