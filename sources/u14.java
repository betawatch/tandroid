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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class u14 extends ViewGroup implements h0c {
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
    public final cd9 e;
    public final qv8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public b44 w;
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
        setBackground(p0c.L(x14Var.k(), 0, 0));
        cd9 cd9Var = new cd9(i, bm.M(24.0f), bm.M(24.0f), false, null);
        this.e = cd9Var;
        cd9Var.setBounds(bm.M(3.0f), bm.M(3.0f), bm.M(27.0f), bm.M(27.0f));
        cd9Var.N(this);
        cd9Var.F(true);
        cd9Var.start();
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
        cd9 cd9Var = this.e;
        if (cd9Var != null) {
            cd9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        qv8 qv8Var = this.f;
        if (qv8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            qv8Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        qv8Var.setImageDrawable(mutate);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.yf));
        hashSet.add(Integer.valueOf(p0c.Af));
        hashSet.add(Integer.valueOf(p0c.Fl));
    }

    public final void b() {
        hm hmVar;
        qm qmVar = this.x;
        if (qmVar == null || (hmVar = qmVar.k) == null) {
            return;
        }
        if (hmVar.x() != null) {
            hmVar.x().I(0);
            hmVar.x().stop();
        } else if (hmVar.l() != null) {
            hmVar.l().stop();
        }
    }

    public final void c() {
        gu5 gu5Var;
        TLRPC.PhotoSize y;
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
                int i = znc.t0;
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
            b44 b44Var = this.w;
            if (b44Var != null) {
                TLRPC.StickerSet stickerSet = b44Var.b;
                if (stickerSet == null || (y = uf4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
                    gu5Var = null;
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
                    TLRPC.FileLocation fileLocation = y.location;
                    gu5Var = gu5.h(fileLocation, y.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, y.type);
                }
                this.d.o(gu5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    uz6.e0(znc.t0).o0(this.w.d, false);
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
        k0c k0cVar = x14Var.s;
        p0c.F1(background, k, false);
        if (x14Var.P) {
            setColor(fp2.p(p0c.u0(p0c.Fl, k0cVar), (int) (bm.V1(0.4f, 0.8f, this.H) * 255.0f)));
        } else {
            setColor(fp2.f(this.H, p0c.u0(p0c.yf, k0cVar), p0c.u0(p0c.Af, k0cVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        cd9 cd9Var = this.e;
        if (cd9Var == null || !this.E) {
            return;
        }
        cd9Var.draw(canvas);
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
        qv8 qv8Var = this.f;
        qv8Var.setScaleX(f);
        qv8Var.setScaleY(this.G);
        qv8Var.setAlpha(this.G);
        qv8Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        qv8 qv8Var = this.f;
        if (qv8Var == null || qv8Var.h || !(getDrawable() instanceof qm)) {
            return;
        }
        if (((qm) getDrawable()).c()) {
            qv8Var.setImageReceiver(null);
            qv8Var.setColor(this.O.Q);
            return;
        }
        hm hmVar = ((qm) getDrawable()).k;
        if (hmVar != null) {
            qv8Var.setImageReceiver(hmVar);
            qv8Var.invalidate();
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
            ofFloat.addUpdateListener(new a02(this, (byte) 24));
            this.J.addListener(new a8((byte) 28, (Object) this, z));
            this.J.setDuration(op5.d() ? 0L : 350L);
            this.J.setInterpolator(a73.h);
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
        if (op5.b(this)) {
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
            b44 b44Var = this.w;
            if (b44Var == null || (stickerSet = b44Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = fc7.W(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = qm.e(znc.t0, l.longValue())) != null) {
                        contentDescription = fc7.W(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = wi6.M0(2131750787, null);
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
        qv8 qv8Var = this.f;
        if (qv8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            qv8Var.layout(i7 - qv8Var.getMeasuredWidth(), i8 - qv8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(30.0f), bm.M(30.0f));
        mf0 mf0Var = this.d;
        if (mf0Var != null) {
            mf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
        }
        qv8 qv8Var = this.f;
        if (qv8Var != null) {
            qv8Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        hm hmVar;
        qm qmVar = this.x;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            if (hmVar.l() != null) {
                hmVar.l().y(0L, true, false);
            }
            hmVar.u0(false);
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

    public void setStickerThumb(b44 b44Var) {
        if (b44Var != null && b44Var.b == null) {
            b44Var = null;
        }
        b44 b44Var2 = this.w;
        if (b44Var2 == null || b44Var == null || b44Var2.b.id != b44Var.b.id) {
            qm qmVar = this.x;
            mf0 mf0Var = this.d;
            if (qmVar != null && this.s == null && this.r == null) {
                qmVar.o(mf0Var);
                this.x = null;
            }
            mf0Var.c();
            this.w = b44Var;
            c();
        }
    }

    @Override // h0c
    public final void updateColors() {
        x14 x14Var = this.O;
        try {
            int u0 = p0c.u0(p0c.yf, x14Var.s);
            int u02 = p0c.u0(p0c.Af, x14Var.s);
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
            zf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (op5.b(this)) {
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
            setBackground(p0c.W(x14Var.k(), 8, 8));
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
        int i = qv8.M;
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
        int i = qv8.M;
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
