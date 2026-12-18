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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class nba extends HorizontalScrollView {
    public static final /* synthetic */ int x0 = 0;
    public int H;
    public final hn I;
    public final RectF J;
    public final float K;
    public final Paint L;
    public int M;
    public int N;
    public final GradientDrawable O;
    public final int P;
    public int Q;
    public int R;
    public final f6c S;
    public final boolean T;
    public final SparseArray U;
    public final SparseArray V;
    public boolean W;
    public int a;
    public int a0;
    public mba b;
    public int b0;
    public final LinearLayout.LayoutParams c;
    public float c0;
    public final LinearLayout.LayoutParams d;
    public float d0;
    public final y6c e;
    public float e0;
    public lba f;
    public boolean f0;
    public float g0;
    public HashMap h;
    public float h0;
    public final kba i0;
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
    public final hn t0;
    public boolean u0;
    public long v0;
    public float w;
    public final kba w0;
    public boolean x;
    public int y;

    public nba(f6c f6cVar, Context context, boolean z) {
        super(context);
        this.a = 1;
        this.b = mba.a;
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new SparseArray();
        i83 i83Var = i83.h;
        this.I = new hn(350L, this, i83Var);
        this.J = new RectF();
        this.M = 436207616;
        this.O = new GradientDrawable();
        this.P = cm.M(33.0f);
        this.Q = cm.M(2.0f);
        this.R = 0;
        this.U = new SparseArray();
        this.V = new SparseArray();
        this.i0 = new kba(this, (byte) 0);
        this.j0 = false;
        this.n0 = cm.M(64.0f);
        this.o0 = cm.M(33.0f);
        this.q0 = -1;
        this.r0 = new Paint();
        this.s0 = true;
        this.t0 = new hn(350L, this, i83Var);
        this.w0 = new kba(this, (byte) 1);
        this.S = f6cVar;
        this.T = z;
        this.K = ViewConfiguration.get(context).getScaledTouchSlop();
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        y6c y6cVar = new y6c((byte) 15, context, this);
        this.e = y6cVar;
        y6cVar.setOrientation(0);
        y6cVar.setPadding(cm.M(9.5f), 0, cm.M(9.5f), 0);
        addView(y6cVar, new FrameLayout.LayoutParams(-1, -1, 16));
        Paint paint = new Paint();
        this.L = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.c = new LinearLayout.LayoutParams(cm.M(33.0f), -1);
        this.d = new LinearLayout.LayoutParams(0, -1, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabSize() {
        return cm.M(this.k0 ? 64.0f : 33.0f);
    }

    public final FrameLayout b(int i, Drawable drawable) {
        String l = le9.l(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        FrameLayout frameLayout = (FrameLayout) this.n.get(l);
        if (frameLayout != null) {
            g(l, frameLayout, i2);
        } else {
            frameLayout = new FrameLayout(getContext());
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout.addView(imageView, zdf.e(24, 24, 17));
            frameLayout.setFocusable(true);
            frameLayout.setOnClickListener(new iba(this, (byte) 0));
            this.e.addView(frameLayout, i2);
        }
        frameLayout.setTag(R.id.index_tag, Integer.valueOf(i2));
        frameLayout.setSelected(i2 == this.H);
        this.h.put(l, frameLayout);
        return frameLayout;
    }

    public final nlb c(int i, Drawable drawable) {
        String l = le9.l(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        nlb nlbVar = (nlb) this.n.get(l);
        if (nlbVar != null) {
            g(l, nlbVar, i2);
        } else {
            nlbVar = new nlb(getContext(), 1);
            nlbVar.f.setImageDrawable(drawable);
            nlbVar.setFocusable(true);
            nlbVar.setOnClickListener(new iba(this, (byte) 1));
            nlbVar.setExpanded(this.j0);
            nlbVar.a(this.m0);
            this.e.addView(nlbVar, i2);
        }
        nlbVar.d = false;
        nlbVar.setTag(R.id.index_tag, Integer.valueOf(i2));
        nlbVar.setSelected(i2 == this.H);
        this.h.put(l, nlbVar);
        return nlbVar;
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.f0 = false;
        cm.r(this.i0);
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
            autoTransition.addTransition(new wr8(this, (byte) 1));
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
        y6c y6cVar;
        Canvas canvas2;
        float f;
        float f2;
        float textWidth;
        boolean z;
        float f3 = this.o0 - this.n0;
        float f4 = (1.0f - this.m0) * this.p0;
        int i = 0;
        while (true) {
            y6cVar = this.e;
            if (i >= y6cVar.getChildCount()) {
                break;
            }
            if (y6cVar.getChildAt(i) instanceof nlb) {
                nlb nlbVar = (nlb) y6cVar.getChildAt(i);
                float left = nlbVar.getLeft();
                float f5 = nlbVar.H;
                if (left != f5 && nlbVar.I) {
                    nlbVar.b = f5 - nlbVar.getLeft();
                    ValueAnimator valueAnimator = nlbVar.y;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        nlbVar.y.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nlbVar.b, 0.0f);
                    nlbVar.y = ofFloat;
                    ofFloat.addUpdateListener(new nl2(nlbVar, this, (byte) 1));
                    nlbVar.y.addListener(new sf8((Object) nlbVar, (Object) this, (byte) 19));
                    nlbVar.y.start();
                }
                nlbVar.I = false;
                if (this.k0) {
                    nlbVar.setTranslationX(nk4.z(1.0f, this.m0, i * f3, f4) + nlbVar.b);
                } else {
                    nlbVar.setTranslationX(nlbVar.b);
                }
            }
            i++;
        }
        float height = getHeight();
        if (this.k0) {
            height = le9.e(1.0f, this.m0, cm.M(50.0f), getHeight());
        }
        float f6 = height;
        float e = this.t0.e(false, this.s0 ? 1.0f : 0.0f);
        if (isInEditMode() || this.y == 0 || this.N < 0) {
            canvas2 = canvas;
        } else {
            float f7 = this.H;
            hn hnVar = this.I;
            float e2 = hnVar.e(false, f7);
            Interpolator interpolator = hnVar.h;
            double d = e2;
            int floor = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            View view = null;
            View childAt = (floor < 0 || floor >= y6cVar.getChildCount()) ? null : y6cVar.getChildAt(floor);
            if (ceil >= 0 && ceil < y6cVar.getChildCount()) {
                view = y6cVar.getChildAt(ceil);
            }
            float f8 = f6 / 2.0f;
            if (childAt != null) {
                if (view != null) {
                    f = 2.0f;
                    float f9 = e2 - floor;
                    f2 = cm.U1((cm.X1(this.m0, cm.M(33.0f), cm.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft(), (cm.X1(this.m0, cm.M(33.0f), cm.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft(), f9);
                    textWidth = cm.U1(childAt instanceof nlb ? ((nlb) childAt).getTextWidth() : 0.0f, view instanceof nlb ? ((nlb) view).getTextWidth() : 0.0f, f9);
                } else {
                    f = 2.0f;
                    f2 = (cm.X1(this.m0, cm.M(33.0f), cm.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft();
                    if (childAt instanceof nlb) {
                        textWidth = ((nlb) childAt).getTextWidth();
                    }
                    textWidth = 0.0f;
                }
                float M = cm.M(30.0f);
                float abs = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(hnVar.b()) : hnVar.b())) * 0.25f) * f)) * M;
                float abs2 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(hnVar.b()) : hnVar.b())) * 0.1f * f) + 0.9f) * M;
                float interpolation = i83.i.getInterpolation(this.m0);
                float X1 = f8 + cm.X1(interpolation, 0, cm.M(26.0f));
                float U1 = cm.U1(abs, textWidth + cm.M(10.0f), interpolation) / f;
                float U12 = (cm.U1(1.0f, 0.55f, interpolation) * abs2) / f;
                float f10 = X1 + U12;
                RectF rectF = this.J;
                rectF.set(f2 - U1, X1 - U12, f2 + U1, f10);
                z = this.T;
                f6c f6cVar = this.S;
                Paint paint = this.r0;
                if (z) {
                    paint.setColor(lq2.o(j6c.u0(j6c.Fl, f6cVar), 12));
                } else {
                    paint.setColor(lq2.o(j6c.u0(j6c.yf, f6cVar), 46));
                    paint.setAlpha((int) (paint.getAlpha() * e));
                }
                canvas2 = canvas;
                canvas2.drawRoundRect(rectF, rectF.height() / f, rectF.height() / f, paint);
            } else {
                f = 2.0f;
                if (view != null) {
                    f2 = (cm.X1(this.m0, cm.M(33.0f), cm.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft();
                    if (view instanceof nlb) {
                        textWidth = ((nlb) view).getTextWidth();
                        float M2 = cm.M(30.0f);
                        float abs3 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(hnVar.b()) : hnVar.b())) * 0.25f) * f)) * M2;
                        float abs22 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(hnVar.b()) : hnVar.b())) * 0.1f * f) + 0.9f) * M2;
                        float interpolation2 = i83.i.getInterpolation(this.m0);
                        float X12 = f8 + cm.X1(interpolation2, 0, cm.M(26.0f));
                        float U13 = cm.U1(abs3, textWidth + cm.M(10.0f), interpolation2) / f;
                        float U122 = (cm.U1(1.0f, 0.55f, interpolation2) * abs22) / f;
                        float f102 = X12 + U122;
                        RectF rectF2 = this.J;
                        rectF2.set(f2 - U13, X12 - U122, f2 + U13, f102);
                        z = this.T;
                        f6c f6cVar2 = this.S;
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
                float M22 = cm.M(30.0f);
                float abs32 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(hnVar.b()) : hnVar.b())) * 0.25f) * f)) * M22;
                float abs222 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(hnVar.b()) : hnVar.b())) * 0.1f * f) + 0.9f) * M22;
                float interpolation22 = i83.i.getInterpolation(this.m0);
                float X122 = f8 + cm.X1(interpolation22, 0, cm.M(26.0f));
                float U132 = cm.U1(abs32, textWidth + cm.M(10.0f), interpolation22) / f;
                float U1222 = (cm.U1(1.0f, 0.55f, interpolation22) * abs222) / f;
                float f1022 = X122 + U1222;
                RectF rectF22 = this.J;
                rectF22.set(f2 - U132, X122 - U1222, f2 + U132, f1022);
                z = this.T;
                f6c f6cVar22 = this.S;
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
        canvas2.drawRect(0.0f, f6 - this.Q, y6cVar.getWidth(), f6, paint3);
    }

    public final boolean e(int i) {
        if (!this.W || i < 0) {
            return false;
        }
        y6c y6cVar = this.e;
        if (i >= y6cVar.getChildCount()) {
            return false;
        }
        View childAt = y6cVar.getChildAt(i);
        if (!(childAt instanceof nlb)) {
            return false;
        }
        nlb nlbVar = (nlb) childAt;
        return nlbVar.a == 0 && !nlbVar.d;
    }

    public final boolean f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        kba kbaVar = this.i0;
        if (action == 0 && this.s == null) {
            this.f0 = true;
            cm.g3(kbaVar, 500L);
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
        }
        if (this.f0 && motionEvent.getAction() == 2) {
            float abs = Math.abs(motionEvent.getX() - this.d0);
            float f = this.K;
            if (abs > f || Math.abs(motionEvent.getY() - this.e0) > f) {
                this.f0 = false;
                cm.r(kbaVar);
            }
        }
        int action2 = motionEvent.getAction();
        kba kbaVar2 = this.w0;
        y6c y6cVar = this.e;
        if (action2 != 2 || this.s == null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                return false;
            }
            this.v0 = -1L;
            cm.r(kbaVar2);
            cm.r(kbaVar);
            if (this.s != null) {
                int i = this.a0;
                int i2 = this.b0;
                if (i != i2) {
                    o(i, i2);
                    for (int i3 = 0; i3 < y6cVar.getChildCount(); i3++) {
                        y6cVar.getChildAt(i3).setTag(R.id.index_tag, Integer.valueOf(i3));
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new v79(this, (byte) 21));
                ofFloat.addListener(new t79((Object) this, (byte) 10));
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
            for (int i5 = 0; i5 < y6cVar.getChildCount(); i5++) {
                if (i5 != this.b0) {
                    nlb nlbVar = (nlb) y6cVar.getChildAt(i5);
                    nlbVar.H = nlbVar.getLeft();
                    nlbVar.I = true;
                    nlbVar.invalidate();
                }
            }
            this.c0 += (ceil - this.b0) * getTabSize();
            this.b0 = ceil;
            y6cVar.removeView(this.s);
            y6cVar.addView(this.s, this.b0);
            invalidate();
        }
        this.h0 = this.d0 - motionEvent.getX();
        float x = motionEvent.getX();
        if (x < this.s.getMeasuredWidth() / 2.0f) {
            this.u0 = false;
            if (this.v0 <= 0) {
                this.v0 = System.currentTimeMillis();
            }
            cm.g3(kbaVar2, 16L);
        } else if (x > getMeasuredWidth() - (this.s.getMeasuredWidth() / 2.0f)) {
            this.u0 = true;
            if (this.v0 <= 0) {
                this.v0 = System.currentTimeMillis();
            }
            cm.g3(kbaVar2, 16L);
        } else {
            this.v0 = -1L;
            cm.r(kbaVar2);
        }
        y6cVar.invalidate();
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
            return cm.M(50.0f) * this.m0;
        }
        return 0.0f;
    }

    public mba getType() {
        return this.b;
    }

    public final void h() {
        HashMap hashMap = this.n;
        y6c y6cVar = this.e;
        if (hashMap != null) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                y6cVar.removeView((View) ((Map.Entry) it.next()).getValue());
            }
            this.n.clear();
        }
        SparseArray sparseArray = this.r;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            View view = (View) sparseArray.valueAt(i);
            if (y6cVar.indexOfChild(view) != keyAt) {
                y6cVar.removeView(view);
                y6cVar.addView(view, keyAt);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jba
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    nba nbaVar = nba.this;
                    y6c y6cVar = nbaVar.e;
                    if (!z) {
                        float childCount = nbaVar.o0 * y6cVar.getChildCount();
                        float scrollX = nbaVar.getScrollX();
                        float f2 = f;
                        float childCount2 = (scrollX + f2) / (nbaVar.n0 * y6cVar.getChildCount());
                        float measuredWidth = (childCount - nbaVar.getMeasuredWidth()) / childCount;
                        if (childCount2 > measuredWidth) {
                            childCount2 = measuredWidth;
                            f2 = 0.0f;
                        }
                        float f3 = childCount * childCount2;
                        if (f3 - f2 < 0.0f) {
                            f3 = f2;
                        }
                        nbaVar.p0 = (nbaVar.getScrollX() + f2) - f3;
                    }
                    nbaVar.m0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    for (int i = 0; i < y6cVar.getChildCount(); i++) {
                        y6cVar.getChildAt(i).invalidate();
                    }
                    y6cVar.invalidate();
                    nbaVar.p();
                }
            });
            this.l0.addListener(new zc7(this, z, f, (byte) 1));
            this.l0.start();
            y6c y6cVar = this.e;
            if (z) {
                this.k0 = true;
                for (int i = 0; i < y6cVar.getChildCount(); i++) {
                    View childAt = y6cVar.getChildAt(i);
                    if (childAt instanceof nlb) {
                        ((nlb) childAt).setExpanded(true);
                    }
                    childAt.getLayoutParams().width = cm.M(64.0f);
                }
                y6cVar.requestLayout();
                getLayoutParams().height = cm.M(86.0f);
            }
            if (z) {
                float childCount = this.n0 * y6cVar.getChildCount() * ((getScrollX() + f) / (this.o0 * y6cVar.getChildCount()));
                this.p0 = childCount - (getScrollX() + f);
                this.q0 = (int) (childCount - f);
            }
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.H;
        if (i3 != i) {
            y6c y6cVar = this.e;
            View childAt = y6cVar.getChildAt(i3);
            if (childAt != null) {
                childAt.getLeft();
                SystemClock.elapsedRealtime();
            }
            this.H = i;
            if (i >= y6cVar.getChildCount()) {
                return;
            }
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i4 >= y6cVar.getChildCount()) {
                    break;
                }
                View childAt2 = y6cVar.getChildAt(i4);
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
            y6c y6cVar = this.e;
            if (y6cVar.getChildAt(i) != null) {
                int left = y6cVar.getChildAt(i).getLeft();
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
    
        if (ug7.P2(r9, true) == false) goto L102;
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
        y6c y6cVar;
        byte b;
        int i3;
        String str;
        qy5 k;
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        float M = cm.M(33.0f);
        float M2 = cm.M(31.0f);
        float f = this.m0;
        float f2 = (M2 * f) + M;
        float scrollX = getScrollX() - (this.k0 ? (1.0f - f) * this.p0 : 0.0f);
        y6c y6cVar2 = this.e;
        int paddingLeft = (int) ((scrollX - y6cVar2.getPaddingLeft()) / f2);
        byte b2 = 1;
        int min = Math.min(y6cVar2.getChildCount(), ((int) Math.ceil(getMeasuredWidth() / f2)) + paddingLeft + 1);
        if (this.k0) {
            paddingLeft -= 2;
            min += 2;
            if (paddingLeft < 0) {
                paddingLeft = 0;
            }
            if (min > y6cVar2.getChildCount()) {
                min = y6cVar2.getChildCount();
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
            sparseArray2.put(((nlb) sparseArray.valueAt(i4)).s, (nlb) sparseArray.valueAt(i4));
            i4++;
        }
        sparseArray.clear();
        while (paddingLeft < min) {
            View childAt = y6cVar2.getChildAt(paddingLeft);
            if (childAt instanceof nlb) {
                nlb nlbVar = (nlb) childAt;
                int i5 = nlbVar.s;
                xf0 xf0Var = nlbVar.e;
                if (nlbVar.a == 2) {
                    Object tag = nlbVar.getTag(R.id.parent_tag);
                    Object tag2 = nlbVar.getTag(R.id.object_tag);
                    Drawable drawable = tag instanceof Drawable ? (Drawable) tag : null;
                    if (tag2 instanceof TLRPC.Document) {
                        xf0Var.m(qy5.b((TLRPC.Document) tag2), !fk6.e(b2) ? "36_36_firstframe" : "36_36_nolimit", null, null);
                    } else {
                        xf0Var.setImageDrawable(drawable);
                    }
                    i = paddingLeft;
                    i2 = min;
                    y6cVar = y6cVar2;
                    b = b2;
                } else {
                    Object tag3 = childAt.getTag();
                    Object tag4 = childAt.getTag(R.id.parent_tag);
                    TLRPC.Document document = (TLRPC.Document) childAt.getTag(R.id.object_tag);
                    if (tag3 instanceof TLRPC.Document) {
                        if (!nlbVar.c) {
                            nlbVar.w = av3.f((TLRPC.Document) tag3, j6c.W6, 0.2f, null);
                        }
                        k = qy5.b(document);
                        i = paddingLeft;
                        i2 = min;
                        str = null;
                    } else if (tag3 instanceof TLRPC.PhotoSize) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tag3;
                        if (tag4 instanceof TLRPC.TL_messages_stickerSet) {
                            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) tag4).set;
                            i3 = stickerSet.thumb_version;
                            if (nlbVar.c) {
                                i = paddingLeft;
                                i2 = min;
                            } else {
                                ArrayList<TLRPC.PhotoSize> arrayList = stickerSet.thumbs;
                                int i6 = j6c.W6;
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
                                nlbVar.w = av3.d(arrayList, i6, 0.2f, z);
                            }
                        } else {
                            i = paddingLeft;
                            i2 = min;
                            i3 = 0;
                        }
                        str = photoSize.type;
                        k = qy5.k(photoSize, document, i3);
                    } else {
                        i = paddingLeft;
                        i2 = min;
                        y6cVar = y6cVar2;
                        b = 1;
                    }
                    if (!nlbVar.c && nlbVar.w == null && document != null) {
                        nlbVar.w = av3.f(document, j6c.W6, 0.2f, null);
                    }
                    if (k != null) {
                        nlbVar.c = true;
                        oyb oybVar = nlbVar.w;
                        boolean e = fk6.e(1);
                        String str2 = !e ? "40_40_firstframe" : "40_40";
                        if (str == null && ug7.S4(document)) {
                            y6cVar = y6cVar2;
                            ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                            if (arrayList2 != null && arrayList2.size() > 0) {
                                if (!e) {
                                    xf0Var.q(qy5.c(kj4.x(document.thumbs, 90, false, null, false), document), "40_40", oybVar, tag4);
                                } else if (oybVar != null) {
                                    xf0Var.q(qy5.b(document), str2, oybVar, tag4);
                                } else {
                                    obj3 = tag4;
                                    xf0Var.j(qy5.b(document), str2, k, null, 0, obj3);
                                    obj2 = obj3;
                                    b = 1;
                                    nlbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                                }
                                obj2 = tag4;
                                b = 1;
                                nlbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                            }
                        } else {
                            y6cVar = y6cVar2;
                        }
                        qy5 qy5Var = k;
                        if (str == null) {
                            obj = tag4;
                            b = 1;
                        } else if (!str.equalsIgnoreCase("v")) {
                            obj = tag4;
                            b = 1;
                        } else if (oybVar != null) {
                            xf0Var.q(qy5Var, str2, oybVar, tag4);
                            obj2 = tag4;
                            b = 1;
                        } else {
                            obj3 = tag4;
                            xf0Var.j(qy5Var, str2, null, null, 0, obj3);
                            obj2 = obj3;
                            b = 1;
                        }
                        nlbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                    }
                    y6cVar = y6cVar2;
                    b = 1;
                }
                sparseArray.put(i5, nlbVar);
                sparseArray2.remove(i5);
            } else {
                i = paddingLeft;
                i2 = min;
                y6cVar = y6cVar2;
                b = b2;
            }
            paddingLeft = i + 1;
            b2 = b;
            min = i2;
            y6cVar2 = y6cVar;
        }
        for (int i9 = 0; i9 < sparseArray2.size(); i9++) {
            if (((nlb) sparseArray2.valueAt(i9)) != this.s) {
                ((nlb) sparseArray2.valueAt(i9)).e.setImageDrawable(null);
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

    public void setDelegate(lba lbaVar) {
        this.f = lbaVar;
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

    public void setType(mba mbaVar) {
        if (mbaVar == null || this.b == mbaVar) {
            return;
        }
        this.b = mbaVar;
        int ordinal = mbaVar.ordinal();
        GradientDrawable gradientDrawable = this.O;
        if (ordinal == 0) {
            gradientDrawable.setCornerRadius(0.0f);
        } else if (ordinal == 1) {
            float O = cm.O(3.0f);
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
