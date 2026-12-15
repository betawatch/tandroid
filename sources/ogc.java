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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ogc extends FrameLayout implements qv7 {
    public xg9 E;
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
    public final cyb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final lgc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final dgc h;
    public final egc n;
    public final fgc r;
    public final ngc s;
    public final afb w;
    public final FrameLayout x;
    public e y;

    public ogc(Context context, final lgc lgcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, cyb cybVar) {
        super(context);
        int i = ilc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = lgcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = cybVar;
        ngc ngcVar = new ngc(this, context);
        this.s = ngcVar;
        this.w = new afb(context, new cgc(this, lgcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, cybVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        izb.h(gyb.b5, cybVar, frameLayout);
        dgc dgcVar = new dgc(this, context, cybVar);
        this.h = dgcVar;
        dgcVar.setHint(ki6.M0(2131745345, null));
        frameLayout.addView(dgcVar, l3f.e(-1, -1, 48));
        egc egcVar = new egc(this, context, lgcVar);
        this.n = egcVar;
        final jc9 jc9Var = new jc9(this, (byte) 28);
        egcVar.setOnTouchListener(new View.OnTouchListener() { // from class: bgc
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                jc9 jc9Var2 = jc9Var;
                return lgcVar.e(ogc.this.n, jc9Var2, motionEvent);
            }
        });
        egcVar.setOverScrollMode(2);
        egcVar.setClipToPadding(false);
        egcVar.setItemAnimator(null);
        egcVar.setLayoutAnimation(null);
        fgc fgcVar = new fgc(this, bm.M(58.0f), egcVar);
        this.r = fgcVar;
        egcVar.setLayoutManager(fgcVar);
        fgcVar.O = new ggc(this);
        egcVar.setOnScrollListener(new hgc(this));
        egcVar.setAdapter(ngcVar);
        egcVar.setOnItemClickListener(jc9Var);
        addView(egcVar, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        izb.h(gyb.P5, cybVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1());
        layoutParams.topMargin = bm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, l3f.e(-1, 58, 51));
        d();
        uv7 f = uv7.f(i);
        f.b(this, uv7.z0);
        f.b(this, uv7.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.H != z) {
            this.H = z;
            ft8.t(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        ofFloat.addUpdateListener(new kgc(this, contentTopOffset));
        this.M.addListener(new kcb(this, (byte) 19));
        this.M.setDuration(250L);
        this.M.setInterpolator(kb.w);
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
            lgc lgcVar = this.b;
            lgcVar.getClass();
            seb sebVar = new seb(getContext(), this.y, inputStickerSet2, null, lgcVar instanceof k34 ? new igc(this) : null, this.Q);
            sebVar.Z1 = false;
            sebVar.S1 = new jgc(this, inputStickerSet2);
            this.y.showDialog(sebVar);
        }
    }

    public final boolean c() {
        egc egcVar = this.n;
        int childCount = egcVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = egcVar.getPaddingTop();
            this.F = paddingTop;
            egcVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = egcVar.getChildAt(0);
        for (int i = 1; i < egcVar.getChildCount(); i++) {
            View childAt2 = egcVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        qf9 qf9Var = (qf9) egcVar.I(childAt);
        int top = childAt.getTop() - bm.M(58.0f);
        int i2 = (top <= 0 || qf9Var == null || qf9Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.F == i2) {
            return false;
        }
        this.F = i2;
        egcVar.setTopGlowOffset(bm.M(58.0f) + i2);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        egc egcVar = this.n;
        lg9 adapter = egcVar.getAdapter();
        ngc ngcVar = this.s;
        if (adapter == ngcVar) {
            ngcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = egcVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = egcVar.getChildAt(i);
            if (childAt instanceof udb) {
                udb udbVar = (udb) childAt;
                udbVar.d();
                udbVar.e();
            }
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.z0;
        egc egcVar = this.n;
        ngc ngcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.K) {
                    ngcVar.G();
                    return;
                }
                lg9 adapter = egcVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == uv7.B0) {
            if (this.L != sy6.d0(this.a).Z()) {
                this.K = false;
            }
            if (!this.K) {
                ngcVar.G();
                return;
            }
            lg9 adapter2 = egcVar.getAdapter();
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
                fgc fgcVar = this.r;
                View m = fgcVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = fgcVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = gyb.v0(null, gyb.xi, false);
                    Paint paint = this.S;
                    paint.setColor(v0);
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
        ngc ngcVar = this.s;
        ngcVar.G();
        TLRPC.StickerSetCovered stickerSetCovered = this.P;
        if (stickerSetCovered == null || (num = (Integer) ngcVar.h.get(stickerSetCovered)) == null) {
            return;
        }
        this.r.g1(num.intValue(), bm.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = bm.M(58.0f) + i;
        egc egcVar = this.n;
        if (egcVar.getPaddingTop() != M) {
            this.I = true;
            egcVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(xg9 xg9Var) {
        this.E = xg9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
