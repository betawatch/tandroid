// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class s14 extends ViewGroup implements oxb {
    public boolean E;
    public Boolean F;
    public float G;
    public float H;
    public boolean I;
    public ValueAnimator J;
    public int K;
    public int L;
    public int M;
    public float N;
    public final /* synthetic */ v14 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final mf0 d;
    public final ab9 e;
    public final tt8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public a44 w;
    public qm x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s14(v14 v14Var, Context context, int i) {
        super(context);
        this.O = v14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(vxb.K(v14Var.k(), 0, 0));
        ab9 ab9Var = new ab9(i, bm.M(24.0f), bm.M(24.0f), false, null);
        this.e = ab9Var;
        ab9Var.setBounds(bm.M(3.0f), bm.M(3.0f), bm.M(27.0f), bm.M(27.0f));
        ab9Var.N(this);
        ab9Var.F(true);
        ab9Var.start();
        d();
    }

    private void setColor(int i) {
        v14 v14Var = this.O;
        int i2 = v14Var.T;
        if (i2 == 5 || i2 == 7) {
            i = v14Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        mf0 mf0Var = this.d;
        if (mf0Var != null && !this.c) {
            mf0Var.setColorFilter(porterDuffColorFilter);
            mf0Var.invalidate();
        }
        ab9 ab9Var = this.e;
        if (ab9Var != null) {
            ab9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        tt8 tt8Var = this.f;
        if (tt8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            tt8Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        tt8Var.setImageDrawable(mutate);
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.yf));
        hashSet.add(Integer.valueOf(vxb.Af));
        hashSet.add(Integer.valueOf(vxb.Fl));
    }

    public final void b() {
        hm hmVar;
        qm qmVar = this.x;
        if (qmVar == null || (hmVar = qmVar.k) == null) {
            return;
        }
        if (hmVar.y() != null) {
            hmVar.y().I(0);
            hmVar.y().stop();
        } else if (hmVar.m() != null) {
            hmVar.m().stop();
        }
    }

    public final void c() {
        qt5 qt5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        qm m;
        mf0 mf0Var = this.d;
        if (mf0Var == null) {
            return;
        }
        if (this.y && this.E) {
            qm qmVar = this.x;
            if (qmVar != null) {
                qmVar.o(mf0Var);
                this.x = null;
            } else if (this.s != null || this.r != null) {
                mf0Var.c();
                TLRPC.Document document = this.s;
                int i = wkc.t0;
                v14 v14Var = this.O;
                if (document != null) {
                    m = qm.l(i, v14Var.S, document);
                    this.x = m;
                } else {
                    m = qm.m(i, this.r.longValue(), null, v14Var.S);
                    this.x = m;
                }
                m.b(mf0Var);
                mf0Var.setImageDrawable(this.x);
            }
            mf0Var.c();
            a44 a44Var = this.w;
            if (a44Var != null) {
                TLRPC.StickerSet stickerSet = a44Var.b;
                if (stickerSet == null || (x = uf4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    qt5Var = null;
                } else {
                    if (stickerSet.access_hash != 0) {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetShortName.id = stickerSet.id;
                        tL_inputStickerSetShortName.access_hash = stickerSet.access_hash;
                    } else {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = stickerSet.short_name;
                    }
                    TLRPC.InputStickerSet inputStickerSet = tL_inputStickerSetShortName;
                    TLRPC.FileLocation fileLocation = x.location;
                    qt5Var = qt5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(qt5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    my6.d0(wkc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            qm qmVar2 = this.x;
            if (qmVar2 != null) {
                qmVar2.o(mf0Var);
                this.x = null;
            }
            mf0Var.c();
        }
        if (this.y && this.E) {
            mf0Var.onAttachedToWindow();
        } else {
            mf0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        v14 v14Var = this.O;
        int k = v14Var.k();
        rxb rxbVar = v14Var.s;
        vxb.F1(background, k, false);
        if (v14Var.P) {
            setColor(hp2.o(vxb.u0(vxb.Fl, rxbVar), (int) (bm.U1(0.4f, 0.8f, this.H) * 255.0f)));
        } else {
            setColor(hp2.f(this.H, vxb.u0(vxb.yf, rxbVar), vxb.u0(vxb.Af, rxbVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ab9 ab9Var = this.e;
        if (ab9Var == null || !this.E) {
            return;
        }
        ab9Var.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.E) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    public final void e(boolean z) {
        if (Math.abs(this.G - (z ? 1.0f : 0.0f)) < 0.01f) {
            return;
        }
        float f = z ? 1.0f : 0.0f;
        this.G = f;
        tt8 tt8Var = this.f;
        tt8Var.setScaleX(f);
        tt8Var.setScaleY(this.G);
        tt8Var.setAlpha(this.G);
        tt8Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        tt8 tt8Var = this.f;
        if (tt8Var == null || tt8Var.h || !(getDrawable() instanceof qm)) {
            return;
        }
        if (((qm) getDrawable()).c()) {
            tt8Var.setImageReceiver(null);
            tt8Var.setColor(this.O.Q);
            return;
        }
        hm hmVar = ((qm) getDrawable()).k;
        if (hmVar != null) {
            tt8Var.setImageReceiver(hmVar);
            tt8Var.invalidate();
        }
    }

    public final void g(boolean z, boolean z2) {
        mf0 mf0Var = this.d;
        if ((mf0Var == null || mf0Var.getImageReceiver().T != null || this.O.P) && this.I != z) {
            this.I = z;
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.J = null;
            }
            if (!z) {
                b();
            }
            if (!z2) {
                this.H = z ? 1.0f : 0.0f;
                d();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new h02(this, (byte) 24));
            this.J.addListener(new a8((byte) 29, (Object) this, z));
            this.J.setDuration(yo5.d() ? 0L : 350L);
            this.J.setInterpolator(f73.h);
            this.J.start();
        }
    }

    public Drawable getDrawable() {
        mf0 mf0Var = this.d;
        if (mf0Var != null) {
            return mf0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (yo5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.E) {
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        TLRPC.Document e;
        TLRPC.StickerSet stickerSet;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null) {
            a44 a44Var = this.w;
            if (a44Var == null || (stickerSet = a44Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = xa7.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = qm.e(wkc.t0, l.longValue())) != null) {
                        contentDescription = xa7.V(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = fi6.M0(2131750790, null);
            if (contentDescription == null) {
                contentDescription = M0;
            } else {
                contentDescription = ((Object) contentDescription) + ", " + M0;
            }
        }
        if (contentDescription != null) {
            accessibilityNodeInfo.setContentDescription(contentDescription);
        }
        accessibilityNodeInfo.setSelected(this.I);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mf0 mf0Var = this.d;
        if (mf0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            mf0Var.layout(i5 - (mf0Var.getMeasuredWidth() / 2), i6 - (mf0Var.getMeasuredHeight() / 2), (mf0Var.getMeasuredWidth() / 2) + i5, (mf0Var.getMeasuredHeight() / 2) + i6);
        }
        tt8 tt8Var = this.f;
        if (tt8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            tt8Var.layout(i7 - tt8Var.getMeasuredWidth(), i8 - tt8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(30.0f), bm.M(30.0f));
        mf0 mf0Var = this.d;
        if (mf0Var != null) {
            mf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
        }
        tt8 tt8Var = this.f;
        if (tt8Var != null) {
            tt8Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        hm hmVar;
        qm qmVar = this.x;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            if (hmVar.m() != null) {
                hmVar.m().y(0L, true, false);
            }
            hmVar.w0(false);
        }
        return super.performClick();
    }

    public void setAnimatedEmojiDocument(TLRPC.Document document) {
        TLRPC.Document document2 = this.s;
        if ((document2 != null || this.r != null) && document != null) {
            Long l = this.r;
            if ((l != null ? l.longValue() : document2.id) == document.id) {
                return;
            }
        }
        qm qmVar = this.x;
        mf0 mf0Var = this.d;
        if (qmVar != null) {
            qmVar.o(mf0Var);
            this.x = null;
        }
        mf0Var.c();
        this.s = document;
        this.r = null;
        c();
    }

    public void setAnimatedEmojiDocumentId(long j) {
        TLRPC.Document document = this.s;
        if ((document != null || this.r != null) && j != 0) {
            Long l = this.r;
            if ((l != null ? l.longValue() : document.id) == j) {
                return;
            }
        }
        qm qmVar = this.x;
        mf0 mf0Var = this.d;
        if (qmVar != null) {
            qmVar.o(mf0Var);
            this.x = null;
        }
        mf0Var.c();
        this.s = null;
        this.r = j != 0 ? Long.valueOf(j) : null;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(a44 a44Var) {
        if (a44Var != null && a44Var.b == null) {
            a44Var = null;
        }
        a44 a44Var2 = this.w;
        if (a44Var2 == null || a44Var == null || a44Var2.b.id != a44Var.b.id) {
            qm qmVar = this.x;
            mf0 mf0Var = this.d;
            if (qmVar != null && this.s == null && this.r == null) {
                qmVar.o(mf0Var);
                this.x = null;
            }
            mf0Var.c();
            this.w = a44Var;
            c();
        }
    }

    @Override // oxb
    public final void updateColors() {
        v14 v14Var = this.O;
        try {
            int u0 = vxb.u0(vxb.yf, v14Var.s);
            int u02 = vxb.u0(vxb.Af, v14Var.s);
            int k = v14Var.k();
            if (u0 == this.K && u02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = u0;
            this.L = u02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (yo5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s14(v14 v14Var, Context context, int i, boolean z) {
        super(context);
        this.O = v14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(vxb.V(v14Var.k(), 8, 8));
        }
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.x = false;
        mf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(mf0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s14(v14 v14Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = v14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        p14 p14Var = new p14(this, context);
        this.d = p14Var;
        p14Var.x = false;
        this.s = document;
        this.c = true;
        p14Var.setColorFilter(v14Var.getEmojiColorFilter());
        addView(p14Var);
        int i = tt8.M;
        q14 q14Var = new q14(1, v14Var.s, context);
        this.f = q14Var;
        q14Var.setAlpha(0.0f);
        q14Var.setScaleX(0.0f);
        q14Var.setScaleY(0.0f);
        f();
        addView(q14Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s14(v14 v14Var, Context context, long j) {
        super(context);
        this.O = v14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        vc0 vc0Var = new vc0((byte) 4, context, this);
        this.d = vc0Var;
        vc0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        vc0Var.setColorFilter(v14Var.getEmojiColorFilter());
        addView(vc0Var);
        int i = tt8.M;
        r14 r14Var = new r14(1, v14Var.s, context);
        this.f = r14Var;
        r14Var.setAlpha(0.0f);
        r14Var.setScaleX(0.0f);
        r14Var.setScaleY(0.0f);
        f();
        addView(r14Var);
        d();
    }
}
