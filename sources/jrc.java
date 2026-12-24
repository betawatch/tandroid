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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jrc extends FrameLayout implements f38 {
    public lp9 H;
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
    public final TLRPC.StickerSetCovered S;
    public final h8c T;
    public float U;
    public final Paint V;
    public final int a;
    public final grc b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final yqc h;
    public final zqc n;
    public final arc r;
    public final irc s;
    public final pob w;
    public final FrameLayout x;
    public e y;

    public jrc(Context context, final grc grcVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, h8c h8cVar) {
        super(context);
        int i = hwc.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = grcVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = stickerSetCovered;
        this.T = h8cVar;
        irc ircVar = new irc(this, context);
        this.s = ircVar;
        this.w = new pob(context, new xqc(this, grcVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, h8cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        n9c.h(l8c.b5, h8cVar, frameLayout);
        yqc yqcVar = new yqc(this, context, h8cVar);
        this.h = yqcVar;
        yqcVar.setHint(xo6.M0(2131745264, null));
        frameLayout.addView(yqcVar, mgf.e(-1, -1, 48));
        zqc zqcVar = new zqc(this, context, grcVar);
        this.n = zqcVar;
        final ng9 ng9Var = new ng9(this, (byte) 29);
        zqcVar.setOnTouchListener(new View.OnTouchListener() { // from class: wqc
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                ng9 ng9Var2 = ng9Var;
                return grcVar.e(jrc.this.n, ng9Var2, motionEvent);
            }
        });
        zqcVar.setOverScrollMode(2);
        zqcVar.setClipToPadding(false);
        zqcVar.setItemAnimator(null);
        zqcVar.setLayoutAnimation(null);
        arc arcVar = new arc(this, cn.M(58.0f), zqcVar);
        this.r = arcVar;
        zqcVar.setLayoutManager(arcVar);
        arcVar.O = new brc(this);
        zqcVar.setOnScrollListener(new crc(this));
        zqcVar.setAdapter(ircVar);
        zqcVar.setOnItemClickListener(ng9Var);
        addView(zqcVar, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        n9c.h(l8c.P5, h8cVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1());
        layoutParams.topMargin = cn.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, mgf.e(-1, 58, 51));
        d();
        j38 f = j38.f(i);
        f.b(this, j38.z0);
        f.b(this, j38.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.K != z) {
            this.K = z;
            j19.t(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        ofFloat.addUpdateListener(new frc(this, contentTopOffset));
        this.P.addListener(new qib(this, (byte) 21));
        this.P.setDuration(250L);
        this.P.setInterpolator(kb.w);
        this.P.start();
    }

    public final void b(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet) {
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
        if (inputStickerSet2 != null) {
            grc grcVar = this.b;
            grcVar.getClass();
            iob iobVar = new iob(getContext(), this.y, inputStickerSet2, null, grcVar instanceof l74 ? new drc(this) : null, this.T);
            iobVar.c2 = false;
            iobVar.V1 = new erc(this, inputStickerSet2);
            this.y.showDialog(iobVar);
        }
    }

    public final boolean c() {
        zqc zqcVar = this.n;
        int childCount = zqcVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = zqcVar.getPaddingTop();
            this.I = paddingTop;
            zqcVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.I);
            view.setTranslationY(this.I);
            setShadowVisible(false);
            return true;
        }
        View childAt = zqcVar.getChildAt(0);
        for (int i = 1; i < zqcVar.getChildCount(); i++) {
            View childAt2 = zqcVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        eo9 eo9Var = (eo9) zqcVar.J(childAt);
        int top = childAt.getTop() - cn.M(58.0f);
        int i2 = (top <= 0 || eo9Var == null || eo9Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.I == i2) {
            return false;
        }
        this.I = i2;
        zqcVar.setTopGlowOffset(cn.M(58.0f) + i2);
        frameLayout.setTranslationY(this.I);
        view.setTranslationY(this.I);
        return true;
    }

    public final void d() {
        zqc zqcVar = this.n;
        zo9 adapter = zqcVar.getAdapter();
        irc ircVar = this.s;
        if (adapter == ircVar) {
            ircVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = zqcVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zqcVar.getChildAt(i);
            if (childAt instanceof knb) {
                knb knbVar = (knb) childAt;
                knbVar.d();
                knbVar.e();
            }
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.z0;
        zqc zqcVar = this.n;
        irc ircVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.N) {
                    ircVar.G();
                    return;
                }
                zo9 adapter = zqcVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == j38.B0) {
            if (this.O != x57.e0(this.a).a0()) {
                this.N = false;
            }
            if (!this.N) {
                ircVar.G();
                return;
            }
            zo9 adapter2 = zqcVar.getAdapter();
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
        float f = this.U;
        if (f != 0.0f && (stickerSetCovered = this.S) != null) {
            float f2 = f - 0.0053333333f;
            this.U = f2;
            if (f2 < 0.0f) {
                this.U = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.s.h.get(stickerSetCovered);
            if (num != null) {
                int intValue = num.intValue();
                arc arcVar = this.r;
                View m = arcVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = arcVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = l8c.v0(null, l8c.xi, false);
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
        irc ircVar = this.s;
        ircVar.G();
        TLRPC.StickerSetCovered stickerSetCovered = this.S;
        if (stickerSetCovered == null || (num = (Integer) ircVar.h.get(stickerSetCovered)) == null) {
            return;
        }
        this.r.g1(num.intValue(), cn.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = cn.M(58.0f) + i;
        zqc zqcVar = this.n;
        if (zqcVar.getPaddingTop() != M) {
            this.L = true;
            zqcVar.setPadding(0, M, 0, 0);
            this.L = false;
        }
    }

    public void setOnScrollListener(lp9 lp9Var) {
        this.H = lp9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
