// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hc0 extends kua {
    public final n79 T;
    public final /* synthetic */ rc0 U;
    public boolean V;
    public boolean W;
    public float a0;
    public float b0;
    public final /* synthetic */ rc0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc0(rc0 rc0Var, Context context) {
        super(context, null);
        this.c0 = rc0Var;
        this.U = rc0Var;
        this.T = new n79((byte) 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        rc0 rc0Var = this.c0;
        if (!rc0Var.V) {
            if (!rc0Var.h) {
                canvas.save();
                float x = rc0Var.a.getX() + rc0Var.r.getX();
                float y = rc0Var.a.getY() + rc0Var.r.getY();
                int i = rc0Var.d - rc0Var.c;
                float T1 = ul.T1(y, ul.m + ((a.getCurrentActionBarHeight() - rc0Var.c) >> 1), rc0Var.O);
                canvas.translate(x, T1);
                rc0Var.a.draw(canvas);
                RectF rectF = ul.P;
                float f = i / 2.0f;
                rectF.set(x, T1 - (rc0Var.F * f), rc0Var.a.getMeasuredWidth() + x, (f * rc0Var.F) + rc0Var.a.getMeasuredHeight() + T1);
                ic0 ic0Var = rc0Var.a;
                float f2 = x + ic0Var.E;
                float f3 = T1 + ic0Var.F;
                fc1 fc1Var = rc0Var.L;
                float f4 = ic0Var.y;
                fc1Var.getClass();
                rectF.set((int) (f2 - f4), (int) (f3 - f4), (int) (f2 + f4), (int) (f3 + f4));
                fc1Var.i = false;
                fc1Var.c = 0;
                fc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float alpha = (1.0f - (rc0Var.e.getVisibility() == 0 ? rc0Var.e.getAlpha() : 0.0f)) * rc0Var.a.s.c;
            a aVar = rc0Var.I;
            if (alpha != 0.0f) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(rc0Var.I.getX(), rc0Var.I.getY());
                if (alpha != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rc0Var.I.getMeasuredWidth(), rc0Var.I.getMeasuredHeight(), (int) (alpha * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                rc0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (rc0Var.f) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        rc0 rc0Var = this.c0;
        Paint paint = rc0Var.P;
        if (view == rc0Var.I) {
            return true;
        }
        aVar = ((e) rc0Var).actionBar;
        if (view != aVar || rc0Var.O <= 0.0f) {
            canvas2 = canvas;
        } else {
            paint.setColor(svb.x0(null, svb.d6, false));
            paint.setAlpha((int) (rc0Var.O * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
            ((ActionBarLayout) rc0Var.getParentLayout()).n(canvas2, (int) (rc0Var.O * 255.0f), view.getMeasuredHeight());
        }
        return super.drawChild(canvas2, view, j);
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.T.b();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.c0.O == 0.0f) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        J();
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f;
        rc0 rc0Var = this.c0;
        float f = 0.0f;
        if (z != rc0Var.V) {
            rc0Var.V = z;
            ul.D2(rc0Var.a);
            ul.W2(rc0Var.getParentActivity(), rc0Var.getClassGuid());
            if (rc0Var.V) {
                rc0Var.n0(false, 0.0f);
                rc0Var.a.setExpanded(false);
                addView(rc0Var.a, 0, n0f.c(-1.0f, -1));
            } else {
                rc0Var.r.addView(rc0Var.a, 0, n0f.c(-2.0f, -1));
            }
            ul.X2(rc0Var.getParentActivity(), rc0Var.getClassGuid());
        }
        if (rc0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) rc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) rc0Var.y.getLayoutParams()).rightMargin = ul.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) rc0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) rc0Var.W.getLayoutParams()).topMargin = ul.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).bottomMargin = ul.M(64.0f);
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) rc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) rc0Var.y.getLayoutParams()).rightMargin = ul.M(16.0f);
            ((ViewGroup.MarginLayoutParams) rc0Var.X.getLayoutParams()).topMargin = ul.M(10.0f);
            ((ViewGroup.MarginLayoutParams) rc0Var.W.getLayoutParams()).topMargin = ul.M(18.0f);
        }
        boolean z2 = rc0Var.M;
        boolean z3 = this.f >= ul.M(20.0f);
        rc0Var.M = z3;
        if (z2 != z3) {
            super.onMeasure(i, i2);
            if (rc0Var.M) {
                int i4 = -rc0Var.b.getTop();
                aVar = ((e) rc0Var).actionBar;
                i3 = ul.M(8.0f) + aVar.getMeasuredHeight() + i4;
            } else {
                i3 = 0;
            }
            gwb gwbVar = rc0Var.r;
            gwbVar.setTranslationY((gwbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) rc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = rc0Var.M;
            if (!rc0Var.V) {
                rc0Var.N = ValueAnimator.ofFloat(rc0Var.O, z4 ? 1.0f : 0.0f);
                float f2 = ((rc0Var.d - rc0Var.c) - ul.m) * rc0Var.F;
                if (z4) {
                    rc0Var.a.setExpanded(false);
                    f2 = rc0Var.r.getTranslationY();
                } else {
                    f = rc0Var.r.getTranslationY();
                }
                if (!rc0Var.G || z4) {
                    rc0Var.G = false;
                } else {
                    rc0Var.a.setExpanded(true);
                }
                rc0Var.N.addUpdateListener(new lc0(rc0Var, f2, f, z4));
                rc0Var.N.addListener(new ec0(rc0Var, (byte) 1));
                rc0Var.N.setDuration(250L);
                rc0Var.N.setInterpolator(jb.w);
                rc0Var.N.start();
            }
        }
        super.onMeasure(i, i2);
        rc0Var.c = rc0Var.a.getMeasuredHeight();
        rc0Var.d = rc0Var.a.getMeasuredWidth();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        rc0 rc0Var = this.U;
        if (rc0Var.O > 0.0f || rc0Var.V || i2 <= 0 || rc0Var.F <= 0.0f) {
            return;
        }
        rc0Var.h0();
        rc0Var.n0(true, Utilities.i(rc0Var.F - (i2 / rc0Var.d), 1.0f, 0.0f));
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        rc0 rc0Var = this.U;
        if (rc0Var.O > 0.0f || rc0Var.V || i4 == 0) {
            return;
        }
        rc0Var.h0();
        rc0Var.n0(true, Utilities.i(rc0Var.F - (i4 / rc0Var.d), 1.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.T.b = i;
        this.U.h0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        rc0 rc0Var = this.U;
        return rc0Var.O <= 0.0f && !rc0Var.V;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.T.b = 0;
        rc0 rc0Var = this.U;
        rc0Var.l0(rc0Var.F > 0.5f, false, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        rc0 rc0Var = this.c0;
        if (!rc0Var.L.b(motionEvent)) {
            if (!rc0Var.V) {
                if (motionEvent.getAction() == 0) {
                    kc0 kc0Var = rc0Var.b;
                    Rect rect = ul.Q;
                    kc0Var.getHitRect(rect);
                    rect.offset(0, (int) rc0Var.r.getY());
                    if (rc0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.V = true;
                        motionEvent.getX();
                        this.b0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z = this.V) || this.W)) {
                    float f = this.b0;
                    if (!z) {
                        rc0Var.n0(true, Utilities.i(((-(f - motionEvent.getY())) / rc0Var.d) + this.a0, 1.0f, 0.0f));
                    } else if (Math.abs(f - motionEvent.getY()) > ul.e) {
                        this.V = false;
                        this.W = true;
                        this.a0 = rc0Var.F;
                        motionEvent.getX();
                        this.b0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.W) {
                        rc0Var.l0(rc0Var.F > 0.5f, false, false);
                    }
                    this.V = false;
                    this.W = false;
                }
            }
            if (!this.W && !super.onTouchEvent(motionEvent) && !this.V) {
                return false;
            }
        }
        return true;
    }
}
