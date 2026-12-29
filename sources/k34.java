// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k34 extends ch9 {
    public final /* synthetic */ byte i3;
    public boolean j3;
    public boolean k3;
    public final /* synthetic */ FrameLayout l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k34(FrameLayout frameLayout, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.l3 = frameLayout;
    }

    public final void I1(Canvas canvas) {
        this.j3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof dh9) {
                dh9 dh9Var = (dh9) getChildAt(i);
                canvas.save();
                canvas.translate(dh9Var.getX(), dh9Var.getY());
                qcb qcbVar = (qcb) dh9Var;
                if (qcbVar.P) {
                    qcbVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ch9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.i3) {
            case 1:
                super.Q0(canvas, rectF, j);
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof dh9) {
                        float x = childAt.getX();
                        float y = childAt.getY();
                        if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                            canvas.save();
                            canvas.translate(x, y);
                            qcb qcbVar = (qcb) ((dh9) childAt);
                            if (qcbVar.P) {
                                qcbVar.b(canvas, this);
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

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                I1(canvas);
                ((u54) this.l3).p2.g();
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

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        my2 previewDelegate;
        byte b = this.i3;
        ule uleVar = this.r2;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                u54 u54Var = (u54) frameLayout;
                boolean h = oy2.e().h(motionEvent, u54Var.l0, u54Var.j2, uleVar);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 1:
                u54 u54Var2 = (u54) frameLayout;
                if (!u54Var2.f) {
                    oy2 e = oy2.e();
                    k34 k34Var = u54Var2.H0;
                    u54Var2.getMeasuredHeight();
                    boolean h2 = e.h(motionEvent, k34Var, u54Var2.j2, uleVar);
                    if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    }
                }
                break;
            default:
                oy2 e2 = oy2.e();
                mpb mpbVar = (mpb) frameLayout;
                k34 k34Var2 = mpbVar.e;
                previewDelegate = mpbVar.getPreviewDelegate();
                boolean h3 = e2.h(motionEvent, k34Var2, previewDelegate, uleVar);
                if (!super.onInterceptTouchEvent(motionEvent) && !h3) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                u54 u54Var = (u54) frameLayout;
                if (u54Var.u0 && u54Var.r0.K > 1) {
                    this.j3 = true;
                    u54Var.m0.g1(0, 0);
                    u54Var.s0.setVisibility(0);
                    u54Var.t0.k(0, 0);
                    u54Var.u0 = false;
                    this.j3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                u54Var.k(true);
                break;
            case 1:
                u54 u54Var2 = (u54) frameLayout;
                if (u54Var2.M0 && u54Var2.C0.b() > 0) {
                    this.k3 = true;
                    u54Var2.I0.g1(0, 0);
                    u54Var2.M0 = false;
                    this.k3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                u54Var2.n(true);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 0:
                super.onMeasure(i, i2);
                if (!this.k3) {
                    ((u54) this.l3).r0.f();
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
                u54 u54Var = (u54) frameLayout;
                p54 p54Var = u54Var.D0;
                byte b2 = 0;
                if (u54Var.G0 != null) {
                    u54Var.F0.setUnderlineHeight(u54Var.H0.canScrollVertically(-1) ? nm.i1() : 0);
                }
                if (p54Var != null && getAdapter() == p54Var && p54Var.d == 0) {
                    p54 p54Var2 = p54Var.S.x;
                    if (!p54Var2.U.K0.J && !p54Var2.H) {
                        if (u54Var.I0.M0() + 50 > p54Var.b()) {
                            o54 o54Var = p54Var.S;
                            Objects.requireNonNull(o54Var);
                            nm.h3(new m34(o54Var, b2));
                            break;
                        }
                    }
                }
                break;
            case 2:
                boolean canScrollHorizontally = canScrollHorizontally(-1);
                boolean canScrollHorizontally2 = canScrollHorizontally(1);
                if (this.j3 != canScrollHorizontally || this.k3 != canScrollHorizontally2) {
                    c3b c3bVar = ((mpb) frameLayout).d;
                    if (c3bVar != null) {
                        c3bVar.invalidate();
                    }
                    this.j3 = canScrollHorizontally;
                    this.k3 = canScrollHorizontally2;
                    break;
                }
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
