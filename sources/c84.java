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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c84 extends uo9 {
    public boolean i3;
    public SparseArray j3;
    public final OvershootInterpolator k3;
    private Path l3;
    public final /* synthetic */ p94 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c84(p94 p94Var, Context context) {
        super(context, null);
        this.m3 = p94Var;
        this.k3 = new OvershootInterpolator(3.0f);
        m93 m93Var = m93.f;
    }

    public final long H1() {
        p94 p94Var = this.m3;
        return Math.max(400L, Math.min(45, p94Var.w2 - p94Var.v2) * 35) + Math.max(600L, Math.min(55, p94Var.w2 - p94Var.v2) * 40) + 150;
    }

    public final void I1(View view) {
        if (this.j3 != null) {
            int i = 0;
            while (i < this.j3.size()) {
                b84 b84Var = (b84) this.j3.valueAt(i);
                if (b84Var.d == view) {
                    this.j3.removeAt(i);
                    i--;
                    if (b84Var.d.getBackground() instanceof RippleDrawable) {
                        b84Var.d.getBackground().setState(new int[0]);
                    }
                    b84Var.d.setPressed(false);
                }
                i++;
            }
        }
    }

    @Override // uo9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        Canvas canvas2;
        super.Q0(canvas, rectF, j);
        canvas.save();
        canvas.clipRect(rectF);
        p94 p94Var = this.m3;
        if (p94Var.x2 > 0 && SystemClock.elapsedRealtime() - p94Var.x2 < H1() && p94Var.u2 != null && p94Var.v2 >= 0) {
            int i = 0;
            while (i < getChildCount()) {
                if (RecyclerView.U(getChildAt(i)) == p94Var.v2 - 1) {
                    float interpolation = m93.g.getInterpolation(qhf.a((SystemClock.elapsedRealtime() - p94Var.x2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f && (Build.VERSION.SDK_INT < 30 || !canvas.quickReject(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom()))) {
                        float f = 1.0f - interpolation;
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(r15.getLeft(), r15.getTop(), r15.getRight(), r15.getBottom(), (int) (255.0f * f), 31);
                        canvas2.translate(r15.getLeft(), r15.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas2.scale(f2, f2, r15.getWidth() / 2.0f, r15.getHeight() / 2.0f);
                        p94Var.u2.draw(canvas2);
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

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        p94 p94Var = this.m3;
        p94Var.p2.g();
        boolean z = p94Var.x2 > 0 && SystemClock.elapsedRealtime() - p94Var.x2 < H1();
        if (z && p94Var.u2 != null && p94Var.v2 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (RecyclerView.U(getChildAt(i)) == p94Var.v2 - 1) {
                    float interpolation = m93.g.getInterpolation(qhf.a((SystemClock.elapsedRealtime() - p94Var.x2) / 140.0f, 0.0f, 1.0f));
                    if (interpolation < 1.0f) {
                        float f = 1.0f - interpolation;
                        canvas.saveLayerAlpha(r12.getLeft(), r12.getTop(), r12.getRight(), r12.getBottom(), (int) (255.0f * f), 31);
                        canvas.translate(r12.getLeft(), r12.getTop());
                        float f2 = (f * 0.5f) + 0.5f;
                        canvas.scale(f2, f2, r12.getWidth() / 2.0f, r12.getHeight() / 2.0f);
                        p94Var.u2.draw(canvas);
                        canvas.restore();
                    }
                }
            }
        }
        if (z) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof y84) {
                    childAt.invalidate();
                }
            }
            invalidate();
        }
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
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
                b84 b84Var = (b84) this.j3.get(pointerId);
                this.j3.remove(pointerId);
                if (H != null && b84Var != null) {
                    if (Math.sqrt(Math.pow(y - b84Var.b, 2.0d) + Math.pow(x - b84Var.a, 2.0d)) < cn.e * 3.0f && !z3) {
                        p94 p94Var = this.m3;
                        if (!p94Var.F1.isShowing() || SystemClock.elapsedRealtime() - b84Var.c < ViewConfiguration.getLongPressTimeout()) {
                            View view = b84Var.d;
                            int U = RecyclerView.U(view);
                            try {
                                if (view instanceof y84) {
                                    p94Var.G((y84) view, null);
                                    performHapticFeedback(3, 1);
                                } else if (view instanceof f84) {
                                    p94Var.V.E(U, (f84) view);
                                    performHapticFeedback(3, 1);
                                } else {
                                    view.callOnClick();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                if (b84Var != null && (b84Var.d.getBackground() instanceof RippleDrawable)) {
                    b84Var.d.getBackground().setState(new int[0]);
                }
                if (b84Var != null) {
                    b84Var.d.setPressed(false);
                }
            } else if (H != null) {
                b84 b84Var2 = new b84();
                b84Var2.a = x;
                b84Var2.b = y;
                b84Var2.c = SystemClock.elapsedRealtime();
                b84Var2.d = H;
                if (H.getBackground() instanceof RippleDrawable) {
                    H.getBackground().setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
                }
                b84Var2.d.setPressed(true);
                this.j3.put(pointerId, b84Var2);
                I0();
            }
        }
        return super.dispatchTouchEvent(motionEvent) || (!z3 && this.j3.size() > 0);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        p94 p94Var = this.m3;
        if (p94Var.f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent) || p13.e().h(motionEvent, this, p94Var.j2, this.r2);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p94 p94Var = this.m3;
        if (p94Var.h0 && p94Var.g0) {
            this.i3 = true;
            p94Var.U.g1(0, 0);
            p94Var.g0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        p94Var.h(true);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.i3 = true;
        int size = View.MeasureSpec.getSize(i);
        p94 p94Var = this.m3;
        r74 r74Var = p94Var.U;
        int i3 = r74Var.J;
        r74Var.x1(Math.max(1, size / cn.M(cn.S1() ? 60.0f : 45.0f)));
        this.i3 = false;
        super.onMeasure(i, i2);
        if (i3 != r74Var.J) {
            p94Var.V.F(false);
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        p94 p94Var = this.m3;
        int[] iArr = p94Var.H1;
        f44 f44Var = p94Var.F1;
        if (p94Var.V1 != null && f44Var != null) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (f44Var != null && f44Var.isShowing() && !f44Var.d) {
                    f44Var.dismiss();
                    int i = f44Var.c.n[0];
                    String str = (i < 1 || i > 5) ? null : (String) iw2.a.get(i - 1);
                    String str2 = (String) p94Var.V1.getTag();
                    if (p94Var.V1.b) {
                        String replace = str2.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                        y84 y84Var = p94Var.V1;
                        if (str != null) {
                            p94Var.G(y84Var, p94.c(replace, str));
                        } else {
                            p94Var.G(y84Var, replace);
                        }
                    } else {
                        if (str != null) {
                            u24.j.put(str2, str);
                            str2 = p94.c(str2, str);
                        } else {
                            u24.j.remove(str2);
                        }
                        p94Var.V1.a(u24.f(str2), p94Var.V1.b);
                        p94Var.G(p94Var.V1, null);
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                        u24.r();
                    }
                }
                if (f44Var == null || !f44Var.d) {
                    p94Var.V1 = null;
                }
                p94Var.Y1 = -10000.0f;
                p94Var.Z1 = -10000.0f;
            } else if (motionEvent.getAction() == 2) {
                float f = p94Var.Y1;
                if (f != -10000.0f) {
                    if (Math.abs(f - motionEvent.getX()) > cn.d1(true, 0.2f) || Math.abs(p94Var.Z1 - motionEvent.getY()) > cn.d1(false, 0.2f)) {
                        p94Var.Y1 = -10000.0f;
                        p94Var.Z1 = -10000.0f;
                    }
                }
                getLocationOnScreen(iArr);
                float x = motionEvent.getX() + iArr[0];
                f44Var.c.getLocationOnScreen(iArr);
                int M = (int) (x - (cn.M(3.0f) + iArr[0]));
                boolean z = f44Var.d;
                e44 e44Var = f44Var.c;
                if (!z) {
                    int max = Math.max(0, Math.min(5, M / (cn.M(4.0f) + f44Var.e)));
                    if (e44Var.n[0] != max) {
                        cn.b4(e44Var);
                        int[] iArr2 = e44Var.n;
                        if (iArr2[0] != max) {
                            iArr2[0] = max;
                            e44Var.invalidate();
                        }
                    }
                }
            }
            if (f44Var == null || !f44Var.d || f44Var.isShowing()) {
                return true;
            }
        }
        p94Var.W1 = motionEvent.getX();
        p94Var.X1 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        if (i == 0) {
            boolean canScrollVertically = canScrollVertically(-1);
            p94 p94Var = this.m3;
            if (!canScrollVertically || !canScrollVertically(1)) {
                p94Var.L(true);
            }
            if (canScrollVertically(1)) {
                return;
            }
            p94Var.o(1, cn.M(36.0f));
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
