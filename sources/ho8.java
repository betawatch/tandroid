// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ho8 extends a89 implements fq7, jy7 {
    public final ArrayList i3;
    public final h66 j3;
    public boolean k3;
    public boolean l3;
    public final int m3;
    public boolean n3;
    public boolean o3;
    public final ci6 p3;
    public final q33 q3;
    public final ArrayList r3;
    public final pe7 s3;
    public View t3;
    public boolean u3;
    public int v3;
    public int w3;
    public boolean x3;
    public boolean y3;

    public ho8(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.i3 = arrayList;
        this.k3 = true;
        this.l3 = true;
        an8 an8Var = (an8) this;
        this.p3 = new ci6(an8Var, (byte) 17);
        this.q3 = new q33(0.0f, 0.5f, 0.5f, 1.0f);
        this.r3 = new ArrayList();
        this.s3 = new pe7((byte) 14);
        this.w3 = -1;
        this.m3 = i;
        h66 h66Var = new h66();
        this.j3 = h66Var;
        setLayoutManager(h66Var);
        setAdapter(new xc(an8Var, (byte) 19));
        setClipChildren(false);
        setOnScrollListener(new d67(an8Var, (byte) 10));
        setOnItemClickListener(new ah4(an8Var, (byte) 25));
        ut6.e0(i).r1();
        arrayList.clear();
        arrayList.addAll(ut6.e0(i).F0);
        getAdapter().f();
        invalidate();
    }

    public final void I1(View view, boolean z) {
        this.n3 = view != null;
        for (int i = 0; i < getChildCount(); i++) {
            go8 go8Var = (go8) getChildAt(i);
            if (go8Var == view) {
                go8Var.a(true, true, z);
            } else {
                go8Var.a(!this.n3, false, z);
            }
        }
    }

    public final void J1() {
        if (this.y3) {
            ci6 ci6Var = this.p3;
            pm.r(ci6Var);
            pm.i3(ci6Var, 2700L);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.u5) {
            ArrayList arrayList = this.i3;
            arrayList.clear();
            arrayList.addAll(ut6.e0(this.m3).F0);
            getAdapter().f();
            invalidate();
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.x3) {
            ArrayList arrayList = this.r3;
            arrayList.clear();
            for (int i = 0; i < getChildCount(); i++) {
                go8 go8Var = (go8) getChildAt(i);
                float measuredHeight = ((go8Var.getMeasuredHeight() + go8Var.getTop()) + (go8Var.getMeasuredHeight() >> 1)) / (go8Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                go8Var.a = i2;
                go8Var.b.setTranslationX((1.0f - this.q3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(go8Var);
            }
            Collections.sort(arrayList, this.s3);
            if ((this.l3 || this.u3) && arrayList.size() > 0 && !this.i3.isEmpty()) {
                View view = (View) b50.g(1, arrayList);
                this.t3 = view;
                I1(view, !this.l3);
                this.l3 = false;
                this.u3 = false;
            } else if (this.t3 != b50.g(1, arrayList)) {
                this.t3 = (View) b50.g(1, arrayList);
                if (this.o3) {
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                canvas.save();
                canvas.translate(((go8) arrayList.get(i3)).getX(), ((go8) arrayList.get(i3)).getY());
                ((go8) arrayList.get(i3)).draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return true;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.m3).b(this, jq7.u5);
        J1();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.m3).n(this, jq7.u5);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.k3 && !this.i3.isEmpty() && getChildCount() > 0) {
            this.k3 = false;
            pm.h3(new rb8(this, (byte) 23));
        }
        int i5 = this.w3;
        if (i5 > 0) {
            z89 N = N(i5);
            if (N != null) {
                I1(N.a, false);
            }
            this.w3 = -1;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                pm.r(this.p3);
                I1(null, true);
            } else {
                J1();
                this.u3 = true;
                invalidate();
            }
        }
    }

    public void setOffset(float f) {
        boolean z = Math.abs(f / ((float) getMeasuredWidth())) < 1.0f;
        if (this.x3 != z) {
            this.x3 = z;
            invalidate();
        }
    }
}
