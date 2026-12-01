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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ob0 extends wra {
    public final e59 m0;
    public final /* synthetic */ yb0 n0;
    public boolean o0;
    public boolean p0;
    public float q0;
    public float r0;
    public final /* synthetic */ yb0 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob0(yb0 yb0Var, Context context) {
        super(context, null);
        this.s0 = yb0Var;
        this.n0 = yb0Var;
        this.m0 = new e59((byte) 3);
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        yb0 yb0Var = this.s0;
        if (!yb0Var.V) {
            if (!yb0Var.h) {
                canvas.save();
                float x = yb0Var.a.getX() + yb0Var.r.getX();
                float y = yb0Var.a.getY() + yb0Var.r.getY();
                int i = yb0Var.d - yb0Var.c;
                float S1 = gl.S1(y, gl.m + ((a.getCurrentActionBarHeight() - yb0Var.c) >> 1), yb0Var.O);
                canvas.translate(x, S1);
                yb0Var.a.draw(canvas);
                RectF rectF = gl.P;
                float f = i / 2.0f;
                rectF.set(x, S1 - (yb0Var.F * f), yb0Var.a.getMeasuredWidth() + x, (f * yb0Var.F) + yb0Var.a.getMeasuredHeight() + S1);
                pb0 pb0Var = yb0Var.a;
                float f2 = x + pb0Var.E;
                float f3 = S1 + pb0Var.F;
                nb1 nb1Var = yb0Var.L;
                float f4 = pb0Var.y;
                nb1Var.getClass();
                rectF.set((int) (f2 - f4), (int) (f3 - f4), (int) (f2 + f4), (int) (f3 + f4));
                nb1Var.i = false;
                nb1Var.c = 0;
                nb1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            float alpha = (1.0f - (yb0Var.e.getVisibility() == 0 ? yb0Var.e.getAlpha() : 0.0f)) * yb0Var.a.s.c;
            a aVar = yb0Var.I;
            if (alpha != 0.0f) {
                aVar.setVisibility(0);
                int save2 = canvas.save();
                canvas.translate(yb0Var.I.getX(), yb0Var.I.getY());
                if (alpha != 1.0f) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, yb0Var.I.getMeasuredWidth(), yb0Var.I.getMeasuredHeight(), (int) (alpha * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                yb0Var.I.draw(canvas2);
                canvas2.restoreToCount(save2);
            } else {
                aVar.setVisibility(8);
            }
        }
        if (yb0Var.f) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        Canvas canvas2;
        yb0 yb0Var = this.s0;
        Paint paint = yb0Var.P;
        if (view == yb0Var.I) {
            return true;
        }
        aVar = ((e) yb0Var).actionBar;
        if (view != aVar || yb0Var.O <= 0.0f) {
            canvas2 = canvas;
        } else {
            paint.setColor(etb.w0(null, etb.d6, false));
            paint.setAlpha((int) (yb0Var.O * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), paint);
            ((ActionBarLayout) yb0Var.getParentLayout()).n(canvas2, (int) (yb0Var.O * 255.0f), view.getMeasuredHeight());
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
        yb0 yb0Var = this.s0;
        float f = 0.0f;
        if (z != yb0Var.V) {
            yb0Var.V = z;
            gl.C2(yb0Var.a);
            gl.V2(yb0Var.getParentActivity(), yb0Var.getClassGuid());
            if (yb0Var.V) {
                yb0Var.n0(false, 0.0f);
                yb0Var.a.setExpanded(false);
                addView(yb0Var.a, 0, vxe.c(-1.0f, -1));
            } else {
                yb0Var.r.addView(yb0Var.a, 0, vxe.c(-2.0f, -1));
            }
            gl.W2(yb0Var.getParentActivity(), yb0Var.getClassGuid());
        }
        if (yb0Var.V) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) yb0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) yb0Var.y.getLayoutParams()).rightMargin = gl.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) yb0Var.X.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb0Var.W.getLayoutParams()).topMargin = gl.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).bottomMargin = gl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) yb0Var.y.getLayoutParams()).rightMargin = gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) yb0Var.X.getLayoutParams()).topMargin = gl.M(10.0f);
            ((ViewGroup.MarginLayoutParams) yb0Var.W.getLayoutParams()).topMargin = gl.M(18.0f);
        }
        boolean z2 = yb0Var.M;
        boolean z3 = this.f >= gl.M(20.0f);
        yb0Var.M = z3;
        if (z2 != z3) {
            super.onMeasure(i, i2);
            if (yb0Var.M) {
                int i4 = -yb0Var.b.getTop();
                aVar = ((e) yb0Var).actionBar;
                i3 = gl.M(8.0f) + aVar.getMeasuredHeight() + i4;
            } else {
                i3 = 0;
            }
            stb stbVar = yb0Var.r;
            stbVar.setTranslationY((stbVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) yb0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = yb0Var.M;
            if (!yb0Var.V) {
                yb0Var.N = ValueAnimator.ofFloat(yb0Var.O, z4 ? 1.0f : 0.0f);
                float f2 = ((yb0Var.d - yb0Var.c) - gl.m) * yb0Var.F;
                if (z4) {
                    yb0Var.a.setExpanded(false);
                    f2 = yb0Var.r.getTranslationY();
                } else {
                    f = yb0Var.r.getTranslationY();
                }
                if (!yb0Var.G || z4) {
                    yb0Var.G = false;
                } else {
                    yb0Var.a.setExpanded(true);
                }
                yb0Var.N.addUpdateListener(new sb0(yb0Var, f2, f, z4));
                yb0Var.N.addListener(new lb0(yb0Var, (byte) 1));
                yb0Var.N.setDuration(250L);
                yb0Var.N.setInterpolator(gb.w);
                yb0Var.N.start();
            }
        }
        super.onMeasure(i, i2);
        yb0Var.c = yb0Var.a.getMeasuredHeight();
        yb0Var.d = yb0Var.a.getMeasuredWidth();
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
        yb0 yb0Var = this.n0;
        if (yb0Var.O > 0.0f || yb0Var.V || i2 <= 0 || yb0Var.F <= 0.0f) {
            return;
        }
        yb0Var.h0();
        yb0Var.n0(true, Utilities.i(yb0Var.F - (i2 / yb0Var.d), 1.0f, 0.0f));
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        yb0 yb0Var = this.n0;
        if (yb0Var.O > 0.0f || yb0Var.V || i4 == 0) {
            return;
        }
        yb0Var.h0();
        yb0Var.n0(true, Utilities.i(yb0Var.F - (i4 / yb0Var.d), 1.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.m0.b = i;
        this.n0.h0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        yb0 yb0Var = this.n0;
        return yb0Var.O <= 0.0f && !yb0Var.V;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.m0.b = 0;
        yb0 yb0Var = this.n0;
        yb0Var.l0(yb0Var.F > 0.5f, false, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        yb0 yb0Var = this.s0;
        if (!yb0Var.L.b(motionEvent)) {
            if (!yb0Var.V) {
                if (motionEvent.getAction() == 0) {
                    rb0 rb0Var = yb0Var.b;
                    Rect rect = gl.Q;
                    rb0Var.getHitRect(rect);
                    rect.offset(0, (int) yb0Var.r.getY());
                    if (yb0Var.O == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.o0 = true;
                        motionEvent.getX();
                        this.r0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z = this.o0) || this.p0)) {
                    float f = this.r0;
                    if (!z) {
                        yb0Var.n0(true, Utilities.i(((-(f - motionEvent.getY())) / yb0Var.d) + this.q0, 1.0f, 0.0f));
                    } else if (Math.abs(f - motionEvent.getY()) > gl.e) {
                        this.o0 = false;
                        this.p0 = true;
                        this.q0 = yb0Var.F;
                        motionEvent.getX();
                        this.r0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.p0) {
                        yb0Var.l0(yb0Var.F > 0.5f, false, false);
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
