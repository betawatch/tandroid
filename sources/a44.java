// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a44 extends bi9 {
    public boolean f3;
    public SparseArray g3;
    public final OvershootInterpolator h3;
    private Path i3;
    public final /* synthetic */ n54 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a44(n54 n54Var, Context context) {
        super(context, null);
        this.j3 = n54Var;
        this.h3 = new OvershootInterpolator(3.0f);
        a73 a73Var = a73.f;
    }

    public final long H1() {
        n54 n54Var = this.j3;
        return Math.max(400L, Math.min(45, n54Var.t2 - n54Var.s2) * 35) + Math.max(600L, Math.min(55, n54Var.t2 - n54Var.s2) * 40) + 150;
    }

    public final void I1(View view) {
        if (this.g3 != null) {
            int i = 0;
            while (i < this.g3.size()) {
                z34 z34Var = (z34) this.g3.valueAt(i);
                if (z34Var.d == view) {
                    this.g3.removeAt(i);
                    i--;
                    if (z34Var.d.getBackground() instanceof RippleDrawable) {
                        z34Var.d.getBackground().setState(new int[0]);
                    }
                    z34Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    @Override // bi9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        Canvas canvas2;
        super.Q0(canvas, rectF, j);
        canvas.save();
        canvas.clipRect(rectF);
        n54 n54Var = this.j3;
        if (n54Var.u2 > 0 && SystemClock.elapsedRealtime() - n54Var.u2 < H1() && n54Var.r2 != null && n54Var.s2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                if (RecyclerView.U(getChildAt(i)) == n54Var.s2 - 1) {
                    float interpolation = a73.g.getInterpolation(u7f.a((SystemClock.elapsedRealtime() - n54Var.u2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(r15.getLeft(), r15.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, r15.getWidth() / 2.0f, r15.getHeight() / 2.0f);
                        n54Var.r2.draw(canvas2);
                        canvas2.restore();
                        i++;
                        canvas = canvas2;
                    }
                }
                canvas2 = canvas;
                i++;
                canvas = canvas2;
            }
        }
        canvas.restore();
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        n54 n54Var = this.j3;
        n54Var.m2.g();
        boolean z = n54Var.u2 > 0 && SystemClock.elapsedRealtime() - n54Var.u2 < H1();
        if (z && n54Var.r2 != null && n54Var.s2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == n54Var.s2 - 1) {
                    float interpolation = a73.g.getInterpolation(u7f.a((SystemClock.elapsedRealtime() - n54Var.u2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(r12.getLeft(), r12.getTop(), r12.getRight(), r12.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(r12.getLeft(), r12.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, r12.getWidth() / 2.0f, r12.getHeight() / 2.0f);
                        n54Var.r2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof w44) {
                    childAt.invalidate();
                }
            }
            invalidate();
        }
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = motionEvent.getActionMasked() == 5 || motionEvent.getActionMasked() == 0;
        boolean z2 = motionEvent.getActionMasked() == 6 || motionEvent.getActionMasked() == 1;
        boolean z3 = motionEvent.getActionMasked() == 3;
        if (z || z2 || z3) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (this.g3 == null) {
                this.g3 = new SparseArray();
            }
            float x = motionEvent.getX(actionIndex);
            float y = motionEvent.getY(actionIndex);
            View H = H(x, y);
            if (!z) {
                z34 z34Var = (z34) this.g3.get(pointerId);
                this.g3.remove(pointerId);
                if (H != null && z34Var != null) {
                    if (Math.sqrt(Math.pow(y - z34Var.b, 2.0d) + Math.pow(x - z34Var.a, 2.0d)) < bm.e * 3.0f && !z3) {
                        n54 n54Var = this.j3;
                        if (!n54Var.C1.isShowing() || SystemClock.elapsedRealtime() - z34Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = z34Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof w44) {
                                    n54Var.G((w44) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof d44) {
                                    n54Var.S.E(U, (d44) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (z34Var != null && (z34Var.d.getBackground() instanceof RippleDrawable)) {
                    z34Var.d.getBackground().setState(new int[0]);
                }
                if (z34Var != null) {
                    z34Var.d.setPressed(false);
                }
            } else if (H != null) {
                z34 z34Var2 = new z34();
                z34Var2.a = x;
                z34Var2.b = y;
                z34Var2.c = SystemClock.elapsedRealtime();
                z34Var2.d = H;
                if (H.getBackground() instanceof RippleDrawable) {
                    H.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                }
                z34Var2.d.setPressed(true);
                this.g3.put(pointerId, z34Var2);
                I0();
            }
        }
        return super.dispatchTouchEvent(motionEvent) || (!z3 && this.g3.size() > 0);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n54 n54Var = this.j3;
        if (n54Var.f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent) || fz2.e().h(motionEvent, this, n54Var.g2, this.o2);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n54 n54Var = this.j3;
        if (n54Var.e0 && n54Var.d0) {
            this.f3 = true;
            n54Var.R.g1(0, 0);
            n54Var.d0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n54Var.h(true);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.f3 = true;
        int size = View.MeasureSpec.getSize(i);
        n54 n54Var = this.j3;
        p34 p34Var = n54Var.R;
        int i3 = p34Var.J;
        p34Var.x1(Math.max(1, size / bm.M(bm.S1() ? 60.0f : 45.0f)));
        this.f3 = false;
        super.onMeasure(i, i2);
        if (i3 != p34Var.J) {
            n54Var.S.F(false);
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        n54 n54Var = this.j3;
        int[] iArr = n54Var.E1;
        d04 d04Var = n54Var.C1;
        if (n54Var.S1 != null && d04Var != null) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (d04Var != null && d04Var.isShowing() && !d04Var.d) {
                    d04Var.dismiss();
                    int i = d04Var.c.n[0];
                    String str = (i < 1 || i > 5) ? null : (String) xt2.a.get(i - 1);
                    String str2 = (String) n54Var.S1.getTag();
                    if (n54Var.S1.b) {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        w44 w44Var = n54Var.S1;
                        if (str != null) {
                            n54Var.G(w44Var, n54.a(replace, str));
                        } else {
                            n54Var.G(w44Var, replace);
                        }
                    } else {
                        if (str != null) {
                            sy3.j.put(str2, str);
                            str2 = n54.a(str2, str);
                        } else {
                            sy3.j.remove(str2);
                        }
                        n54Var.S1.a(sy3.f(str2), n54Var.S1.b);
                        n54Var.G(n54Var.S1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        sy3.r();
                    }
                }
                if (d04Var == null || !d04Var.d) {
                    n54Var.S1 = null;
                }
                n54Var.V1 = -10000.0f;
                n54Var.W1 = -10000.0f;
            } else if (motionEvent.getAction() == 2) {
                float f = n54Var.V1;
                if (f != -10000.0f) {
                    if (Math.abs(f - motionEvent.getX()) > bm.d1(true, 0.2f) || Math.abs(n54Var.W1 - motionEvent.getY()) > bm.d1(false, 0.2f)) {
                        n54Var.V1 = -10000.0f;
                        n54Var.W1 = -10000.0f;
                    }
                }
                getLocationOnScreen(iArr);
                float x = motionEvent.getX() + iArr[0];
                d04Var.c.getLocationOnScreen(iArr);
                int M = (int) (x - (bm.M(3.0f) + iArr[0]));
                boolean z = d04Var.d;
                c04 c04Var = d04Var.c;
                if (!z) {
                    int max = Math.max(0, Math.min(5, M / (bm.M(4.0f) + d04Var.e)));
                    if (c04Var.n[0] != max) {
                        bm.b4(c04Var);
                        int[] iArr2 = c04Var.n;
                        if (iArr2[0] != max) {
                            iArr2[0] = max;
                            c04Var.invalidate();
                        }
                    }
                }
            }
            if (d04Var == null || !d04Var.d || d04Var.isShowing()) {
                return true;
            }
        }
        n54Var.T1 = motionEvent.getX();
        n54Var.U1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            n54 n54Var = this.j3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                n54Var.L(true);
            }
            if (canScrollVertically(1)) {
                return;
            }
            n54Var.o(1, bm.M(36.0f));
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
