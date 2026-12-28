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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h44 extends kf9 {
    public boolean i3;
    public SparseArray j3;
    public final OvershootInterpolator k3;
    private Path l3;
    public final /* synthetic */ t54 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h44(t54 t54Var, Context context) {
        super(context, null);
        this.m3 = t54Var;
        this.k3 = new OvershootInterpolator(3.0f);
        h63 h63Var = h63.f;
    }

    public final long I1() {
        t54 t54Var = this.m3;
        return Math.max(400L, Math.min(45, t54Var.w2 - t54Var.v2) * 35) + Math.max(600L, Math.min(55, t54Var.w2 - t54Var.v2) * 40) + 150;
    }

    public final void J1(View view) {
        if (this.j3 != null) {
            int i = 0;
            while (i < this.j3.size()) {
                g44 g44Var = (g44) this.j3.valueAt(i);
                if (g44Var.d == view) {
                    this.j3.removeAt(i);
                    i--;
                    if (g44Var.d.getBackground() instanceof RippleDrawable) {
                        g44Var.d.getBackground().setState(new int[0]);
                    }
                    g44Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    @Override // kf9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        Canvas canvas2;
        super.Q0(canvas, rectF, j);
        canvas.save();
        canvas.clipRect(rectF);
        t54 t54Var = this.m3;
        if (t54Var.x2 > 0 && SystemClock.elapsedRealtime() - t54Var.x2 < I1() && t54Var.u2 != null && t54Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                if (RecyclerView.U(getChildAt(i)) == t54Var.v2 - 1) {
                    float interpolation = h63.g.getInterpolation(trh.a((SystemClock.elapsedRealtime() - t54Var.x2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(r15.getLeft(), r15.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, r15.getWidth() / 2.0f, r15.getHeight() / 2.0f);
                        t54Var.u2.draw(canvas2);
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

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        t54 t54Var = this.m3;
        t54Var.p2.g();
        boolean z = t54Var.x2 > 0 && SystemClock.elapsedRealtime() - t54Var.x2 < I1();
        if (z && t54Var.u2 != null && t54Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == t54Var.v2 - 1) {
                    float interpolation = h63.g.getInterpolation(trh.a((SystemClock.elapsedRealtime() - t54Var.x2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(r12.getLeft(), r12.getTop(), r12.getRight(), r12.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(r12.getLeft(), r12.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, r12.getWidth() / 2.0f, r12.getHeight() / 2.0f);
                        t54Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof d54) {
                    childAt.invalidate();
                }
            }
            invalidate();
        }
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = motionEvent.getActionMasked() == 5 || motionEvent.getActionMasked() == 0;
        boolean z2 = motionEvent.getActionMasked() == 6 || motionEvent.getActionMasked() == 1;
        boolean z3 = motionEvent.getActionMasked() == 3;
        if (z || z2 || z3) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (this.j3 == null) {
                this.j3 = new SparseArray();
            }
            float x = motionEvent.getX(actionIndex);
            float y = motionEvent.getY(actionIndex);
            View H = H(x, y);
            if (!z) {
                g44 g44Var = (g44) this.j3.get(pointerId);
                this.j3.remove(pointerId);
                if (H != null && g44Var != null) {
                    if (Math.sqrt(Math.pow(y - g44Var.b, 2.0d) + Math.pow(x - g44Var.a, 2.0d)) < nm.e * 3.0f && !z3) {
                        t54 t54Var = this.m3;
                        if (!t54Var.F1.isShowing() || SystemClock.elapsedRealtime() - g44Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = g44Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof d54) {
                                    t54Var.F((d54) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof k44) {
                                    t54Var.V.E(U, (k44) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (g44Var != null && (g44Var.d.getBackground() instanceof RippleDrawable)) {
                    g44Var.d.getBackground().setState(new int[0]);
                }
                if (g44Var != null) {
                    g44Var.d.setPressed(false);
                }
            } else if (H != null) {
                g44 g44Var2 = new g44();
                g44Var2.a = x;
                g44Var2.b = y;
                g44Var2.c = SystemClock.elapsedRealtime();
                g44Var2.d = H;
                if (H.getBackground() instanceof RippleDrawable) {
                    H.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                }
                g44Var2.d.setPressed(true);
                this.j3.put(pointerId, g44Var2);
                I0();
            }
        }
        return super.dispatchTouchEvent(motionEvent) || (!z3 && this.j3.size() > 0);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t54 t54Var = this.m3;
        if (t54Var.f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent) || my2.e().h(motionEvent, this, t54Var.j2, this.r2);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        t54 t54Var = this.m3;
        if (t54Var.h0 && t54Var.g0) {
            this.i3 = true;
            t54Var.U.g1(0, 0);
            t54Var.g0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        t54Var.h(true);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.i3 = true;
        int size = View.MeasureSpec.getSize(i);
        t54 t54Var = this.m3;
        m34 m34Var = t54Var.U;
        int i3 = m34Var.J;
        m34Var.x1(Math.max(1, size / nm.M(nm.S1() ? 60.0f : 45.0f)));
        this.i3 = false;
        super.onMeasure(i, i2);
        if (i3 != m34Var.J) {
            t54Var.V.F(false);
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t54 t54Var = this.m3;
        int[] iArr = t54Var.H1;
        x04 x04Var = t54Var.F1;
        if (t54Var.V1 != null && x04Var != null) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (x04Var != null && x04Var.isShowing() && !x04Var.d) {
                    x04Var.dismiss();
                    int i = x04Var.c.n[0];
                    String str = (i < 1 || i > 5) ? null : (String) lt2.a.get(i - 1);
                    String str2 = (String) t54Var.V1.getTag();
                    if (t54Var.V1.b) {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        d54 d54Var = t54Var.V1;
                        if (str != null) {
                            t54Var.F(d54Var, t54.b(replace, str));
                        } else {
                            t54Var.F(d54Var, replace);
                        }
                    } else {
                        if (str != null) {
                            nz3.j.put(str2, str);
                            str2 = t54.b(str2, str);
                        } else {
                            nz3.j.remove(str2);
                        }
                        t54Var.V1.a(nz3.f(str2), t54Var.V1.b);
                        t54Var.F(t54Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        nz3.r();
                    }
                }
                if (x04Var == null || !x04Var.d) {
                    t54Var.V1 = null;
                }
                t54Var.Y1 = -10000.0f;
                t54Var.Z1 = -10000.0f;
            } else if (motionEvent.getAction() == 2) {
                float f = t54Var.Y1;
                if (f != -10000.0f) {
                    if (Math.abs(f - motionEvent.getX()) > nm.d1(true, 0.2f) || Math.abs(t54Var.Z1 - motionEvent.getY()) > nm.d1(false, 0.2f)) {
                        t54Var.Y1 = -10000.0f;
                        t54Var.Z1 = -10000.0f;
                    }
                }
                getLocationOnScreen(iArr);
                float x = motionEvent.getX() + iArr[0];
                x04Var.c.getLocationOnScreen(iArr);
                int M = (int) (x - (nm.M(3.0f) + iArr[0]));
                boolean z = x04Var.d;
                w04 w04Var = x04Var.c;
                if (!z) {
                    int max = Math.max(0, Math.min(5, M / (nm.M(4.0f) + x04Var.e)));
                    if (w04Var.n[0] != max) {
                        nm.c4(w04Var);
                        int[] iArr2 = w04Var.n;
                        if (iArr2[0] != max) {
                            iArr2[0] = max;
                            w04Var.invalidate();
                        }
                    }
                }
            }
            if (x04Var == null || !x04Var.d || x04Var.isShowing()) {
                return true;
            }
        }
        t54Var.W1 = motionEvent.getX();
        t54Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            t54 t54Var = this.m3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                t54Var.L(true);
            }
            if (canScrollVertically(1)) {
                return;
            }
            t54Var.o(1, nm.M(36.0f));
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
