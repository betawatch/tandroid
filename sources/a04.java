// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a04 extends a89 {
    public final /* synthetic */ byte i3;
    public boolean j3;
    public boolean k3;
    public final /* synthetic */ FrameLayout l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a04(FrameLayout frameLayout, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.l3 = frameLayout;
    }

    public final void I1(Canvas canvas) {
        this.j3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof p0b) {
                p0b p0bVar = (p0b) getChildAt(i);
                canvas.save();
                canvas.translate(p0bVar.getX(), p0bVar.getY());
                if (p0bVar.P) {
                    p0bVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // a89
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.i3) {
            case 1:
                super.Q0(canvas, rectF, j);
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof p0b) {
                        float x = childAt.getX();
                        float y = childAt.getY();
                        if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                            canvas.save();
                            canvas.translate(x, y);
                            p0b p0bVar = (p0b) childAt;
                            if (p0bVar.P) {
                                p0bVar.b(canvas, this);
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

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                I1(canvas);
                ((d24) this.l3).p2.g();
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

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yv2 previewDelegate;
        byte b = this.i3;
        ave aveVar = this.r2;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                d24 d24Var = (d24) frameLayout;
                boolean h = aw2.e().h(motionEvent, d24Var.l0, d24Var.j2, aveVar);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 1:
                d24 d24Var2 = (d24) frameLayout;
                if (!d24Var2.f) {
                    aw2 e = aw2.e();
                    a04 a04Var = d24Var2.H0;
                    d24Var2.getMeasuredHeight();
                    boolean h2 = e.h(motionEvent, a04Var, d24Var2.j2, aveVar);
                    if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    }
                }
                break;
            default:
                aw2 e2 = aw2.e();
                tcb tcbVar = (tcb) frameLayout;
                a04 a04Var2 = tcbVar.e;
                previewDelegate = tcbVar.getPreviewDelegate();
                boolean h3 = e2.h(motionEvent, a04Var2, previewDelegate, aveVar);
                if (!super.onInterceptTouchEvent(motionEvent) && !h3) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        FrameLayout frameLayout = this.l3;
        switch (b) {
            case 0:
                d24 d24Var = (d24) frameLayout;
                if (d24Var.u0 && d24Var.r0.K > 1) {
                    this.j3 = true;
                    d24Var.m0.g1(0, 0);
                    d24Var.s0.setVisibility(0);
                    d24Var.t0.k(0, 0);
                    d24Var.u0 = false;
                    this.j3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                d24Var.k(true);
                break;
            case 1:
                d24 d24Var2 = (d24) frameLayout;
                if (d24Var2.M0 && d24Var2.C0.b() > 0) {
                    this.k3 = true;
                    d24Var2.I0.g1(0, 0);
                    d24Var2.M0 = false;
                    this.k3 = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                d24Var2.n(true);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 0:
                super.onMeasure(i, i2);
                if (!this.k3) {
                    ((d24) this.l3).r0.f();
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
                d24 d24Var = (d24) frameLayout;
                z14 z14Var = d24Var.D0;
                byte b2 = 0;
                if (d24Var.G0 != null) {
                    d24Var.F0.setUnderlineHeight(d24Var.H0.canScrollVertically(-1) ? pm.i1() : 0);
                }
                if (z14Var != null && getAdapter() == z14Var && z14Var.d == 0) {
                    z14 z14Var2 = z14Var.S.x;
                    if (!z14Var2.U.K0.J && !z14Var2.H) {
                        if (d24Var.I0.M0() + 50 > z14Var.b()) {
                            y14 y14Var = z14Var.S;
                            Objects.requireNonNull(y14Var);
                            pm.h3(new c04(y14Var, b2));
                            break;
                        }
                    }
                }
                break;
            case 2:
                boolean canScrollHorizontally = canScrollHorizontally(-1);
                boolean canScrollHorizontally2 = canScrollHorizontally(1);
                if (this.j3 != canScrollHorizontally || this.k3 != canScrollHorizontally2) {
                    nia niaVar = ((tcb) frameLayout).d;
                    if (niaVar != null) {
                        niaVar.invalidate();
                    }
                    this.j3 = canScrollHorizontally;
                    this.k3 = canScrollHorizontally2;
                    break;
                }
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
