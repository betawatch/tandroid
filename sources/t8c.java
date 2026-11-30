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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t8c extends FrameLayout implements ap7 {
    public da9 E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public long L;
    public ValueAnimator M;
    public boolean N;
    public boolean O;
    public final TLRPC.StickerSetCovered P;
    public final kqb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final q8c b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final i8c h;
    public final j8c n;
    public final k8c r;
    public final s8c s;
    public final p7b w;
    public final FrameLayout x;
    public e y;

    public t8c(Context context, final q8c q8cVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, kqb kqbVar) {
        super(context);
        int i = pdc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = q8cVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = kqbVar;
        s8c s8cVar = new s8c(this, context);
        this.s = s8cVar;
        this.w = new p7b(context, new h8c(this, q8cVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, kqbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        nrb.h(pqb.h5, kqbVar, frameLayout);
        i8c i8cVar = new i8c(this, context, kqbVar);
        this.h = i8cVar;
        i8cVar.setHint(sc6.M0(2131745425, null));
        frameLayout.addView(i8cVar, que.e(-1, -1, 48));
        j8c j8cVar = new j8c(this, context, q8cVar);
        this.n = j8cVar;
        final b69 b69Var = new b69(this, (byte) 27);
        j8cVar.setOnTouchListener(new View.OnTouchListener() { // from class: g8c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                b69 b69Var2 = b69Var;
                return q8cVar.e(t8c.this.n, b69Var2, motionEvent);
            }
        });
        j8cVar.setOverScrollMode(2);
        j8cVar.setClipToPadding(false);
        j8cVar.setItemAnimator(null);
        j8cVar.setLayoutAnimation(null);
        k8c k8cVar = new k8c(this, gl.M(58.0f), j8cVar);
        this.r = k8cVar;
        j8cVar.setLayoutManager(k8cVar);
        k8cVar.O = new l8c(this);
        j8cVar.setOnScrollListener(new m8c(this));
        j8cVar.setAdapter(s8cVar);
        j8cVar.setOnItemClickListener(b69Var);
        addView(j8cVar, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        nrb.h(pqb.V5, kqbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1());
        layoutParams.topMargin = gl.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, que.e(-1, 58, 51));
        d();
        ep7 f = ep7.f(i);
        f.b(this, ep7.x0);
        f.b(this, ep7.z0);
    }

    private void setShadowVisible(boolean z) {
        if (this.H != z) {
            this.H = z;
            km8.s(this.f.animate(), z ? 1.0f : 0.0f, 200L);
        }
    }

    public final void a(boolean z) {
        this.N = z;
        if (!z) {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.M.cancel();
                this.M = null;
                return;
            }
            return;
        }
        if (getContentTopOffset() <= 0 || this.M != null) {
            return;
        }
        int contentTopOffset = getContentTopOffset();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.M = ofFloat;
        ofFloat.addUpdateListener(new p8c(this, contentTopOffset));
        this.M.addListener(new epb(this, (byte) 9));
        this.M.setDuration(250L);
        this.M.setInterpolator(gb.w);
        this.M.start();
    }

    public final void b(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet) {
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            q8c q8cVar = this.b;
            q8cVar.getClass();
            i7b i7bVar = new i7b(getContext(), this.y, inputStickerSet2, null, q8cVar instanceof s04 ? new n8c(this) : null, this.Q);
            i7bVar.d2 = false;
            i7bVar.W1 = new o8c(this, inputStickerSet2);
            this.y.showDialog(i7bVar);
        }
    }

    public final boolean c() {
        j8c j8cVar = this.n;
        int childCount = j8cVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = j8cVar.getPaddingTop();
            this.F = paddingTop;
            j8cVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = j8cVar.getChildAt(0);
        for (int i = 1; i < j8cVar.getChildCount(); i++) {
            View childAt2 = j8cVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        v89 v89Var = (v89) j8cVar.H(childAt);
        int top = childAt.getTop() - gl.M(58.0f);
        int i2 = (top <= 0 || v89Var == null || v89Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.F == i2) {
            return false;
        }
        this.F = i2;
        j8cVar.setTopGlowOffset(gl.M(58.0f) + i2);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        j8c j8cVar = this.n;
        r99 adapter = j8cVar.getAdapter();
        s8c s8cVar = this.s;
        if (adapter == s8cVar) {
            s8cVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = j8cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = j8cVar.getChildAt(i);
            if (childAt instanceof j6b) {
                j6b j6bVar = (j6b) childAt;
                j6bVar.d();
                j6bVar.e();
            }
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.x0;
        j8c j8cVar = this.n;
        s8c s8cVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.K) {
                    s8cVar.G();
                    return;
                }
                r99 adapter = j8cVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.z0) {
            if (this.L != ot6.d0(this.a).Z()) {
                this.K = false;
            }
            if (!this.K) {
                s8cVar.G();
                return;
            }
            r99 adapter2 = j8cVar.getAdapter();
            if (adapter2 != null) {
                adapter2.n(0, adapter2.b(), 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i;
        int i2;
        float f = this.R;
        if (f != 0.0f && (stickerSetCovered = this.P) != null) {
            float f2 = f - 0.0053333333f;
            this.R = f2;
            if (f2 < 0.0f) {
                this.R = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.s.h.get(stickerSetCovered);
            if (num != null) {
                int intValue = num.intValue();
                k8c k8cVar = this.r;
                View m = k8cVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = k8cVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int w0 = pqb.w0(null, pqb.Fi, false);
                    Paint paint = this.S;
                    paint.setColor(w0);
                    float f3 = this.R;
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
        this.G = false;
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!this.G) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            this.n.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        return dispatchTouchEvent;
    }

    public int getContentTopOffset() {
        return this.F;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.n.getAdapter().g(r2.b() - 1);
        this.J = false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (this.J) {
            return;
        }
        this.J = true;
        s8c s8cVar = this.s;
        s8cVar.G();
        TLRPC.StickerSetCovered stickerSetCovered = this.P;
        if (stickerSetCovered == null || (num = (Integer) s8cVar.h.get(stickerSetCovered)) == null) {
            return;
        }
        this.r.g1(num.intValue(), gl.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = gl.M(58.0f) + i;
        j8c j8cVar = this.n;
        if (j8cVar.getPaddingTop() != M) {
            this.I = true;
            j8cVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(da9 da9Var) {
        this.E = da9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
