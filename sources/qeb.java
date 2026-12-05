// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import java.lang.reflect.Field;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public class qeb extends NestedScrollView implements my5 {
    public final vtb W;
    public final axa a0;
    public final peb b0;
    public boolean c0;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public float h0;
    public float i0;
    public float j0;
    public final OverScroller k0;
    public boolean l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public final FrameLayout r0;
    public boolean s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public boolean w0;

    public qeb(Context context, w73 w73Var) {
        super(context);
        Paint paint = new Paint(1);
        this.q0 = -1;
        new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, mo2.o(-16777216, 51)});
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        setClipChildren(false);
        setOverScrollMode(2);
        rt7.i(this);
        peb pebVar = new peb(this, getContext());
        this.b0 = pebVar;
        vtb vtbVar = new vtb(pebVar, w73Var);
        this.W = vtbVar;
        vtbVar.h0 = false;
        frameLayout.addView(pebVar, -1, -2);
        addView(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        paint.setColor(-16777216);
        setFadingEdgeLength(pl.M(12.0f));
        setVerticalFadingEdgeEnabled(true);
        setWillNotDraw(false);
        axa axaVar = new axa((Object) pebVar, (xn4) axa.p, 0.0f);
        this.a0 = axaVar;
        axaVar.m.b(100.0f);
        axaVar.f(1.0f);
        axaVar.b(new g20(this, (byte) 17));
        axaVar.m.a(1.0f);
        try {
            NestedScrollView.class.getDeclaredMethod("a", null).setAccessible(true);
        } catch (Exception e) {
            ef4.g(e, true);
        }
        try {
            Field declaredField = NestedScrollView.class.getDeclaredField("d");
            declaredField.setAccessible(true);
            this.k0 = (OverScroller) declaredField.get(this);
        } catch (Exception e2) {
            this.k0 = null;
            ef4.g(e2, true);
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean A(int i, int i2) {
        if (i2 == 0) {
            this.a0.d();
            this.c0 = true;
            this.d0 = this.b0.getTranslationY();
        }
        return true;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void C(int i) {
        OverScroller overScroller;
        if (this.c0 && i == 0) {
            this.c0 = false;
            if (this.d0 == 0.0f || (overScroller = this.k0) == null || !overScroller.isFinished()) {
                return;
            }
            K(this.f0);
        }
    }

    public final void D() {
        if (this.v0) {
            this.v0 = false;
            float scrollY = getScrollY();
            float f = this.b0.x;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new jeb(this, scrollY, f, (byte) 0));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(j63.f);
            ofFloat.start();
        }
    }

    public final void E(boolean z) {
        if (!this.v0 || z) {
            this.v0 = true;
            float scrollY = getScrollY();
            float f = this.b0.x;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new jeb(this, scrollY, f, (byte) 1));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(j63.f);
            ofFloat.start();
        }
    }

    public final void J() {
        scrollTo(0, 0);
        this.v0 = false;
        peb pebVar = this.b0;
        pebVar.x = 0.0f;
        pebVar.invalidate();
    }

    public final void K(float f) {
        axa axaVar = this.a0;
        if (!axaVar.f) {
            axaVar.a = f;
            axaVar.h();
        }
        if (getScrollY() < pl.M(2.0f)) {
            D();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(int i, int i2) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        String str;
        if (i != 0 && i2 != 0) {
            peb pebVar = this.b0;
            oeb oebVar = pebVar.r[0];
            CharSequence charSequence = oebVar.n;
            leb lebVar = oebVar.o;
            if (lebVar != null) {
                spannableStringBuilder = lebVar.k;
                str = lebVar.l;
            } else {
                spannableStringBuilder = null;
                str = null;
            }
            int hashCode = charSequence.hashCode();
            int hashCode2 = spannableStringBuilder != null ? spannableStringBuilder.hashCode() : 0;
            int hashCode3 = str != null ? str.hashCode() : 0;
            Point point = pl.q;
            boolean z = point.x > point.y;
            if (this.m0 != hashCode || this.n0 != hashCode2 || this.o0 != hashCode3 || this.l0 != z || this.p0 != i2 || pebVar.J) {
                this.m0 = hashCode;
                this.n0 = hashCode2;
                this.o0 = hashCode3;
                this.l0 = z;
                this.p0 = i2;
                pebVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
                oeb[] oebVarArr = pebVar.r;
                int a = oebVarArr[0].a(i2);
                oeb oebVar2 = oebVarArr[1];
                i3 = pl.W1(pebVar.I, a, oebVar2 != null ? oebVar2.a(i2) : 0);
                if (i3 < 0) {
                    ((ViewGroup.MarginLayoutParams) this.r0.getLayoutParams()).topMargin = i3;
                    this.q0 = -1;
                    return;
                }
                return;
            }
        }
        i3 = -1;
        if (i3 < 0) {
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void computeScroll() {
        OverScroller overScroller;
        super.computeScroll();
        if (this.c0 || this.d0 == 0.0f || (overScroller = this.k0) == null || !overScroller.isFinished()) {
            return;
        }
        K(0.0f);
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean d(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr[1] = 0;
        if (this.c0) {
            float f = this.d0;
            float f2 = 0.0f;
            if ((f > 0.0f && i2 > 0) || (f < 0.0f && i2 < 0)) {
                float f3 = i2;
                float f4 = f - f3;
                if (f > 0.0f) {
                    if (f4 < 0.0f) {
                        this.d0 = 0.0f;
                        iArr[1] = (int) (f3 + f4 + 0.0f);
                    } else {
                        this.d0 = f4;
                        iArr[1] = i2;
                        f2 = f4;
                    }
                } else if (f4 > 0.0f) {
                    this.d0 = 0.0f;
                    iArr[1] = (int) (f3 + f4 + 0.0f);
                } else {
                    this.d0 = f4;
                    iArr[1] = i2;
                    f2 = f4;
                }
                this.b0.setTranslationY(f2);
                this.W.v();
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.t0) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int scrollY = getScrollY();
        int save = canvas.save();
        int i = height + scrollY;
        canvas.clipRect(0, scrollY, width, this.u0 + i);
        canvas.clipRect(0, scrollY, width, i);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // my5
    public final void e(RectF rectF) {
        oeb oebVar;
        peb pebVar = this.b0;
        oeb[] oebVarArr = pebVar.r;
        if (oebVarArr == null || (oebVar = oebVarArr[0]) == null || oebVar.p == null) {
            return;
        }
        float f = pebVar.G;
        float W1 = (pl.W1(pebVar.x, oebVar.m, oebVar.l) + pebVar.H) - pebVar.r[0].p.b();
        float width = getWidth() - pebVar.G;
        int i = pebVar.H;
        oeb oebVar2 = pebVar.r[0];
        rectF.set(f, W1, width, pl.W1(pebVar.x, oebVar2.m, oebVar2.l) + i);
        float x = pebVar.getX() - getScrollX();
        FrameLayout frameLayout = this.r0;
        rectF.offset(frameLayout.getX() + x, frameLayout.getY() + (pebVar.getY() - getScrollY()));
    }

    @Override // my5
    public final void f(Canvas canvas, float f) {
        oeb oebVar;
        peb pebVar = this.b0;
        oeb[] oebVarArr = pebVar.r;
        oeb[] oebVarArr2 = pebVar.r;
        if (oebVarArr == null || (oebVar = oebVarArr[0]) == null || oebVar.p == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        float x = pebVar.getX() - getScrollX();
        FrameLayout frameLayout = this.r0;
        float x2 = frameLayout.getX() + x + pebVar.G;
        float y = frameLayout.getY() + (pebVar.getY() - getScrollY()) + pebVar.H;
        oeb oebVar2 = oebVarArr2[0];
        canvas.translate(x2, (y + pl.W1(pebVar.x, oebVar2.m, oebVar2.l)) - oebVarArr2[0].p.b());
        leb lebVar = oebVarArr2[0].p;
        int width = getWidth();
        int i = pebVar.G;
        lebVar.a(canvas, (width - i) - i);
        canvas.restore();
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void g(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        float f;
        if (i4 != 0) {
            int round = Math.round((1.0f - Math.abs((-this.d0) / this.r0.getTop())) * i4);
            if (round != 0) {
                boolean z = this.c0;
                peb pebVar = this.b0;
                if (z) {
                    float f2 = this.d0 - round;
                    this.d0 = f2;
                    pebVar.setTranslationY(f2);
                } else if (!this.a0.f) {
                    OverScroller overScroller = this.k0;
                    float currVelocity = overScroller != null ? overScroller.getCurrVelocity() : Float.NaN;
                    if (Float.isNaN(currVelocity)) {
                        f = 0.0f;
                    } else {
                        Point point = pl.q;
                        float min = Math.min(point.x > point.y ? 3000.0f : 5000.0f, currVelocity);
                        round = (int) ((round * min) / currVelocity);
                        f = min * (-this.e0);
                    }
                    if (round != 0) {
                        float f3 = this.d0 - round;
                        this.d0 = f3;
                        pebVar.setTranslationY(f3);
                    }
                    K(f);
                }
            }
        }
        this.W.v();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public float getBottomFadingEdgeStrength() {
        return 1.0f;
    }

    public float getMaxTop() {
        FrameLayout frameLayout = this.r0;
        return frameLayout.getTop() - (frameLayout.getBottom() - getMeasuredHeight());
    }

    public int getPendingMarginTopDiff() {
        int i = this.q0;
        if (i >= 0) {
            return i - ((ViewGroup.MarginLayoutParams) this.r0.getLayoutParams()).topMargin;
        }
        return 0;
    }

    public float getProgressToBlackout() {
        return Utilities.i((getScrollY() - this.b0.getTranslationY()) / Math.min(this.p0, pl.M(40.0f)), 1.0f, 0.0f);
    }

    public float getTextTop() {
        return (this.b0.getTranslationY() + this.r0.getTop()) - getScrollY();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public float getTopFadingEdgeStrength() {
        return 1.0f;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void i(int i) {
        super.i(i);
        this.e0 = Math.signum(i);
        this.f0 = 0.0f;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.W.v();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if (r6.getY() >= (r0.getTranslationY() + (r5.r0.getTop() - getScrollY()))) goto L10;
     */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        peb pebVar = this.b0;
        if (pebVar.x == 1.0f && !this.s0) {
            if (motionEvent.getAction() == 0) {
            }
            if (motionEvent.getAction() == 0) {
                this.w0 = true;
                invalidate();
            } else if (this.w0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
                this.w0 = false;
                invalidate();
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (this.w0) {
            this.w0 = false;
            invalidate();
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        L(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if (r6.getY() >= (r0.getTranslationY() + (r5.r0.getTop() - getScrollY()))) goto L10;
     */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        peb pebVar = this.b0;
        if (pebVar.x == 1.0f && !this.s0) {
            if (motionEvent.getAction() == 0) {
            }
            if (motionEvent.getAction() == 0) {
                this.w0 = true;
                invalidate();
            } else if (this.w0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
                this.w0 = false;
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (this.w0) {
            this.w0 = false;
            invalidate();
        }
        return false;
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        super.scrollBy(i, i2);
        invalidate();
    }

    @Override // my5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        tg4.a(this, z);
    }

    public void F(pm pmVar) {
    }

    public void I(leb lebVar) {
    }

    public void G(CharacterStyle characterStyle, View view) {
    }

    public void H(URLSpan uRLSpan, View view, icb icbVar) {
    }
}
