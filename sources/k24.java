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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k24 extends tb9 {
    public boolean f3;
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public int l3;
    public SparseArray m3;
    private Path n3;
    public final /* synthetic */ x34 o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k24(x34 x34Var, Context context) {
        super(context, null);
        this.o3 = x34Var;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = -1;
        q53 q53Var = q53.f;
    }

    public final long F1() {
        x34 x34Var = this.o3;
        return Math.max(400L, Math.min(45, x34Var.u2 - x34Var.t2) * 35) + Math.max(600L, Math.min(55, x34Var.u2 - x34Var.t2) * 40) + 150;
    }

    public final void G1(View view) {
        if (this.m3 != null) {
            int i = 0;
            while (i < this.m3.size()) {
                j24 j24Var = (j24) this.m3.valueAt(i);
                if (j24Var.d == view) {
                    this.m3.removeAt(i);
                    i--;
                    if (j24Var.d.getBackground() instanceof RippleDrawable) {
                        j24Var.d.getBackground().setState(new int[0]);
                    }
                    j24Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    public final void H1() {
        x34 x34Var = this.o3;
        int i = x34Var.c;
        k24 k24Var = x34Var.Q;
        gm[] gmVarArr = new gm[k24Var.getChildCount()];
        for (int i2 = 0; i2 < k24Var.getChildCount(); i2++) {
            View childAt = k24Var.getChildAt(i2);
            if (childAt instanceof g34) {
                gmVarArr[i2] = ((g34) childAt).getSpan();
            }
        }
        x34Var.e2 = gm.update(i, this, gmVarArr, (LongSparseArray<vl>) x34Var.e2);
    }

    @Override // tb9
    public final void N0(Canvas canvas, RectF rectF, long j) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        boolean z;
        Canvas canvas2 = canvas;
        x34 x34Var = this.o3;
        k24 k24Var = x34Var.Q;
        super.N0(canvas, rectF, j);
        canvas2.save();
        canvas.clipRect(rectF);
        if (this.l3 != getChildCount()) {
            H1();
            this.l3 = getChildCount();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sparseArray = this.g3;
            int size = sparseArray.size();
            arrayList = this.j3;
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
        boolean z2 = x34Var.v2 > 0 && SystemClock.elapsedRealtime() - x34Var.v2 < F1() && x34Var.s2 != null && x34Var.t2 >= 0;
        float f = 0.0f;
        if (x34Var.e2 != null && k24Var != null) {
            int i5 = 0;
            while (i5 < k24Var.getChildCount()) {
                View childAt = k24Var.getChildAt(i5);
                if (childAt instanceof g34) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) of4.m(i4, arrayList) : new ArrayList();
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((g34) childAt);
                }
                if (z2 && childAt != null && RecyclerView.S(childAt) == x34Var.t2 - i4) {
                    z = z2;
                    float interpolation = q53.g.getInterpolation(aze.a((SystemClock.elapsedRealtime() - x34Var.v2) / 140.0f, f, 1.0f));
                    if (interpolation >= 1.0f || (Build.VERSION.SDK_INT >= 30 && canvas2.quickReject(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()))) {
                        i = i5;
                    } else {
                        float f2 = 1.0f - interpolation;
                        i = i5;
                        canvas2.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f2), 31);
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        float f3 = (f2 * 0.5f) + 0.5f;
                        canvas2.scale(f3, f3, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        x34Var.s2.draw(canvas2);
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
        ArrayList arrayList5 = this.i3;
        arrayList5.clear();
        ArrayList arrayList6 = this.h3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        long currentTimeMillis = System.currentTimeMillis();
        int i6 = 0;
        while (true) {
            int size2 = sparseArray.size();
            i24 i24Var = null;
            arrayList2 = this.k3;
            if (i6 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i6);
            g34 g34Var = (g34) arrayList7.get(i2);
            int i7 = g34Var.a;
            int i8 = i2;
            while (true) {
                if (i8 >= arrayList5.size()) {
                    break;
                }
                if (((i24) arrayList5.get(i8)).N == i7) {
                    i24Var = (i24) arrayList5.get(i8);
                    arrayList5.remove(i8);
                    break;
                }
                i8++;
            }
            if (i24Var == null) {
                i24Var = !arrayList2.isEmpty() ? (i24) of4.m(1, arrayList2) : new i24(this);
                i24Var.N = i7;
                i24Var.e();
            }
            arrayList6.add(i24Var);
            i24Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(g34Var.getLeft(), g34Var.getY() + g34Var.getPaddingTop());
            i24Var.O = g34Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (g34Var.getLeft() << 1);
            int measuredHeight = g34Var.getMeasuredHeight() - g34Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0 && (Build.VERSION.SDK_INT < 30 || !canvas2.quickReject(0.0f, 0.0f, measuredWidth, measuredHeight))) {
                i24Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i6++;
            canvas2 = canvas;
            i2 = 0;
        }
        for (int i9 = 0; i9 < arrayList5.size(); i9++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((i24) arrayList5.get(i9));
                ((i24) arrayList5.get(i9)).P = null;
                ((i24) arrayList5.get(i9)).k();
            } else {
                ((i24) arrayList5.get(i9)).f();
            }
        }
        arrayList5.clear();
        canvas.restore();
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        super.dispatchDraw(canvas);
        x34 x34Var = this.o3;
        k24 k24Var = x34Var.Q;
        x34Var.n2.g();
        if (this.l3 != getChildCount()) {
            H1();
            this.l3 = getChildCount();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            sparseArray = this.g3;
            int size = sparseArray.size();
            arrayList = this.j3;
            if (i2 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i2);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i2++;
        }
        sparseArray.clear();
        boolean z = x34Var.v2 > 0 && SystemClock.elapsedRealtime() - x34Var.v2 < F1() && x34Var.s2 != null && x34Var.t2 >= 0;
        if (x34Var.e2 != null && k24Var != null) {
            for (int i3 = 0; i3 < k24Var.getChildCount(); i3++) {
                View childAt = k24Var.getChildAt(i3);
                if (childAt instanceof g34) {
                    int top = childAt.getTop() + ((int) childAt.getTranslationY());
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(top);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) of4.m(1, arrayList) : new ArrayList();
                        sparseArray.put(top, arrayList4);
                    }
                    arrayList4.add((g34) childAt);
                }
                if (z && childAt != null && RecyclerView.S(childAt) == x34Var.t2 - 1) {
                    float interpolation = q53.g.getInterpolation(aze.a((SystemClock.elapsedRealtime() - x34Var.v2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                        x34Var.s2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        Canvas canvas2 = canvas;
        ArrayList arrayList5 = this.i3;
        arrayList5.clear();
        ArrayList arrayList6 = this.h3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        while (true) {
            int size2 = sparseArray.size();
            i24 i24Var = null;
            arrayList2 = this.k3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            g34 g34Var = (g34) arrayList7.get(i);
            int i5 = g34Var.a;
            int i6 = i;
            while (true) {
                if (i6 >= arrayList5.size()) {
                    break;
                }
                if (((i24) arrayList5.get(i6)).N == i5) {
                    i24Var = (i24) arrayList5.get(i6);
                    arrayList5.remove(i6);
                    break;
                }
                i6++;
            }
            if (i24Var == null) {
                i24Var = !arrayList2.isEmpty() ? (i24) of4.m(1, arrayList2) : new i24(this);
                i24Var.N = i5;
                i24Var.e();
            }
            arrayList6.add(i24Var);
            i24Var.P = arrayList7;
            canvas2.save();
            canvas2.translate(g34Var.getLeft(), g34Var.getY() + g34Var.getPaddingTop());
            i24Var.O = g34Var.getLeft();
            int measuredWidth = getMeasuredWidth() - (g34Var.getLeft() << 1);
            int measuredHeight = g34Var.getMeasuredHeight() - g34Var.getPaddingBottom();
            if (measuredWidth > 0 && measuredHeight > 0) {
                i24Var.a(canvas2, currentTimeMillis, measuredWidth, measuredHeight, 1.0f);
            }
            canvas.restore();
            invalidate();
            i4++;
            canvas2 = canvas;
            i = 0;
        }
        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((i24) arrayList5.get(i7));
                ((i24) arrayList5.get(i7)).P = null;
                ((i24) arrayList5.get(i7)).k();
            } else {
                ((i24) arrayList5.get(i7)).f();
            }
        }
        arrayList5.clear();
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = motionEvent.getActionMasked() == 5 || motionEvent.getActionMasked() == 0;
        boolean z2 = motionEvent.getActionMasked() == 6 || motionEvent.getActionMasked() == 1;
        boolean z3 = motionEvent.getActionMasked() == 3;
        if (z || z2 || z3) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (this.m3 == null) {
                this.m3 = new SparseArray();
            }
            float x = motionEvent.getX(actionIndex);
            float y = motionEvent.getY(actionIndex);
            View F = F(x, y);
            if (!z) {
                j24 j24Var = (j24) this.m3.get(pointerId);
                this.m3.remove(pointerId);
                if (F != null && j24Var != null) {
                    if (Math.sqrt(Math.pow(y - j24Var.b, 2.0d) + Math.pow(x - j24Var.a, 2.0d)) < gl.e * 3.0f && !z3) {
                        x34 x34Var = this.o3;
                        if (!x34Var.C1.isShowing() || SystemClock.elapsedRealtime() - j24Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = j24Var.d;
                            int S = RecyclerView.S(view);
                            try {
                                if (view instanceof g34) {
                                    x34Var.H((g34) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof n24) {
                                    x34Var.S.E(S, (n24) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (j24Var != null && (j24Var.d.getBackground() instanceof RippleDrawable)) {
                    j24Var.d.getBackground().setState(new int[0]);
                }
                if (j24Var != null) {
                    j24Var.d.setPressed(false);
                }
            } else if (F != null) {
                j24 j24Var2 = new j24();
                j24Var2.a = x;
                j24Var2.b = y;
                j24Var2.c = SystemClock.elapsedRealtime();
                j24Var2.d = F;
                if (F.getBackground() instanceof RippleDrawable) {
                    F.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                }
                j24Var2.d.setPressed(true);
                this.m3.put(pointerId, j24Var2);
                G0();
            }
        }
        return super.dispatchTouchEvent(motionEvent) || (!z3 && this.m3.size() > 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            x34 x34Var = this.o3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                x34Var.M(true);
            }
            if (canScrollVertically(1)) {
                return;
            }
            x34Var.o(1, gl.M(36.0f));
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        H1();
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        gm.release(this, (LongSparseArray<vl>) this.o3.e2);
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayList = this.h3;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((i24) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.k3;
            if (i >= arrayList2.size()) {
                arrayList2.addAll(arrayList);
                arrayList.clear();
                return;
            } else {
                ((i24) arrayList2.get(i)).f();
                i++;
            }
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x34 x34Var = this.o3;
        if (x34Var.f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent) || vx2.e().h(motionEvent, this, x34Var.h2, this.o2);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x34 x34Var = this.o3;
        if (x34Var.e0 && x34Var.d0) {
            this.f3 = true;
            x34Var.R.g1(0, 0);
            x34Var.d0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        x34Var.h(true);
        H1();
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.f3 = true;
        int size = View.MeasureSpec.getSize(i);
        x34 x34Var = this.o3;
        y14 y14Var = x34Var.R;
        int i3 = y14Var.J;
        y14Var.x1(Math.max(1, size / gl.M(gl.P1() ? 60.0f : 45.0f)));
        this.f3 = false;
        super.onMeasure(i, i2);
        if (i3 != y14Var.J) {
            x34Var.S.F(false);
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x34 x34Var = this.o3;
        int[] iArr = x34Var.E1;
        ly3 ly3Var = x34Var.C1;
        if (x34Var.S1 != null && ly3Var != null) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (ly3Var != null && ly3Var.isShowing() && !ly3Var.d) {
                    ly3Var.dismiss();
                    int i = ly3Var.c.n[0];
                    String str = (i < 1 || i > 5) ? null : (String) ms2.a.get(i - 1);
                    String str2 = (String) x34Var.S1.getTag();
                    if (x34Var.S1.c) {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        g34 g34Var = x34Var.S1;
                        if (str != null) {
                            x34Var.H(g34Var, x34.c(replace, str));
                        } else {
                            x34Var.H(g34Var, replace);
                        }
                    } else {
                        if (str != null) {
                            zw3.j.put(str2, str);
                            str2 = x34.c(str2, str);
                        } else {
                            zw3.j.remove(str2);
                        }
                        x34Var.S1.a(zw3.f(str2), x34Var.S1.c);
                        x34Var.H(x34Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        zw3.q();
                    }
                }
                if (ly3Var == null || !ly3Var.d) {
                    x34Var.S1 = null;
                }
                x34Var.V1 = -10000.0f;
                x34Var.W1 = -10000.0f;
            } else if (motionEvent.getAction() == 2) {
                float f = x34Var.V1;
                if (f != -10000.0f) {
                    if (Math.abs(f - motionEvent.getX()) > gl.a1(true, 0.2f) || Math.abs(x34Var.W1 - motionEvent.getY()) > gl.a1(false, 0.2f)) {
                        x34Var.V1 = -10000.0f;
                        x34Var.W1 = -10000.0f;
                    }
                }
                getLocationOnScreen(iArr);
                float x = motionEvent.getX() + iArr[0];
                ly3Var.c.getLocationOnScreen(iArr);
                int M = (int) (x - (gl.M(3.0f) + iArr[0]));
                boolean z = ly3Var.d;
                ky3 ky3Var = ly3Var.c;
                if (!z) {
                    int max = Math.max(0, Math.min(5, M / (gl.M(4.0f) + ly3Var.e)));
                    if (ky3Var.n[0] != max) {
                        gl.X3(ky3Var);
                        int[] iArr2 = ky3Var.n;
                        if (iArr2[0] != max) {
                            iArr2[0] = max;
                            ky3Var.invalidate();
                        }
                    }
                }
            }
            if (ly3Var == null || !ly3Var.d || ly3Var.isShowing()) {
                return true;
            }
        }
        x34Var.T1 = motionEvent.getX();
        x34Var.U1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
