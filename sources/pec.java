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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pec extends FrameLayout implements zu7 {
    public yf9 E;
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
    public final iwb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final mec b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final eec h;
    public final fec n;
    public final gec r;
    public final oec s;
    public final mdb w;
    public final FrameLayout x;
    public e y;

    public pec(Context context, final mec mecVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, iwb iwbVar) {
        super(context);
        int i = njc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = mecVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = iwbVar;
        oec oecVar = new oec(this, context);
        this.s = oecVar;
        this.w = new mdb(context, new dec(this, mecVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, iwbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        lxb.h(nwb.h5, iwbVar, frameLayout);
        eec eecVar = new eec(this, context, iwbVar);
        this.h = eecVar;
        eecVar.setHint(kh6.M0(2131745369, null));
        frameLayout.addView(eecVar, k1f.e(-1, -1, 48));
        fec fecVar = new fec(this, context, mecVar);
        this.n = fecVar;
        final lb9 lb9Var = new lb9(this, (byte) 28);
        fecVar.setOnTouchListener(new View.OnTouchListener() { // from class: cec
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                lb9 lb9Var2 = lb9Var;
                return mecVar.e(pec.this.n, lb9Var2, motionEvent);
            }
        });
        fecVar.setOverScrollMode(2);
        fecVar.setClipToPadding(false);
        fecVar.setItemAnimator(null);
        fecVar.setLayoutAnimation(null);
        gec gecVar = new gec(this, bm.M(58.0f), fecVar);
        this.r = gecVar;
        fecVar.setLayoutManager(gecVar);
        gecVar.O = new hec(this);
        fecVar.setOnScrollListener(new iec(this));
        fecVar.setAdapter(oecVar);
        fecVar.setOnItemClickListener(lb9Var);
        addView(fecVar, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        lxb.h(nwb.V5, iwbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1());
        layoutParams.topMargin = bm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, k1f.e(-1, 58, 51));
        d();
        dv7 f = dv7.f(i);
        f.b(this, dv7.z0);
        f.b(this, dv7.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.H != z) {
            this.H = z;
            js8.s(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        ofFloat.addUpdateListener(new lec(this, contentTopOffset));
        this.M.addListener(new tcb(this, (byte) 17));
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
            mec mecVar = this.b;
            mecVar.getClass();
            fdb fdbVar = new fdb(getContext(), this.y, inputStickerSet2, null, mecVar instanceof v24 ? new jec(this) : null, this.Q);
            fdbVar.Z1 = false;
            fdbVar.S1 = new kec(this, inputStickerSet2);
            this.y.showDialog(fdbVar);
        }
    }

    public final boolean c() {
        fec fecVar = this.n;
        int childCount = fecVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = fecVar.getPaddingTop();
            this.F = paddingTop;
            fecVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = fecVar.getChildAt(0);
        for (int i = 1; i < fecVar.getChildCount(); i++) {
            View childAt2 = fecVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        re9 re9Var = (re9) fecVar.H(childAt);
        int top = childAt.getTop() - bm.M(58.0f);
        int i2 = (top <= 0 || re9Var == null || re9Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.F == i2) {
            return false;
        }
        this.F = i2;
        fecVar.setTopGlowOffset(bm.M(58.0f) + i2);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        fec fecVar = this.n;
        mf9 adapter = fecVar.getAdapter();
        oec oecVar = this.s;
        if (adapter == oecVar) {
            oecVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = fecVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = fecVar.getChildAt(i);
            if (childAt instanceof fcb) {
                fcb fcbVar = (fcb) childAt;
                fcbVar.d();
                fcbVar.e();
            }
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.z0;
        fec fecVar = this.n;
        oec oecVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.K) {
                    oecVar.G();
                    return;
                }
                mf9 adapter = fecVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == dv7.B0) {
            if (this.L != dy6.d0(this.a).Z()) {
                this.K = false;
            }
            if (!this.K) {
                oecVar.G();
                return;
            }
            mf9 adapter2 = fecVar.getAdapter();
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
                gec gecVar = this.r;
                View m = gecVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = gecVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int x0 = nwb.x0(null, nwb.Di, false);
                    Paint paint = this.S;
                    paint.setColor(x0);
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
        oec oecVar = this.s;
        oecVar.G();
        TLRPC.StickerSetCovered stickerSetCovered = this.P;
        if (stickerSetCovered == null || (num = (Integer) oecVar.h.get(stickerSetCovered)) == null) {
            return;
        }
        this.r.g1(num.intValue(), bm.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = bm.M(58.0f) + i;
        fec fecVar = this.n;
        if (fecVar.getPaddingTop() != M) {
            this.I = true;
            fecVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(yf9 yf9Var) {
        this.E = yf9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
