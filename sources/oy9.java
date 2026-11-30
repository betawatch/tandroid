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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class oy9 extends HorizontalScrollView {
    public static final /* synthetic */ int u0 = 0;
    public int E;
    public final mm F;
    public final RectF G;
    public final float H;
    public final Paint I;
    public int J;
    public int K;
    public final GradientDrawable L;
    public final int M;
    public int N;
    public int O;
    public final trb P;
    public final boolean Q;
    public final SparseArray R;
    public final SparseArray S;
    public boolean T;
    public int U;
    public int V;
    public float W;
    public int a;
    public float a0;
    public ny9 b;
    public float b0;
    public final LinearLayout.LayoutParams c;
    public boolean c0;
    public final LinearLayout.LayoutParams d;
    public float d0;
    public final lsb e;
    public float e0;
    public my9 f;
    public final ly9 f0;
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
    public final mm q0;
    public final SparseArray r;
    public boolean r0;
    public View s;
    public long s0;
    public final ly9 t0;
    public float w;
    public boolean x;
    public int y;

    public oy9(trb trbVar, Context context, boolean z) {
        super(context);
        this.a = 1;
        this.b = ny9.a;
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new SparseArray();
        v43 v43Var = v43.h;
        this.F = new mm(350L, this, v43Var);
        this.G = new RectF();
        this.J = 436207616;
        this.L = new GradientDrawable();
        this.M = hl.M(33.0f);
        this.N = hl.M(2.0f);
        this.O = 0;
        this.R = new SparseArray();
        this.S = new SparseArray();
        this.f0 = new ly9(this, (byte) 0);
        this.g0 = false;
        this.k0 = hl.M(64.0f);
        this.l0 = hl.M(33.0f);
        this.n0 = -1;
        this.o0 = new Paint();
        this.p0 = true;
        this.q0 = new mm(350L, this, v43Var);
        this.t0 = new ly9(this, (byte) 1);
        this.P = trbVar;
        this.Q = z;
        this.H = ViewConfiguration.get(context).getScaledTouchSlop();
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        lsb lsbVar = new lsb((byte) 15, context, this);
        this.e = lsbVar;
        lsbVar.setOrientation(0);
        lsbVar.setPadding(hl.M(9.5f), 0, hl.M(9.5f), 0);
        addView(lsbVar, new FrameLayout.LayoutParams(-1, -1, 16));
        Paint paint = new Paint();
        this.I = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.c = new LinearLayout.LayoutParams(hl.M(33.0f), -1);
        this.d = new LinearLayout.LayoutParams(0, -1, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabSize() {
        return hl.M(this.h0 ? 64.0f : 33.0f);
    }

    public final FrameLayout b(int i, Drawable drawable) {
        String j = jl9.j(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        FrameLayout frameLayout = (FrameLayout) this.n.get(j);
        if (frameLayout != null) {
            g(j, frameLayout, i2);
        } else {
            frameLayout = new FrameLayout(getContext());
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout.addView(imageView, rwe.e(24, 24, 17));
            frameLayout.setFocusable(true);
            frameLayout.setOnClickListener(new jy9(this, (byte) 0));
            this.e.addView(frameLayout, i2);
        }
        frameLayout.setTag(R.id.index_tag, Integer.valueOf(i2));
        frameLayout.setSelected(i2 == this.E);
        this.h.put(j, frameLayout);
        return frameLayout;
    }

    public final q7b c(int i, Drawable drawable) {
        String j = jl9.j(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        q7b q7bVar = (q7b) this.n.get(j);
        if (q7bVar != null) {
            g(j, q7bVar, i2);
        } else {
            q7bVar = new q7b(getContext(), 1);
            q7bVar.f.setImageDrawable(drawable);
            q7bVar.setFocusable(true);
            q7bVar.setOnClickListener(new jy9(this, (byte) 1));
            q7bVar.setExpanded(this.g0);
            q7bVar.a(this.j0);
            this.e.addView(q7bVar, i2);
        }
        q7bVar.d = false;
        q7bVar.setTag(R.id.index_tag, Integer.valueOf(i2));
        q7bVar.setSelected(i2 == this.E);
        this.h.put(j, q7bVar);
        return q7bVar;
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.c0 = false;
        hl.r(this.f0);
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
            autoTransition.addTransition(new tf8(this, (byte) 1));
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
        lsb lsbVar;
        Canvas canvas2;
        float f;
        float f2;
        float textWidth;
        boolean z;
        float f3 = this.l0 - this.k0;
        float f4 = (1.0f - this.j0) * this.m0;
        int i = 0;
        while (true) {
            lsbVar = this.e;
            if (i >= lsbVar.getChildCount()) {
                break;
            }
            if (lsbVar.getChildAt(i) instanceof q7b) {
                q7b q7bVar = (q7b) lsbVar.getChildAt(i);
                float left = q7bVar.getLeft();
                float f5 = q7bVar.E;
                if (left != f5 && q7bVar.F) {
                    q7bVar.b = f5 - q7bVar.getLeft();
                    ValueAnimator valueAnimator = q7bVar.y;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        q7bVar.y.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(q7bVar.b, 0.0f);
                    q7bVar.y = ofFloat;
                    ofFloat.addUpdateListener(new ji2(q7bVar, this, (byte) 1));
                    q7bVar.y.addListener(new fh8((Object) q7bVar, (Object) this, (byte) 17));
                    q7bVar.y.start();
                }
                q7bVar.F = false;
                if (this.h0) {
                    q7bVar.setTranslationX(se4.A(1.0f, this.j0, i * f3, f4) + q7bVar.b);
                } else {
                    q7bVar.setTranslationX(q7bVar.b);
                }
            }
            i++;
        }
        float height = getHeight();
        if (this.h0) {
            height = uv6.B(1.0f, this.j0, hl.M(50.0f), getHeight());
        }
        float f6 = height;
        float e = this.q0.e(false, this.p0 ? 1.0f : 0.0f);
        if (isInEditMode() || this.y == 0 || this.K < 0) {
            canvas2 = canvas;
        } else {
            float f7 = this.E;
            mm mmVar = this.F;
            float e2 = mmVar.e(false, f7);
            Interpolator interpolator = mmVar.h;
            double d = e2;
            int floor = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            View view = null;
            View childAt = (floor < 0 || floor >= lsbVar.getChildCount()) ? null : lsbVar.getChildAt(floor);
            if (ceil >= 0 && ceil < lsbVar.getChildCount()) {
                view = lsbVar.getChildAt(ceil);
            }
            float f8 = f6 / 2.0f;
            if (childAt != null) {
                if (view != null) {
                    f = 2.0f;
                    float f9 = e2 - floor;
                    f2 = hl.S1((hl.V1(this.j0, hl.M(33.0f), hl.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft(), (hl.V1(this.j0, hl.M(33.0f), hl.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft(), f9);
                    textWidth = hl.S1(childAt instanceof q7b ? ((q7b) childAt).getTextWidth() : 0.0f, view instanceof q7b ? ((q7b) view).getTextWidth() : 0.0f, f9);
                } else {
                    f = 2.0f;
                    f2 = (hl.V1(this.j0, hl.M(33.0f), hl.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft();
                    if (childAt instanceof q7b) {
                        textWidth = ((q7b) childAt).getTextWidth();
                    }
                    textWidth = 0.0f;
                }
                float M = hl.M(30.0f);
                float abs = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(mmVar.b()) : mmVar.b())) * 0.25f) * f)) * M;
                float abs2 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(mmVar.b()) : mmVar.b())) * 0.1f * f) + 0.9f) * M;
                float interpolation = v43.i.getInterpolation(this.j0);
                float V1 = f8 + hl.V1(interpolation, 0, hl.M(26.0f));
                float S1 = hl.S1(abs, textWidth + hl.M(10.0f), interpolation) / f;
                float S12 = (hl.S1(1.0f, 0.55f, interpolation) * abs2) / f;
                float f10 = V1 + S12;
                RectF rectF = this.G;
                rectF.set(f2 - S1, V1 - S12, f2 + S1, f10);
                z = this.Q;
                trb trbVar = this.P;
                Paint paint = this.o0;
                if (z) {
                    paint.setColor(fn2.o(xrb.v0(xrb.Nl, trbVar), 12));
                } else {
                    paint.setColor(fn2.o(xrb.v0(xrb.Ef, trbVar), 46));
                    paint.setAlpha((int) (paint.getAlpha() * e));
                }
                canvas2 = canvas;
                canvas2.drawRoundRect(rectF, rectF.height() / f, rectF.height() / f, paint);
            } else {
                f = 2.0f;
                if (view != null) {
                    f2 = (hl.V1(this.j0, hl.M(33.0f), hl.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft();
                    if (view instanceof q7b) {
                        textWidth = ((q7b) view).getTextWidth();
                        float M2 = hl.M(30.0f);
                        float abs3 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(mmVar.b()) : mmVar.b())) * 0.25f) * f)) * M2;
                        float abs22 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(mmVar.b()) : mmVar.b())) * 0.1f * f) + 0.9f) * M2;
                        float interpolation2 = v43.i.getInterpolation(this.j0);
                        float V12 = f8 + hl.V1(interpolation2, 0, hl.M(26.0f));
                        float S13 = hl.S1(abs3, textWidth + hl.M(10.0f), interpolation2) / f;
                        float S122 = (hl.S1(1.0f, 0.55f, interpolation2) * abs22) / f;
                        float f102 = V12 + S122;
                        RectF rectF2 = this.G;
                        rectF2.set(f2 - S13, V12 - S122, f2 + S13, f102);
                        z = this.Q;
                        trb trbVar2 = this.P;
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
                float M22 = hl.M(30.0f);
                float abs32 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(mmVar.b()) : mmVar.b())) * 0.25f) * f)) * M22;
                float abs222 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(mmVar.b()) : mmVar.b())) * 0.1f * f) + 0.9f) * M22;
                float interpolation22 = v43.i.getInterpolation(this.j0);
                float V122 = f8 + hl.V1(interpolation22, 0, hl.M(26.0f));
                float S132 = hl.S1(abs32, textWidth + hl.M(10.0f), interpolation22) / f;
                float S1222 = (hl.S1(1.0f, 0.55f, interpolation22) * abs222) / f;
                float f1022 = V122 + S1222;
                RectF rectF22 = this.G;
                rectF22.set(f2 - S132, V122 - S1222, f2 + S132, f1022);
                z = this.Q;
                trb trbVar22 = this.P;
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
        canvas2.drawRect(0.0f, f6 - this.N, lsbVar.getWidth(), f6, paint3);
    }

    public final boolean e(int i) {
        if (!this.T || i < 0) {
            return false;
        }
        lsb lsbVar = this.e;
        if (i >= lsbVar.getChildCount()) {
            return false;
        }
        View childAt = lsbVar.getChildAt(i);
        if (!(childAt instanceof q7b)) {
            return false;
        }
        q7b q7bVar = (q7b) childAt;
        return q7bVar.a == 0 && !q7bVar.d;
    }

    public final boolean f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ly9 ly9Var = this.f0;
        byte b = 1;
        if (action == 0 && this.s == null) {
            this.c0 = true;
            hl.e3(ly9Var, 500L);
            this.a0 = motionEvent.getX();
            this.b0 = motionEvent.getY();
        }
        if (this.c0 && motionEvent.getAction() == 2) {
            float abs = Math.abs(motionEvent.getX() - this.a0);
            float f = this.H;
            if (abs > f || Math.abs(motionEvent.getY() - this.b0) > f) {
                this.c0 = false;
                hl.r(ly9Var);
            }
        }
        int action2 = motionEvent.getAction();
        ly9 ly9Var2 = this.t0;
        lsb lsbVar = this.e;
        if (action2 != 2 || this.s == null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                return false;
            }
            this.s0 = -1L;
            hl.r(ly9Var2);
            hl.r(ly9Var);
            if (this.s != null) {
                int i = this.U;
                int i2 = this.V;
                if (i != i2) {
                    o(i, i2);
                    for (int i3 = 0; i3 < lsbVar.getChildCount(); i3++) {
                        lsbVar.getChildAt(i3).setTag(R.id.index_tag, Integer.valueOf(i3));
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new q79(this, (byte) 9));
                ofFloat.addListener(new gs9(this, b));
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
            for (int i5 = 0; i5 < lsbVar.getChildCount(); i5++) {
                if (i5 != this.V) {
                    q7b q7bVar = (q7b) lsbVar.getChildAt(i5);
                    q7bVar.E = q7bVar.getLeft();
                    q7bVar.F = true;
                    q7bVar.invalidate();
                }
            }
            this.W += (ceil - this.V) * getTabSize();
            this.V = ceil;
            lsbVar.removeView(this.s);
            lsbVar.addView(this.s, this.V);
            invalidate();
        }
        this.e0 = this.a0 - motionEvent.getX();
        float x = motionEvent.getX();
        if (x < this.s.getMeasuredWidth() / 2.0f) {
            this.r0 = false;
            if (this.s0 <= 0) {
                this.s0 = System.currentTimeMillis();
            }
            hl.e3(ly9Var2, 16L);
        } else if (x > getMeasuredWidth() - (this.s.getMeasuredWidth() / 2.0f)) {
            this.r0 = true;
            if (this.s0 <= 0) {
                this.s0 = System.currentTimeMillis();
            }
            hl.e3(ly9Var2, 16L);
        } else {
            this.s0 = -1L;
            hl.r(ly9Var2);
        }
        lsbVar.invalidate();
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
            return hl.M(50.0f) * this.j0;
        }
        return 0.0f;
    }

    public ny9 getType() {
        return this.b;
    }

    public final void h() {
        HashMap hashMap = this.n;
        lsb lsbVar = this.e;
        if (hashMap != null) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                lsbVar.removeView((View) ((Map.Entry) it.next()).getValue());
            }
            this.n.clear();
        }
        SparseArray sparseArray = this.r;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            View view = (View) sparseArray.valueAt(i);
            if (lsbVar.indexOfChild(view) != keyAt) {
                lsbVar.removeView(view);
                lsbVar.addView(view, keyAt);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ky9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    oy9 oy9Var = oy9.this;
                    lsb lsbVar = oy9Var.e;
                    if (!z) {
                        float childCount = oy9Var.l0 * lsbVar.getChildCount();
                        float scrollX = oy9Var.getScrollX();
                        float f2 = f;
                        float childCount2 = (scrollX + f2) / (oy9Var.k0 * lsbVar.getChildCount());
                        float measuredWidth = (childCount - oy9Var.getMeasuredWidth()) / childCount;
                        if (childCount2 > measuredWidth) {
                            childCount2 = measuredWidth;
                            f2 = 0.0f;
                        }
                        float f3 = childCount * childCount2;
                        if (f3 - f2 < 0.0f) {
                            f3 = f2;
                        }
                        oy9Var.m0 = (oy9Var.getScrollX() + f2) - f3;
                    }
                    oy9Var.j0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    for (int i = 0; i < lsbVar.getChildCount(); i++) {
                        lsbVar.getChildAt(i).invalidate();
                    }
                    lsbVar.invalidate();
                    oy9Var.p();
                }
            });
            this.i0.addListener(new h37(this, z, f, (byte) 1));
            this.i0.start();
            lsb lsbVar = this.e;
            if (z) {
                this.h0 = true;
                for (int i = 0; i < lsbVar.getChildCount(); i++) {
                    View childAt = lsbVar.getChildAt(i);
                    if (childAt instanceof q7b) {
                        ((q7b) childAt).setExpanded(true);
                    }
                    childAt.getLayoutParams().width = hl.M(64.0f);
                }
                lsbVar.requestLayout();
                getLayoutParams().height = hl.M(86.0f);
            }
            if (z) {
                float childCount = this.k0 * lsbVar.getChildCount() * ((getScrollX() + f) / (this.l0 * lsbVar.getChildCount()));
                this.m0 = childCount - (getScrollX() + f);
                this.n0 = (int) (childCount - f);
            }
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.E;
        if (i3 != i) {
            lsb lsbVar = this.e;
            View childAt = lsbVar.getChildAt(i3);
            if (childAt != null) {
                childAt.getLeft();
                SystemClock.elapsedRealtime();
            }
            this.E = i;
            if (i >= lsbVar.getChildCount()) {
                return;
            }
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i4 >= lsbVar.getChildCount()) {
                    break;
                }
                View childAt2 = lsbVar.getChildAt(i4);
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
            lsb lsbVar = this.e;
            if (lsbVar.getChildAt(i) != null) {
                int left = lsbVar.getChildAt(i).getLeft();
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
    
        if (a77.K2(r9, true) == false) goto L102;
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
        lsb lsbVar;
        byte b;
        int i3;
        String str;
        mp5 k;
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        float M = hl.M(33.0f);
        float M2 = hl.M(31.0f);
        float f = this.j0;
        float f2 = (M2 * f) + M;
        float scrollX = getScrollX() - (this.h0 ? (1.0f - f) * this.m0 : 0.0f);
        lsb lsbVar2 = this.e;
        int paddingLeft = (int) ((scrollX - lsbVar2.getPaddingLeft()) / f2);
        byte b2 = 1;
        int min = Math.min(lsbVar2.getChildCount(), ((int) Math.ceil(getMeasuredWidth() / f2)) + paddingLeft + 1);
        if (this.h0) {
            paddingLeft -= 2;
            min += 2;
            if (paddingLeft < 0) {
                paddingLeft = 0;
            }
            if (min > lsbVar2.getChildCount()) {
                min = lsbVar2.getChildCount();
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
            sparseArray2.put(((q7b) sparseArray.valueAt(i4)).s, (q7b) sparseArray.valueAt(i4));
            i4++;
        }
        sparseArray.clear();
        while (paddingLeft < min) {
            View childAt = lsbVar2.getChildAt(paddingLeft);
            if (childAt instanceof q7b) {
                q7b q7bVar = (q7b) childAt;
                int i5 = q7bVar.s;
                de0 de0Var = q7bVar.e;
                if (q7bVar.a == 2) {
                    Object tag = q7bVar.getTag(R.id.parent_tag);
                    Object tag2 = q7bVar.getTag(R.id.object_tag);
                    Drawable drawable = tag instanceof Drawable ? (Drawable) tag : null;
                    if (tag2 instanceof TLRPC.Document) {
                        de0Var.n(mp5.b((TLRPC.Document) tag2), !oa6.e(b2) ? "36_36_firstframe" : "36_36_nolimit", null, null);
                    } else {
                        de0Var.setImageDrawable(drawable);
                    }
                    i = paddingLeft;
                    i2 = min;
                    lsbVar = lsbVar2;
                    b = b2;
                } else {
                    Object tag3 = childAt.getTag();
                    Object tag4 = childAt.getTag(R.id.parent_tag);
                    TLRPC.Document document = (TLRPC.Document) childAt.getTag(R.id.object_tag);
                    if (tag3 instanceof TLRPC.Document) {
                        if (!q7bVar.c) {
                            q7bVar.w = yp3.f((TLRPC.Document) tag3, xrb.c7, 0.2f, null);
                        }
                        k = mp5.b(document);
                        i = paddingLeft;
                        i2 = min;
                        str = null;
                    } else if (tag3 instanceof TLRPC.PhotoSize) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tag3;
                        if (tag4 instanceof TLRPC.TL_messages_stickerSet) {
                            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) tag4).set;
                            i3 = stickerSet.thumb_version;
                            if (q7bVar.c) {
                                i = paddingLeft;
                                i2 = min;
                            } else {
                                ArrayList<TLRPC.PhotoSize> arrayList = stickerSet.thumbs;
                                int i6 = xrb.c7;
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
                                q7bVar.w = yp3.d(arrayList, i6, 0.2f, z);
                            }
                        } else {
                            i = paddingLeft;
                            i2 = min;
                            i3 = 0;
                        }
                        str = photoSize.type;
                        k = mp5.k(photoSize, document, i3);
                    } else {
                        i = paddingLeft;
                        i2 = min;
                        lsbVar = lsbVar2;
                        b = 1;
                    }
                    if (!q7bVar.c && q7bVar.w == null && document != null) {
                        q7bVar.w = yp3.f(document, xrb.c7, 0.2f, null);
                    }
                    if (k != null) {
                        q7bVar.c = true;
                        dkb dkbVar = q7bVar.w;
                        boolean e = oa6.e(1);
                        String str2 = !e ? "40_40_firstframe" : "40_40";
                        if (str == null && a77.M4(document)) {
                            lsbVar = lsbVar2;
                            ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                            if (arrayList2 != null && arrayList2.size() > 0) {
                                if (!e) {
                                    de0Var.q(mp5.c(zc4.x(document.thumbs, 90, false, null, false), document), "40_40", dkbVar, tag4);
                                } else if (dkbVar != null) {
                                    de0Var.q(mp5.b(document), str2, dkbVar, tag4);
                                } else {
                                    obj3 = tag4;
                                    de0Var.j(mp5.b(document), str2, k, null, 0, obj3);
                                    obj2 = obj3;
                                    b = 1;
                                    q7bVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                                }
                                obj2 = tag4;
                                b = 1;
                                q7bVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                            }
                        } else {
                            lsbVar = lsbVar2;
                        }
                        mp5 mp5Var = k;
                        if (str == null) {
                            obj = tag4;
                            b = 1;
                        } else if (!str.equalsIgnoreCase("v")) {
                            obj = tag4;
                            b = 1;
                        } else if (dkbVar != null) {
                            de0Var.q(mp5Var, str2, dkbVar, tag4);
                            obj2 = tag4;
                            b = 1;
                        } else {
                            obj3 = tag4;
                            de0Var.j(mp5Var, str2, null, null, 0, obj3);
                            obj2 = obj3;
                            b = 1;
                        }
                        q7bVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                    }
                    lsbVar = lsbVar2;
                    b = 1;
                }
                sparseArray.put(i5, q7bVar);
                sparseArray2.remove(i5);
            } else {
                i = paddingLeft;
                i2 = min;
                lsbVar = lsbVar2;
                b = b2;
            }
            paddingLeft = i + 1;
            b2 = b;
            min = i2;
            lsbVar2 = lsbVar;
        }
        for (int i9 = 0; i9 < sparseArray2.size(); i9++) {
            if (((q7b) sparseArray2.valueAt(i9)) != this.s) {
                ((q7b) sparseArray2.valueAt(i9)).e.setImageDrawable(null);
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

    public void setDelegate(my9 my9Var) {
        this.f = my9Var;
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

    public void setType(ny9 ny9Var) {
        if (ny9Var == null || this.b == ny9Var) {
            return;
        }
        this.b = ny9Var;
        int ordinal = ny9Var.ordinal();
        GradientDrawable gradientDrawable = this.L;
        if (ordinal == 0) {
            gradientDrawable.setCornerRadius(0.0f);
        } else if (ordinal == 1) {
            float O = hl.O(3.0f);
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
