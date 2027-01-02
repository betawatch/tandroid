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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ad0 extends gla {
    public final a29 a0;
    public final /* synthetic */ kd0 b0;
    public boolean c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final /* synthetic */ kd0 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad0(kd0 kd0Var, Context context) {
        super(context, null);
        this.g0 = kd0Var;
        this.b0 = kd0Var;
        this.a0 = new a29((byte) 4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sja sjaVar;
        sja sjaVar2;
        n15 n15Var;
        sja sjaVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        kd0 kd0Var = this.g0;
        if (!kd0Var.W) {
            float f = kd0Var.Q;
            Paint paint = kd0Var.R;
            if (f > 0.0f) {
                paint.setColor(kd0Var.getThemedColor(eve.U6));
                paint.setAlpha((int) (kd0Var.Q * 255.0f));
                float measuredWidth = getMeasuredWidth();
                sjaVar3 = ((e) kd0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, sjaVar3.getMeasuredHeight(), paint);
            }
            if (!kd0Var.h) {
                canvas.save();
                float x = kd0Var.a.getX() + kd0Var.r.getX();
                float y = kd0Var.a.getY() + kd0Var.r.getY();
                int i = kd0Var.d - kd0Var.c;
                float V1 = pm.V1(y, pm.m + ((a.getCurrentActionBarHeight() - kd0Var.c) >> 1), kd0Var.Q);
                canvas.translate(x, V1);
                kd0Var.a.draw(canvas);
                bd0 bd0Var = kd0Var.a;
                kd0 kd0Var2 = bd0Var.S;
                bd0Var.J = x;
                bd0Var.K = V1;
                float f2 = bd0Var.s.c;
                if (bd0Var.L != x || bd0Var.M != V1 || bd0Var.N != bd0Var.H || bd0Var.O != bd0Var.y || bd0Var.P != f2 || bd0Var.Q != bd0Var.f || bd0Var.R != bd0Var.h) {
                    bd0Var.L = x;
                    bd0Var.M = V1;
                    bd0Var.N = bd0Var.H;
                    bd0Var.O = bd0Var.y;
                    bd0Var.P = f2;
                    bd0Var.Q = bd0Var.f;
                    bd0Var.R = bd0Var.h;
                    n15Var = ((e) kd0Var2).glassEngine;
                    n15Var.g();
                }
                kd0Var2.C0();
                RectF rectF = pm.P;
                float f3 = i / 2.0f;
                rectF.set(x, V1 - (kd0Var.I * f3), kd0Var.a.getMeasuredWidth() + x, (f3 * kd0Var.I) + kd0Var.a.getMeasuredHeight() + V1);
                bd0 bd0Var2 = kd0Var.a;
                float f4 = x + bd0Var2.H;
                float f5 = V1 + bd0Var2.I;
                vb1 vb1Var = kd0Var.N;
                float f6 = bd0Var2.y;
                vb1Var.getClass();
                rectF.set((int) (f4 - f6), (int) (f5 - f6), (int) (f4 + f6), (int) (f5 + f6));
                vb1Var.i = false;
                vb1Var.c = 0;
                vb1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float alpha = 1.0f - (kd0Var.e.getVisibility() == 0 ? kd0Var.e.getAlpha() : 0.0f);
            if (alpha > 0.0f && !kd0Var.h) {
                if (alpha < 1.0f) {
                    float measuredWidth2 = getMeasuredWidth();
                    sjaVar2 = ((e) kd0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, sjaVar2.getBottom(), (int) (alpha * 255.0f));
                }
                sjaVar = ((e) kd0Var).simpleActionBar;
                super.drawChild(canvas, sjaVar, getDrawingTime());
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
        }
        if (kd0Var.f) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sja sjaVar;
        kd0 kd0Var = this.g0;
        sjaVar = ((e) kd0Var).simpleActionBar;
        if (view != sjaVar || kd0Var.W) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.a0.d();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.g0.Q == 0.0f) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        sja sjaVar;
        J();
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f;
        kd0 kd0Var = this.g0;
        float f = 0.0f;
        if (z != kd0Var.W) {
            kd0Var.W = z;
            pm.F2(kd0Var.a);
            pm.Z2(kd0Var.getParentActivity(), kd0Var.getClassGuid());
            if (kd0Var.W) {
                kd0Var.x0(false, 0.0f);
                kd0Var.a.setExpanded(false);
                addView(kd0Var.a, 0, f2i.c(-1.0f, -1));
            } else {
                kd0Var.r.addView(kd0Var.a, 0, f2i.c(-2.0f, -1));
            }
            pm.a3(kd0Var.getParentActivity(), kd0Var.getClassGuid());
        }
        if (kd0Var.W) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) kd0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) kd0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) kd0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) kd0Var.y.getLayoutParams()).rightMargin = pm.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) kd0Var.Y.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) kd0Var.X.getLayoutParams()).topMargin = pm.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) kd0Var.r.getLayoutParams()).bottomMargin = pm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) kd0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) kd0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) kd0Var.y.getLayoutParams()).rightMargin = pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) kd0Var.Y.getLayoutParams()).topMargin = pm.M(10.0f);
            ((ViewGroup.MarginLayoutParams) kd0Var.X.getLayoutParams()).topMargin = pm.M(18.0f);
        }
        boolean z2 = kd0Var.O;
        boolean z3 = this.f >= pm.M(20.0f);
        kd0Var.O = z3;
        if (z2 != z3) {
            super.onMeasure(i, i2);
            if (kd0Var.O) {
                int i4 = -kd0Var.b.getTop();
                sjaVar = ((e) kd0Var).simpleActionBar;
                i3 = pm.M(8.0f) + sjaVar.getMeasuredHeight() + i4;
            } else {
                i3 = 0;
            }
            rve rveVar = kd0Var.r;
            rveVar.setTranslationY((rveVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) kd0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) kd0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = kd0Var.O;
            if (!kd0Var.W) {
                kd0Var.P = ValueAnimator.ofFloat(kd0Var.Q, z4 ? 1.0f : 0.0f);
                float f2 = ((kd0Var.d - kd0Var.c) - pm.m) * kd0Var.I;
                if (z4) {
                    kd0Var.a.setExpanded(false);
                    f2 = kd0Var.r.getTranslationY();
                } else {
                    f = kd0Var.r.getTranslationY();
                }
                if (!kd0Var.J || z4) {
                    kd0Var.J = false;
                } else {
                    kd0Var.a.setExpanded(true);
                }
                kd0Var.P.addUpdateListener(new ed0(kd0Var, f2, f, z4));
                kd0Var.P.addListener(new yc0(kd0Var, (byte) 1));
                kd0Var.P.setDuration(250L);
                kd0Var.P.setInterpolator(kb.w);
                kd0Var.P.start();
            }
        }
        super.onMeasure(i, i2);
        kd0Var.c = kd0Var.a.getMeasuredHeight();
        kd0Var.d = kd0Var.a.getMeasuredWidth();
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
        kd0 kd0Var = this.b0;
        if (kd0Var.Q > 0.0f || kd0Var.W || i2 <= 0 || kd0Var.I <= 0.0f) {
            return;
        }
        kd0Var.s0();
        kd0Var.x0(true, Utilities.i(kd0Var.I - (i2 / kd0Var.d), 1.0f, 0.0f));
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        kd0 kd0Var = this.b0;
        if (kd0Var.Q > 0.0f || kd0Var.W || i4 == 0) {
            return;
        }
        kd0Var.s0();
        kd0Var.x0(true, Utilities.i(kd0Var.I - (i4 / kd0Var.d), 1.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a0.b = i;
        this.b0.s0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        kd0 kd0Var = this.b0;
        return kd0Var.Q <= 0.0f && !kd0Var.W;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a0.b = 0;
        kd0 kd0Var = this.b0;
        kd0Var.v0(kd0Var.I > 0.5f, false, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        kd0 kd0Var = this.g0;
        if (!kd0Var.N.b(motionEvent)) {
            if (!kd0Var.W) {
                if (motionEvent.getAction() == 0) {
                    dd0 dd0Var = kd0Var.b;
                    Rect rect = pm.Q;
                    dd0Var.getHitRect(rect);
                    rect.offset(0, (int) kd0Var.r.getY());
                    if (kd0Var.Q == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.c0 = true;
                        motionEvent.getX();
                        this.f0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z = this.c0) || this.d0)) {
                    float f = this.f0;
                    if (!z) {
                        kd0Var.x0(true, Utilities.i(((-(f - motionEvent.getY())) / kd0Var.d) + this.e0, 1.0f, 0.0f));
                    } else if (Math.abs(f - motionEvent.getY()) > pm.e) {
                        this.c0 = false;
                        this.d0 = true;
                        this.e0 = kd0Var.I;
                        motionEvent.getX();
                        this.f0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.d0) {
                        kd0Var.v0(kd0Var.I > 0.5f, false, false);
                    }
                    this.c0 = false;
                    this.d0 = false;
                }
            }
            if (!this.d0 && !super.onTouchEvent(motionEvent) && !this.c0) {
                return false;
            }
        }
        return true;
    }
}
