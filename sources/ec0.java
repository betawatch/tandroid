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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ec0 extends rpa {
    public final b39 m0;
    public final /* synthetic */ oc0 n0;
    public boolean o0;
    public boolean p0;
    public float q0;
    public float r0;
    public final /* synthetic */ oc0 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec0(oc0 oc0Var, Context context) {
        super(context, null);
        this.s0 = oc0Var;
        this.n0 = oc0Var;
        this.m0 = new b39((byte) 3);
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        oc0 oc0Var = this.s0;
        if (!oc0Var.V) {
            if (!oc0Var.h) {
                canvas.save();
                float x = oc0Var.a.getX() + oc0Var.r.getX();
                float y = oc0Var.a.getY() + oc0Var.r.getY();
                int i = oc0Var.d - oc0Var.c;
                float R1 = hm.R1(y, hm.m + ((a.getCurrentActionBarHeight() - oc0Var.c) >> 1), oc0Var.O);
                canvas.translate(x, R1);
                oc0Var.a.draw(canvas);
                RectF rectF = hm.P;
                float f = i / 2.0f;
                rectF.set(x, R1 - (oc0Var.F * f), oc0Var.a.getMeasuredWidth() + x, (f * oc0Var.F) + oc0Var.a.getMeasuredHeight() + R1);
                fc0 fc0Var = oc0Var.a;
                float f2 = x + fc0Var.E;
                float f3 = R1 + fc0Var.F;
                bc1 bc1Var = oc0Var.L;
                float f4 = fc0Var.y;
                bc1Var.getClass();
                rectF.set((int) (f2 - f4), (int) (f3 - f4), (int) (f2 + f4), (int) (f3 + f4));
                bc1Var.i = false;
                bc1Var.c = 0;
                bc1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float alpha = (1.0f - (oc0Var.e.getVisibility() == 0 ? oc0Var.e.getAlpha() : 0.0f)) * oc0Var.a.s.c;
            a aVar = oc0Var.I;
            if (alpha != 0.0f) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(oc0Var.I.getX(), oc0Var.I.getY());
                if (alpha != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, oc0Var.I.getMeasuredWidth(), oc0Var.I.getMeasuredHeight(), (int) (alpha * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                oc0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (oc0Var.f) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        oc0 oc0Var = this.s0;
        Paint paint = oc0Var.P;
        if (view == oc0Var.I) {
            return true;
        }
        aVar = ((e) oc0Var).actionBar;
        if (view != aVar || oc0Var.O <= 0.0f) {
            canvas2 = canvas;
        } else {
            paint.setColor(brb.w0(null, brb.d6, false));
            paint.setAlpha((int) (oc0Var.O * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
            ((ActionBarLayout) oc0Var.getParentLayout()).n(canvas2, (int) (oc0Var.O * 255.0f), view.getMeasuredHeight());
        }
        return super.drawChild(canvas2, view, j);
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.m0.b();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s0.O == 0.0f) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        Q();
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f;
        oc0 oc0Var = this.s0;
        float f = 0.0f;
        if (z != oc0Var.V) {
            oc0Var.V = z;
            hm.B2(oc0Var.a);
            hm.U2(oc0Var.getParentActivity(), oc0Var.getClassGuid());
            if (oc0Var.V) {
                oc0Var.n0(false, 0.0f);
                oc0Var.a.setExpanded(false);
                addView(oc0Var.a, 0, dve.c(-1.0f, -1));
            } else {
                oc0Var.r.addView(oc0Var.a, 0, dve.c(-2.0f, -1));
            }
            hm.V2(oc0Var.getParentActivity(), oc0Var.getClassGuid());
        }
        if (oc0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) oc0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) oc0Var.y.getLayoutParams()).rightMargin = hm.L(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) oc0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) oc0Var.W.getLayoutParams()).topMargin = hm.L(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).bottomMargin = hm.L(64.0f);
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) oc0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) oc0Var.y.getLayoutParams()).rightMargin = hm.L(16.0f);
            ((ViewGroup.MarginLayoutParams) oc0Var.X.getLayoutParams()).topMargin = hm.L(10.0f);
            ((ViewGroup.MarginLayoutParams) oc0Var.W.getLayoutParams()).topMargin = hm.L(18.0f);
        }
        boolean z2 = oc0Var.M;
        boolean z3 = this.f >= hm.L(20.0f);
        oc0Var.M = z3;
        if (z2 != z3) {
            super.onMeasure(i, i2);
            if (oc0Var.M) {
                int i4 = -oc0Var.b.getTop();
                aVar = ((e) oc0Var).actionBar;
                i3 = hm.L(8.0f) + aVar.getMeasuredHeight() + i4;
            } else {
                i3 = 0;
            }
            qrb qrbVar = oc0Var.r;
            qrbVar.setTranslationY((qrbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) oc0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = oc0Var.M;
            if (!oc0Var.V) {
                oc0Var.N = ValueAnimator.ofFloat(oc0Var.O, z4 ? 1.0f : 0.0f);
                float f2 = ((oc0Var.d - oc0Var.c) - hm.m) * oc0Var.F;
                if (z4) {
                    oc0Var.a.setExpanded(false);
                    f2 = oc0Var.r.getTranslationY();
                } else {
                    f = oc0Var.r.getTranslationY();
                }
                if (!oc0Var.G || z4) {
                    oc0Var.G = false;
                } else {
                    oc0Var.a.setExpanded(true);
                }
                oc0Var.N.addUpdateListener(new ic0(oc0Var, f2, f, z4));
                oc0Var.N.addListener(new bc0(oc0Var, (byte) 1));
                oc0Var.N.setDuration(250L);
                oc0Var.N.setInterpolator(hb.w);
                oc0Var.N.start();
            }
        }
        super.onMeasure(i, i2);
        oc0Var.c = oc0Var.a.getMeasuredHeight();
        oc0Var.d = oc0Var.a.getMeasuredWidth();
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
        oc0 oc0Var = this.n0;
        if (oc0Var.O > 0.0f || oc0Var.V || i2 <= 0 || oc0Var.F <= 0.0f) {
            return;
        }
        oc0Var.h0();
        oc0Var.n0(true, Utilities.i(oc0Var.F - (i2 / oc0Var.d), 1.0f, 0.0f));
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        oc0 oc0Var = this.n0;
        if (oc0Var.O > 0.0f || oc0Var.V || i4 == 0) {
            return;
        }
        oc0Var.h0();
        oc0Var.n0(true, Utilities.i(oc0Var.F - (i4 / oc0Var.d), 1.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.m0.b = i;
        this.n0.h0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        oc0 oc0Var = this.n0;
        return oc0Var.O <= 0.0f && !oc0Var.V;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.m0.b = 0;
        oc0 oc0Var = this.n0;
        oc0Var.l0(oc0Var.F > 0.5f, false, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        oc0 oc0Var = this.s0;
        if (!oc0Var.L.b(motionEvent)) {
            if (!oc0Var.V) {
                if (motionEvent.getAction() == 0) {
                    hc0 hc0Var = oc0Var.b;
                    Rect rect = hm.Q;
                    hc0Var.getHitRect(rect);
                    rect.offset(0, (int) oc0Var.r.getY());
                    if (oc0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.o0 = true;
                        motionEvent.getX();
                        this.r0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z = this.o0) || this.p0)) {
                    float f = this.r0;
                    if (!z) {
                        oc0Var.n0(true, Utilities.i(((-(f - motionEvent.getY())) / oc0Var.d) + this.q0, 1.0f, 0.0f));
                    } else if (Math.abs(f - motionEvent.getY()) > hm.e) {
                        this.o0 = false;
                        this.p0 = true;
                        this.q0 = oc0Var.F;
                        motionEvent.getX();
                        this.r0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.p0) {
                        oc0Var.l0(oc0Var.F > 0.5f, false, false);
                    }
                    this.o0 = false;
                    this.p0 = false;
                }
            }
            if (!this.p0 && !super.onTouchEvent(motionEvent) && !this.o0) {
                return false;
            }
        }
        return true;
    }
}
