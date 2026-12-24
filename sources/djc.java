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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class djc extends FrameLayout implements tw7 {
    public si9 E;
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
    public final k0c Q;
    public float R;
    public final Paint S;
    public final int a;
    public final ajc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final sic h;
    public final tic n;
    public final uic r;
    public final cjc s;
    public final ugb w;
    public final FrameLayout x;
    public e y;

    public djc(Context context, final ajc ajcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, k0c k0cVar) {
        super(context);
        int i = znc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = ajcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = k0cVar;
        cjc cjcVar = new cjc(this, context);
        this.s = cjcVar;
        this.w = new ugb(context, new ric(this, ajcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, k0cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        r1c.h(p0c.b5, k0cVar, frameLayout);
        sic sicVar = new sic(this, context, k0cVar);
        this.h = sicVar;
        sicVar.setHint(wi6.M0(2131745295, null));
        frameLayout.addView(sicVar, o6f.e(-1, -1, 48));
        tic ticVar = new tic(this, context, ajcVar);
        this.n = ticVar;
        final fe9 fe9Var = new fe9(this, (byte) 28);
        ticVar.setOnTouchListener(new View.OnTouchListener() { // from class: qic
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                fe9 fe9Var2 = fe9Var;
                return ajcVar.e(djc.this.n, fe9Var2, motionEvent);
            }
        });
        ticVar.setOverScrollMode(2);
        ticVar.setClipToPadding(false);
        ticVar.setItemAnimator(null);
        ticVar.setLayoutAnimation(null);
        uic uicVar = new uic(this, bm.M(58.0f), ticVar);
        this.r = uicVar;
        ticVar.setLayoutManager(uicVar);
        uicVar.O = new vic(this);
        ticVar.setOnScrollListener(new wic(this));
        ticVar.setAdapter(cjcVar);
        ticVar.setOnItemClickListener(fe9Var);
        addView(ticVar, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        r1c.h(p0c.P5, k0cVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.i1());
        layoutParams.topMargin = bm.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, o6f.e(-1, 58, 51));
        d();
        xw7 f = xw7.f(i);
        f.b(this, xw7.z0);
        f.b(this, xw7.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.H != z) {
            this.H = z;
            vu8.t(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        ofFloat.addUpdateListener(new zic(this, contentTopOffset));
        this.M.addListener(new eeb(this, (byte) 19));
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
            ajc ajcVar = this.b;
            ajcVar.getClass();
            ngb ngbVar = new ngb(getContext(), this.y, inputStickerSet2, null, ajcVar instanceof j34 ? new xic(this) : null, this.Q);
            ngbVar.Z1 = false;
            ngbVar.S1 = new yic(this, inputStickerSet2);
            this.y.showDialog(ngbVar);
        }
    }

    public final boolean c() {
        tic ticVar = this.n;
        int childCount = ticVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = ticVar.getPaddingTop();
            this.F = paddingTop;
            ticVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = ticVar.getChildAt(0);
        for (int i = 1; i < ticVar.getChildCount(); i++) {
            View childAt2 = ticVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        lh9 lh9Var = (lh9) ticVar.J(childAt);
        int top = childAt.getTop() - bm.M(58.0f);
        int i2 = (top <= 0 || lh9Var == null || lh9Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.F == i2) {
            return false;
        }
        this.F = i2;
        ticVar.setTopGlowOffset(bm.M(58.0f) + i2);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        tic ticVar = this.n;
        gi9 adapter = ticVar.getAdapter();
        cjc cjcVar = this.s;
        if (adapter == cjcVar) {
            cjcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = ticVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ticVar.getChildAt(i);
            if (childAt instanceof pfb) {
                pfb pfbVar = (pfb) childAt;
                pfbVar.d();
                pfbVar.e();
            }
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.z0;
        tic ticVar = this.n;
        cjc cjcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.K) {
                    cjcVar.G();
                    return;
                }
                gi9 adapter = ticVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == xw7.B0) {
            if (this.L != uz6.e0(this.a).a0()) {
                this.K = false;
            }
            if (!this.K) {
                cjcVar.G();
                return;
            }
            gi9 adapter2 = ticVar.getAdapter();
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
                uic uicVar = this.r;
                View m = uicVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = uicVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = p0c.v0(null, p0c.xi, false);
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
        cjc cjcVar = this.s;
        cjcVar.G();
        TLRPC.StickerSetCovered stickerSetCovered = this.P;
        if (stickerSetCovered == null || (num = (Integer) cjcVar.h.get(stickerSetCovered)) == null) {
            return;
        }
        this.r.g1(num.intValue(), bm.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = bm.M(58.0f) + i;
        tic ticVar = this.n;
        if (ticVar.getPaddingTop() != M) {
            this.I = true;
            ticVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(si9 si9Var) {
        this.E = si9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
