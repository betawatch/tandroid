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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qdc extends FrameLayout implements nt7 {
    public ke9 E;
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
    public final hvb Q;
    public float R;
    public final Paint S;
    public final int a;
    public final ndc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final fdc h;
    public final gdc n;
    public final hdc r;
    public final pdc s;
    public final gcb w;
    public final FrameLayout x;
    public e y;

    public qdc(Context context, final ndc ndcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, hvb hvbVar) {
        super(context);
        int i = nic.t0;
        this.a = i;
        this.R = 1.0f;
        this.S = new Paint();
        this.b = ndcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.P = stickerSetCovered;
        this.Q = hvbVar;
        pdc pdcVar = new pdc(this, context);
        this.s = pdcVar;
        this.w = new gcb(context, new edc(this, ndcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, hvbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        jwb.h(lvb.h5, hvbVar, frameLayout);
        fdc fdcVar = new fdc(this, context, hvbVar);
        this.h = fdcVar;
        fdcVar.setHint(ag6.M0(2131745377, null));
        frameLayout.addView(fdcVar, j0f.e(-1, -1, 48));
        gdc gdcVar = new gdc(this, context, ndcVar);
        this.n = gdcVar;
        final la9 la9Var = new la9(this, (byte) 27);
        gdcVar.setOnTouchListener(new View.OnTouchListener() { // from class: ddc
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                la9 la9Var2 = la9Var;
                return ndcVar.e(qdc.this.n, la9Var2, motionEvent);
            }
        });
        gdcVar.setOverScrollMode(2);
        gdcVar.setClipToPadding(false);
        gdcVar.setItemAnimator(null);
        gdcVar.setLayoutAnimation(null);
        hdc hdcVar = new hdc(this, pl.M(58.0f), gdcVar);
        this.r = hdcVar;
        gdcVar.setLayoutManager(hdcVar);
        hdcVar.O = new idc(this);
        gdcVar.setOnScrollListener(new jdc(this));
        gdcVar.setAdapter(pdcVar);
        gdcVar.setOnItemClickListener(la9Var);
        addView(gdcVar, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        jwb.h(lvb.V5, hvbVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pl.g1());
        layoutParams.topMargin = pl.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, j0f.e(-1, 58, 51));
        d();
        rt7 f = rt7.f(i);
        f.b(this, rt7.z0);
        f.b(this, rt7.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.H != z) {
            this.H = z;
            xq8.s(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        ofFloat.addUpdateListener(new mdc(this, contentTopOffset));
        this.M.addListener(new kcb(this, (byte) 15));
        this.M.setDuration(250L);
        this.M.setInterpolator(hb.w);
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
            ndc ndcVar = this.b;
            ndcVar.getClass();
            zbb zbbVar = new zbb(getContext(), this.y, inputStickerSet2, null, ndcVar instanceof n24 ? new kdc(this) : null, this.Q);
            zbbVar.Z1 = false;
            zbbVar.S1 = new ldc(this, inputStickerSet2);
            this.y.showDialog(zbbVar);
        }
    }

    public final boolean c() {
        gdc gdcVar = this.n;
        int childCount = gdcVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = gdcVar.getPaddingTop();
            this.F = paddingTop;
            gdcVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.F);
            view.setTranslationY(this.F);
            setShadowVisible(false);
            return true;
        }
        View childAt = gdcVar.getChildAt(0);
        for (int i = 1; i < gdcVar.getChildCount(); i++) {
            View childAt2 = gdcVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        dd9 dd9Var = (dd9) gdcVar.H(childAt);
        int top = childAt.getTop() - pl.M(58.0f);
        int i2 = (top <= 0 || dd9Var == null || dd9Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.F == i2) {
            return false;
        }
        this.F = i2;
        gdcVar.setTopGlowOffset(pl.M(58.0f) + i2);
        frameLayout.setTranslationY(this.F);
        view.setTranslationY(this.F);
        return true;
    }

    public final void d() {
        gdc gdcVar = this.n;
        yd9 adapter = gdcVar.getAdapter();
        pdc pdcVar = this.s;
        if (adapter == pdcVar) {
            pdcVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = gdcVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gdcVar.getChildAt(i);
            if (childAt instanceof bbb) {
                bbb bbbVar = (bbb) childAt;
                bbbVar.d();
                bbbVar.e();
            }
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.z0;
        gdc gdcVar = this.n;
        pdc pdcVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.K) {
                    pdcVar.G();
                    return;
                }
                yd9 adapter = gdcVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.B0) {
            if (this.L != sw6.d0(this.a).Z()) {
                this.K = false;
            }
            if (!this.K) {
                pdcVar.G();
                return;
            }
            yd9 adapter2 = gdcVar.getAdapter();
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
                hdc hdcVar = this.r;
                View m = hdcVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = hdcVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int w0 = lvb.w0(null, lvb.Fi, false);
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
        pdc pdcVar = this.s;
        pdcVar.G();
        TLRPC.StickerSetCovered stickerSetCovered = this.P;
        if (stickerSetCovered == null || (num = (Integer) pdcVar.h.get(stickerSetCovered)) == null) {
            return;
        }
        this.r.g1(num.intValue(), pl.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = pl.M(58.0f) + i;
        gdc gdcVar = this.n;
        if (gdcVar.getPaddingTop() != M) {
            this.I = true;
            gdcVar.setPadding(0, M, 0, 0);
            this.I = false;
        }
    }

    public void setOnScrollListener(ke9 ke9Var) {
        this.E = ke9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
