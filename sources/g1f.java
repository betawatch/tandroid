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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g1f extends FrameLayout implements uv7 {
    public ag9 H;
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
    public final rrc S;
    public final wie T;
    public float U;
    public final Paint V;
    public final int a;
    public final d1f b;
    public final rrc[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final y0f h;
    public final qx n;
    public final z0f r;
    public final f1f s;
    public final zcb w;
    public final FrameLayout x;
    public e y;

    public g1f(Context context, final d1f d1fVar, rrc[] rrcVarArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, rrc rrcVar, wie wieVar) {
        super(context);
        int i = b6f.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = d1fVar;
        this.c = rrcVarArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = rrcVar;
        this.T = wieVar;
        f1f f1fVar = new f1f(this, context);
        this.s = f1fVar;
        this.w = new zcb(context, new ck9(this, d1fVar, (byte) 10), rrcVarArr, longSparseArray, longSparseArray2, wieVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        cke.h(aje.b5, wieVar, frameLayout);
        y0f y0fVar = new y0f(this, context, wieVar);
        this.h = y0fVar;
        y0fVar.setHint(ki6.M0(2131745267, null));
        frameLayout.addView(y0fVar, nqh.e(-1, -1, 48));
        qx qxVar = new qx(this, context, d1fVar);
        this.n = qxVar;
        final i79 i79Var = new i79(this, (byte) 29);
        qxVar.setOnTouchListener(new View.OnTouchListener() { // from class: x0f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                i79 i79Var2 = i79Var;
                return d1fVar.e(g1f.this.n, i79Var2, motionEvent);
            }
        });
        qxVar.setOverScrollMode(2);
        qxVar.setClipToPadding(false);
        qxVar.setItemAnimator(null);
        qxVar.setLayoutAnimation(null);
        z0f z0fVar = new z0f(this, nm.M(58.0f), qxVar);
        this.r = z0fVar;
        qxVar.setLayoutManager(z0fVar);
        z0fVar.O = new ts0(this, (byte) 21);
        qxVar.setOnScrollListener(new hsa(this, (byte) 15));
        qxVar.setAdapter(f1fVar);
        qxVar.setOnItemClickListener(i79Var);
        addView(qxVar, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        cke.h(aje.P5, wieVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1());
        layoutParams.topMargin = nm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, nqh.e(-1, 58, 51));
        d();
        yv7 f = yv7.f(i);
        f.b(this, yv7.z0);
        f.b(this, yv7.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.K != z) {
            this.K = z;
            vs8.t(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        ofFloat.addUpdateListener(new c1f(this, contentTopOffset));
        this.P.addListener(new jxa(this, (byte) 23));
        this.P.setDuration(250L);
        this.P.setInterpolator(ib.w);
        this.P.start();
    }

    public final void b(TLRPC.StickerSet stickerSet, x7c x7cVar) {
        if (stickerSet != null) {
            x7cVar = new f8c();
            x7cVar.access_hash = stickerSet.access_hash;
            x7cVar.id = stickerSet.id;
        }
        x7c x7cVar2 = x7cVar;
        if (x7cVar2 != null) {
            d1f d1fVar = this.b;
            d1fVar.getClass();
            tcb tcbVar = new tcb(getContext(), this.y, x7cVar2, null, d1fVar instanceof u34 ? new a1f(this) : null, this.T);
            tcbVar.c2 = false;
            tcbVar.V1 = new b1f(this, x7cVar2);
            this.y.showDialog(tcbVar);
        }
    }

    public final boolean c() {
        qx qxVar = this.n;
        int childCount = qxVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = qxVar.getPaddingTop();
            this.I = paddingTop;
            qxVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.I);
            view.setTranslationY(this.I);
            setShadowVisible(false);
            return true;
        }
        View childAt = qxVar.getChildAt(0);
        for (int i = 1; i < qxVar.getChildCount(); i++) {
            View childAt2 = qxVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        ue9 ue9Var = (ue9) qxVar.J(childAt);
        int top = childAt.getTop() - nm.M(58.0f);
        int i2 = (top <= 0 || ue9Var == null || ue9Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.I == i2) {
            return false;
        }
        this.I = i2;
        qxVar.setTopGlowOffset(nm.M(58.0f) + i2);
        frameLayout.setTranslationY(this.I);
        view.setTranslationY(this.I);
        return true;
    }

    public final void d() {
        qx qxVar = this.n;
        of9 adapter = qxVar.getAdapter();
        f1f f1fVar = this.s;
        if (adapter == f1fVar) {
            f1fVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = qxVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qxVar.getChildAt(i);
            if (childAt instanceof vbb) {
                vbb vbbVar = (vbb) childAt;
                vbbVar.d();
                vbbVar.e();
            }
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.z0;
        qx qxVar = this.n;
        f1f f1fVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.N) {
                    f1fVar.G();
                    return;
                }
                of9 adapter = qxVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == yv7.B0) {
            if (this.O != sy6.e0(this.a).a0()) {
                this.N = false;
            }
            if (!this.N) {
                f1fVar.G();
                return;
            }
            of9 adapter2 = qxVar.getAdapter();
            if (adapter2 != null) {
                adapter2.n(0, adapter2.b(), 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        rrc rrcVar;
        int i;
        int i2;
        float f = this.U;
        if (f != 0.0f && (rrcVar = this.S) != null) {
            float f2 = f - 0.0053333333f;
            this.U = f2;
            if (f2 < 0.0f) {
                this.U = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.s.h.get(rrcVar);
            if (num != null) {
                int intValue = num.intValue();
                z0f z0fVar = this.r;
                View m = z0fVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = z0fVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = aje.v0(null, aje.xi, false);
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
        f1f f1fVar = this.s;
        f1fVar.G();
        rrc rrcVar = this.S;
        if (rrcVar == null || (num = (Integer) f1fVar.h.get(rrcVar)) == null) {
            return;
        }
        this.r.g1(num.intValue(), nm.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = nm.M(58.0f) + i;
        qx qxVar = this.n;
        if (qxVar.getPaddingTop() != M) {
            this.L = true;
            qxVar.setPadding(0, M, 0, 0);
            this.L = false;
        }
    }

    public void setOnScrollListener(ag9 ag9Var) {
        this.H = ag9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
