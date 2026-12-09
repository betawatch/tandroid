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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mc0 extends hva {
    public final t89 T;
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
        this.T = new t89((byte) 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        wc0 wc0Var = this.c0;
        if (!wc0Var.V) {
            if (!wc0Var.h) {
                canvas.save();
                float x = wc0Var.a.getX() + wc0Var.r.getX();
                float y = wc0Var.a.getY() + wc0Var.r.getY();
                int i = wc0Var.d - wc0Var.c;
                float U1 = bm.U1(y, bm.m + ((a.getCurrentActionBarHeight() - wc0Var.c) >> 1), wc0Var.O);
                canvas.translate(x, U1);
                wc0Var.a.draw(canvas);
                RectF rectF = bm.P;
                float f = i / 2.0f;
                rectF.set(x, U1 - (wc0Var.F * f), wc0Var.a.getMeasuredWidth() + x, (f * wc0Var.F) + wc0Var.a.getMeasuredHeight() + U1);
                nc0 nc0Var = wc0Var.a;
                float f2 = x + nc0Var.E;
                float f3 = U1 + nc0Var.F;
                kc1 kc1Var = wc0Var.L;
                float f4 = nc0Var.y;
                kc1Var.getClass();
                rectF.set((int) (f2 - f4), (int) (f3 - f4), (int) (f2 + f4), (int) (f3 + f4));
                kc1Var.i = false;
                kc1Var.c = 0;
                kc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float alpha = (1.0f - (wc0Var.e.getVisibility() == 0 ? wc0Var.e.getAlpha() : 0.0f)) * wc0Var.a.s.c;
            a aVar = wc0Var.I;
            if (alpha != 0.0f) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(wc0Var.I.getX(), wc0Var.I.getY());
                if (alpha != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, wc0Var.I.getMeasuredWidth(), wc0Var.I.getMeasuredHeight(), (int) (alpha * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                wc0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (wc0Var.f) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        wc0 wc0Var = this.c0;
        Paint paint = wc0Var.P;
        if (view == wc0Var.I) {
            return true;
        }
        aVar = ((e) wc0Var).actionBar;
        if (view != aVar || wc0Var.O <= 0.0f) {
            canvas2 = canvas;
        } else {
            paint.setColor(nwb.x0(null, nwb.d6, false));
            paint.setAlpha((int) (wc0Var.O * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
            ((ActionBarLayout) wc0Var.getParentLayout()).n(canvas2, (int) (wc0Var.O * 255.0f), view.getMeasuredHeight());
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
        wc0 wc0Var = this.c0;
        float f = 0.0f;
        if (z != wc0Var.V) {
            wc0Var.V = z;
            bm.E2(wc0Var.a);
            bm.X2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
            if (wc0Var.V) {
                wc0Var.n0(false, 0.0f);
                wc0Var.a.setExpanded(false);
                addView(wc0Var.a, 0, k1f.c(-1.0f, -1));
            } else {
                wc0Var.r.addView(wc0Var.a, 0, k1f.c(-2.0f, -1));
            }
            bm.Y2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
        }
        if (wc0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) wc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) wc0Var.y.getLayoutParams()).rightMargin = bm.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) wc0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.W.getLayoutParams()).topMargin = bm.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).bottomMargin = bm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) wc0Var.y.getLayoutParams()).rightMargin = bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.X.getLayoutParams()).topMargin = bm.M(10.0f);
            ((ViewGroup.MarginLayoutParams) wc0Var.W.getLayoutParams()).topMargin = bm.M(18.0f);
        }
        boolean z2 = wc0Var.M;
        boolean z3 = this.f >= bm.M(20.0f);
        wc0Var.M = z3;
        if (z2 != z3) {
            super.onMeasure(i, i2);
            if (wc0Var.M) {
                int i4 = -wc0Var.b.getTop();
                aVar = ((e) wc0Var).actionBar;
                i3 = bm.M(8.0f) + aVar.getMeasuredHeight() + i4;
            } else {
                i3 = 0;
            }
            bxb bxbVar = wc0Var.r;
            bxbVar.setTranslationY((bxbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) wc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = wc0Var.M;
            if (!wc0Var.V) {
                wc0Var.N = ValueAnimator.ofFloat(wc0Var.O, z4 ? 1.0f : 0.0f);
                float f2 = ((wc0Var.d - wc0Var.c) - bm.m) * wc0Var.F;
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
                wc0Var.N.addUpdateListener(new qc0(wc0Var, f2, f, z4));
                wc0Var.N.addListener(new jc0(wc0Var, (byte) 1));
                wc0Var.N.setDuration(250L);
                wc0Var.N.setInterpolator(kb.w);
                wc0Var.N.start();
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
        if (wc0Var.O > 0.0f || wc0Var.V || i2 <= 0 || wc0Var.F <= 0.0f) {
            return;
        }
        wc0Var.h0();
        wc0Var.n0(true, Utilities.i(wc0Var.F - (i2 / wc0Var.d), 1.0f, 0.0f));
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        wc0 wc0Var = this.U;
        if (wc0Var.O > 0.0f || wc0Var.V || i4 == 0) {
            return;
        }
        wc0Var.h0();
        wc0Var.n0(true, Utilities.i(wc0Var.F - (i4 / wc0Var.d), 1.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.T.b = i;
        this.U.h0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        wc0 wc0Var = this.U;
        return wc0Var.O <= 0.0f && !wc0Var.V;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.T.b = 0;
        wc0 wc0Var = this.U;
        wc0Var.l0(wc0Var.F > 0.5f, false, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        wc0 wc0Var = this.c0;
        if (!wc0Var.L.b(motionEvent)) {
            if (!wc0Var.V) {
                if (motionEvent.getAction() == 0) {
                    pc0 pc0Var = wc0Var.b;
                    Rect rect = bm.Q;
                    pc0Var.getHitRect(rect);
                    rect.offset(0, (int) wc0Var.r.getY());
                    if (wc0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.V = true;
                        motionEvent.getX();
                        this.b0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z = this.V) || this.W)) {
                    float f = this.b0;
                    if (!z) {
                        wc0Var.n0(true, Utilities.i(((-(f - motionEvent.getY())) / wc0Var.d) + this.a0, 1.0f, 0.0f));
                    } else if (Math.abs(f - motionEvent.getY()) > bm.e) {
                        this.V = false;
                        this.W = true;
                        this.a0 = wc0Var.F;
                        motionEvent.getX();
                        this.b0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.W) {
                        wc0Var.l0(wc0Var.F > 0.5f, false, false);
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
