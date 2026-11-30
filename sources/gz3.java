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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class gz3 extends ViewGroup implements qrb {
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
    public final /* synthetic */ jz3 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final de0 d;
    public final p59 e;
    public final no8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public o14 w;
    public wl x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz3(jz3 jz3Var, Context context, int i) {
        super(context);
        this.O = jz3Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(xrb.N(jz3Var.k(), 0, 0));
        p59 p59Var = new p59(i, hl.M(24.0f), hl.M(24.0f), false, null);
        this.e = p59Var;
        p59Var.setBounds(hl.M(3.0f), hl.M(3.0f), hl.M(27.0f), hl.M(27.0f));
        p59Var.M(this);
        p59Var.E(true);
        p59Var.start();
        d();
    }

    private void setColor(int i) {
        jz3 jz3Var = this.O;
        int i2 = jz3Var.T;
        if (i2 == 5 || i2 == 7) {
            i = jz3Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        de0 de0Var = this.d;
        if (de0Var != null && !this.c) {
            de0Var.setColorFilter(porterDuffColorFilter);
            de0Var.invalidate();
        }
        p59 p59Var = this.e;
        if (p59Var != null) {
            p59Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        no8 no8Var = this.f;
        if (no8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            no8Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        no8Var.setImageDrawable(mutate);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Ef));
        hashSet.add(Integer.valueOf(xrb.Gf));
        hashSet.add(Integer.valueOf(xrb.Nl));
    }

    public final void b() {
        nl nlVar;
        wl wlVar = this.x;
        if (wlVar == null || (nlVar = wlVar.k) == null) {
            return;
        }
        if (nlVar.y() != null) {
            nlVar.y().H(0);
            nlVar.y().stop();
        } else if (nlVar.m() != null) {
            nlVar.m().stop();
        }
    }

    public final void c() {
        mp5 mp5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        wl m;
        de0 de0Var = this.d;
        if (de0Var == null) {
            return;
        }
        if (this.y && this.E) {
            wl wlVar = this.x;
            if (wlVar != null) {
                wlVar.o(de0Var);
                this.x = null;
            } else if (this.s != null || this.r != null) {
                de0Var.b();
                TLRPC.Document document = this.s;
                int i = wec.t0;
                jz3 jz3Var = this.O;
                if (document != null) {
                    m = wl.l(i, jz3Var.S, document);
                    this.x = m;
                } else {
                    m = wl.m(i, this.r.longValue(), null, jz3Var.S);
                    this.x = m;
                }
                m.b(de0Var);
                de0Var.setImageDrawable(this.x);
            }
            de0Var.b();
            o14 o14Var = this.w;
            if (o14Var != null) {
                TLRPC.StickerSet stickerSet = o14Var.b;
                if (stickerSet == null || (x = zc4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    mp5Var = null;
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
                    mp5Var = mp5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(mp5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    qu6.d0(wec.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            wl wlVar2 = this.x;
            if (wlVar2 != null) {
                wlVar2.o(de0Var);
                this.x = null;
            }
            de0Var.b();
        }
        if (this.y && this.E) {
            de0Var.onAttachedToWindow();
        } else {
            de0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        jz3 jz3Var = this.O;
        int k = jz3Var.k();
        trb trbVar = jz3Var.s;
        xrb.F1(background, k, false);
        if (jz3Var.P) {
            setColor(fn2.o(xrb.v0(xrb.Nl, trbVar), (int) (hl.S1(0.4f, 0.8f, this.H) * 255.0f)));
        } else {
            setColor(fn2.f(this.H, xrb.v0(xrb.Ef, trbVar), xrb.v0(xrb.Gf, trbVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        p59 p59Var = this.e;
        if (p59Var == null || !this.E) {
            return;
        }
        p59Var.draw(canvas);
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
        no8 no8Var = this.f;
        no8Var.setScaleX(f);
        no8Var.setScaleY(this.G);
        no8Var.setAlpha(this.G);
        no8Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        no8 no8Var = this.f;
        if (no8Var == null || no8Var.h || !(getDrawable() instanceof wl)) {
            return;
        }
        if (((wl) getDrawable()).c()) {
            no8Var.setImageReceiver(null);
            no8Var.setColor(this.O.Q);
            return;
        }
        nl nlVar = ((wl) getDrawable()).k;
        if (nlVar != null) {
            no8Var.setImageReceiver(nlVar);
            no8Var.invalidate();
        }
    }

    public final void g(boolean z, boolean z2) {
        de0 de0Var = this.d;
        if ((de0Var == null || de0Var.getImageReceiver().T != null || this.O.P) && this.I != z) {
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
            ofFloat.addUpdateListener(new dz1(this, (byte) 22));
            this.J.addListener(new y7((byte) 29, (Object) this, z));
            this.J.setDuration(uk5.d() ? 0L : 350L);
            this.J.setInterpolator(v43.h);
            this.J.start();
        }
    }

    public Drawable getDrawable() {
        de0 de0Var = this.d;
        if (de0Var != null) {
            return de0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (uk5.b(this)) {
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
            o14 o14Var = this.w;
            if (o14Var == null || (stickerSet = o14Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = a77.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = wl.e(wec.t0, l.longValue())) != null) {
                        contentDescription = a77.V(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = xd6.M0(2131750788, null);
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
        de0 de0Var = this.d;
        if (de0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            de0Var.layout(i5 - (de0Var.getMeasuredWidth() / 2), i6 - (de0Var.getMeasuredHeight() / 2), (de0Var.getMeasuredWidth() / 2) + i5, (de0Var.getMeasuredHeight() / 2) + i6);
        }
        no8 no8Var = this.f;
        if (no8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            no8Var.layout(i7 - no8Var.getMeasuredWidth(), i8 - no8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hl.M(30.0f), hl.M(30.0f));
        de0 de0Var = this.d;
        if (de0Var != null) {
            de0Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), TLObject.FLAG_30));
        }
        no8 no8Var = this.f;
        if (no8Var != null) {
            no8Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        nl nlVar;
        wl wlVar = this.x;
        if (wlVar != null && (nlVar = wlVar.k) != null) {
            if (nlVar.m() != null) {
                nlVar.m().y(0L, true, false);
            }
            nlVar.w0(false);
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
        wl wlVar = this.x;
        de0 de0Var = this.d;
        if (wlVar != null) {
            wlVar.o(de0Var);
            this.x = null;
        }
        de0Var.b();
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
        wl wlVar = this.x;
        de0 de0Var = this.d;
        if (wlVar != null) {
            wlVar.o(de0Var);
            this.x = null;
        }
        de0Var.b();
        this.s = null;
        this.r = j != 0 ? Long.valueOf(j) : null;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(o14 o14Var) {
        if (o14Var != null && o14Var.b == null) {
            o14Var = null;
        }
        o14 o14Var2 = this.w;
        if (o14Var2 == null || o14Var == null || o14Var2.b.id != o14Var.b.id) {
            wl wlVar = this.x;
            de0 de0Var = this.d;
            if (wlVar != null && this.s == null && this.r == null) {
                wlVar.o(de0Var);
                this.x = null;
            }
            de0Var.b();
            this.w = o14Var;
            c();
        }
    }

    @Override // qrb
    public final void updateColors() {
        jz3 jz3Var = this.O;
        try {
            int v0 = xrb.v0(xrb.Ef, jz3Var.s);
            int v02 = xrb.v0(xrb.Gf, jz3Var.s);
            int k = jz3Var.k();
            if (v0 == this.K && v02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = v0;
            this.L = v02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (uk5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz3(jz3 jz3Var, Context context, int i, boolean z) {
        super(context);
        this.O = jz3Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(xrb.Y(jz3Var.k(), 8, 8));
        }
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.x = false;
        de0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(de0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz3(jz3 jz3Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = jz3Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        dz3 dz3Var = new dz3(this, context);
        this.d = dz3Var;
        dz3Var.x = false;
        this.s = document;
        this.c = true;
        dz3Var.setColorFilter(jz3Var.getEmojiColorFilter());
        addView(dz3Var);
        int i = no8.M;
        ez3 ez3Var = new ez3(1, jz3Var.s, context);
        this.f = ez3Var;
        ez3Var.setAlpha(0.0f);
        ez3Var.setScaleX(0.0f);
        ez3Var.setScaleY(0.0f);
        f();
        addView(ez3Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz3(jz3 jz3Var, Context context, long j) {
        super(context);
        this.O = jz3Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        mb0 mb0Var = new mb0((byte) 4, context, this);
        this.d = mb0Var;
        mb0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        mb0Var.setColorFilter(jz3Var.getEmojiColorFilter());
        addView(mb0Var);
        int i = no8.M;
        fz3 fz3Var = new fz3(1, jz3Var.s, context);
        this.f = fz3Var;
        fz3Var.setAlpha(0.0f);
        fz3Var.setScaleX(0.0f);
        fz3Var.setScaleY(0.0f);
        f();
        addView(fz3Var);
        d();
    }
}
