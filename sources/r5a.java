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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class r5a extends HorizontalScrollView {
    public static final /* synthetic */ int u0 = 0;
    public int E;
    public final gn F;
    public final RectF G;
    public final float H;
    public final Paint I;
    public int J;
    public int K;
    public final GradientDrawable L;
    public final int M;
    public int N;
    public int O;
    public final k0c P;
    public final boolean Q;
    public final SparseArray R;
    public final SparseArray S;
    public boolean T;
    public int U;
    public int V;
    public float W;
    public int a;
    public float a0;
    public q5a b;
    public float b0;
    public final LinearLayout.LayoutParams c;
    public boolean c0;
    public final LinearLayout.LayoutParams d;
    public float d0;
    public final d1c e;
    public float e0;
    public p5a f;
    public final o5a f0;
    public boolean g0;
    public HashMap h;
    public boolean h0;
    public ValueAnimator i0;
    public float j0;
    public final float k0;
    public final float l0;
    public float m0;
    public HashMap n;
    public int n0;
    public final Paint o0;
    public boolean p0;
    public final gn q0;
    public final SparseArray r;
    public boolean r0;
    public View s;
    public long s0;
    public final o5a t0;
    public float w;
    public boolean x;
    public int y;

    public r5a(k0c k0cVar, Context context, boolean z) {
        super(context);
        this.a = 1;
        this.b = q5a.a;
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new SparseArray();
        a73 a73Var = a73.h;
        this.F = new gn(350L, this, a73Var);
        this.G = new RectF();
        this.J = 436207616;
        this.L = new GradientDrawable();
        this.M = bm.M(33.0f);
        this.N = bm.M(2.0f);
        this.O = 0;
        this.R = new SparseArray();
        this.S = new SparseArray();
        this.f0 = new o5a(this, (byte) 0);
        this.g0 = false;
        this.k0 = bm.M(64.0f);
        this.l0 = bm.M(33.0f);
        this.n0 = -1;
        this.o0 = new Paint();
        this.p0 = true;
        this.q0 = new gn(350L, this, a73Var);
        this.t0 = new o5a(this, (byte) 1);
        this.P = k0cVar;
        this.Q = z;
        this.H = ViewConfiguration.get(context).getScaledTouchSlop();
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        d1c d1cVar = new d1c((byte) 14, context, this);
        this.e = d1cVar;
        d1cVar.setOrientation(0);
        d1cVar.setPadding(bm.M(9.5f), 0, bm.M(9.5f), 0);
        addView(d1cVar, new FrameLayout.LayoutParams(-1, -1, 16));
        Paint paint = new Paint();
        this.I = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.c = new LinearLayout.LayoutParams(bm.M(33.0f), -1);
        this.d = new LinearLayout.LayoutParams(0, -1, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabSize() {
        return bm.M(this.h0 ? 64.0f : 33.0f);
    }

    public final FrameLayout b(int i, Drawable drawable) {
        String k = nu9.k(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        FrameLayout frameLayout = (FrameLayout) this.n.get(k);
        if (frameLayout != null) {
            g(k, frameLayout, i2);
        } else {
            frameLayout = new FrameLayout(getContext());
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout.addView(imageView, o6f.e(24, 24, 17));
            frameLayout.setFocusable(true);
            frameLayout.setOnClickListener(new m5a(this, (byte) 0));
            this.e.addView(frameLayout, i2);
        }
        frameLayout.setTag(R.id.index_tag, Integer.valueOf(i2));
        frameLayout.setSelected(i2 == this.E);
        this.h.put(k, frameLayout);
        return frameLayout;
    }

    public final qfb c(int i, Drawable drawable) {
        String k = nu9.k(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        qfb qfbVar = (qfb) this.n.get(k);
        if (qfbVar != null) {
            g(k, qfbVar, i2);
        } else {
            qfbVar = new qfb(getContext(), 1);
            qfbVar.f.setImageDrawable(drawable);
            qfbVar.setFocusable(true);
            qfbVar.setOnClickListener(new m5a(this, (byte) 1));
            qfbVar.setExpanded(this.g0);
            qfbVar.a(this.j0);
            this.e.addView(qfbVar, i2);
        }
        qfbVar.d = false;
        qfbVar.setTag(R.id.index_tag, Integer.valueOf(i2));
        qfbVar.setSelected(i2 == this.E);
        this.h.put(k, qfbVar);
        return qfbVar;
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.c0 = false;
        bm.r(this.f0);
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
            autoTransition.addTransition(new wm8(this, (byte) 1));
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
        d1c d1cVar;
        Canvas canvas2;
        float f;
        float f2;
        float textWidth;
        boolean z;
        float f3 = this.l0 - this.k0;
        float f4 = (1.0f - this.j0) * this.m0;
        int i = 0;
        while (true) {
            d1cVar = this.e;
            if (i >= d1cVar.getChildCount()) {
                break;
            }
            if (d1cVar.getChildAt(i) instanceof qfb) {
                qfb qfbVar = (qfb) d1cVar.getChildAt(i);
                float left = qfbVar.getLeft();
                float f5 = qfbVar.E;
                if (left != f5 && qfbVar.F) {
                    qfbVar.b = f5 - qfbVar.getLeft();
                    ValueAnimator valueAnimator = qfbVar.y;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        qfbVar.y.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(qfbVar.b, 0.0f);
                    qfbVar.y = ofFloat;
                    ofFloat.addUpdateListener(new kk2(qfbVar, this, (byte) 1));
                    qfbVar.y.addListener(new sa8((Object) qfbVar, (Object) this, (byte) 19));
                    qfbVar.y.start();
                }
                qfbVar.F = false;
                if (this.h0) {
                    qfbVar.setTranslationX(ho4.z(1.0f, this.j0, i * f3, f4) + qfbVar.b);
                } else {
                    qfbVar.setTranslationX(qfbVar.b);
                }
            }
            i++;
        }
        float height = getHeight();
        if (this.h0) {
            height = j47.z(1.0f, this.j0, bm.M(50.0f), getHeight());
        }
        float f6 = height;
        float f7 = this.q0.f(false, this.p0 ? 1.0f : 0.0f);
        if (isInEditMode() || this.y == 0 || this.K < 0) {
            canvas2 = canvas;
        } else {
            float f8 = this.E;
            gn gnVar = this.F;
            float f9 = gnVar.f(false, f8);
            Interpolator interpolator = gnVar.h;
            double d = f9;
            int floor = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            View view = null;
            View childAt = (floor < 0 || floor >= d1cVar.getChildCount()) ? null : d1cVar.getChildAt(floor);
            if (ceil >= 0 && ceil < d1cVar.getChildCount()) {
                view = d1cVar.getChildAt(ceil);
            }
            float f10 = f6 / 2.0f;
            if (childAt != null) {
                if (view != null) {
                    f = 2.0f;
                    float f11 = f9 - floor;
                    f2 = bm.V1((bm.Y1(this.j0, bm.M(33.0f), bm.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft(), (bm.Y1(this.j0, bm.M(33.0f), bm.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft(), f11);
                    textWidth = bm.V1(childAt instanceof qfb ? ((qfb) childAt).getTextWidth() : 0.0f, view instanceof qfb ? ((qfb) view).getTextWidth() : 0.0f, f11);
                } else {
                    f = 2.0f;
                    f2 = (bm.Y1(this.j0, bm.M(33.0f), bm.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft();
                    if (childAt instanceof qfb) {
                        textWidth = ((qfb) childAt).getTextWidth();
                    }
                    textWidth = 0.0f;
                }
                float M = bm.M(30.0f);
                float abs = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.25f) * f)) * M;
                float abs2 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.1f * f) + 0.9f) * M;
                float interpolation = a73.i.getInterpolation(this.j0);
                float Y1 = f10 + bm.Y1(interpolation, 0, bm.M(26.0f));
                float V1 = bm.V1(abs, textWidth + bm.M(10.0f), interpolation) / f;
                float V12 = (bm.V1(1.0f, 0.55f, interpolation) * abs2) / f;
                float f12 = Y1 + V12;
                RectF rectF = this.G;
                rectF.set(f2 - V1, Y1 - V12, f2 + V1, f12);
                z = this.Q;
                k0c k0cVar = this.P;
                Paint paint = this.o0;
                if (z) {
                    paint.setColor(fp2.p(p0c.u0(p0c.Fl, k0cVar), 12));
                } else {
                    paint.setColor(fp2.p(p0c.u0(p0c.yf, k0cVar), 46));
                    paint.setAlpha((int) (paint.getAlpha() * f7));
                }
                canvas2 = canvas;
                canvas2.drawRoundRect(rectF, rectF.height() / f, rectF.height() / f, paint);
            } else {
                f = 2.0f;
                if (view != null) {
                    f2 = (bm.Y1(this.j0, bm.M(33.0f), bm.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft();
                    if (view instanceof qfb) {
                        textWidth = ((qfb) view).getTextWidth();
                        float M2 = bm.M(30.0f);
                        float abs3 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.25f) * f)) * M2;
                        float abs22 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.1f * f) + 0.9f) * M2;
                        float interpolation2 = a73.i.getInterpolation(this.j0);
                        float Y12 = f10 + bm.Y1(interpolation2, 0, bm.M(26.0f));
                        float V13 = bm.V1(abs3, textWidth + bm.M(10.0f), interpolation2) / f;
                        float V122 = (bm.V1(1.0f, 0.55f, interpolation2) * abs22) / f;
                        float f122 = Y12 + V122;
                        RectF rectF2 = this.G;
                        rectF2.set(f2 - V13, Y12 - V122, f2 + V13, f122);
                        z = this.Q;
                        k0c k0cVar2 = this.P;
                        Paint paint2 = this.o0;
                        if (z) {
                        }
                        canvas2 = canvas;
                        canvas2.drawRoundRect(rectF2, rectF2.height() / f, rectF2.height() / f, paint2);
                    }
                } else {
                    f2 = 0.0f;
                }
                textWidth = 0.0f;
                float M22 = bm.M(30.0f);
                float abs32 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.25f) * f)) * M22;
                float abs222 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.1f * f) + 0.9f) * M22;
                float interpolation22 = a73.i.getInterpolation(this.j0);
                float Y122 = f10 + bm.Y1(interpolation22, 0, bm.M(26.0f));
                float V132 = bm.V1(abs32, textWidth + bm.M(10.0f), interpolation22) / f;
                float V1222 = (bm.V1(1.0f, 0.55f, interpolation22) * abs222) / f;
                float f1222 = Y122 + V1222;
                RectF rectF22 = this.G;
                rectF22.set(f2 - V132, Y122 - V1222, f2 + V132, f1222);
                z = this.Q;
                k0c k0cVar22 = this.P;
                Paint paint22 = this.o0;
                if (z) {
                }
                canvas2 = canvas;
                canvas2.drawRoundRect(rectF22, rectF22.height() / f, rectF22.height() / f, paint22);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode() || this.y == 0 || this.N <= 0) {
            return;
        }
        int i2 = this.J;
        Paint paint3 = this.I;
        paint3.setColor(i2);
        canvas2.drawRect(0.0f, f6 - this.N, d1cVar.getWidth(), f6, paint3);
    }

    public final boolean e(int i) {
        if (!this.T || i < 0) {
            return false;
        }
        d1c d1cVar = this.e;
        if (i >= d1cVar.getChildCount()) {
            return false;
        }
        View childAt = d1cVar.getChildAt(i);
        if (!(childAt instanceof qfb)) {
            return false;
        }
        qfb qfbVar = (qfb) childAt;
        return qfbVar.a == 0 && !qfbVar.d;
    }

    public final boolean f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        o5a o5aVar = this.f0;
        if (action == 0 && this.s == null) {
            this.c0 = true;
            bm.h3(o5aVar, 500L);
            this.a0 = motionEvent.getX();
            this.b0 = motionEvent.getY();
        }
        if (this.c0 && motionEvent.getAction() == 2) {
            float abs = Math.abs(motionEvent.getX() - this.a0);
            float f = this.H;
            if (abs > f || Math.abs(motionEvent.getY() - this.b0) > f) {
                this.c0 = false;
                bm.r(o5aVar);
            }
        }
        int action2 = motionEvent.getAction();
        o5a o5aVar2 = this.t0;
        d1c d1cVar = this.e;
        if (action2 != 2 || this.s == null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                return false;
            }
            this.s0 = -1L;
            bm.r(o5aVar2);
            bm.r(o5aVar);
            if (this.s != null) {
                int i = this.U;
                int i2 = this.V;
                if (i != i2) {
                    o(i, i2);
                    for (int i3 = 0; i3 < d1cVar.getChildCount(); i3++) {
                        d1cVar.getChildAt(i3).setTag(R.id.index_tag, Integer.valueOf(i3));
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new s39(this, (byte) 20));
                ofFloat.addListener(new o29((Object) this, (byte) 10));
                ofFloat.start();
            }
            this.c0 = false;
            j();
            return false;
        }
        int ceil = ((int) Math.ceil((motionEvent.getX() + getScrollX()) / getTabSize())) - 1;
        int i4 = this.V;
        if (ceil != i4) {
            if (ceil < i4) {
                while (!e(ceil) && ceil != this.V) {
                    ceil++;
                }
            } else {
                while (!e(ceil) && ceil != this.V) {
                    ceil--;
                }
            }
        }
        if (this.V != ceil && e(ceil)) {
            for (int i5 = 0; i5 < d1cVar.getChildCount(); i5++) {
                if (i5 != this.V) {
                    qfb qfbVar = (qfb) d1cVar.getChildAt(i5);
                    qfbVar.E = qfbVar.getLeft();
                    qfbVar.F = true;
                    qfbVar.invalidate();
                }
            }
            this.W += (ceil - this.V) * getTabSize();
            this.V = ceil;
            d1cVar.removeView(this.s);
            d1cVar.addView(this.s, this.V);
            invalidate();
        }
        this.e0 = this.a0 - motionEvent.getX();
        float x = motionEvent.getX();
        if (x < this.s.getMeasuredWidth() / 2.0f) {
            this.r0 = false;
            if (this.s0 <= 0) {
                this.s0 = System.currentTimeMillis();
            }
            bm.h3(o5aVar2, 16L);
        } else if (x > getMeasuredWidth() - (this.s.getMeasuredWidth() / 2.0f)) {
            this.r0 = true;
            if (this.s0 <= 0) {
                this.s0 = System.currentTimeMillis();
            }
            bm.h3(o5aVar2, 16L);
        } else {
            this.s0 = -1L;
            bm.r(o5aVar2);
        }
        d1cVar.invalidate();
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
        return this.E;
    }

    public float getExpandedOffset() {
        if (this.h0) {
            return bm.M(50.0f) * this.j0;
        }
        return 0.0f;
    }

    public q5a getType() {
        return this.b;
    }

    public final void h() {
        HashMap hashMap = this.n;
        d1c d1cVar = this.e;
        if (hashMap != null) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                d1cVar.removeView((View) ((Map.Entry) it.next()).getValue());
            }
            this.n.clear();
        }
        SparseArray sparseArray = this.r;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            View view = (View) sparseArray.valueAt(i);
            if (d1cVar.indexOfChild(view) != keyAt) {
                d1cVar.removeView(view);
                d1cVar.addView(view, keyAt);
            }
        }
        sparseArray.clear();
    }

    public final void i(final boolean z, final float f) {
        if (this.g0 != z) {
            this.g0 = z;
            if (!z) {
                fling(0);
            }
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.i0.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.j0, z ? 1.0f : 0.0f);
            this.i0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n5a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    r5a r5aVar = r5a.this;
                    d1c d1cVar = r5aVar.e;
                    if (!z) {
                        float childCount = r5aVar.l0 * d1cVar.getChildCount();
                        float scrollX = r5aVar.getScrollX();
                        float f2 = f;
                        float childCount2 = (scrollX + f2) / (r5aVar.k0 * d1cVar.getChildCount());
                        float measuredWidth = (childCount - r5aVar.getMeasuredWidth()) / childCount;
                        if (childCount2 > measuredWidth) {
                            childCount2 = measuredWidth;
                            f2 = 0.0f;
                        }
                        float f3 = childCount * childCount2;
                        if (f3 - f2 < 0.0f) {
                            f3 = f2;
                        }
                        r5aVar.m0 = (r5aVar.getScrollX() + f2) - f3;
                    }
                    r5aVar.j0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    for (int i = 0; i < d1cVar.getChildCount(); i++) {
                        d1cVar.getChildAt(i).invalidate();
                    }
                    d1cVar.invalidate();
                    r5aVar.p();
                }
            });
            this.i0.addListener(new m87(this, z, f, (byte) 1));
            this.i0.start();
            d1c d1cVar = this.e;
            if (z) {
                this.h0 = true;
                for (int i = 0; i < d1cVar.getChildCount(); i++) {
                    View childAt = d1cVar.getChildAt(i);
                    if (childAt instanceof qfb) {
                        ((qfb) childAt).setExpanded(true);
                    }
                    childAt.getLayoutParams().width = bm.M(64.0f);
                }
                d1cVar.requestLayout();
                getLayoutParams().height = bm.M(86.0f);
            }
            if (z) {
                float childCount = this.k0 * d1cVar.getChildCount() * ((getScrollX() + f) / (this.l0 * d1cVar.getChildCount()));
                this.m0 = childCount - (getScrollX() + f);
                this.n0 = (int) (childCount - f);
            }
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.E;
        if (i3 != i) {
            d1c d1cVar = this.e;
            View childAt = d1cVar.getChildAt(i3);
            if (childAt != null) {
                childAt.getLeft();
                SystemClock.elapsedRealtime();
            }
            this.E = i;
            if (i >= d1cVar.getChildCount()) {
                return;
            }
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i4 >= d1cVar.getChildCount()) {
                    break;
                }
                View childAt2 = d1cVar.getChildAt(i4);
                if (i4 != i) {
                    z = false;
                }
                childAt2.setSelected(z);
                i4++;
            }
            if (this.i0 == null) {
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
            d1c d1cVar = this.e;
            if (d1cVar.getChildAt(i) != null) {
                int left = d1cVar.getChildAt(i).getLeft();
                int i2 = this.M;
                if (i > 0) {
                    left -= i2;
                }
                int scrollX = getScrollX();
                if (left != this.O) {
                    if (left < scrollX) {
                        this.O = left;
                        smoothScrollTo(left, 0);
                    } else if (left + i2 > (getWidth() + scrollX) - (i2 << 1)) {
                        int width = (i2 * 3) + (left - getWidth());
                        this.O = width;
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
    
        if (fc7.Q2(r9, true) == false) goto L102;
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
        d1c d1cVar;
        byte b;
        int i3;
        String str;
        gu5 k;
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        float M = bm.M(33.0f);
        float M2 = bm.M(31.0f);
        float f = this.j0;
        float f2 = (M2 * f) + M;
        float scrollX = getScrollX() - (this.h0 ? (1.0f - f) * this.m0 : 0.0f);
        d1c d1cVar2 = this.e;
        int paddingLeft = (int) ((scrollX - d1cVar2.getPaddingLeft()) / f2);
        byte b2 = 1;
        int min = Math.min(d1cVar2.getChildCount(), ((int) Math.ceil(getMeasuredWidth() / f2)) + paddingLeft + 1);
        if (this.h0) {
            paddingLeft -= 2;
            min += 2;
            if (paddingLeft < 0) {
                paddingLeft = 0;
            }
            if (min > d1cVar2.getChildCount()) {
                min = d1cVar2.getChildCount();
            }
        }
        SparseArray sparseArray2 = this.S;
        sparseArray2.clear();
        int i4 = 0;
        while (true) {
            sparseArray = this.R;
            if (i4 >= sparseArray.size()) {
                break;
            }
            sparseArray2.put(((qfb) sparseArray.valueAt(i4)).s, (qfb) sparseArray.valueAt(i4));
            i4++;
        }
        sparseArray.clear();
        while (paddingLeft < min) {
            View childAt = d1cVar2.getChildAt(paddingLeft);
            if (childAt instanceof qfb) {
                qfb qfbVar = (qfb) childAt;
                int i5 = qfbVar.s;
                mf0 mf0Var = qfbVar.e;
                if (qfbVar.a == 2) {
                    Object tag = qfbVar.getTag(R.id.parent_tag);
                    Object tag2 = qfbVar.getTag(R.id.object_tag);
                    Drawable drawable = tag instanceof Drawable ? (Drawable) tag : null;
                    if (tag2 instanceof TLRPC.Document) {
                        mf0Var.n(gu5.b((TLRPC.Document) tag2), !nf6.e(b2) ? "36_36_firstframe" : "36_36_nolimit", null, null);
                    } else {
                        mf0Var.setImageDrawable(drawable);
                    }
                    i = paddingLeft;
                    i2 = min;
                    d1cVar = d1cVar2;
                    b = b2;
                } else {
                    Object tag3 = childAt.getTag();
                    Object tag4 = childAt.getTag(R.id.parent_tag);
                    TLRPC.Document document = (TLRPC.Document) childAt.getTag(R.id.object_tag);
                    if (tag3 instanceof TLRPC.Document) {
                        if (!qfbVar.c) {
                            qfbVar.w = os3.f((TLRPC.Document) tag3, p0c.W6, 0.2f, null);
                        }
                        k = gu5.b(document);
                        i = paddingLeft;
                        i2 = min;
                        str = null;
                    } else if (tag3 instanceof TLRPC.PhotoSize) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tag3;
                        if (tag4 instanceof TLRPC.TL_messages_stickerSet) {
                            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) tag4).set;
                            i3 = stickerSet.thumb_version;
                            if (qfbVar.c) {
                                i = paddingLeft;
                                i2 = min;
                            } else {
                                ArrayList<TLRPC.PhotoSize> arrayList = stickerSet.thumbs;
                                int i6 = p0c.W6;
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
                                qfbVar.w = os3.d(arrayList, i6, 0.2f, z);
                            }
                        } else {
                            i = paddingLeft;
                            i2 = min;
                            i3 = 0;
                        }
                        str = photoSize.type;
                        k = gu5.k(photoSize, document, i3);
                    } else {
                        i = paddingLeft;
                        i2 = min;
                        d1cVar = d1cVar2;
                        b = 1;
                    }
                    if (!qfbVar.c && qfbVar.w == null && document != null) {
                        qfbVar.w = os3.f(document, p0c.W6, 0.2f, null);
                    }
                    if (k != null) {
                        qfbVar.c = true;
                        tsb tsbVar = qfbVar.w;
                        boolean e = nf6.e(1);
                        String str2 = !e ? "40_40_firstframe" : "40_40";
                        if (str == null && fc7.X4(document)) {
                            d1cVar = d1cVar2;
                            ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                            if (arrayList2 != null && arrayList2.size() > 0) {
                                if (!e) {
                                    mf0Var.q(gu5.c(uf4.y(document.thumbs, 90, false, null, false), document), "40_40", tsbVar, tag4);
                                } else if (tsbVar != null) {
                                    mf0Var.q(gu5.b(document), str2, tsbVar, tag4);
                                } else {
                                    obj3 = tag4;
                                    mf0Var.j(gu5.b(document), str2, k, null, 0, obj3);
                                    obj2 = obj3;
                                    b = 1;
                                    qfbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                                }
                                obj2 = tag4;
                                b = 1;
                                qfbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                            }
                        } else {
                            d1cVar = d1cVar2;
                        }
                        gu5 gu5Var = k;
                        if (str == null) {
                            obj = tag4;
                            b = 1;
                        } else if (!str.equalsIgnoreCase("v")) {
                            obj = tag4;
                            b = 1;
                        } else if (tsbVar != null) {
                            mf0Var.q(gu5Var, str2, tsbVar, tag4);
                            obj2 = tag4;
                            b = 1;
                        } else {
                            obj3 = tag4;
                            mf0Var.j(gu5Var, str2, null, null, 0, obj3);
                            obj2 = obj3;
                            b = 1;
                        }
                        qfbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                    }
                    d1cVar = d1cVar2;
                    b = 1;
                }
                sparseArray.put(i5, qfbVar);
                sparseArray2.remove(i5);
            } else {
                i = paddingLeft;
                i2 = min;
                d1cVar = d1cVar2;
                b = b2;
            }
            paddingLeft = i + 1;
            b2 = b;
            min = i2;
            d1cVar2 = d1cVar;
        }
        for (int i9 = 0; i9 < sparseArray2.size(); i9++) {
            if (((qfb) sparseArray2.valueAt(i9)) != this.s) {
                ((qfb) sparseArray2.valueAt(i9)).e.setImageDrawable(null);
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
        int i5 = this.n0;
        if (i5 >= 0) {
            scrollTo(i5, 0);
            this.n0 = -1;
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
        this.E = i;
    }

    public void setDelegate(p5a p5aVar) {
        this.f = p5aVar;
    }

    public void setDragEnabled(boolean z) {
        this.T = z;
    }

    public void setImageReceiversLayerNum(int i) {
        this.a = i;
    }

    public void setIndicatorColor(int i) {
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.K = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.x = z;
        requestLayout();
    }

    public void setType(q5a q5aVar) {
        if (q5aVar == null || this.b == q5aVar) {
            return;
        }
        this.b = q5aVar;
        int ordinal = q5aVar.ordinal();
        GradientDrawable gradientDrawable = this.L;
        if (ordinal == 0) {
            gradientDrawable.setCornerRadius(0.0f);
        } else if (ordinal == 1) {
            float O = bm.O(3.0f);
            gradientDrawable.setCornerRadii(new float[]{O, O, O, O, 0.0f, 0.0f, 0.0f, 0.0f});
        }
    }

    public void setUnderlineColor(int i) {
        this.J = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.J = getResources().getColor(i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        if (this.N != i) {
            this.N = i;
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
