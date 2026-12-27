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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b9e extends FrameLayout implements m28 {
    public go9 H;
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
    public final bqd T;
    public float U;
    public final Paint V;
    public final int a;
    public final y8e b;
    public final TLRPC.StickerSetCovered[] c;
    public final LongSparseArray d;
    public final LongSparseArray e;
    public final View f;
    public final q8e h;
    public final r8e n;
    public final s8e r;
    public final a9e s;
    public final jnb w;
    public final FrameLayout x;
    public e y;

    public b9e(Context context, final y8e y8eVar, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, bqd bqdVar) {
        super(context);
        int i = aee.w0;
        this.a = i;
        this.U = 1.0f;
        this.V = new Paint();
        this.b = y8eVar;
        this.c = stickerSetCoveredArr;
        this.d = longSparseArray;
        this.e = longSparseArray2;
        this.S = stickerSetCovered;
        this.T = bqdVar;
        a9e a9eVar = new a9e(this, context);
        this.s = a9eVar;
        this.w = new jnb(context, new p8e(this, y8eVar), stickerSetCoveredArr, longSparseArray, longSparseArray2, bqdVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        hrd.h(fqd.b5, bqdVar, frameLayout);
        q8e q8eVar = new q8e(this, context, bqdVar);
        this.h = q8eVar;
        q8eVar.setHint(oo6.M0(2131745267, null));
        frameLayout.addView(q8eVar, hyg.e(-1, -1, 48));
        r8e r8eVar = new r8e(this, context, y8eVar);
        this.n = r8eVar;
        final if9 if9Var = new if9(this, (byte) 29);
        r8eVar.setOnTouchListener(new View.OnTouchListener() { // from class: o8e
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if9 if9Var2 = if9Var;
                return y8eVar.e(b9e.this.n, if9Var2, motionEvent);
            }
        });
        r8eVar.setOverScrollMode(2);
        r8eVar.setClipToPadding(false);
        r8eVar.setItemAnimator(null);
        r8eVar.setLayoutAnimation(null);
        s8e s8eVar = new s8e(this, an.M(58.0f), r8eVar);
        this.r = s8eVar;
        r8eVar.setLayoutManager(s8eVar);
        s8eVar.O = new t8e(this);
        r8eVar.setOnScrollListener(new u8e(this));
        r8eVar.setAdapter(a9eVar);
        r8eVar.setOnItemClickListener(if9Var);
        addView(r8eVar, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        hrd.h(fqd.P5, bqdVar, view);
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1());
        layoutParams.topMargin = an.M(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, hyg.e(-1, 58, 51));
        d();
        q28 f = q28.f(i);
        f.b(this, q28.z0);
        f.b(this, q28.B0);
    }

    private void setShadowVisible(boolean z) {
        if (this.K != z) {
            this.K = z;
            g09.t(this.f.animate(), z ? 1.0f : 0.0f, 200L);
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
        ofFloat.addUpdateListener(new x8e(this, contentTopOffset));
        this.P.addListener(new xbb(this, (byte) 22));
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
            y8e y8eVar = this.b;
            y8eVar.getClass();
            cnb cnbVar = new cnb(getContext(), this.y, inputStickerSet2, null, y8eVar instanceof e74 ? new v8e(this) : null, this.T);
            cnbVar.c2 = false;
            cnbVar.V1 = new w8e(this, inputStickerSet2);
            this.y.showDialog(cnbVar);
        }
    }

    public final boolean c() {
        r8e r8eVar = this.n;
        int childCount = r8eVar.getChildCount();
        View view = this.f;
        FrameLayout frameLayout = this.x;
        if (childCount <= 0) {
            int paddingTop = r8eVar.getPaddingTop();
            this.I = paddingTop;
            r8eVar.setTopGlowOffset(paddingTop);
            frameLayout.setTranslationY(this.I);
            view.setTranslationY(this.I);
            setShadowVisible(false);
            return true;
        }
        View childAt = r8eVar.getChildAt(0);
        for (int i = 1; i < r8eVar.getChildCount(); i++) {
            View childAt2 = r8eVar.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        zm9 zm9Var = (zm9) r8eVar.J(childAt);
        int top = childAt.getTop() - an.M(58.0f);
        int i2 = (top <= 0 || zm9Var == null || zm9Var.b() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.I == i2) {
            return false;
        }
        this.I = i2;
        r8eVar.setTopGlowOffset(an.M(58.0f) + i2);
        frameLayout.setTranslationY(this.I);
        view.setTranslationY(this.I);
        return true;
    }

    public final void d() {
        r8e r8eVar = this.n;
        un9 adapter = r8eVar.getAdapter();
        a9e a9eVar = this.s;
        if (adapter == a9eVar) {
            a9eVar.getClass();
            return;
        }
        this.w.getClass();
        int childCount = r8eVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = r8eVar.getChildAt(i);
            if (childAt instanceof emb) {
                emb embVar = (emb) childAt;
                embVar.d();
                embVar.e();
            }
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.z0;
        r8e r8eVar = this.n;
        a9e a9eVar = this.s;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (!this.N) {
                    a9eVar.G();
                    return;
                }
                un9 adapter = r8eVar.getAdapter();
                if (adapter != null) {
                    adapter.n(0, adapter.b(), 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.B0) {
            if (this.O != c57.e0(this.a).a0()) {
                this.N = false;
            }
            if (!this.N) {
                a9eVar.G();
                return;
            }
            un9 adapter2 = r8eVar.getAdapter();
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
                s8e s8eVar = this.r;
                View m = s8eVar.m(intValue);
                if (m != null) {
                    i = (int) m.getY();
                    i2 = m.getMeasuredHeight() + ((int) m.getY());
                } else {
                    i = -1;
                    i2 = -1;
                }
                View m2 = s8eVar.m(num.intValue() + 1);
                if (m2 != null) {
                    if (m == null) {
                        i = (int) m2.getY();
                    }
                    i2 = m2.getMeasuredHeight() + ((int) m2.getY());
                }
                if (m != null || m2 != null) {
                    int v0 = fqd.v0(null, fqd.xi, false);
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
        a9e a9eVar = this.s;
        a9eVar.G();
        TLRPC.StickerSetCovered stickerSetCovered = this.S;
        if (stickerSetCovered == null || (num = (Integer) a9eVar.h.get(stickerSetCovered)) == null) {
            return;
        }
        this.r.g1(num.intValue(), an.M(58.0f) + (-this.n.getPaddingTop()));
    }

    public void setContentViewPaddingTop(int i) {
        int M = an.M(58.0f) + i;
        r8e r8eVar = this.n;
        if (r8eVar.getPaddingTop() != M) {
            this.L = true;
            r8eVar.setPadding(0, M, 0, 0);
            this.L = false;
        }
    }

    public void setOnScrollListener(go9 go9Var) {
        this.H = go9Var;
    }

    public void setParentFragment(e eVar) {
        this.y = eVar;
    }
}
