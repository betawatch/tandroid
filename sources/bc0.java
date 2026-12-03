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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bc0 extends psa {
    public final w59 q0;
    public final /* synthetic */ lc0 r0;
    public boolean s0;
    public boolean t0;
    public float u0;
    public float v0;
    public final /* synthetic */ lc0 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc0(lc0 lc0Var, Context context) {
        super(context, null);
        this.w0 = lc0Var;
        this.r0 = lc0Var;
        this.q0 = new w59((byte) 3);
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        lc0 lc0Var = this.w0;
        if (!lc0Var.V) {
            if (!lc0Var.h) {
                canvas.save();
                float x = lc0Var.a.getX() + lc0Var.r.getX();
                float y = lc0Var.a.getY() + lc0Var.r.getY();
                int i = lc0Var.d - lc0Var.c;
                float S1 = ol.S1(y, ol.m + ((a.getCurrentActionBarHeight() - lc0Var.c) >> 1), lc0Var.O);
                canvas.translate(x, S1);
                lc0Var.a.draw(canvas);
                RectF rectF = ol.P;
                float f = i / 2.0f;
                rectF.set(x, S1 - (lc0Var.F * f), lc0Var.a.getMeasuredWidth() + x, (f * lc0Var.F) + lc0Var.a.getMeasuredHeight() + S1);
                cc0 cc0Var = lc0Var.a;
                float f2 = x + cc0Var.E;
                float f3 = S1 + cc0Var.F;
                zb1 zb1Var = lc0Var.L;
                float f4 = cc0Var.y;
                zb1Var.getClass();
                rectF.set((int) (f2 - f4), (int) (f3 - f4), (int) (f2 + f4), (int) (f3 + f4));
                zb1Var.i = false;
                zb1Var.c = 0;
                zb1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float alpha = (1.0f - (lc0Var.e.getVisibility() == 0 ? lc0Var.e.getAlpha() : 0.0f)) * lc0Var.a.s.c;
            a aVar = lc0Var.I;
            if (alpha != 0.0f) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(lc0Var.I.getX(), lc0Var.I.getY());
                if (alpha != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, lc0Var.I.getMeasuredWidth(), lc0Var.I.getMeasuredHeight(), (int) (alpha * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                lc0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (lc0Var.f) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        lc0 lc0Var = this.w0;
        Paint paint = lc0Var.P;
        if (view == lc0Var.I) {
            return true;
        }
        aVar = ((e) lc0Var).actionBar;
        if (view != aVar || lc0Var.O <= 0.0f) {
            canvas2 = canvas;
        } else {
            paint.setColor(xtb.w0(null, xtb.d6, false));
            paint.setAlpha((int) (lc0Var.O * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
            ((ActionBarLayout) lc0Var.getParentLayout()).n(canvas2, (int) (lc0Var.O * 255.0f), view.getMeasuredHeight());
        }
        return super.drawChild(canvas2, view, j);
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.q0.b();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.w0.O == 0.0f) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        R();
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f;
        lc0 lc0Var = this.w0;
        float f = 0.0f;
        if (z != lc0Var.V) {
            lc0Var.V = z;
            ol.C2(lc0Var.a);
            ol.V2(lc0Var.getParentActivity(), lc0Var.getClassGuid());
            if (lc0Var.V) {
                lc0Var.n0(false, 0.0f);
                lc0Var.a.setExpanded(false);
                addView(lc0Var.a, 0, tye.c(-1.0f, -1));
            } else {
                lc0Var.r.addView(lc0Var.a, 0, tye.c(-2.0f, -1));
            }
            ol.W2(lc0Var.getParentActivity(), lc0Var.getClassGuid());
        }
        if (lc0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) lc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) lc0Var.y.getLayoutParams()).rightMargin = ol.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) lc0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) lc0Var.W.getLayoutParams()).topMargin = ol.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).bottomMargin = ol.M(64.0f);
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) lc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) lc0Var.y.getLayoutParams()).rightMargin = ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) lc0Var.X.getLayoutParams()).topMargin = ol.M(10.0f);
            ((ViewGroup.MarginLayoutParams) lc0Var.W.getLayoutParams()).topMargin = ol.M(18.0f);
        }
        boolean z2 = lc0Var.M;
        boolean z3 = this.f >= ol.M(20.0f);
        lc0Var.M = z3;
        if (z2 != z3) {
            super.onMeasure(i, i2);
            if (lc0Var.M) {
                int i4 = -lc0Var.b.getTop();
                aVar = ((e) lc0Var).actionBar;
                i3 = ol.M(8.0f) + aVar.getMeasuredHeight() + i4;
            } else {
                i3 = 0;
            }
            lub lubVar = lc0Var.r;
            lubVar.setTranslationY((lubVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) lc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = lc0Var.M;
            if (!lc0Var.V) {
                lc0Var.N = ValueAnimator.ofFloat(lc0Var.O, z4 ? 1.0f : 0.0f);
                float f2 = ((lc0Var.d - lc0Var.c) - ol.m) * lc0Var.F;
                if (z4) {
                    lc0Var.a.setExpanded(false);
                    f2 = lc0Var.r.getTranslationY();
                } else {
                    f = lc0Var.r.getTranslationY();
                }
                if (!lc0Var.G || z4) {
                    lc0Var.G = false;
                } else {
                    lc0Var.a.setExpanded(true);
                }
                lc0Var.N.addUpdateListener(new fc0(lc0Var, f2, f, z4));
                lc0Var.N.addListener(new yb0(lc0Var, (byte) 1));
                lc0Var.N.setDuration(250L);
                lc0Var.N.setInterpolator(hb.w);
                lc0Var.N.start();
            }
        }
        super.onMeasure(i, i2);
        lc0Var.c = lc0Var.a.getMeasuredHeight();
        lc0Var.d = lc0Var.a.getMeasuredWidth();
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
        lc0 lc0Var = this.r0;
        if (lc0Var.O > 0.0f || lc0Var.V || i2 <= 0 || lc0Var.F <= 0.0f) {
            return;
        }
        lc0Var.h0();
        lc0Var.n0(true, Utilities.i(lc0Var.F - (i2 / lc0Var.d), 1.0f, 0.0f));
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        lc0 lc0Var = this.r0;
        if (lc0Var.O > 0.0f || lc0Var.V || i4 == 0) {
            return;
        }
        lc0Var.h0();
        lc0Var.n0(true, Utilities.i(lc0Var.F - (i4 / lc0Var.d), 1.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.q0.b = i;
        this.r0.h0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        lc0 lc0Var = this.r0;
        return lc0Var.O <= 0.0f && !lc0Var.V;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.q0.b = 0;
        lc0 lc0Var = this.r0;
        lc0Var.l0(lc0Var.F > 0.5f, false, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        lc0 lc0Var = this.w0;
        if (!lc0Var.L.b(motionEvent)) {
            if (!lc0Var.V) {
                if (motionEvent.getAction() == 0) {
                    ec0 ec0Var = lc0Var.b;
                    Rect rect = ol.Q;
                    ec0Var.getHitRect(rect);
                    rect.offset(0, (int) lc0Var.r.getY());
                    if (lc0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.s0 = true;
                        motionEvent.getX();
                        this.v0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z = this.s0) || this.t0)) {
                    float f = this.v0;
                    if (!z) {
                        lc0Var.n0(true, Utilities.i(((-(f - motionEvent.getY())) / lc0Var.d) + this.u0, 1.0f, 0.0f));
                    } else if (Math.abs(f - motionEvent.getY()) > ol.e) {
                        this.s0 = false;
                        this.t0 = true;
                        this.u0 = lc0Var.F;
                        motionEvent.getX();
                        this.v0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.t0) {
                        lc0Var.l0(lc0Var.F > 0.5f, false, false);
                    }
                    this.s0 = false;
                    this.t0 = false;
                }
            }
            if (!this.t0 && !super.onTouchEvent(motionEvent) && !this.s0) {
                return false;
            }
        }
        return true;
    }
}
