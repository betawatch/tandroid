// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class at8 extends ce9 implements ut7, i18 {
    public final ArrayList g3;
    public final l96 h3;
    public boolean i3;
    public boolean j3;
    public final int k3;
    public boolean l3;
    public boolean m3;
    public final q97 n3;
    public final n63 o3;
    public final ArrayList p3;
    public final ir7 q3;
    public View r3;
    public boolean s3;
    public int t3;
    public int u3;
    public boolean v3;
    public boolean w3;

    public at8(Context context, int i) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.g3 = arrayList;
        this.i3 = true;
        this.j3 = true;
        nr8 nr8Var = (nr8) this;
        this.n3 = new q97(nr8Var, (byte) 11);
        this.o3 = new n63(0.0f, 0.5f, 0.5f, 1.0f);
        this.p3 = new ArrayList();
        this.q3 = new ir7((byte) 8);
        this.u3 = -1;
        this.k3 = i;
        l96 l96Var = new l96();
        this.h3 = l96Var;
        setLayoutManager(l96Var);
        setAdapter(new xs8(nr8Var));
        setClipChildren(false);
        setOnScrollListener(new wr7(nr8Var, (byte) 6));
        setOnItemClickListener(new hk4(nr8Var, (byte) 23));
        yw6.d0(i).q1();
        arrayList.clear();
        arrayList.addAll(yw6.d0(i).C0);
        getAdapter().f();
        invalidate();
    }

    public final void G1(View view, boolean z) {
        this.l3 = view != null;
        for (int i = 0; i < getChildCount(); i++) {
            zs8 zs8Var = (zs8) getChildAt(i);
            if (zs8Var == view) {
                zs8Var.a(true, true, z);
            } else {
                zs8Var.a(!this.l3, false, z);
            }
        }
    }

    public final void H1() {
        if (this.w3) {
            q97 q97Var = this.n3;
            ul.r(q97Var);
            ul.f3(q97Var, 2700L);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.q5) {
            ArrayList arrayList = this.g3;
            arrayList.clear();
            arrayList.addAll(yw6.d0(this.k3).C0);
            getAdapter().f();
            invalidate();
        }
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.v3) {
            ArrayList arrayList = this.p3;
            arrayList.clear();
            for (int i = 0; i < getChildCount(); i++) {
                zs8 zs8Var = (zs8) getChildAt(i);
                float measuredHeight = ((zs8Var.getMeasuredHeight() + zs8Var.getTop()) + (zs8Var.getMeasuredHeight() >> 1)) / (zs8Var.getMeasuredHeight() + (getMeasuredHeight() >> 1));
                if (measuredHeight > 1.0f) {
                    measuredHeight = 2.0f - measuredHeight;
                }
                float i2 = Utilities.i(measuredHeight, 1.0f, 0.0f);
                zs8Var.a = i2;
                zs8Var.b.setTranslationX((1.0f - this.o3.getInterpolation(i2)) * (-getMeasuredWidth()) * 2.0f);
                arrayList.add(zs8Var);
            }
            Collections.sort(arrayList, this.q3);
            if ((this.j3 || this.s3) && arrayList.size() > 0 && !this.g3.isEmpty()) {
                View view = (View) f10.g(1, arrayList);
                this.r3 = view;
                G1(view, !this.j3);
                this.j3 = false;
                this.s3 = false;
            } else if (this.r3 != f10.g(1, arrayList)) {
                this.r3 = (View) f10.g(1, arrayList);
                if (this.m3) {
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                canvas.save();
                canvas.translate(((zs8) arrayList.get(i3)).getX(), ((zs8) arrayList.get(i3)).getY());
                ((zs8) arrayList.get(i3)).draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return true;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.k3).b(this, yt7.q5);
        H1();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.k3).n(this, yt7.q5);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i3 && !this.g3.isEmpty() && getChildCount() > 0) {
            this.i3 = false;
            ul.e3(new dk8(this, (byte) 12));
        }
        int i5 = this.u3;
        if (i5 > 0) {
            ef9 L = L(i5);
            if (L != null) {
                G1(L.a, false);
            }
            this.u3 = -1;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getSize(i2) > View.MeasureSpec.getSize(i)) {
            this.t3 = View.MeasureSpec.getSize(i);
        } else {
            this.t3 = View.MeasureSpec.getSize(i2);
        }
        super.onMeasure(i, i2);
    }

    public void setAutoPlayEnabled(boolean z) {
        if (this.w3 != z) {
            this.w3 = z;
            if (!z) {
                ul.r(this.n3);
                G1(null, true);
            } else {
                H1();
                this.s3 = true;
                invalidate();
            }
        }
    }

    @Override // i18
    public void setOffset(float f) {
        boolean z = Math.abs(f / ((float) getMeasuredWidth())) < 1.0f;
        if (this.v3 != z) {
            this.v3 = z;
            invalidate();
        }
    }
}
