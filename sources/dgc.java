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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dgc extends FrameLayout implements kv7 {
    public rg9 E;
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
    public final rxb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final agc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final sfc h;
    public final tfc n;
    public final ufc r;
    public final cgc s;
    public final teb w;
    public final FrameLayout x;
    public e y;

    public dgc(Context context, final agc agcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, rxb rxbVar) {
        super(context);
        int i = wkc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = agcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = rxbVar;
        cgc cgcVar = new cgc(this, context);
        this.s = cgcVar;
        this.w = new teb(context, new rfc(this, agcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, rxbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        xyb.h(vxb.b5, rxbVar, frameLayout);
        sfc sfcVar = new sfc(this, context, rxbVar);
        this.h = sfcVar;
        sfcVar.setHint(fi6.M0(2131745345, null));
        frameLayout.addView(sfcVar, x2f.e(-1, -1, 48));
        tfc tfcVar = new tfc(this, context, agcVar);
        this.n = tfcVar;
        final dc9 dc9Var = new dc9(this, (byte) 28);
        tfcVar.setOnTouchListener(new View.OnTouchListener() { // from class: qfc
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                dc9 dc9Var2 = dc9Var;
                return agcVar.e(dgc.this.n, dc9Var2, motionEvent);
            }
        });
        tfcVar.setOverScrollMode(2);
        tfcVar.setClipToPadding(false);
        tfcVar.setItemAnimator(null);
        tfcVar.setLayoutAnimation(null);
        ufc ufcVar = new ufc(this, bm.M(58.0f), tfcVar);
        this.r = ufcVar;
        tfcVar.setLayoutManager(ufcVar);
        ufcVar.O = new vfc(this);
        tfcVar.setOnScrollListener(new wfc(this));
        tfcVar.setAdapter(cgcVar);
        tfcVar.setOnItemClickListener(dc9Var);
        addView(tfcVar, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        xyb.h(vxb.P5, rxbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1());
        layoutParams.topMargin = bm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, x2f.e(-1, 58, 51));
        d();
        ov7 f = ov7.f(i);
        f.b(this, ov7.z0);
        f.b(this, ov7.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.H != z) {
            this.H = z;
            zs8.t(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        ofFloat.addUpdateListener(new zfc(this, contentTopOffset));
        this.M.addListener(new ecb(this, (byte) 19));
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
            agc agcVar = this.b;
            agcVar.getClass();
            meb mebVar = new meb(getContext(), this.y, inputStickerSet2, null, agcVar instanceof h34 ? new xfc(this) : null, this.Q);
            mebVar.Z1 = false;
            mebVar.S1 = new yfc(this, inputStickerSet2);
            this.y.showDialog(mebVar);
        }
    }

    public final boolean c() {
        tfc tfcVar = this.n;
        int childCount = tfcVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = tfcVar.getPaddingTop();
            this.F = paddingTop;
            tfcVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = tfcVar.getChildAt(0);
        for (int i = 1; i < tfcVar.getChildCount(); i++) {
            View childAt2 = tfcVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        kf9 kf9Var = (kf9) tfcVar.I(childAt);
        int top = childAt.getTop() - bm.M(58.0f);
        int i2 = (top <= 0 || kf9Var == null || kf9Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.F == i2) {
            return false;
        }
        this.F = i2;
        tfcVar.setTopGlowOffset(bm.M(58.0f) + i2);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        tfc tfcVar = this.n;
        fg9 adapter = tfcVar.getAdapter();
        cgc cgcVar = this.s;
        if (adapter == cgcVar) {
            cgcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = tfcVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = tfcVar.getChildAt(i);
            if (childAt instanceof odb) {
                odb odbVar = (odb) childAt;
                odbVar.d();
                odbVar.e();
            }
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.z0;
        tfc tfcVar = this.n;
        cgc cgcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.K) {
                    cgcVar.G();
                    return;
                }
                fg9 adapter = tfcVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ov7.B0) {
            if (this.L != my6.d0(this.a).Z()) {
                this.K = false;
            }
            if (!this.K) {
                cgcVar.G();
                return;
            }
            fg9 adapter2 = tfcVar.getAdapter();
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
                ufc ufcVar = this.r;
                View m = ufcVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = ufcVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = vxb.v0(null, vxb.xi, false);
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
        cgc cgcVar = this.s;
        cgcVar.G();
        TLRPC.StickerSetCovered stickerSetCovered = this.P;
        if (stickerSetCovered == null || (num = (Integer) cgcVar.h.get(stickerSetCovered)) == null) {
            return;
        }
        this.r.g1(num.intValue(), bm.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = bm.M(58.0f) + i;
        tfc tfcVar = this.n;
        if (tfcVar.getPaddingTop() != M) {
            this.I = true;
            tfcVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(rg9 rg9Var) {
        this.E = rg9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
