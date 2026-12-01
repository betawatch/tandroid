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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ibc extends FrameLayout implements kr7 {
    public pc9 E;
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
    public final atb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final fbc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final xac h;
    public final yac n;
    public final zac r;
    public final hbc s;
    public final bab w;
    public final FrameLayout x;
    public e y;

    public ibc(Context context, final fbc fbcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, atb atbVar) {
        super(context);
        int i = dgc.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = fbcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = atbVar;
        hbc hbcVar = new hbc(this, context);
        this.s = hbcVar;
        this.w = new bab(context, new wac(this, fbcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, atbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        cub.h(etb.h5, atbVar, frameLayout);
        xac xacVar = new xac(this, context, atbVar);
        this.h = xacVar;
        xacVar.setHint(ue6.M0(2131745423, null));
        frameLayout.addView(xacVar, vxe.e(-1, -1, 48));
        yac yacVar = new yac(this, context, fbcVar);
        this.n = yacVar;
        final l89 l89Var = new l89(this, (byte) 27);
        yacVar.setOnTouchListener(new View.OnTouchListener() { // from class: vac
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                l89 l89Var2 = l89Var;
                return fbcVar.e(ibc.this.n, l89Var2, motionEvent);
            }
        });
        yacVar.setOverScrollMode(2);
        yacVar.setClipToPadding(false);
        yacVar.setItemAnimator(null);
        yacVar.setLayoutAnimation(null);
        zac zacVar = new zac(this, gl.M(58.0f), yacVar);
        this.r = zacVar;
        yacVar.setLayoutManager(zacVar);
        zacVar.O = new abc(this);
        yacVar.setOnScrollListener(new bbc(this));
        yacVar.setAdapter(hbcVar);
        yacVar.setOnItemClickListener(l89Var);
        addView(yacVar, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        cub.h(etb.V5, atbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1());
        layoutParams.topMargin = gl.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, vxe.e(-1, 58, 51));
        d();
        or7 f = or7.f(i);
        f.b(this, or7.x0);
        f.b(this, or7.z0);
    }

    private void setShadowVisible(boolean z) {
        if (this.H != z) {
            this.H = z;
            zo8.s(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        ofFloat.addUpdateListener(new ebc(this, contentTopOffset));
        this.M.addListener(new reb(this, (byte) 11));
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
            fbc fbcVar = this.b;
            fbcVar.getClass();
            u9b u9bVar = new u9b(getContext(), this.y, inputStickerSet2, null, fbcVar instanceof r14 ? new cbc(this) : null, this.Q);
            u9bVar.Z1 = false;
            u9bVar.S1 = new dbc(this, inputStickerSet2);
            this.y.showDialog(u9bVar);
        }
    }

    public final boolean c() {
        yac yacVar = this.n;
        int childCount = yacVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = yacVar.getPaddingTop();
            this.F = paddingTop;
            yacVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = yacVar.getChildAt(0);
        for (int i = 1; i < yacVar.getChildCount(); i++) {
            View childAt2 = yacVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        eb9 eb9Var = (eb9) yacVar.H(childAt);
        int top = childAt.getTop() - gl.M(58.0f);
        int i2 = (top <= 0 || eb9Var == null || eb9Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.F == i2) {
            return false;
        }
        this.F = i2;
        yacVar.setTopGlowOffset(gl.M(58.0f) + i2);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        yac yacVar = this.n;
        cc9 adapter = yacVar.getAdapter();
        hbc hbcVar = this.s;
        if (adapter == hbcVar) {
            hbcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = yacVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yacVar.getChildAt(i);
            if (childAt instanceof v8b) {
                v8b v8bVar = (v8b) childAt;
                v8bVar.d();
                v8bVar.e();
            }
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.x0;
        yac yacVar = this.n;
        hbc hbcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.K) {
                    hbcVar.G();
                    return;
                }
                cc9 adapter = yacVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == or7.z0) {
            if (this.L != nv6.d0(this.a).Z()) {
                this.K = false;
            }
            if (!this.K) {
                hbcVar.G();
                return;
            }
            cc9 adapter2 = yacVar.getAdapter();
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
                zac zacVar = this.r;
                View m = zacVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = zacVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int w0 = etb.w0(null, etb.Fi, false);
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
        hbc hbcVar = this.s;
        hbcVar.G();
        TLRPC.StickerSetCovered stickerSetCovered = this.P;
        if (stickerSetCovered == null || (num = (Integer) hbcVar.h.get(stickerSetCovered)) == null) {
            return;
        }
        this.r.g1(num.intValue(), gl.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = gl.M(58.0f) + i;
        yac yacVar = this.n;
        if (yacVar.getPaddingTop() != M) {
            this.I = true;
            yacVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(pc9 pc9Var) {
        this.E = pc9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
