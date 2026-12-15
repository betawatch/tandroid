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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class u14 extends ViewGroup implements vxb {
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
    public final /* synthetic */ x14 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final mf0 d;
    public final db9 e;
    public final wt8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public c44 w;
    public qm x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u14(x14 x14Var, Context context, int i) {
        super(context);
        this.O = x14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(cyb.K(x14Var.k(), 0, 0));
        db9 db9Var = new db9(i, bm.M(24.0f), bm.M(24.0f), false, null);
        this.e = db9Var;
        db9Var.setBounds(bm.M(3.0f), bm.M(3.0f), bm.M(27.0f), bm.M(27.0f));
        db9Var.N(this);
        db9Var.F(true);
        db9Var.start();
        d();
    }

    private void setColor(int i) {
        x14 x14Var = this.O;
        int i2 = x14Var.T;
        if (i2 == 5 || i2 == 7) {
            i = x14Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        mf0 mf0Var = this.d;
        if (mf0Var != null && !this.c) {
            mf0Var.setColorFilter(porterDuffColorFilter);
            mf0Var.invalidate();
        }
        db9 db9Var = this.e;
        if (db9Var != null) {
            db9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        wt8 wt8Var = this.f;
        if (wt8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            wt8Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        wt8Var.setImageDrawable(mutate);
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.yf));
        hashSet.add(Integer.valueOf(cyb.Af));
        hashSet.add(Integer.valueOf(cyb.Fl));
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
        st5 st5Var;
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
                int i = dlc.t0;
                x14 x14Var = this.O;
                if (document != null) {
                    m = qm.l(i, x14Var.S, document);
                    this.x = m;
                } else {
                    m = qm.m(i, this.r.longValue(), null, x14Var.S);
                    this.x = m;
                }
                m.b(mf0Var);
                mf0Var.setImageDrawable(this.x);
            }
            mf0Var.c();
            c44 c44Var = this.w;
            if (c44Var != null) {
                TLRPC.StickerSet stickerSet = c44Var.b;
                if (stickerSet == null || (x = wf4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    st5Var = null;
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
                    st5Var = st5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(st5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    py6.d0(dlc.t0).n0(this.w.d, false);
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
        x14 x14Var = this.O;
        int k = x14Var.k();
        yxb yxbVar = x14Var.s;
        cyb.F1(background, k, false);
        if (x14Var.P) {
            setColor(hp2.o(cyb.u0(cyb.Fl, yxbVar), (int) (bm.U1(0.4f, 0.8f, this.H) * 255.0f)));
        } else {
            setColor(hp2.f(this.H, cyb.u0(cyb.yf, yxbVar), cyb.u0(cyb.Af, yxbVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        db9 db9Var = this.e;
        if (db9Var == null || !this.E) {
            return;
        }
        db9Var.draw(canvas);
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
        wt8 wt8Var = this.f;
        wt8Var.setScaleX(f);
        wt8Var.setScaleY(this.G);
        wt8Var.setAlpha(this.G);
        wt8Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        wt8 wt8Var = this.f;
        if (wt8Var == null || wt8Var.h || !(getDrawable() instanceof qm)) {
            return;
        }
        if (((qm) getDrawable()).c()) {
            wt8Var.setImageReceiver(null);
            wt8Var.setColor(this.O.Q);
            return;
        }
        hm hmVar = ((qm) getDrawable()).k;
        if (hmVar != null) {
            wt8Var.setImageReceiver(hmVar);
            wt8Var.invalidate();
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
            this.J.setDuration(ap5.d() ? 0L : 350L);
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
        if (ap5.b(this)) {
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
            c44 c44Var = this.w;
            if (c44Var == null || (stickerSet = c44Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = ab7.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = qm.e(dlc.t0, l.longValue())) != null) {
                        contentDescription = ab7.V(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = hi6.M0(2131750790, null);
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
        wt8 wt8Var = this.f;
        if (wt8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            wt8Var.layout(i7 - wt8Var.getMeasuredWidth(), i8 - wt8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(30.0f), bm.M(30.0f));
        mf0 mf0Var = this.d;
        if (mf0Var != null) {
            mf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
        }
        wt8 wt8Var = this.f;
        if (wt8Var != null) {
            wt8Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), TLObject.FLAG_30));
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

    public void setStickerThumb(c44 c44Var) {
        if (c44Var != null && c44Var.b == null) {
            c44Var = null;
        }
        c44 c44Var2 = this.w;
        if (c44Var2 == null || c44Var == null || c44Var2.b.id != c44Var.b.id) {
            qm qmVar = this.x;
            mf0 mf0Var = this.d;
            if (qmVar != null && this.s == null && this.r == null) {
                qmVar.o(mf0Var);
                this.x = null;
            }
            mf0Var.c();
            this.w = c44Var;
            c();
        }
    }

    @Override // vxb
    public final void updateColors() {
        x14 x14Var = this.O;
        try {
            int u0 = cyb.u0(cyb.yf, x14Var.s);
            int u02 = cyb.u0(cyb.Af, x14Var.s);
            int k = x14Var.k();
            if (u0 == this.K && u02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = u0;
            this.L = u02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ap5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u14(x14 x14Var, Context context, int i, boolean z) {
        super(context);
        this.O = x14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(cyb.V(x14Var.k(), 8, 8));
        }
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.x = false;
        mf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(mf0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u14(x14 x14Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = x14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        r14 r14Var = new r14(this, context);
        this.d = r14Var;
        r14Var.x = false;
        this.s = document;
        this.c = true;
        r14Var.setColorFilter(x14Var.getEmojiColorFilter());
        addView(r14Var);
        int i = wt8.M;
        s14 s14Var = new s14(1, x14Var.s, context);
        this.f = s14Var;
        s14Var.setAlpha(0.0f);
        s14Var.setScaleX(0.0f);
        s14Var.setScaleY(0.0f);
        f();
        addView(s14Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u14(x14 x14Var, Context context, long j) {
        super(context);
        this.O = x14Var;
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
        vc0Var.setColorFilter(x14Var.getEmojiColorFilter());
        addView(vc0Var);
        int i = wt8.M;
        t14 t14Var = new t14(1, x14Var.s, context);
        this.f = t14Var;
        t14Var.setAlpha(0.0f);
        t14Var.setScaleX(0.0f);
        t14Var.setScaleY(0.0f);
        f();
        addView(t14Var);
        d();
    }
}
