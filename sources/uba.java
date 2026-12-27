// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class uba extends HorizontalScrollView {
    public static final /* synthetic */ int x0 = 0;
    public int H;
    public final go I;
    public final RectF J;
    public final float K;
    public final Paint L;
    public int M;
    public int N;
    public final GradientDrawable O;
    public final int P;
    public int Q;
    public int R;
    public final bqd S;
    public final boolean T;
    public final SparseArray U;
    public final SparseArray V;
    public boolean W;
    public int a;
    public int a0;
    public tba b;
    public int b0;
    public final LinearLayout.LayoutParams c;
    public float c0;
    public final LinearLayout.LayoutParams d;
    public float d0;
    public final tqd e;
    public float e0;
    public sba f;
    public boolean f0;
    public float g0;
    public HashMap h;
    public float h0;
    public final rba i0;
    public boolean j0;
    public boolean k0;
    public ValueAnimator l0;
    public float m0;
    public HashMap n;
    public final float n0;
    public final float o0;
    public float p0;
    public int q0;
    public final SparseArray r;
    public final Paint r0;
    public View s;
    public boolean s0;
    public final go t0;
    public boolean u0;
    public long v0;
    public float w;
    public final rba w0;
    public boolean x;
    public int y;

    public uba(bqd bqdVar, Context context, boolean z) {
        super(context);
        this.a = 1;
        this.b = tba.a;
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new SparseArray();
        c93 c93Var = c93.h;
        this.I = new go(350L, this, c93Var);
        this.J = new RectF();
        this.M = 436207616;
        this.O = new GradientDrawable();
        this.P = an.M(33.0f);
        this.Q = an.M(2.0f);
        this.R = 0;
        this.U = new SparseArray();
        this.V = new SparseArray();
        this.i0 = new rba(this, (byte) 0);
        this.j0 = false;
        this.n0 = an.M(64.0f);
        this.o0 = an.M(33.0f);
        this.q0 = -1;
        this.r0 = new Paint();
        this.s0 = true;
        this.t0 = new go(350L, this, c93Var);
        this.w0 = new rba(this, (byte) 1);
        this.S = bqdVar;
        this.T = z;
        this.K = ViewConfiguration.get(context).getScaledTouchSlop();
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        tqd tqdVar = new tqd((byte) 15, context, this);
        this.e = tqdVar;
        tqdVar.setOrientation(0);
        tqdVar.setPadding(an.M(9.5f), 0, an.M(9.5f), 0);
        addView(tqdVar, new FrameLayout.LayoutParams(-1, -1, 16));
        Paint paint = new Paint();
        this.L = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.c = new LinearLayout.LayoutParams(an.M(33.0f), -1);
        this.d = new LinearLayout.LayoutParams(0, -1, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabSize() {
        return an.M(this.k0 ? 64.0f : 33.0f);
    }

    public final FrameLayout b(int i, Drawable drawable) {
        String i2 = uwb.i(i, "tab");
        int i3 = this.y;
        this.y = i3 + 1;
        FrameLayout frameLayout = (FrameLayout) this.n.get(i2);
        if (frameLayout != null) {
            g(i2, frameLayout, i3);
        } else {
            frameLayout = new FrameLayout(getContext());
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout.addView(imageView, hyg.e(24, 24, 17));
            frameLayout.setFocusable(true);
            frameLayout.setOnClickListener(new pba(this, (byte) 0));
            this.e.addView(frameLayout, i3);
        }
        frameLayout.setTag(R.id.index_tag, Integer.valueOf(i3));
        frameLayout.setSelected(i3 == this.H);
        this.h.put(i2, frameLayout);
        return frameLayout;
    }

    public final fmb c(int i, Drawable drawable) {
        String i2 = uwb.i(i, "tab");
        int i3 = this.y;
        this.y = i3 + 1;
        fmb fmbVar = (fmb) this.n.get(i2);
        if (fmbVar != null) {
            g(i2, fmbVar, i3);
        } else {
            fmbVar = new fmb(getContext(), 1);
            fmbVar.f.setImageDrawable(drawable);
            fmbVar.setFocusable(true);
            fmbVar.setOnClickListener(new pba(this, (byte) 1));
            fmbVar.setExpanded(this.j0);
            fmbVar.a(this.m0);
            this.e.addView(fmbVar, i3);
        }
        fmbVar.d = false;
        fmbVar.setTag(R.id.index_tag, Integer.valueOf(i3));
        fmbVar.setSelected(i3 == this.H);
        this.h.put(i2, fmbVar);
        return fmbVar;
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.f0 = false;
        an.r(this.i0);
    }

    public final void d(boolean z) {
        this.n = this.h;
        this.h = new HashMap();
        this.r.clear();
        this.y = 0;
        if (z) {
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.setDuration(250L);
            autoTransition.setOrdering(0);
            autoTransition.addTransition(new fs8(this, (byte) 1));
            TransitionManager.beginDelayedTransition(this.e, autoTransition);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d3  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        tqd tqdVar;
        Canvas canvas2;
        float f;
        float f2;
        float textWidth;
        boolean z;
        float f3 = this.o0 - this.n0;
        float f4 = (1.0f - this.m0) * this.p0;
        int i = 0;
        while (true) {
            tqdVar = this.e;
            if (i >= tqdVar.getChildCount()) {
                break;
            }
            if (tqdVar.getChildAt(i) instanceof fmb) {
                fmb fmbVar = (fmb) tqdVar.getChildAt(i);
                float left = fmbVar.getLeft();
                float f5 = fmbVar.H;
                if (left != f5 && fmbVar.I) {
                    fmbVar.b = f5 - fmbVar.getLeft();
                    ValueAnimator valueAnimator = fmbVar.y;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        fmbVar.y.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fmbVar.b, 0.0f);
                    fmbVar.y = ofFloat;
                    ofFloat.addUpdateListener(new hm2(fmbVar, this, (byte) 1));
                    fmbVar.y.addListener(new ag8((Object) fmbVar, (Object) this, (byte) 19));
                    fmbVar.y.start();
                }
                fmbVar.I = false;
                if (this.k0) {
                    fmbVar.setTranslationX(jl4.z(1.0f, this.m0, i * f3, f4) + fmbVar.b);
                } else {
                    fmbVar.setTranslationX(fmbVar.b);
                }
            }
            i++;
        }
        float height = getHeight();
        if (this.k0) {
            height = dd9.d(1.0f, this.m0, an.M(50.0f), getHeight());
        }
        float f6 = height;
        float f7 = this.t0.f(false, this.s0 ? 1.0f : 0.0f);
        if (isInEditMode() || this.y == 0 || this.N < 0) {
            canvas2 = canvas;
        } else {
            float f8 = this.H;
            go goVar = this.I;
            float f9 = goVar.f(false, f8);
            Interpolator interpolator = goVar.h;
            double d = f9;
            int floor = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            View view = null;
            View childAt = (floor < 0 || floor >= tqdVar.getChildCount()) ? null : tqdVar.getChildAt(floor);
            if (ceil >= 0 && ceil < tqdVar.getChildCount()) {
                view = tqdVar.getChildAt(ceil);
            }
            float f10 = f6 / 2.0f;
            if (childAt != null) {
                if (view != null) {
                    f = 2.0f;
                    float f11 = f9 - floor;
                    f2 = an.V1((an.Y1(this.m0, an.M(33.0f), an.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft(), (an.Y1(this.m0, an.M(33.0f), an.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft(), f11);
                    textWidth = an.V1(childAt instanceof fmb ? ((fmb) childAt).getTextWidth() : 0.0f, view instanceof fmb ? ((fmb) view).getTextWidth() : 0.0f, f11);
                } else {
                    f = 2.0f;
                    f2 = (an.Y1(this.m0, an.M(33.0f), an.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft();
                    if (childAt instanceof fmb) {
                        textWidth = ((fmb) childAt).getTextWidth();
                    }
                    textWidth = 0.0f;
                }
                float M = an.M(30.0f);
                float abs = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(goVar.b()) : goVar.b())) * 0.25f) * f)) * M;
                float abs2 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(goVar.b()) : goVar.b())) * 0.1f * f) + 0.9f) * M;
                float interpolation = c93.i.getInterpolation(this.m0);
                float Y1 = f10 + an.Y1(interpolation, 0, an.M(26.0f));
                float V1 = an.V1(abs, textWidth + an.M(10.0f), interpolation) / f;
                float V12 = (an.V1(1.0f, 0.55f, interpolation) * abs2) / f;
                float f12 = Y1 + V12;
                RectF rectF = this.J;
                rectF.set(f2 - V1, Y1 - V12, f2 + V1, f12);
                z = this.T;
                bqd bqdVar = this.S;
                Paint paint = this.r0;
                if (z) {
                    paint.setColor(fr2.p(fqd.u0(fqd.Fl, bqdVar), 12));
                } else {
                    paint.setColor(fr2.p(fqd.u0(fqd.yf, bqdVar), 46));
                    paint.setAlpha((int) (paint.getAlpha() * f7));
                }
                canvas2 = canvas;
                canvas2.drawRoundRect(rectF, rectF.height() / f, rectF.height() / f, paint);
            } else {
                f = 2.0f;
                if (view != null) {
                    f2 = (an.Y1(this.m0, an.M(33.0f), an.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft();
                    if (view instanceof fmb) {
                        textWidth = ((fmb) view).getTextWidth();
                        float M2 = an.M(30.0f);
                        float abs3 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(goVar.b()) : goVar.b())) * 0.25f) * f)) * M2;
                        float abs22 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(goVar.b()) : goVar.b())) * 0.1f * f) + 0.9f) * M2;
                        float interpolation2 = c93.i.getInterpolation(this.m0);
                        float Y12 = f10 + an.Y1(interpolation2, 0, an.M(26.0f));
                        float V13 = an.V1(abs3, textWidth + an.M(10.0f), interpolation2) / f;
                        float V122 = (an.V1(1.0f, 0.55f, interpolation2) * abs22) / f;
                        float f122 = Y12 + V122;
                        RectF rectF2 = this.J;
                        rectF2.set(f2 - V13, Y12 - V122, f2 + V13, f122);
                        z = this.T;
                        bqd bqdVar2 = this.S;
                        Paint paint2 = this.r0;
                        if (z) {
                        }
                        canvas2 = canvas;
                        canvas2.drawRoundRect(rectF2, rectF2.height() / f, rectF2.height() / f, paint2);
                    }
                } else {
                    f2 = 0.0f;
                }
                textWidth = 0.0f;
                float M22 = an.M(30.0f);
                float abs32 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(goVar.b()) : goVar.b())) * 0.25f) * f)) * M22;
                float abs222 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(goVar.b()) : goVar.b())) * 0.1f * f) + 0.9f) * M22;
                float interpolation22 = c93.i.getInterpolation(this.m0);
                float Y122 = f10 + an.Y1(interpolation22, 0, an.M(26.0f));
                float V132 = an.V1(abs32, textWidth + an.M(10.0f), interpolation22) / f;
                float V1222 = (an.V1(1.0f, 0.55f, interpolation22) * abs222) / f;
                float f1222 = Y122 + V1222;
                RectF rectF22 = this.J;
                rectF22.set(f2 - V132, Y122 - V1222, f2 + V132, f1222);
                z = this.T;
                bqd bqdVar22 = this.S;
                Paint paint22 = this.r0;
                if (z) {
                }
                canvas2 = canvas;
                canvas2.drawRoundRect(rectF22, rectF22.height() / f, rectF22.height() / f, paint22);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode() || this.y == 0 || this.Q <= 0) {
            return;
        }
        int i2 = this.M;
        Paint paint3 = this.L;
        paint3.setColor(i2);
        canvas2.drawRect(0.0f, f6 - this.Q, tqdVar.getWidth(), f6, paint3);
    }

    public final boolean e(int i) {
        if (!this.W || i < 0) {
            return false;
        }
        tqd tqdVar = this.e;
        if (i >= tqdVar.getChildCount()) {
            return false;
        }
        View childAt = tqdVar.getChildAt(i);
        if (!(childAt instanceof fmb)) {
            return false;
        }
        fmb fmbVar = (fmb) childAt;
        return fmbVar.a == 0 && !fmbVar.d;
    }

    public final boolean f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        rba rbaVar = this.i0;
        if (action == 0 && this.s == null) {
            this.f0 = true;
            an.i3(rbaVar, 500L);
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
        }
        if (this.f0 && motionEvent.getAction() == 2) {
            float abs = Math.abs(motionEvent.getX() - this.d0);
            float f = this.K;
            if (abs > f || Math.abs(motionEvent.getY() - this.e0) > f) {
                this.f0 = false;
                an.r(rbaVar);
            }
        }
        int action2 = motionEvent.getAction();
        rba rbaVar2 = this.w0;
        tqd tqdVar = this.e;
        if (action2 != 2 || this.s == null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                return false;
            }
            this.v0 = -1L;
            an.r(rbaVar2);
            an.r(rbaVar);
            if (this.s != null) {
                int i = this.a0;
                int i2 = this.b0;
                if (i != i2) {
                    o(i, i2);
                    for (int i3 = 0; i3 < tqdVar.getChildCount(); i3++) {
                        tqdVar.getChildAt(i3).setTag(R.id.index_tag, Integer.valueOf(i3));
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new e69(this, (byte) 23));
                ofFloat.addListener(new f49((Object) this, (byte) 13));
                ofFloat.start();
            }
            this.f0 = false;
            j();
            return false;
        }
        int ceil = ((int) Math.ceil((motionEvent.getX() + getScrollX()) / getTabSize())) - 1;
        int i4 = this.b0;
        if (ceil != i4) {
            if (ceil < i4) {
                while (!e(ceil) && ceil != this.b0) {
                    ceil++;
                }
            } else {
                while (!e(ceil) && ceil != this.b0) {
                    ceil--;
                }
            }
        }
        if (this.b0 != ceil && e(ceil)) {
            for (int i5 = 0; i5 < tqdVar.getChildCount(); i5++) {
                if (i5 != this.b0) {
                    fmb fmbVar = (fmb) tqdVar.getChildAt(i5);
                    fmbVar.H = fmbVar.getLeft();
                    fmbVar.I = true;
                    fmbVar.invalidate();
                }
            }
            this.c0 += (ceil - this.b0) * getTabSize();
            this.b0 = ceil;
            tqdVar.removeView(this.s);
            tqdVar.addView(this.s, this.b0);
            invalidate();
        }
        this.h0 = this.d0 - motionEvent.getX();
        float x = motionEvent.getX();
        if (x < this.s.getMeasuredWidth() / 2.0f) {
            this.u0 = false;
            if (this.v0 <= 0) {
                this.v0 = System.currentTimeMillis();
            }
            an.i3(rbaVar2, 16L);
        } else if (x > getMeasuredWidth() - (this.s.getMeasuredWidth() / 2.0f)) {
            this.u0 = true;
            if (this.v0 <= 0) {
                this.v0 = System.currentTimeMillis();
            }
            an.i3(rbaVar2, 16L);
        } else {
            this.v0 = -1L;
            an.r(rbaVar2);
        }
        tqdVar.invalidate();
        j();
        return true;
    }

    public final void g(String str, FrameLayout frameLayout, int i) {
        HashMap hashMap = this.n;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        this.r.put(i, frameLayout);
    }

    public int getCurrentPosition() {
        return this.H;
    }

    public float getExpandedOffset() {
        if (this.k0) {
            return an.M(50.0f) * this.m0;
        }
        return 0.0f;
    }

    public tba getType() {
        return this.b;
    }

    public final void h() {
        HashMap hashMap = this.n;
        tqd tqdVar = this.e;
        if (hashMap != null) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                tqdVar.removeView((View) ((Map.Entry) it.next()).getValue());
            }
            this.n.clear();
        }
        SparseArray sparseArray = this.r;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            View view = (View) sparseArray.valueAt(i);
            if (tqdVar.indexOfChild(view) != keyAt) {
                tqdVar.removeView(view);
                tqdVar.addView(view, keyAt);
            }
        }
        sparseArray.clear();
    }

    public final void i(final boolean z, final float f) {
        if (this.j0 != z) {
            this.j0 = z;
            if (!z) {
                fling(0);
            }
            ValueAnimator valueAnimator = this.l0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.l0.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.m0, z ? 1.0f : 0.0f);
            this.l0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qba
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    uba ubaVar = uba.this;
                    tqd tqdVar = ubaVar.e;
                    if (!z) {
                        float childCount = ubaVar.o0 * tqdVar.getChildCount();
                        float scrollX = ubaVar.getScrollX();
                        float f2 = f;
                        float childCount2 = (scrollX + f2) / (ubaVar.n0 * tqdVar.getChildCount());
                        float measuredWidth = (childCount - ubaVar.getMeasuredWidth()) / childCount;
                        if (childCount2 > measuredWidth) {
                            childCount2 = measuredWidth;
                            f2 = 0.0f;
                        }
                        float f3 = childCount * childCount2;
                        if (f3 - f2 < 0.0f) {
                            f3 = f2;
                        }
                        ubaVar.p0 = (ubaVar.getScrollX() + f2) - f3;
                    }
                    ubaVar.m0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    for (int i = 0; i < tqdVar.getChildCount(); i++) {
                        tqdVar.getChildAt(i).invalidate();
                    }
                    tqdVar.invalidate();
                    ubaVar.p();
                }
            });
            this.l0.addListener(new rd7(this, z, f, (byte) 1));
            this.l0.start();
            tqd tqdVar = this.e;
            if (z) {
                this.k0 = true;
                for (int i = 0; i < tqdVar.getChildCount(); i++) {
                    View childAt = tqdVar.getChildAt(i);
                    if (childAt instanceof fmb) {
                        ((fmb) childAt).setExpanded(true);
                    }
                    childAt.getLayoutParams().width = an.M(64.0f);
                }
                tqdVar.requestLayout();
                getLayoutParams().height = an.M(86.0f);
            }
            if (z) {
                float childCount = this.n0 * tqdVar.getChildCount() * ((getScrollX() + f) / (this.o0 * tqdVar.getChildCount()));
                this.p0 = childCount - (getScrollX() + f);
                this.q0 = (int) (childCount - f);
            }
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.H;
        if (i3 != i) {
            tqd tqdVar = this.e;
            View childAt = tqdVar.getChildAt(i3);
            if (childAt != null) {
                childAt.getLeft();
                SystemClock.elapsedRealtime();
            }
            this.H = i;
            if (i >= tqdVar.getChildCount()) {
                return;
            }
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i4 >= tqdVar.getChildCount()) {
                    break;
                }
                View childAt2 = tqdVar.getChildAt(i4);
                if (i4 != i) {
                    z = false;
                }
                childAt2.setSelected(z);
                i4++;
            }
            if (this.l0 == null) {
                if (i2 != i || i <= 1) {
                    l(i);
                } else {
                    l(i - 1);
                }
            }
            invalidate();
        }
    }

    public final void l(int i) {
        if (this.y != 0) {
            tqd tqdVar = this.e;
            if (tqdVar.getChildAt(i) != null) {
                int left = tqdVar.getChildAt(i).getLeft();
                int i2 = this.P;
                if (i > 0) {
                    left -= i2;
                }
                int scrollX = getScrollX();
                if (left != this.R) {
                    if (left < scrollX) {
                        this.R = left;
                        smoothScrollTo(left, 0);
                    } else if (left + i2 > (getWidth() + scrollX) - (i2 << 1)) {
                        int width = (i2 * 3) + (left - getWidth());
                        this.R = width;
                        smoothScrollTo(width, 0);
                    }
                }
            }
        }
    }

    public final void m(int i) {
        if (i < 0 || i >= this.y) {
            return;
        }
        this.e.getChildAt(i).performClick();
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01f8, code lost:
    
        if (r1.equalsIgnoreCase("a") != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01fa, code lost:
    
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0221, code lost:
    
        if (r5 == null) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0223, code lost:
    
        r12.q(r13, r14, r5, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0227, code lost:
    
        r12.j(r13, r14, r13, null, 0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0209, code lost:
    
        if (r13.p != r2) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x020b, code lost:
    
        r17 = r18;
        r12.o(r13, r14, "tgs", r5, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0214, code lost:
    
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0217, code lost:
    
        r17 = r18;
        r12.o(r13, r14, "webp", r5, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0205, code lost:
    
        if (hh7.U2(r9, true) == false) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n() {
        SparseArray sparseArray;
        int i;
        int i2;
        tqd tqdVar;
        byte b;
        int i3;
        String str;
        mz5 k;
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        float M = an.M(33.0f);
        float M2 = an.M(31.0f);
        float f = this.m0;
        float f2 = (M2 * f) + M;
        float scrollX = getScrollX() - (this.k0 ? (1.0f - f) * this.p0 : 0.0f);
        tqd tqdVar2 = this.e;
        int paddingLeft = (int) ((scrollX - tqdVar2.getPaddingLeft()) / f2);
        byte b2 = 1;
        int min = Math.min(tqdVar2.getChildCount(), ((int) Math.ceil(getMeasuredWidth() / f2)) + paddingLeft + 1);
        if (this.k0) {
            paddingLeft -= 2;
            min += 2;
            if (paddingLeft < 0) {
                paddingLeft = 0;
            }
            if (min > tqdVar2.getChildCount()) {
                min = tqdVar2.getChildCount();
            }
        }
        SparseArray sparseArray2 = this.V;
        sparseArray2.clear();
        int i4 = 0;
        while (true) {
            sparseArray = this.U;
            if (i4 >= sparseArray.size()) {
                break;
            }
            sparseArray2.put(((fmb) sparseArray.valueAt(i4)).s, (fmb) sparseArray.valueAt(i4));
            i4++;
        }
        sparseArray.clear();
        while (paddingLeft < min) {
            View childAt = tqdVar2.getChildAt(paddingLeft);
            if (childAt instanceof fmb) {
                fmb fmbVar = (fmb) childAt;
                int i5 = fmbVar.s;
                vg0 vg0Var = fmbVar.e;
                if (fmbVar.a == 2) {
                    Object tag = fmbVar.getTag(R.id.parent_tag);
                    Object tag2 = fmbVar.getTag(R.id.object_tag);
                    Drawable drawable = tag instanceof Drawable ? (Drawable) tag : null;
                    if (tag2 instanceof TLRPC.Document) {
                        vg0Var.m(mz5.b((TLRPC.Document) tag2), !gl6.e(b2) ? "36_36_firstframe" : "36_36_nolimit", null, null);
                    } else {
                        vg0Var.setImageDrawable(drawable);
                    }
                    i = paddingLeft;
                    i2 = min;
                    tqdVar = tqdVar2;
                    b = b2;
                } else {
                    Object tag3 = childAt.getTag();
                    Object tag4 = childAt.getTag(R.id.parent_tag);
                    TLRPC.Document document = (TLRPC.Document) childAt.getTag(R.id.object_tag);
                    if (tag3 instanceof TLRPC.Document) {
                        if (!fmbVar.c) {
                            fmbVar.w = aw3.f((TLRPC.Document) tag3, fqd.W6, 0.2f, null);
                        }
                        k = mz5.b(document);
                        i = paddingLeft;
                        i2 = min;
                        str = null;
                    } else if (tag3 instanceof TLRPC.PhotoSize) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tag3;
                        if (tag4 instanceof TLRPC.TL_messages_stickerSet) {
                            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) tag4).set;
                            i3 = stickerSet.thumb_version;
                            if (fmbVar.c) {
                                i = paddingLeft;
                                i2 = min;
                            } else {
                                ArrayList<TLRPC.PhotoSize> arrayList = stickerSet.thumbs;
                                int i6 = fqd.W6;
                                i = paddingLeft;
                                int size = arrayList.size();
                                i2 = min;
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= size) {
                                        z = false;
                                        break;
                                    }
                                    int i8 = size;
                                    if ("v".equalsIgnoreCase(arrayList.get(i7).type)) {
                                        z = true;
                                        break;
                                    } else {
                                        i7++;
                                        size = i8;
                                    }
                                }
                                fmbVar.w = aw3.d(arrayList, i6, 0.2f, z);
                            }
                        } else {
                            i = paddingLeft;
                            i2 = min;
                            i3 = 0;
                        }
                        str = photoSize.type;
                        k = mz5.k(photoSize, document, i3);
                    } else {
                        i = paddingLeft;
                        i2 = min;
                        tqdVar = tqdVar2;
                        b = 1;
                    }
                    if (!fmbVar.c && fmbVar.w == null && document != null) {
                        fmbVar.w = aw3.f(document, fqd.W6, 0.2f, null);
                    }
                    if (k != null) {
                        fmbVar.c = true;
                        czb czbVar = fmbVar.w;
                        boolean e = gl6.e(1);
                        String str2 = !e ? "40_40_firstframe" : "40_40";
                        if (str == null && hh7.Z4(document)) {
                            tqdVar = tqdVar2;
                            ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                            if (arrayList2 != null && arrayList2.size() > 0) {
                                if (!e) {
                                    vg0Var.q(mz5.c(gk4.y(document.thumbs, 90, false, null, false), document), "40_40", czbVar, tag4);
                                } else if (czbVar != null) {
                                    vg0Var.q(mz5.b(document), str2, czbVar, tag4);
                                } else {
                                    obj3 = tag4;
                                    vg0Var.j(mz5.b(document), str2, k, null, 0, obj3);
                                    obj2 = obj3;
                                    b = 1;
                                    fmbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                                }
                                obj2 = tag4;
                                b = 1;
                                fmbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                            }
                        } else {
                            tqdVar = tqdVar2;
                        }
                        mz5 mz5Var = k;
                        if (str == null) {
                            obj = tag4;
                            b = 1;
                        } else if (!str.equalsIgnoreCase("v")) {
                            obj = tag4;
                            b = 1;
                        } else if (czbVar != null) {
                            vg0Var.q(mz5Var, str2, czbVar, tag4);
                            obj2 = tag4;
                            b = 1;
                        } else {
                            obj3 = tag4;
                            vg0Var.j(mz5Var, str2, null, null, 0, obj3);
                            obj2 = obj3;
                            b = 1;
                        }
                        fmbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                    }
                    tqdVar = tqdVar2;
                    b = 1;
                }
                sparseArray.put(i5, fmbVar);
                sparseArray2.remove(i5);
            } else {
                i = paddingLeft;
                i2 = min;
                tqdVar = tqdVar2;
                b = b2;
            }
            paddingLeft = i + 1;
            b2 = b;
            min = i2;
            tqdVar2 = tqdVar;
        }
        for (int i9 = 0; i9 < sparseArray2.size(); i9++) {
            if (((fmb) sparseArray2.valueAt(i9)) != this.s) {
                ((fmb) sparseArray2.valueAt(i9)).e.setImageDrawable(null);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return f(motionEvent) || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n();
        int i5 = this.q0;
        if (i5 >= 0) {
            scrollTo(i5, 0);
            this.q0 = -1;
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        n();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return f(motionEvent) || super.onTouchEvent(motionEvent);
    }

    public final void q() {
        for (int i = 0; i < this.y; i++) {
            View childAt = this.e.getChildAt(i);
            if (this.x) {
                childAt.setLayoutParams(this.d);
            } else {
                childAt.setLayoutParams(this.c);
            }
        }
    }

    public void setCurrentPosition(int i) {
        this.H = i;
    }

    public void setDelegate(sba sbaVar) {
        this.f = sbaVar;
    }

    public void setDragEnabled(boolean z) {
        this.W = z;
    }

    public void setImageReceiversLayerNum(int i) {
        this.a = i;
    }

    public void setIndicatorColor(int i) {
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.N = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.x = z;
        requestLayout();
    }

    public void setType(tba tbaVar) {
        if (tbaVar == null || this.b == tbaVar) {
            return;
        }
        this.b = tbaVar;
        int ordinal = tbaVar.ordinal();
        GradientDrawable gradientDrawable = this.O;
        if (ordinal == 0) {
            gradientDrawable.setCornerRadius(0.0f);
        } else if (ordinal == 1) {
            float O = an.O(3.0f);
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, 0.0f, 0.0f, 0.0f, 0.0f});
        }
    }

    public void setUnderlineColor(int i) {
        this.M = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.M = getResources().getColor(i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        if (this.Q != i) {
            this.Q = i;
            invalidate();
        }
    }

    public void j() {
    }

    public void p() {
    }

    public void o(int i, int i2) {
    }
}
