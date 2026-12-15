// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b44 extends dg9 {
    public boolean g3;
    public final SparseArray h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public int m3;
    public SparseArray n3;
    private Path o3;
    public final /* synthetic */ o54 p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b44(o54 o54Var, Context context) {
        super(context, null);
        this.p3 = o54Var;
        this.h3 = new SparseArray();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = -1;
        f73 f73Var = f73.f;
    }

    public final long G1() {
        o54 o54Var = this.p3;
        return Math.max(400L, Math.min(45, o54Var.u2 - o54Var.t2) * 35) + Math.max(600L, Math.min(55, o54Var.u2 - o54Var.t2) * 40) + 150;
    }

    public final void H1(View view) {
        if (this.n3 != null) {
            int i = 0;
            while (i < this.n3.size()) {
                a44 a44Var = (a44) this.n3.valueAt(i);
                if (a44Var.d == view) {
                    this.n3.removeAt(i);
                    i--;
                    if (a44Var.d.getBackground() instanceof RippleDrawable) {
                        a44Var.d.getBackground().setState(new int[0]);
                    }
                    a44Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    public final void I1() {
        o54 o54Var = this.p3;
        int i = o54Var.c;
        b44 b44Var = o54Var.Q;
        bn[] bnVarArr = new bn[b44Var.getChildCount()];
        for (int i2 = 0; i2 < b44Var.getChildCount(); i2++) {
            View childAt = b44Var.getChildAt(i2);
            if (childAt instanceof x44) {
                bnVarArr[i2] = ((x44) childAt).getSpan();
            }
        }
        o54Var.e2 = bn.update(i, this, bnVarArr, (LongSparseArray<qm>) o54Var.e2);
    }

    @Override // dg9
    public final void P0(Canvas canvas, RectF rectF, long j) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        boolean z;
        Canvas canvas2 = canvas;
        o54 o54Var = this.p3;
        b44 b44Var = o54Var.Q;
        super.P0(canvas, rectF, j);
        canvas2.save();
        canvas.clipRect(rectF);
        if (this.m3 != getChildCount()) {
            I1();
            this.m3 = getChildCount();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sparseArray = this.h3;
            int size = sparseArray.size();
            arrayList = this.k3;
            if (i3 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i3);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i3++;
        }
        sparseArray.clear();
        int i4 = 1;
        boolean z2 = o54Var.v2 > 0 && SystemClock.elapsedRealtime() - o54Var.v2 < G1() && o54Var.s2 != null && o54Var.t2 >= 0;
        float f = 0.0f;
        if (o54Var.e2 != null && b44Var != null) {
            int i5 = 0;
            while (i5 < b44Var.getChildCount()) {
                View childAt = b44Var.getChildAt(i5);
                if (childAt instanceof x44) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) io4.l(i4, arrayList) : new ArrayList();
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((x44) childAt);
                }
                if (z2 && childAt != null && RecyclerView.T(childAt) == o54Var.t2 - i4) {
                    z = z2;
                    float interpolation = f73.g.getInterpolation(m4f.a((SystemClock.elapsedRealtime() - o54Var.v2) / 140.0f, f, 1.0f));
                    if (interpolation >= 1.0f || (Build.VERSION.SDK_INT >= 30 && canvas2.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        i = i5;
                    } else {
                        float f2 = 1.0f - interpolation;
                        i = i5;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f2), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f3 = (f2 * 0.5f) + 0.5f;
                        canvas2.scale(f3, f3, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        o54Var.s2.draw(canvas2);
                        canvas2.restore();
                    }
                } else {
                    i = i5;
                    z = z2;
                }
                i5 = i + 1;
                z2 = z;
                f = 0.0f;
                i4 = 1;
            }
        }
        ArrayList arrayList5 = this.j3;
        arrayList5.clear();
        ArrayList arrayList6 = this.i3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        long currentTimeMillis = System.currentTimeMillis();
        int i6 = 0;
        while (true) {
            int size2 = sparseArray.size();
            z34 z34Var = null;
            arrayList2 = this.l3;
            if (i6 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i6);
            x44 x44Var = (x44) arrayList7.get(i2);
            int i7 = x44Var.a;
            int i8 = i2;
            while (true) {
                if (i8 >= arrayList5.size()) {
                    break;
                }
                if (((z34) arrayList5.get(i8)).N == i7) {
                    z34Var = (z34) arrayList5.get(i8);
                    arrayList5.remove(i8);
                    break;
                }
                i8++;
            }
            if (z34Var == null) {
                z34Var = !arrayList2.isEmpty() ? (z34) io4.l(1, arrayList2) : new z34(this);
                z34Var.N = i7;
                z34Var.e();
            }
            arrayList6.add(z34Var);
            z34Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(x44Var.getLeft(), x44Var.getY() + x44Var.getPaddingTop());
            z34Var.O = x44Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (x44Var.getLeft() << 1);
            int measuredHeight = x44Var.getMeasuredHeight() - x44Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0 && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(0.0f, 0.0f, measuredWidth, measuredHeight))) {
                z34Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i6++;
            canvas2 = canvas;
            i2 = 0;
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((z34) arrayList5.get(i9));
                ((z34) arrayList5.get(i9)).P = null;
                ((z34) arrayList5.get(i9)).k();
            } else {
                ((z34) arrayList5.get(i9)).f();
            }
        }
        arrayList5.clear();
        canvas.restore();
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        super.dispatchDraw(canvas);
        o54 o54Var = this.p3;
        b44 b44Var = o54Var.Q;
        o54Var.n2.g();
        if (this.m3 != getChildCount()) {
            I1();
            this.m3 = getChildCount();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            sparseArray = this.h3;
            int size = sparseArray.size();
            arrayList = this.k3;
            if (i2 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i2);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i2++;
        }
        sparseArray.clear();
        boolean z = o54Var.v2 > 0 && SystemClock.elapsedRealtime() - o54Var.v2 < G1() && o54Var.s2 != null && o54Var.t2 >= 0;
        if (o54Var.e2 != null && b44Var != null) {
            for (int i3 = 0; i3 < b44Var.getChildCount(); i3++) {
                View childAt = b44Var.getChildAt(i3);
                if (childAt instanceof x44) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) io4.l(1, arrayList) : new ArrayList();
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((x44) childAt);
                }
                if (z && childAt != null && RecyclerView.T(childAt) == o54Var.t2 - 1) {
                    float interpolation = f73.g.getInterpolation(m4f.a((SystemClock.elapsedRealtime() - o54Var.v2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        o54Var.s2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        Canvas canvas2 = canvas;
        ArrayList arrayList5 = this.j3;
        arrayList5.clear();
        ArrayList arrayList6 = this.i3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        while (true) {
            int size2 = sparseArray.size();
            z34 z34Var = null;
            arrayList2 = this.l3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            x44 x44Var = (x44) arrayList7.get(i);
            int i5 = x44Var.a;
            int i6 = i;
            while (true) {
                if (i6 >= arrayList5.size()) {
                    break;
                }
                if (((z34) arrayList5.get(i6)).N == i5) {
                    z34Var = (z34) arrayList5.get(i6);
                    arrayList5.remove(i6);
                    break;
                }
                i6++;
            }
            if (z34Var == null) {
                z34Var = !arrayList2.isEmpty() ? (z34) io4.l(1, arrayList2) : new z34(this);
                z34Var.N = i5;
                z34Var.e();
            }
            arrayList6.add(z34Var);
            z34Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(x44Var.getLeft(), x44Var.getY() + x44Var.getPaddingTop());
            z34Var.O = x44Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (x44Var.getLeft() << 1);
            int measuredHeight = x44Var.getMeasuredHeight() - x44Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0) {
                z34Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i4++;
            canvas2 = canvas;
            i = 0;
        }
        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((z34) arrayList5.get(i7));
                ((z34) arrayList5.get(i7)).P = null;
                ((z34) arrayList5.get(i7)).k();
            } else {
                ((z34) arrayList5.get(i7)).f();
            }
        }
        arrayList5.clear();
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = motionEvent.getActionMasked() == 5 || motionEvent.getActionMasked() == 0;
        boolean z2 = motionEvent.getActionMasked() == 6 || motionEvent.getActionMasked() == 1;
        boolean z3 = motionEvent.getActionMasked() == 3;
        if (z || z2 || z3) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (this.n3 == null) {
                this.n3 = new SparseArray();
            }
            float x = motionEvent.getX(actionIndex);
            float y = motionEvent.getY(actionIndex);
            View G = G(x, y);
            if (!z) {
                a44 a44Var = (a44) this.n3.get(pointerId);
                this.n3.remove(pointerId);
                if (G != null && a44Var != null) {
                    if (Math.sqrt(Math.pow(y - a44Var.b, 2.0d) + Math.pow(x - a44Var.a, 2.0d)) < bm.e * 3.0f && !z3) {
                        o54 o54Var = this.p3;
                        if (!o54Var.C1.isShowing() || SystemClock.elapsedRealtime() - a44Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = a44Var.d;
                            int T = RecyclerView.T(view);
                            try {
                                if (view instanceof x44) {
                                    o54Var.H((x44) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof e44) {
                                    o54Var.S.E(T, (e44) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (a44Var != null && (a44Var.d.getBackground() instanceof RippleDrawable)) {
                    a44Var.d.getBackground().setState(new int[0]);
                }
                if (a44Var != null) {
                    a44Var.d.setPressed(false);
                }
            } else if (G != null) {
                a44 a44Var2 = new a44();
                a44Var2.a = x;
                a44Var2.b = y;
                a44Var2.c = SystemClock.elapsedRealtime();
                a44Var2.d = G;
                if (G.getBackground() instanceof RippleDrawable) {
                    G.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                }
                a44Var2.d.setPressed(true);
                this.n3.put(pointerId, a44Var2);
                H0();
            }
        }
        return super.dispatchTouchEvent(motionEvent) || (!z3 && this.n3.size() > 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            o54 o54Var = this.p3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                o54Var.M(true);
            }
            if (canScrollVertically(1)) {
                return;
            }
            o54Var.o(1, bm.M(36.0f));
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        I1();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        bn.release(this, (LongSparseArray<qm>) this.p3.e2);
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.i3;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((z34) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.l3;
            if (i >= arrayList2.size()) {
                arrayList2.addAll(arrayList);
                arrayList.clear();
                return;
            } else {
                ((z34) arrayList2.get(i)).f();
                i++;
            }
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o54 o54Var = this.p3;
        if (o54Var.f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent) || iz2.e().h(motionEvent, this, o54Var.h2, this.o2);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o54 o54Var = this.p3;
        if (o54Var.e0 && o54Var.d0) {
            this.g3 = true;
            o54Var.R.g1(0, 0);
            o54Var.d0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        o54Var.h(true);
        I1();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3 = true;
        int size = View.MeasureSpec.getSize(i);
        o54 o54Var = this.p3;
        p34 p34Var = o54Var.R;
        int i3 = p34Var.J;
        p34Var.x1(Math.max(1, size / bm.M(bm.R1() ? 60.0f : 45.0f)));
        this.g3 = false;
        super.onMeasure(i, i2);
        if (i3 != p34Var.J) {
            o54Var.S.F(false);
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o54 o54Var = this.p3;
        int[] iArr = o54Var.E1;
        c04 c04Var = o54Var.C1;
        if (o54Var.S1 != null && c04Var != null) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (c04Var != null && c04Var.isShowing() && !c04Var.d) {
                    c04Var.dismiss();
                    int i = c04Var.c.n[0];
                    String str = (i < 1 || i > 5) ? null : (String) zt2.a.get(i - 1);
                    String str2 = (String) o54Var.S1.getTag();
                    if (o54Var.S1.c) {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        x44 x44Var = o54Var.S1;
                        if (str != null) {
                            o54Var.H(x44Var, o54.c(replace, str));
                        } else {
                            o54Var.H(x44Var, replace);
                        }
                    } else {
                        if (str != null) {
                            qy3.j.put(str2, str);
                            str2 = o54.c(str2, str);
                        } else {
                            qy3.j.remove(str2);
                        }
                        o54Var.S1.a(qy3.f(str2), o54Var.S1.c);
                        o54Var.H(o54Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        qy3.r();
                    }
                }
                if (c04Var == null || !c04Var.d) {
                    o54Var.S1 = null;
                }
                o54Var.V1 = -10000.0f;
                o54Var.W1 = -10000.0f;
            } else if (motionEvent.getAction() == 2) {
                float f = o54Var.V1;
                if (f != -10000.0f) {
                    if (Math.abs(f - motionEvent.getX()) > bm.c1(true, 0.2f) || Math.abs(o54Var.W1 - motionEvent.getY()) > bm.c1(false, 0.2f)) {
                        o54Var.V1 = -10000.0f;
                        o54Var.W1 = -10000.0f;
                    }
                }
                getLocationOnScreen(iArr);
                float x = motionEvent.getX() + iArr[0];
                c04Var.c.getLocationOnScreen(iArr);
                int M = (int) (x - (bm.M(3.0f) + iArr[0]));
                boolean z = c04Var.d;
                b04 b04Var = c04Var.c;
                if (!z) {
                    int max = Math.max(0, Math.min(5, M / (bm.M(4.0f) + c04Var.e)));
                    if (b04Var.n[0] != max) {
                        bm.Z3(b04Var);
                        int[] iArr2 = b04Var.n;
                        if (iArr2[0] != max) {
                            iArr2[0] = max;
                            b04Var.invalidate();
                        }
                    }
                }
            }
            if (c04Var == null || !c04Var.d || c04Var.isShowing()) {
                return true;
            }
        }
        o54Var.T1 = motionEvent.getX();
        o54Var.U1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
