// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j34 extends kf9 {
    public final /* synthetic */ byte i3;
    public boolean j3;
    public boolean k3;
    public final /* synthetic */ FrameLayout l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j34(FrameLayout frameLayout, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.l3 = frameLayout;
    }

    public final void I1(Canvas canvas) {
        this.j3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof lf9) {
                lf9 lf9Var = (lf9) getChildAt(i);
                canvas.save();
                canvas.translate(lf9Var.getX(), lf9Var.getY());
                xab xabVar = (xab) lf9Var;
                if (xabVar.P) {
                    xabVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kf9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.i3) {
            case 1:
                super.Q0(canvas, rectF, j);
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof lf9) {
                        float x = childAt.getX();
                        float y = childAt.getY();
                        if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                            canvas.save();
                            canvas.translate(x, y);
                            xab xabVar = (xab) ((lf9) childAt);
                            if (xabVar.P) {
                                xabVar.b(canvas, this);
                            }
                            canvas.restore();
                        }
                    }
                }
                break;
            default:
                super.Q0(canvas, rectF, j);
                break;
        }
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                I1(canvas);
                ((t54) this.l3).p2.g();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.i3) {
            case 1:
                if (!this.j3) {
                    super.invalidate();
                    this.j3 = true;
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ky2 previewDelegate;
        byte b = this.i3;
        wie wieVar = this.r2;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                t54 t54Var = (t54) frameLayout;
                boolean h = my2.e().h(motionEvent, t54Var.l0, t54Var.j2, wieVar);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 1:
                t54 t54Var2 = (t54) frameLayout;
                if (!t54Var2.f) {
                    my2 e = my2.e();
                    j34 j34Var = t54Var2.H0;
                    t54Var2.getMeasuredHeight();
                    boolean h2 = e.h(motionEvent, j34Var, t54Var2.j2, wieVar);
                    if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    }
                }
                break;
            default:
                my2 e2 = my2.e();
                enb enbVar = (enb) frameLayout;
                j34 j34Var2 = enbVar.e;
                previewDelegate = enbVar.getPreviewDelegate();
                boolean h3 = e2.h(motionEvent, j34Var2, previewDelegate, wieVar);
                if (!super.onInterceptTouchEvent(motionEvent) && !h3) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                t54 t54Var = (t54) frameLayout;
                if (t54Var.u0 && t54Var.r0.K > 1) {
                    this.j3 = true;
                    t54Var.m0.g1(0, 0);
                    t54Var.s0.setVisibility(0);
                    t54Var.t0.k(0, 0);
                    t54Var.u0 = false;
                    this.j3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                t54Var.k(true);
                break;
            case 1:
                t54 t54Var2 = (t54) frameLayout;
                if (t54Var2.M0 && t54Var2.C0.b() > 0) {
                    this.k3 = true;
                    t54Var2.I0.g1(0, 0);
                    t54Var2.M0 = false;
                    this.k3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                t54Var2.n(true);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 0:
                super.onMeasure(i, i2);
                if (!this.k3) {
                    ((t54) this.l3).r0.f();
                    this.k3 = true;
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        byte b = this.i3;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 1:
                t54 t54Var = (t54) frameLayout;
                o54 o54Var = t54Var.D0;
                byte b2 = 0;
                if (t54Var.G0 != null) {
                    t54Var.F0.setUnderlineHeight(t54Var.H0.canScrollVertically(-1) ? nm.i1() : 0);
                }
                if (o54Var != null && getAdapter() == o54Var && o54Var.d == 0) {
                    o54 o54Var2 = o54Var.S.x;
                    if (!o54Var2.U.K0.J && !o54Var2.H) {
                        if (t54Var.I0.M0() + 50 > o54Var.b()) {
                            n54 n54Var = o54Var.S;
                            Objects.requireNonNull(n54Var);
                            nm.h3(new l34(n54Var, b2));
                            break;
                        }
                    }
                }
                break;
            case 2:
                boolean canScrollHorizontally = canScrollHorizontally(-1);
                boolean canScrollHorizontally2 = canScrollHorizontally(1);
                if (this.j3 != canScrollHorizontally || this.k3 != canScrollHorizontally2) {
                    j1b j1bVar = ((enb) frameLayout).d;
                    if (j1bVar != null) {
                        j1bVar.invalidate();
                    }
                    this.j3 = canScrollHorizontally;
                    this.k3 = canScrollHorizontally2;
                    break;
                }
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!this.j3) {
                    super.requestLayout();
                    break;
                }
                break;
            case 1:
                if (!this.k3) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }
}
