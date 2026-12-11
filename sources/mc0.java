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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mc0 extends bva {
    public final k89 T;
    public final /* synthetic */ wc0 U;
    public boolean V;
    public boolean W;
    public float a0;
    public float b0;
    public final /* synthetic */ wc0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc0(wc0 wc0Var, Context context) {
        super(context, null);
        this.c0 = wc0Var;
        this.U = wc0Var;
        this.T = new k89((byte) 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qta qtaVar;
        qta qtaVar2;
        y35 y35Var;
        qta qtaVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        wc0 wc0Var = this.c0;
        if (!wc0Var.T) {
            float f = wc0Var.N;
            Paint paint = wc0Var.O;
            if (f > 0.0f) {
                paint.setColor(wc0Var.getThemedColor(jwb.a7));
                paint.setAlpha((int) (wc0Var.N * 255.0f));
                float measuredWidth = getMeasuredWidth();
                qtaVar3 = ((e) wc0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, qtaVar3.getMeasuredHeight(), paint);
            }
            if (!wc0Var.h) {
                canvas.save();
                float x = wc0Var.a.getX() + wc0Var.r.getX();
                float y = wc0Var.a.getY() + wc0Var.r.getY();
                int i = wc0Var.d - wc0Var.c;
                float U1 = am.U1(y, am.m + ((a.getCurrentActionBarHeight() - wc0Var.c) >> 1), wc0Var.N);
                canvas.translate(x, U1);
                wc0Var.a.draw(canvas);
                nc0 nc0Var = wc0Var.a;
                wc0 wc0Var2 = nc0Var.P;
                nc0Var.G = x;
                nc0Var.H = U1;
                float f2 = nc0Var.s.c;
                if (nc0Var.I != x || nc0Var.J != U1 || nc0Var.K != nc0Var.E || nc0Var.L != nc0Var.y || nc0Var.M != f2 || nc0Var.N != nc0Var.f || nc0Var.O != nc0Var.h) {
                    nc0Var.I = x;
                    nc0Var.J = U1;
                    nc0Var.K = nc0Var.E;
                    nc0Var.L = nc0Var.y;
                    nc0Var.M = f2;
                    nc0Var.N = nc0Var.f;
                    nc0Var.O = nc0Var.h;
                    y35Var = ((e) wc0Var2).glassEngine;
                    y35Var.g();
                }
                wc0Var2.v0();
                RectF rectF = am.P;
                float f3 = i / 2.0f;
                rectF.set(x, U1 - (wc0Var.F * f3), wc0Var.a.getMeasuredWidth() + x, (f3 * wc0Var.F) + wc0Var.a.getMeasuredHeight() + U1);
                nc0 nc0Var2 = wc0Var.a;
                float f4 = x + nc0Var2.E;
                float f5 = U1 + nc0Var2.F;
                kc1 kc1Var = wc0Var.K;
                float f6 = nc0Var2.y;
                kc1Var.getClass();
                rectF.set((int) (f4 - f6), (int) (f5 - f6), (int) (f4 + f6), (int) (f5 + f6));
                kc1Var.i = false;
                kc1Var.c = 0;
                kc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float alpha = 1.0f - (wc0Var.e.getVisibility() == 0 ? wc0Var.e.getAlpha() : 0.0f);
            if (alpha > 0.0f && !wc0Var.h) {
                if (alpha < 1.0f) {
                    float measuredWidth2 = getMeasuredWidth();
                    qtaVar2 = ((e) wc0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, qtaVar2.getBottom(), (int) (alpha * 255.0f));
                }
                qtaVar = ((e) wc0Var).simpleActionBar;
                super.drawChild(canvas, qtaVar, getDrawingTime());
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
        }
        if (wc0Var.f) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qta qtaVar;
        wc0 wc0Var = this.c0;
        qtaVar = ((e) wc0Var).simpleActionBar;
        if (view != qtaVar || wc0Var.T) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.T.b();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.c0.N == 0.0f) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        qta qtaVar;
        J();
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f;
        wc0 wc0Var = this.c0;
        float f = 0.0f;
        if (z != wc0Var.T) {
            wc0Var.T = z;
            am.E2(wc0Var.a);
            am.X2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
            if (wc0Var.T) {
                wc0Var.q0(false, 0.0f);
                wc0Var.a.setExpanded(false);
                addView(wc0Var.a, 0, b1f.c(-1.0f, -1));
            } else {
                wc0Var.r.addView(wc0Var.a, 0, b1f.c(-2.0f, -1));
            }
            am.Y2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
        }
        if (wc0Var.T) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) wc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) wc0Var.y.getLayoutParams()).rightMargin = am.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) wc0Var.V.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.U.getLayoutParams()).topMargin = am.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).bottomMargin = am.M(64.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.y.getLayoutParams()).rightMargin = am.M(16.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.V.getLayoutParams()).topMargin = am.M(10.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.U.getLayoutParams()).topMargin = am.M(18.0f);
        }
        boolean z2 = wc0Var.L;
        boolean z3 = this.f >= am.M(20.0f);
        wc0Var.L = z3;
        if (z2 != z3) {
            super.onMeasure(i, i2);
            if (wc0Var.L) {
                int i4 = -wc0Var.b.getTop();
                qtaVar = ((e) wc0Var).simpleActionBar;
                i3 = am.M(8.0f) + qtaVar.getMeasuredHeight() + i4;
            } else {
                i3 = 0;
            }
            xwb xwbVar = wc0Var.r;
            xwbVar.setTranslationY((xwbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = wc0Var.L;
            if (!wc0Var.T) {
                wc0Var.M = ValueAnimator.ofFloat(wc0Var.N, z4 ? 1.0f : 0.0f);
                float f2 = ((wc0Var.d - wc0Var.c) - am.m) * wc0Var.F;
                if (z4) {
                    wc0Var.a.setExpanded(false);
                    f2 = wc0Var.r.getTranslationY();
                } else {
                    f = wc0Var.r.getTranslationY();
                }
                if (!wc0Var.G || z4) {
                    wc0Var.G = false;
                } else {
                    wc0Var.a.setExpanded(true);
                }
                wc0Var.M.addUpdateListener(new qc0(wc0Var, f2, f, z4));
                wc0Var.M.addListener(new kc0(wc0Var, (byte) 1));
                wc0Var.M.setDuration(250L);
                wc0Var.M.setInterpolator(jb.w);
                wc0Var.M.start();
            }
        }
        super.onMeasure(i, i2);
        wc0Var.c = wc0Var.a.getMeasuredHeight();
        wc0Var.d = wc0Var.a.getMeasuredWidth();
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
        wc0 wc0Var = this.U;
        if (wc0Var.N > 0.0f || wc0Var.T || i2 <= 0 || wc0Var.F <= 0.0f) {
            return;
        }
        wc0Var.l0();
        wc0Var.q0(true, Utilities.i(wc0Var.F - (i2 / wc0Var.d), 1.0f, 0.0f));
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        wc0 wc0Var = this.U;
        if (wc0Var.N > 0.0f || wc0Var.T || i4 == 0) {
            return;
        }
        wc0Var.l0();
        wc0Var.q0(true, Utilities.i(wc0Var.F - (i4 / wc0Var.d), 1.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.T.b = i;
        this.U.l0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        wc0 wc0Var = this.U;
        return wc0Var.N <= 0.0f && !wc0Var.T;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.T.b = 0;
        wc0 wc0Var = this.U;
        wc0Var.o0(wc0Var.F > 0.5f, false, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        wc0 wc0Var = this.c0;
        if (!wc0Var.K.b(motionEvent)) {
            if (!wc0Var.T) {
                if (motionEvent.getAction() == 0) {
                    pc0 pc0Var = wc0Var.b;
                    Rect rect = am.Q;
                    pc0Var.getHitRect(rect);
                    rect.offset(0, (int) wc0Var.r.getY());
                    if (wc0Var.N == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.V = true;
                        motionEvent.getX();
                        this.b0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z = this.V) || this.W)) {
                    float f = this.b0;
                    if (!z) {
                        wc0Var.q0(true, Utilities.i(((-(f - motionEvent.getY())) / wc0Var.d) + this.a0, 1.0f, 0.0f));
                    } else if (Math.abs(f - motionEvent.getY()) > am.e) {
                        this.V = false;
                        this.W = true;
                        this.a0 = wc0Var.F;
                        motionEvent.getX();
                        this.b0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.W) {
                        wc0Var.o0(wc0Var.F > 0.5f, false, false);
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
