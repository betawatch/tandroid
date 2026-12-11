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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l34 extends ye9 {
    public boolean g3;
    public final SparseArray h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public int m3;
    public SparseArray n3;
    private Path o3;
    public final /* synthetic */ y44 p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l34(y44 y44Var, Context context) {
        super(context, null);
        this.p3 = y44Var;
        this.h3 = new SparseArray();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = -1;
        r63 r63Var = r63.f;
    }

    public final long G1() {
        y44 y44Var = this.p3;
        return Math.max(400L, Math.min(45, y44Var.u2 - y44Var.t2) * 35) + Math.max(600L, Math.min(55, y44Var.u2 - y44Var.t2) * 40) + 150;
    }

    public final void H1(View view) {
        if (this.n3 != null) {
            int i = 0;
            while (i < this.n3.size()) {
                k34 k34Var = (k34) this.n3.valueAt(i);
                if (k34Var.d == view) {
                    this.n3.removeAt(i);
                    i--;
                    if (k34Var.d.getBackground() instanceof RippleDrawable) {
                        k34Var.d.getBackground().setState(new int[0]);
                    }
                    k34Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    public final void I1() {
        y44 y44Var = this.p3;
        int i = y44Var.c;
        l34 l34Var = y44Var.Q;
        an[] anVarArr = new an[l34Var.getChildCount()];
        for (int i2 = 0; i2 < l34Var.getChildCount(); i2++) {
            View childAt = l34Var.getChildAt(i2);
            if (childAt instanceof h44) {
                anVarArr[i2] = ((h44) childAt).getSpan();
            }
        }
        y44Var.e2 = an.update(i, this, anVarArr, (LongSparseArray<pm>) y44Var.e2);
    }

    @Override // ye9
    public final void O0(Canvas canvas, RectF rectF, long j) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        boolean z;
        Canvas canvas2 = canvas;
        y44 y44Var = this.p3;
        l34 l34Var = y44Var.Q;
        super.O0(canvas, rectF, j);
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
        boolean z2 = y44Var.v2 > 0 && SystemClock.elapsedRealtime() - y44Var.v2 < G1() && y44Var.s2 != null && y44Var.t2 >= 0;
        float f = 0.0f;
        if (y44Var.e2 != null && l34Var != null) {
            int i5 = 0;
            while (i5 < l34Var.getChildCount()) {
                View childAt = l34Var.getChildAt(i5);
                if (childAt instanceof h44) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) ah4.l(i4, arrayList) : new ArrayList();
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((h44) childAt);
                }
                if (z2 && childAt != null && RecyclerView.S(childAt) == y44Var.t2 - i4) {
                    z = z2;
                    float interpolation = r63.g.getInterpolation(i2f.a((SystemClock.elapsedRealtime() - y44Var.v2) / 140.0f, f, 1.0f));
                    if (interpolation >= 1.0f || (Build.VERSION.SDK_INT >= 30 && canvas2.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        i = i5;
                    } else {
                        float f2 = 1.0f - interpolation;
                        i = i5;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f2), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f3 = (f2 * 0.5f) + 0.5f;
                        canvas2.scale(f3, f3, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        y44Var.s2.draw(canvas2);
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
            j34 j34Var = null;
            arrayList2 = this.l3;
            if (i6 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i6);
            h44 h44Var = (h44) arrayList7.get(i2);
            int i7 = h44Var.a;
            int i8 = i2;
            while (true) {
                if (i8 >= arrayList5.size()) {
                    break;
                }
                if (((j34) arrayList5.get(i8)).N == i7) {
                    j34Var = (j34) arrayList5.get(i8);
                    arrayList5.remove(i8);
                    break;
                }
                i8++;
            }
            if (j34Var == null) {
                j34Var = !arrayList2.isEmpty() ? (j34) ah4.l(1, arrayList2) : new j34(this);
                j34Var.N = i7;
                j34Var.e();
            }
            arrayList6.add(j34Var);
            j34Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(h44Var.getLeft(), h44Var.getY() + h44Var.getPaddingTop());
            j34Var.O = h44Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (h44Var.getLeft() << 1);
            int measuredHeight = h44Var.getMeasuredHeight() - h44Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0 && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(0.0f, 0.0f, measuredWidth, measuredHeight))) {
                j34Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i6++;
            canvas2 = canvas;
            i2 = 0;
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((j34) arrayList5.get(i9));
                ((j34) arrayList5.get(i9)).P = null;
                ((j34) arrayList5.get(i9)).k();
            } else {
                ((j34) arrayList5.get(i9)).f();
            }
        }
        arrayList5.clear();
        canvas.restore();
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        super.dispatchDraw(canvas);
        y44 y44Var = this.p3;
        l34 l34Var = y44Var.Q;
        y44Var.n2.g();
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
        boolean z = y44Var.v2 > 0 && SystemClock.elapsedRealtime() - y44Var.v2 < G1() && y44Var.s2 != null && y44Var.t2 >= 0;
        if (y44Var.e2 != null && l34Var != null) {
            for (int i3 = 0; i3 < l34Var.getChildCount(); i3++) {
                View childAt = l34Var.getChildAt(i3);
                if (childAt instanceof h44) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) ah4.l(1, arrayList) : new ArrayList();
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((h44) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == y44Var.t2 - 1) {
                    float interpolation = r63.g.getInterpolation(i2f.a((SystemClock.elapsedRealtime() - y44Var.v2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        y44Var.s2.draw(canvas);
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
            j34 j34Var = null;
            arrayList2 = this.l3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            h44 h44Var = (h44) arrayList7.get(i);
            int i5 = h44Var.a;
            int i6 = i;
            while (true) {
                if (i6 >= arrayList5.size()) {
                    break;
                }
                if (((j34) arrayList5.get(i6)).N == i5) {
                    j34Var = (j34) arrayList5.get(i6);
                    arrayList5.remove(i6);
                    break;
                }
                i6++;
            }
            if (j34Var == null) {
                j34Var = !arrayList2.isEmpty() ? (j34) ah4.l(1, arrayList2) : new j34(this);
                j34Var.N = i5;
                j34Var.e();
            }
            arrayList6.add(j34Var);
            j34Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(h44Var.getLeft(), h44Var.getY() + h44Var.getPaddingTop());
            j34Var.O = h44Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (h44Var.getLeft() << 1);
            int measuredHeight = h44Var.getMeasuredHeight() - h44Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0) {
                j34Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i4++;
            canvas2 = canvas;
            i = 0;
        }
        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((j34) arrayList5.get(i7));
                ((j34) arrayList5.get(i7)).P = null;
                ((j34) arrayList5.get(i7)).k();
            } else {
                ((j34) arrayList5.get(i7)).f();
            }
        }
        arrayList5.clear();
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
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
            View F = F(x, y);
            if (!z) {
                k34 k34Var = (k34) this.n3.get(pointerId);
                this.n3.remove(pointerId);
                if (F != null && k34Var != null) {
                    if (Math.sqrt(Math.pow(y - k34Var.b, 2.0d) + Math.pow(x - k34Var.a, 2.0d)) < am.e * 3.0f && !z3) {
                        y44 y44Var = this.p3;
                        if (!y44Var.C1.isShowing() || SystemClock.elapsedRealtime() - k34Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = k34Var.d;
                            int S = RecyclerView.S(view);
                            try {
                                if (view instanceof h44) {
                                    y44Var.G((h44) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof o34) {
                                    y44Var.S.E(S, (o34) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (k34Var != null && (k34Var.d.getBackground() instanceof RippleDrawable)) {
                    k34Var.d.getBackground().setState(new int[0]);
                }
                if (k34Var != null) {
                    k34Var.d.setPressed(false);
                }
            } else if (F != null) {
                k34 k34Var2 = new k34();
                k34Var2.a = x;
                k34Var2.b = y;
                k34Var2.c = SystemClock.elapsedRealtime();
                k34Var2.d = F;
                if (F.getBackground() instanceof RippleDrawable) {
                    F.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                }
                k34Var2.d.setPressed(true);
                this.n3.put(pointerId, k34Var2);
                G0();
            }
        }
        return super.dispatchTouchEvent(motionEvent) || (!z3 && this.n3.size() > 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            y44 y44Var = this.p3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                y44Var.M(true);
            }
            if (canScrollVertically(1)) {
                return;
            }
            y44Var.o(1, am.M(36.0f));
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        I1();
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        an.release(this, (LongSparseArray<pm>) this.p3.e2);
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.i3;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((j34) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.l3;
            if (i >= arrayList2.size()) {
                arrayList2.addAll(arrayList);
                arrayList.clear();
                return;
            } else {
                ((j34) arrayList2.get(i)).f();
                i++;
            }
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        y44 y44Var = this.p3;
        if (y44Var.f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent) || vy2.e().h(motionEvent, this, y44Var.h2, this.o2);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y44 y44Var = this.p3;
        if (y44Var.e0 && y44Var.d0) {
            this.g3 = true;
            y44Var.R.g1(0, 0);
            y44Var.d0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        y44Var.h(true);
        I1();
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.g3 = true;
        int size = View.MeasureSpec.getSize(i);
        y44 y44Var = this.p3;
        z24 z24Var = y44Var.R;
        int i3 = z24Var.J;
        z24Var.x1(Math.max(1, size / am.M(am.R1() ? 60.0f : 45.0f)));
        this.g3 = false;
        super.onMeasure(i, i2);
        if (i3 != z24Var.J) {
            y44Var.S.F(false);
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y44 y44Var = this.p3;
        int[] iArr = y44Var.E1;
        mz3 mz3Var = y44Var.C1;
        if (y44Var.S1 != null && mz3Var != null) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (mz3Var != null && mz3Var.isShowing() && !mz3Var.d) {
                    mz3Var.dismiss();
                    int i = mz3Var.c.n[0];
                    String str = (i < 1 || i > 5) ? null : (String) nt2.a.get(i - 1);
                    String str2 = (String) y44Var.S1.getTag();
                    if (y44Var.S1.c) {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        h44 h44Var = y44Var.S1;
                        if (str != null) {
                            y44Var.G(h44Var, y44.a(replace, str));
                        } else {
                            y44Var.G(h44Var, replace);
                        }
                    } else {
                        if (str != null) {
                            ay3.j.put(str2, str);
                            str2 = y44.a(str2, str);
                        } else {
                            ay3.j.remove(str2);
                        }
                        y44Var.S1.a(ay3.f(str2), y44Var.S1.c);
                        y44Var.G(y44Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        ay3.q();
                    }
                }
                if (mz3Var == null || !mz3Var.d) {
                    y44Var.S1 = null;
                }
                y44Var.V1 = -10000.0f;
                y44Var.W1 = -10000.0f;
            } else if (motionEvent.getAction() == 2) {
                float f = y44Var.V1;
                if (f != -10000.0f) {
                    if (Math.abs(f - motionEvent.getX()) > am.c1(true, 0.2f) || Math.abs(y44Var.W1 - motionEvent.getY()) > am.c1(false, 0.2f)) {
                        y44Var.V1 = -10000.0f;
                        y44Var.W1 = -10000.0f;
                    }
                }
                getLocationOnScreen(iArr);
                float x = motionEvent.getX() + iArr[0];
                mz3Var.c.getLocationOnScreen(iArr);
                int M = (int) (x - (am.M(3.0f) + iArr[0]));
                boolean z = mz3Var.d;
                lz3 lz3Var = mz3Var.c;
                if (!z) {
                    int max = Math.max(0, Math.min(5, M / (am.M(4.0f) + mz3Var.e)));
                    if (lz3Var.n[0] != max) {
                        am.Z3(lz3Var);
                        int[] iArr2 = lz3Var.n;
                        if (iArr2[0] != max) {
                            iArr2[0] = max;
                            lz3Var.invalidate();
                        }
                    }
                }
            }
            if (mz3Var == null || !mz3Var.d || mz3Var.isShowing()) {
                return true;
            }
        }
        y44Var.T1 = motionEvent.getX();
        y44Var.U1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
