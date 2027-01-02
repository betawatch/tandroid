// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ddf extends FrameLayout implements fq7 {
    public p89 H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public long O;
    public ValueAnimator P;
    public boolean Q;
    public boolean R;
    public final vzc S;
    public final ave T;
    public float U;
    public final Paint V;
    public final int a;
    public final i13 b;
    public final vzc[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final ycf h;
    public final mx n;
    public final zcf r;
    public final cdf s;
    public final k2b w;
    public final FrameLayout x;
    public e y;

    public ddf(Context context, final i13 i13Var, vzc[] vzcVarArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, vzc vzcVar, ave aveVar) {
        super(context);
        int i = yhf.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = i13Var;
        this.c = vzcVarArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = vzcVar;
        this.T = aveVar;
        cdf cdfVar = new cdf(this, context);
        this.s = cdfVar;
        this.w = new k2b(context, new lq8(this, i13Var, false, (byte) 17), vzcVarArr, longSparseArray, longSparseArray2, aveVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        fwe.h(eve.b5, aveVar, frameLayout);
        ycf ycfVar = new ycf(this, context, aveVar);
        this.h = ycfVar;
        ycfVar.setHint(md6.M0(2131745234, null));
        frameLayout.addView(ycfVar, f2i.e(-1, -1, 48));
        mx mxVar = new mx(this, context, i13Var);
        this.n = mxVar;
        final k09 k09Var = new k09(this, (byte) 29);
        mxVar.setOnTouchListener(new View.OnTouchListener() { // from class: xcf
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                k09 k09Var2 = k09Var;
                return i13Var.h(ddf.this.n, k09Var2, motionEvent);
            }
        });
        mxVar.setOverScrollMode(2);
        mxVar.setClipToPadding(false);
        mxVar.setItemAnimator(null);
        mxVar.setLayoutAnimation(null);
        zcf zcfVar = new zcf(this, pm.M(58.0f), mxVar);
        this.r = zcfVar;
        mxVar.setLayoutManager(zcfVar);
        zcfVar.O = new rv(this, (byte) 23);
        mxVar.setOnScrollListener(new uha(this, (byte) 16));
        mxVar.setAdapter(cdfVar);
        mxVar.setOnItemClickListener(k09Var);
        addView(mxVar, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        fwe.h(eve.P5, aveVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1());
        layoutParams.topMargin = pm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, f2i.e(-1, 58, 51));
        d();
        jq7 f = jq7.f(i);
        f.b(this, jq7.z0);
        f.b(this, jq7.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.K != z) {
            this.K = z;
            qm8.t(this.f.animate(), z ? 1.0f : 0.0f, 200L);
        }
    }

    public final void a(boolean z) {
        this.Q = z;
        if (!z) {
            ValueAnimator valueAnimator = this.P;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.P.cancel();
                this.P = null;
                return;
            }
            return;
        }
        if (getContentTopOffset() <= 0 || this.P != null) {
            return;
        }
        int contentTopOffset = getContentTopOffset();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.P = ofFloat;
        ofFloat.addUpdateListener(new adf(this, contentTopOffset));
        this.P.addListener(new qna(this, (byte) 23));
        this.P.setDuration(250L);
        this.P.setInterpolator(kb.w);
        this.P.start();
    }

    public final void b(uzc uzcVar, a5c a5cVar) {
        if (uzcVar != null) {
            a5cVar = new k5c();
            a5cVar.access_hash = uzcVar.access_hash;
            a5cVar.id = uzcVar.id;
        }
        a5c a5cVar2 = a5cVar;
        if (a5cVar2 != null) {
            i13 i13Var = this.b;
            i13Var.getClass();
            i2b i2bVar = new i2b(getContext(), this.y, a5cVar2, null, i13Var instanceof l04 ? new dk8(this, (byte) 29) : null, this.T);
            i2bVar.c2 = false;
            i2bVar.V1 = new u38(this, a5cVar2, (byte) 24);
            this.y.showDialog(i2bVar);
        }
    }

    public final boolean c() {
        mx mxVar = this.n;
        int childCount = mxVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = mxVar.getPaddingTop();
            this.I = paddingTop;
            mxVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.I);
            view.setTranslationY(this.I);
            setShadowVisible(false);
            return true;
        }
        View childAt = mxVar.getChildAt(0);
        for (int i = 1; i < mxVar.getChildCount(); i++) {
            View childAt2 = mxVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        k79 k79Var = (k79) mxVar.J(childAt);
        int top = childAt.getTop() - pm.M(58.0f);
        int i2 = (top <= 0 || k79Var == null || k79Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.I == i2) {
            return false;
        }
        this.I = i2;
        mxVar.setTopGlowOffset(pm.M(58.0f) + i2);
        frameLayout.setTranslationY(this.I);
        view.setTranslationY(this.I);
        return true;
    }

    public final void d() {
        mx mxVar = this.n;
        d89 adapter = mxVar.getAdapter();
        cdf cdfVar = this.s;
        if (adapter == cdfVar) {
            cdfVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = mxVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mxVar.getChildAt(i);
            if (childAt instanceof n1b) {
                n1b n1bVar = (n1b) childAt;
                n1bVar.d();
                n1bVar.e();
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.z0;
        mx mxVar = this.n;
        cdf cdfVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.N) {
                    cdfVar.G();
                    return;
                }
                d89 adapter = mxVar.getAdapter();
                if (adapter != null) {
                    adapter.o(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.B0) {
            if (this.O != ut6.e0(this.a).a0()) {
                this.N = false;
            }
            if (!this.N) {
                cdfVar.G();
                return;
            }
            d89 adapter2 = mxVar.getAdapter();
            if (adapter2 != null) {
                adapter2.o(0, adapter2.b(), 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        vzc vzcVar;
        int i;
        int i2;
        float f = this.U;
        if (f != 0.0f && (vzcVar = this.S) != null) {
            float f2 = f - 0.0053333333f;
            this.U = f2;
            if (f2 < 0.0f) {
                this.U = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.s.h.get(vzcVar);
            if (num != null) {
                int intValue = num.intValue();
                zcf zcfVar = this.r;
                View m = zcfVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = zcfVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = eve.v0(null, eve.xi, false);
                    Paint paint = this.V;
                    paint.setColor(v0);
                    float f3 = this.U;
                    paint.setAlpha((int) ((f3 < 0.06f ? f3 / 0.06f : 1.0f) * 25.5f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, i, getMeasuredWidth(), i2, paint);
                    super.dispatchDraw(canvas2);
                }
            }
        }
        canvas2 = canvas;
        super.dispatchDraw(canvas2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.J = false;
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!this.J) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            this.n.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        return dispatchTouchEvent;
    }

    public int getContentTopOffset() {
        return this.I;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.n.getAdapter().g(r2.b() - 1);
        this.M = false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (this.M) {
            return;
        }
        this.M = true;
        cdf cdfVar = this.s;
        cdfVar.G();
        vzc vzcVar = this.S;
        if (vzcVar == null || (num = (Integer) cdfVar.h.get(vzcVar)) == null) {
            return;
        }
        this.r.g1(num.intValue(), pm.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = pm.M(58.0f) + i;
        mx mxVar = this.n;
        if (mxVar.getPaddingTop() != M) {
            this.L = true;
            mxVar.setPadding(0, M, 0, 0);
            this.L = false;
        }
    }

    public void setOnScrollListener(p89 p89Var) {
        this.H = p89Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
