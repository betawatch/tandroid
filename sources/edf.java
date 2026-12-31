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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class edf extends FrameLayout implements ss7 {
    public hc9 H;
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
    public final szc S;
    public final wue T;
    public float U;
    public final Paint V;
    public final int a;
    public final bdf b;
    public final szc[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final xcf h;
    public final mx n;
    public final ycf r;
    public final ddf s;
    public final p7b w;
    public final FrameLayout x;
    public e y;

    public edf(Context context, final bdf bdfVar, szc[] szcVarArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, szc szcVar, wue wueVar) {
        super(context);
        int i = zhf.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = bdfVar;
        this.c = szcVarArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = szcVar;
        this.T = wueVar;
        ddf ddfVar = new ddf(this, context);
        this.s = ddfVar;
        this.w = new p7b(context, new xc9(this, bdfVar, false, (byte) 15), szcVarArr, longSparseArray, longSparseArray2, wueVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        bwe.h(ave.b5, wueVar, frameLayout);
        xcf xcfVar = new xcf(this, context, wueVar);
        this.h = xcfVar;
        xcfVar.setHint(rf6.M0(2131745234, null));
        frameLayout.addView(xcfVar, g2i.e(-1, -1, 48));
        mx mxVar = new mx(this, context, bdfVar);
        this.n = mxVar;
        final t39 t39Var = new t39(this, (byte) 29);
        mxVar.setOnTouchListener(new View.OnTouchListener() { // from class: wcf
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                t39 t39Var2 = t39Var;
                return bdfVar.e(edf.this.n, t39Var2, motionEvent);
            }
        });
        mxVar.setOverScrollMode(2);
        mxVar.setClipToPadding(false);
        mxVar.setItemAnimator(null);
        mxVar.setLayoutAnimation(null);
        ycf ycfVar = new ycf(this, pm.M(58.0f), mxVar);
        this.r = ycfVar;
        mxVar.setLayoutManager(ycfVar);
        ycfVar.O = new rv(this, (byte) 23);
        mxVar.setOnScrollListener(new pma(this, (byte) 16));
        mxVar.setAdapter(ddfVar);
        mxVar.setOnItemClickListener(t39Var);
        addView(mxVar, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        bwe.h(ave.P5, wueVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1());
        layoutParams.topMargin = pm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, g2i.e(-1, 58, 51));
        d();
        ws7 f = ws7.f(i);
        f.b(this, ws7.z0);
        f.b(this, ws7.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.K != z) {
            this.K = z;
            qp8.t(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        this.P.addListener(new msa(this, (byte) 23));
        this.P.setDuration(250L);
        this.P.setInterpolator(kb.w);
        this.P.start();
    }

    public final void b(rzc rzcVar, q6c q6cVar) {
        if (rzcVar != null) {
            q6cVar = new a7c();
            q6cVar.access_hash = rzcVar.access_hash;
            q6cVar.id = rzcVar.id;
        }
        q6c q6cVar2 = q6cVar;
        if (q6cVar2 != null) {
            bdf bdfVar = this.b;
            bdfVar.getClass();
            l7b l7bVar = new l7b(getContext(), this.y, q6cVar2, null, bdfVar instanceof b24 ? new zcf(this) : null, this.T);
            l7bVar.c2 = false;
            l7bVar.V1 = new k49(this, q6cVar2, false, (byte) 16);
            this.y.showDialog(l7bVar);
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
        bb9 bb9Var = (bb9) mxVar.J(childAt);
        int top = childAt.getTop() - pm.M(58.0f);
        int i2 = (top <= 0 || bb9Var == null || bb9Var.b() != 0) ? 0 : top;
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
        vb9 adapter = mxVar.getAdapter();
        ddf ddfVar = this.s;
        if (adapter == ddfVar) {
            ddfVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = mxVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mxVar.getChildAt(i);
            if (childAt instanceof n6b) {
                n6b n6bVar = (n6b) childAt;
                n6bVar.d();
                n6bVar.e();
            }
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.z0;
        mx mxVar = this.n;
        ddf ddfVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.N) {
                    ddfVar.G();
                    return;
                }
                vb9 adapter = mxVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.B0) {
            if (this.O != cw6.e0(this.a).a0()) {
                this.N = false;
            }
            if (!this.N) {
                ddfVar.G();
                return;
            }
            vb9 adapter2 = mxVar.getAdapter();
            if (adapter2 != null) {
                adapter2.n(0, adapter2.b(), 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        szc szcVar;
        int i;
        int i2;
        float f = this.U;
        if (f != 0.0f && (szcVar = this.S) != null) {
            float f2 = f - 0.0053333333f;
            this.U = f2;
            if (f2 < 0.0f) {
                this.U = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.s.h.get(szcVar);
            if (num != null) {
                int intValue = num.intValue();
                ycf ycfVar = this.r;
                View m = ycfVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = ycfVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = ave.v0(null, ave.xi, false);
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
        ddf ddfVar = this.s;
        ddfVar.G();
        szc szcVar = this.S;
        if (szcVar == null || (num = (Integer) ddfVar.h.get(szcVar)) == null) {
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

    public void setOnScrollListener(hc9 hc9Var) {
        this.H = hc9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
