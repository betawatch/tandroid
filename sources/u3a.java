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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class u3a extends HorizontalScrollView {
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
    public final yxb P;
    public final boolean Q;
    public final SparseArray R;
    public final SparseArray S;
    public boolean T;
    public int U;
    public int V;
    public float W;
    public int a;
    public float a0;
    public t3a b;
    public float b0;
    public final LinearLayout.LayoutParams c;
    public boolean c0;
    public final LinearLayout.LayoutParams d;
    public float d0;
    public final qyb e;
    public float e0;
    public s3a f;
    public final r3a f0;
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
    public final r3a t0;
    public float w;
    public boolean x;
    public int y;

    public u3a(yxb yxbVar, Context context, boolean z) {
        super(context);
        this.a = 1;
        this.b = t3a.a;
        this.h = new HashMap();
        this.n = new HashMap();
        this.r = new SparseArray();
        f73 f73Var = f73.h;
        this.F = new gn(350L, this, f73Var);
        this.G = new RectF();
        this.J = 436207616;
        this.L = new GradientDrawable();
        this.M = bm.M(33.0f);
        this.N = bm.M(2.0f);
        this.O = 0;
        this.R = new SparseArray();
        this.S = new SparseArray();
        this.f0 = new r3a(this, (byte) 0);
        this.g0 = false;
        this.k0 = bm.M(64.0f);
        this.l0 = bm.M(33.0f);
        this.n0 = -1;
        this.o0 = new Paint();
        this.p0 = true;
        this.q0 = new gn(350L, this, f73Var);
        this.t0 = new r3a(this, (byte) 1);
        this.P = yxbVar;
        this.Q = z;
        this.H = ViewConfiguration.get(context).getScaledTouchSlop();
        setFillViewport(true);
        setWillNotDraw(false);
        setHorizontalScrollBarEnabled(false);
        qyb qybVar = new qyb((byte) 14, context, this);
        this.e = qybVar;
        qybVar.setOrientation(0);
        qybVar.setPadding(bm.M(9.5f), 0, bm.M(9.5f), 0);
        addView(qybVar, new FrameLayout.LayoutParams(-1, -1, 16));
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
        String j = ps9.j(i, "tab");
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
            frameLayout.addView(imageView, h3f.e(24, 24, 17));
            frameLayout.setFocusable(true);
            frameLayout.setOnClickListener(new p3a(this, (byte) 0));
            this.e.addView(frameLayout, i2);
        }
        frameLayout.setTag(R.id.index_tag, Integer.valueOf(i2));
        frameLayout.setSelected(i2 == this.E);
        this.h.put(j, frameLayout);
        return frameLayout;
    }

    public final sdb c(int i, Drawable drawable) {
        String j = ps9.j(i, "tab");
        int i2 = this.y;
        this.y = i2 + 1;
        sdb sdbVar = (sdb) this.n.get(j);
        if (sdbVar != null) {
            g(j, sdbVar, i2);
        } else {
            sdbVar = new sdb(getContext(), 1);
            sdbVar.f.setImageDrawable(drawable);
            sdbVar.setFocusable(true);
            sdbVar.setOnClickListener(new p3a(this, (byte) 1));
            sdbVar.setExpanded(this.g0);
            sdbVar.a(this.j0);
            this.e.addView(sdbVar, i2);
        }
        sdbVar.d = false;
        sdbVar.setTag(R.id.index_tag, Integer.valueOf(i2));
        sdbVar.setSelected(i2 == this.E);
        this.h.put(j, sdbVar);
        return sdbVar;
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
            autoTransition.addTransition(new cl8(this, (byte) 1));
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
        qyb qybVar;
        Canvas canvas2;
        float f;
        float f2;
        float textWidth;
        boolean z;
        float f3 = this.l0 - this.k0;
        float f4 = (1.0f - this.j0) * this.m0;
        int i = 0;
        while (true) {
            qybVar = this.e;
            if (i >= qybVar.getChildCount()) {
                break;
            }
            if (qybVar.getChildAt(i) instanceof sdb) {
                sdb sdbVar = (sdb) qybVar.getChildAt(i);
                float left = sdbVar.getLeft();
                float f5 = sdbVar.E;
                if (left != f5 && sdbVar.F) {
                    sdbVar.b = f5 - sdbVar.getLeft();
                    ValueAnimator valueAnimator = sdbVar.y;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        sdbVar.y.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(sdbVar.b, 0.0f);
                    sdbVar.y = ofFloat;
                    ofFloat.addUpdateListener(new kk2(sdbVar, this, (byte) 1));
                    sdbVar.y.addListener(new z88((Object) sdbVar, (Object) this, (byte) 19));
                    sdbVar.y.start();
                }
                sdbVar.F = false;
                if (this.h0) {
                    sdbVar.setTranslationX(io4.z(1.0f, this.j0, i * f3, f4) + sdbVar.b);
                } else {
                    sdbVar.setTranslationX(sdbVar.b);
                }
            }
            i++;
        }
        float height = getHeight();
        if (this.h0) {
            height = d37.z(1.0f, this.j0, bm.M(50.0f), getHeight());
        }
        float f6 = height;
        float e = this.q0.e(false, this.p0 ? 1.0f : 0.0f);
        if (isInEditMode() || this.y == 0 || this.K < 0) {
            canvas2 = canvas;
        } else {
            float f7 = this.E;
            gn gnVar = this.F;
            float e2 = gnVar.e(false, f7);
            Interpolator interpolator = gnVar.h;
            double d = e2;
            int floor = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            View view = null;
            View childAt = (floor < 0 || floor >= qybVar.getChildCount()) ? null : qybVar.getChildAt(floor);
            if (ceil >= 0 && ceil < qybVar.getChildCount()) {
                view = qybVar.getChildAt(ceil);
            }
            float f8 = f6 / 2.0f;
            if (childAt != null) {
                if (view != null) {
                    f = 2.0f;
                    float f9 = e2 - floor;
                    f2 = bm.U1((bm.X1(this.j0, bm.M(33.0f), bm.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft(), (bm.X1(this.j0, bm.M(33.0f), bm.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft(), f9);
                    textWidth = bm.U1(childAt instanceof sdb ? ((sdb) childAt).getTextWidth() : 0.0f, view instanceof sdb ? ((sdb) view).getTextWidth() : 0.0f, f9);
                } else {
                    f = 2.0f;
                    f2 = (bm.X1(this.j0, bm.M(33.0f), bm.M(64.0f)) / 2.0f) + childAt.getTranslationX() + childAt.getLeft();
                    if (childAt instanceof sdb) {
                        textWidth = ((sdb) childAt).getTextWidth();
                    }
                    textWidth = 0.0f;
                }
                float M = bm.M(30.0f);
                float abs = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.25f) * f)) * M;
                float abs2 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.1f * f) + 0.9f) * M;
                float interpolation = f73.i.getInterpolation(this.j0);
                float X1 = f8 + bm.X1(interpolation, 0, bm.M(26.0f));
                float U1 = bm.U1(abs, textWidth + bm.M(10.0f), interpolation) / f;
                float U12 = (bm.U1(1.0f, 0.55f, interpolation) * abs2) / f;
                float f10 = X1 + U12;
                RectF rectF = this.G;
                rectF.set(f2 - U1, X1 - U12, f2 + U1, f10);
                z = this.Q;
                yxb yxbVar = this.P;
                Paint paint = this.o0;
                if (z) {
                    paint.setColor(hp2.o(cyb.u0(cyb.Fl, yxbVar), 12));
                } else {
                    paint.setColor(hp2.o(cyb.u0(cyb.yf, yxbVar), 46));
                    paint.setAlpha((int) (paint.getAlpha() * e));
                }
                canvas2 = canvas;
                canvas2.drawRoundRect(rectF, rectF.height() / f, rectF.height() / f, paint);
            } else {
                f = 2.0f;
                if (view != null) {
                    f2 = (bm.X1(this.j0, bm.M(33.0f), bm.M(64.0f)) / 2.0f) + view.getTranslationX() + view.getLeft();
                    if (view instanceof sdb) {
                        textWidth = ((sdb) view).getTextWidth();
                        float M2 = bm.M(30.0f);
                        float abs3 = (1.25f - ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.25f) * f)) * M2;
                        float abs22 = ((Math.abs(0.5f - (interpolator != null ? interpolator.getInterpolation(gnVar.b()) : gnVar.b())) * 0.1f * f) + 0.9f) * M2;
                        float interpolation2 = f73.i.getInterpolation(this.j0);
                        float X12 = f8 + bm.X1(interpolation2, 0, bm.M(26.0f));
                        float U13 = bm.U1(abs3, textWidth + bm.M(10.0f), interpolation2) / f;
                        float U122 = (bm.U1(1.0f, 0.55f, interpolation2) * abs22) / f;
                        float f102 = X12 + U122;
                        RectF rectF2 = this.G;
                        rectF2.set(f2 - U13, X12 - U122, f2 + U13, f102);
                        z = this.Q;
                        yxb yxbVar2 = this.P;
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
                float interpolation22 = f73.i.getInterpolation(this.j0);
                float X122 = f8 + bm.X1(interpolation22, 0, bm.M(26.0f));
                float U132 = bm.U1(abs32, textWidth + bm.M(10.0f), interpolation22) / f;
                float U1222 = (bm.U1(1.0f, 0.55f, interpolation22) * abs222) / f;
                float f1022 = X122 + U1222;
                RectF rectF22 = this.G;
                rectF22.set(f2 - U132, X122 - U1222, f2 + U132, f1022);
                z = this.Q;
                yxb yxbVar22 = this.P;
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
        canvas2.drawRect(0.0f, f6 - this.N, qybVar.getWidth(), f6, paint3);
    }

    public final boolean e(int i) {
        if (!this.T || i < 0) {
            return false;
        }
        qyb qybVar = this.e;
        if (i >= qybVar.getChildCount()) {
            return false;
        }
        View childAt = qybVar.getChildAt(i);
        if (!(childAt instanceof sdb)) {
            return false;
        }
        sdb sdbVar = (sdb) childAt;
        return sdbVar.a == 0 && !sdbVar.d;
    }

    public final boolean f(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        r3a r3aVar = this.f0;
        if (action == 0 && this.s == null) {
            this.c0 = true;
            bm.g3(r3aVar, 500L);
            this.a0 = motionEvent.getX();
            this.b0 = motionEvent.getY();
        }
        if (this.c0 && motionEvent.getAction() == 2) {
            float abs = Math.abs(motionEvent.getX() - this.a0);
            float f = this.H;
            if (abs > f || Math.abs(motionEvent.getY() - this.b0) > f) {
                this.c0 = false;
                bm.r(r3aVar);
            }
        }
        int action2 = motionEvent.getAction();
        r3a r3aVar2 = this.t0;
        qyb qybVar = this.e;
        if (action2 != 2 || this.s == null) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                return false;
            }
            this.s0 = -1L;
            bm.r(r3aVar2);
            bm.r(r3aVar);
            if (this.s != null) {
                int i = this.U;
                int i2 = this.V;
                if (i != i2) {
                    o(i, i2);
                    for (int i3 = 0; i3 < qybVar.getChildCount(); i3++) {
                        qybVar.getChildAt(i3).setTag(R.id.index_tag, Integer.valueOf(i3));
                    }
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new e29(this, (byte) 20));
                ofFloat.addListener(new z09((Object) this, (byte) 10));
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
            for (int i5 = 0; i5 < qybVar.getChildCount(); i5++) {
                if (i5 != this.V) {
                    sdb sdbVar = (sdb) qybVar.getChildAt(i5);
                    sdbVar.E = sdbVar.getLeft();
                    sdbVar.F = true;
                    sdbVar.invalidate();
                }
            }
            this.W += (ceil - this.V) * getTabSize();
            this.V = ceil;
            qybVar.removeView(this.s);
            qybVar.addView(this.s, this.V);
            invalidate();
        }
        this.e0 = this.a0 - motionEvent.getX();
        float x = motionEvent.getX();
        if (x < this.s.getMeasuredWidth() / 2.0f) {
            this.r0 = false;
            if (this.s0 <= 0) {
                this.s0 = System.currentTimeMillis();
            }
            bm.g3(r3aVar2, 16L);
        } else if (x > getMeasuredWidth() - (this.s.getMeasuredWidth() / 2.0f)) {
            this.r0 = true;
            if (this.s0 <= 0) {
                this.s0 = System.currentTimeMillis();
            }
            bm.g3(r3aVar2, 16L);
        } else {
            this.s0 = -1L;
            bm.r(r3aVar2);
        }
        qybVar.invalidate();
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

    public t3a getType() {
        return this.b;
    }

    public final void h() {
        HashMap hashMap = this.n;
        qyb qybVar = this.e;
        if (hashMap != null) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                qybVar.removeView((View) ((Map.Entry) it.next()).getValue());
            }
            this.n.clear();
        }
        SparseArray sparseArray = this.r;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            View view = (View) sparseArray.valueAt(i);
            if (qybVar.indexOfChild(view) != keyAt) {
                qybVar.removeView(view);
                qybVar.addView(view, keyAt);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q3a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    u3a u3aVar = u3a.this;
                    qyb qybVar = u3aVar.e;
                    if (!z) {
                        float childCount = u3aVar.l0 * qybVar.getChildCount();
                        float scrollX = u3aVar.getScrollX();
                        float f2 = f;
                        float childCount2 = (scrollX + f2) / (u3aVar.k0 * qybVar.getChildCount());
                        float measuredWidth = (childCount - u3aVar.getMeasuredWidth()) / childCount;
                        if (childCount2 > measuredWidth) {
                            childCount2 = measuredWidth;
                            f2 = 0.0f;
                        }
                        float f3 = childCount * childCount2;
                        if (f3 - f2 < 0.0f) {
                            f3 = f2;
                        }
                        u3aVar.m0 = (u3aVar.getScrollX() + f2) - f3;
                    }
                    u3aVar.j0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    for (int i = 0; i < qybVar.getChildCount(); i++) {
                        qybVar.getChildAt(i).invalidate();
                    }
                    qybVar.invalidate();
                    u3aVar.p();
                }
            });
            this.i0.addListener(new g77(this, z, f, (byte) 1));
            this.i0.start();
            qyb qybVar = this.e;
            if (z) {
                this.h0 = true;
                for (int i = 0; i < qybVar.getChildCount(); i++) {
                    View childAt = qybVar.getChildAt(i);
                    if (childAt instanceof sdb) {
                        ((sdb) childAt).setExpanded(true);
                    }
                    childAt.getLayoutParams().width = bm.M(64.0f);
                }
                qybVar.requestLayout();
                getLayoutParams().height = bm.M(86.0f);
            }
            if (z) {
                float childCount = this.k0 * qybVar.getChildCount() * ((getScrollX() + f) / (this.l0 * qybVar.getChildCount()));
                this.m0 = childCount - (getScrollX() + f);
                this.n0 = (int) (childCount - f);
            }
        }
    }

    public final void k(int i, int i2) {
        int i3 = this.E;
        if (i3 != i) {
            qyb qybVar = this.e;
            View childAt = qybVar.getChildAt(i3);
            if (childAt != null) {
                childAt.getLeft();
                SystemClock.elapsedRealtime();
            }
            this.E = i;
            if (i >= qybVar.getChildCount()) {
                return;
            }
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i4 >= qybVar.getChildCount()) {
                    break;
                }
                View childAt2 = qybVar.getChildAt(i4);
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
            qyb qybVar = this.e;
            if (qybVar.getChildAt(i) != null) {
                int left = qybVar.getChildAt(i).getLeft();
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
    
        if (ab7.M2(r9, true) == false) goto L102;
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
        qyb qybVar;
        byte b;
        int i3;
        String str;
        st5 k;
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        float M = bm.M(33.0f);
        float M2 = bm.M(31.0f);
        float f = this.j0;
        float f2 = (M2 * f) + M;
        float scrollX = getScrollX() - (this.h0 ? (1.0f - f) * this.m0 : 0.0f);
        qyb qybVar2 = this.e;
        int paddingLeft = (int) ((scrollX - qybVar2.getPaddingLeft()) / f2);
        byte b2 = 1;
        int min = Math.min(qybVar2.getChildCount(), ((int) Math.ceil(getMeasuredWidth() / f2)) + paddingLeft + 1);
        if (this.h0) {
            paddingLeft -= 2;
            min += 2;
            if (paddingLeft < 0) {
                paddingLeft = 0;
            }
            if (min > qybVar2.getChildCount()) {
                min = qybVar2.getChildCount();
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
            sparseArray2.put(((sdb) sparseArray.valueAt(i4)).s, (sdb) sparseArray.valueAt(i4));
            i4++;
        }
        sparseArray.clear();
        while (paddingLeft < min) {
            View childAt = qybVar2.getChildAt(paddingLeft);
            if (childAt instanceof sdb) {
                sdb sdbVar = (sdb) childAt;
                int i5 = sdbVar.s;
                mf0 mf0Var = sdbVar.e;
                if (sdbVar.a == 2) {
                    Object tag = sdbVar.getTag(R.id.parent_tag);
                    Object tag2 = sdbVar.getTag(R.id.object_tag);
                    Drawable drawable = tag instanceof Drawable ? (Drawable) tag : null;
                    if (tag2 instanceof TLRPC.Document) {
                        mf0Var.n(st5.b((TLRPC.Document) tag2), !ye6.e(b2) ? "36_36_firstframe" : "36_36_nolimit", null, null);
                    } else {
                        mf0Var.setImageDrawable(drawable);
                    }
                    i = paddingLeft;
                    i2 = min;
                    qybVar = qybVar2;
                    b = b2;
                } else {
                    Object tag3 = childAt.getTag();
                    Object tag4 = childAt.getTag(R.id.parent_tag);
                    TLRPC.Document document = (TLRPC.Document) childAt.getTag(R.id.object_tag);
                    if (tag3 instanceof TLRPC.Document) {
                        if (!sdbVar.c) {
                            sdbVar.w = ks3.f((TLRPC.Document) tag3, cyb.W6, 0.2f, null);
                        }
                        k = st5.b(document);
                        i = paddingLeft;
                        i2 = min;
                        str = null;
                    } else if (tag3 instanceof TLRPC.PhotoSize) {
                        TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tag3;
                        if (tag4 instanceof TLRPC.TL_messages_stickerSet) {
                            TLRPC.StickerSet stickerSet = ((TLRPC.TL_messages_stickerSet) tag4).set;
                            i3 = stickerSet.thumb_version;
                            if (sdbVar.c) {
                                i = paddingLeft;
                                i2 = min;
                            } else {
                                ArrayList<TLRPC.PhotoSize> arrayList = stickerSet.thumbs;
                                int i6 = cyb.W6;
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
                                sdbVar.w = ks3.d(arrayList, i6, 0.2f, z);
                            }
                        } else {
                            i = paddingLeft;
                            i2 = min;
                            i3 = 0;
                        }
                        str = photoSize.type;
                        k = st5.k(photoSize, document, i3);
                    } else {
                        i = paddingLeft;
                        i2 = min;
                        qybVar = qybVar2;
                        b = 1;
                    }
                    if (!sdbVar.c && sdbVar.w == null && document != null) {
                        sdbVar.w = ks3.f(document, cyb.W6, 0.2f, null);
                    }
                    if (k != null) {
                        sdbVar.c = true;
                        hqb hqbVar = sdbVar.w;
                        boolean e = ye6.e(1);
                        String str2 = !e ? "40_40_firstframe" : "40_40";
                        if (str == null && ab7.P4(document)) {
                            qybVar = qybVar2;
                            ArrayList<TLRPC.PhotoSize> arrayList2 = document.thumbs;
                            if (arrayList2 != null && arrayList2.size() > 0) {
                                if (!e) {
                                    mf0Var.q(st5.c(wf4.x(document.thumbs, 90, false, null, false), document), "40_40", hqbVar, tag4);
                                } else if (hqbVar != null) {
                                    mf0Var.q(st5.b(document), str2, hqbVar, tag4);
                                } else {
                                    obj3 = tag4;
                                    mf0Var.j(st5.b(document), str2, k, null, 0, obj3);
                                    obj2 = obj3;
                                    b = 1;
                                    sdbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                                }
                                obj2 = tag4;
                                b = 1;
                                sdbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                            }
                        } else {
                            qybVar = qybVar2;
                        }
                        st5 st5Var = k;
                        if (str == null) {
                            obj = tag4;
                            b = 1;
                        } else if (!str.equalsIgnoreCase("v")) {
                            obj = tag4;
                            b = 1;
                        } else if (hqbVar != null) {
                            mf0Var.q(st5Var, str2, hqbVar, tag4);
                            obj2 = tag4;
                            b = 1;
                        } else {
                            obj3 = tag4;
                            mf0Var.j(st5Var, str2, null, null, 0, obj3);
                            obj2 = obj3;
                            b = 1;
                        }
                        sdbVar.h.setText(obj2 instanceof TLRPC.TL_messages_stickerSet ? ((TLRPC.TL_messages_stickerSet) obj2).set.title : null);
                    }
                    qybVar = qybVar2;
                    b = 1;
                }
                sparseArray.put(i5, sdbVar);
                sparseArray2.remove(i5);
            } else {
                i = paddingLeft;
                i2 = min;
                qybVar = qybVar2;
                b = b2;
            }
            paddingLeft = i + 1;
            b2 = b;
            min = i2;
            qybVar2 = qybVar;
        }
        for (int i9 = 0; i9 < sparseArray2.size(); i9++) {
            if (((sdb) sparseArray2.valueAt(i9)) != this.s) {
                ((sdb) sparseArray2.valueAt(i9)).e.setImageDrawable(null);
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

    public void setDelegate(s3a s3aVar) {
        this.f = s3aVar;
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

    public void setType(t3a t3aVar) {
        if (t3aVar == null || this.b == t3aVar) {
            return;
        }
        this.b = t3aVar;
        int ordinal = t3aVar.ordinal();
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
