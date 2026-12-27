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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class q54 extends ViewGroup implements ypd {
    public boolean H;
    public Boolean I;
    public float J;
    public float K;
    public boolean L;
    public ValueAnimator M;
    public int N;
    public int O;
    public int P;
    public float Q;
    public final /* synthetic */ t54 R;
    public Long a;
    public boolean b;
    public final boolean c;
    public final vg0 d;
    public final qi9 e;
    public final b19 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public w74 w;
    public pn x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q54(t54 t54Var, Context context, int i) {
        super(context);
        this.R = t54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(fqd.L(t54Var.k(), 0, 0));
        qi9 qi9Var = new qi9(i, an.M(24.0f), an.M(24.0f), false, null);
        this.e = qi9Var;
        qi9Var.setBounds(an.M(3.0f), an.M(3.0f), an.M(27.0f), an.M(27.0f));
        qi9Var.N(this);
        qi9Var.F(true);
        qi9Var.start();
        d();
    }

    private void setColor(int i) {
        t54 t54Var = this.R;
        int i2 = t54Var.W;
        if (i2 == 5 || i2 == 7) {
            i = t54Var.T;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        vg0 vg0Var = this.d;
        if (vg0Var != null && !this.c) {
            vg0Var.setColorFilter(porterDuffColorFilter);
            vg0Var.invalidate();
        }
        qi9 qi9Var = this.e;
        if (qi9Var != null) {
            qi9Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        b19 b19Var = this.f;
        if (b19Var == null) {
            return;
        }
        this.I = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            b19Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        b19Var.setImageDrawable(mutate);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.yf));
        hashSet.add(Integer.valueOf(fqd.Af));
        hashSet.add(Integer.valueOf(fqd.Fl));
    }

    public final void b() {
        gn gnVar;
        pn pnVar = this.x;
        if (pnVar == null || (gnVar = pnVar.k) == null) {
            return;
        }
        if (gnVar.x() != null) {
            gnVar.x().I(0);
            gnVar.x().stop();
        } else if (gnVar.l() != null) {
            gnVar.l().stop();
        }
    }

    public final void c() {
        mz5 mz5Var;
        TLRPC.PhotoSize y;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        pn m;
        vg0 vg0Var = this.d;
        if (vg0Var == null) {
            return;
        }
        if (this.y && this.H) {
            pn pnVar = this.x;
            if (pnVar != null) {
                pnVar.o(vg0Var);
                this.x = null;
            } else if (this.s != null || this.r != null) {
                vg0Var.c();
                TLRPC.Document document = this.s;
                int i = aee.w0;
                t54 t54Var = this.R;
                if (document != null) {
                    m = pn.l(i, t54Var.V, document);
                    this.x = m;
                } else {
                    m = pn.m(i, this.r.longValue(), null, t54Var.V);
                    this.x = m;
                }
                m.b(vg0Var);
                vg0Var.setImageDrawable(this.x);
            }
            vg0Var.c();
            w74 w74Var = this.w;
            if (w74Var != null) {
                TLRPC.StickerSet stickerSet = w74Var.b;
                if (stickerSet == null || (y = gk4.y(stickerSet.thumbs, 90, false, null, false)) == null) {
                    mz5Var = null;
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
                    mz5Var = mz5.h(fileLocation, y.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, y.type);
                }
                this.d.o(mz5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    c57.e0(aee.w0).o0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            pn pnVar2 = this.x;
            if (pnVar2 != null) {
                pnVar2.o(vg0Var);
                this.x = null;
            }
            vg0Var.c();
        }
        if (this.y && this.H) {
            vg0Var.onAttachedToWindow();
        } else {
            vg0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        t54 t54Var = this.R;
        int k = t54Var.k();
        bqd bqdVar = t54Var.s;
        fqd.G1(background, k, false);
        if (t54Var.S) {
            setColor(fr2.p(fqd.u0(fqd.Fl, bqdVar), (int) (an.V1(0.4f, 0.8f, this.K) * 255.0f)));
        } else {
            setColor(fr2.f(this.K, fqd.u0(fqd.yf, bqdVar), fqd.u0(fqd.Af, bqdVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        qi9 qi9Var = this.e;
        if (qi9Var == null || !this.H) {
            return;
        }
        qi9Var.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.H) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    public final void e(boolean z) {
        if (Math.abs(this.J - (z ? 1.0f : 0.0f)) < 0.01f) {
            return;
        }
        float f = z ? 1.0f : 0.0f;
        this.J = f;
        b19 b19Var = this.f;
        b19Var.setScaleX(f);
        b19Var.setScaleY(this.J);
        b19Var.setAlpha(this.J);
        b19Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        b19 b19Var = this.f;
        if (b19Var == null || b19Var.h || !(getDrawable() instanceof pn)) {
            return;
        }
        if (((pn) getDrawable()).c()) {
            b19Var.setImageReceiver(null);
            b19Var.setColor(this.R.T);
            return;
        }
        gn gnVar = ((pn) getDrawable()).k;
        if (gnVar != null) {
            b19Var.setImageReceiver(gnVar);
            b19Var.invalidate();
        }
    }

    public final void g(boolean z, boolean z2) {
        vg0 vg0Var = this.d;
        if ((vg0Var == null || vg0Var.getImageReceiver().W != null || this.R.S) && this.L != z) {
            this.L = z;
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.M = null;
            }
            if (!z) {
                b();
            }
            if (!z2) {
                this.K = z ? 1.0f : 0.0f;
                d();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, z ? 1.0f : 0.0f);
            this.M = ofFloat;
            ofFloat.addUpdateListener(new uu1(this, (byte) 26));
            this.M.addListener(new a8((byte) 28, (Object) this, z));
            this.M.setDuration(ru5.d() ? 0L : 350L);
            this.M.setInterpolator(c93.h);
            this.M.start();
        }
    }

    public Drawable getDrawable() {
        vg0 vg0Var = this.d;
        if (vg0Var != null) {
            return vg0Var.getImageReceiver().W;
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ru5.b(this)) {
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
        if (this.H) {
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
            w74 w74Var = this.w;
            if (w74Var == null || (stickerSet = w74Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = hh7.W(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = pn.e(aee.w0, l.longValue())) != null) {
                        contentDescription = hh7.W(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.I;
        if (bool != null && !bool.booleanValue()) {
            String M0 = oo6.M0(2131750754, null);
            if (contentDescription == null) {
                contentDescription = M0;
            } else {
                contentDescription = ((Object) contentDescription) + ", " + M0;
            }
        }
        if (contentDescription != null) {
            accessibilityNodeInfo.setContentDescription(contentDescription);
        }
        accessibilityNodeInfo.setSelected(this.L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vg0 vg0Var = this.d;
        if (vg0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            vg0Var.layout(i5 - (vg0Var.getMeasuredWidth() / 2), i6 - (vg0Var.getMeasuredHeight() / 2), (vg0Var.getMeasuredWidth() / 2) + i5, (vg0Var.getMeasuredHeight() / 2) + i6);
        }
        b19 b19Var = this.f;
        if (b19Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            b19Var.layout(i7 - b19Var.getMeasuredWidth(), i8 - b19Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(an.M(30.0f), an.M(30.0f));
        vg0 vg0Var = this.d;
        if (vg0Var != null) {
            vg0Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30));
        }
        b19 b19Var = this.f;
        if (b19Var != null) {
            b19Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        gn gnVar;
        pn pnVar = this.x;
        if (pnVar != null && (gnVar = pnVar.k) != null) {
            if (gnVar.l() != null) {
                gnVar.l().y(0L, true, false);
            }
            gnVar.v0(false);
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
        pn pnVar = this.x;
        vg0 vg0Var = this.d;
        if (pnVar != null) {
            pnVar.o(vg0Var);
            this.x = null;
        }
        vg0Var.c();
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
        pn pnVar = this.x;
        vg0 vg0Var = this.d;
        if (pnVar != null) {
            pnVar.o(vg0Var);
            this.x = null;
        }
        vg0Var.c();
        this.s = null;
        this.r = j != 0 ? Long.valueOf(j) : null;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(w74 w74Var) {
        if (w74Var != null && w74Var.b == null) {
            w74Var = null;
        }
        w74 w74Var2 = this.w;
        if (w74Var2 == null || w74Var == null || w74Var2.b.id != w74Var.b.id) {
            pn pnVar = this.x;
            vg0 vg0Var = this.d;
            if (pnVar != null && this.s == null && this.r == null) {
                pnVar.o(vg0Var);
                this.x = null;
            }
            vg0Var.c();
            this.w = w74Var;
            c();
        }
    }

    @Override // ypd
    public final void updateColors() {
        t54 t54Var = this.R;
        try {
            int u0 = fqd.u0(fqd.yf, t54Var.s);
            int u02 = fqd.u0(fqd.Af, t54Var.s);
            int k = t54Var.k();
            if (u0 == this.N && u02 == this.O && k == this.P && this.Q == this.K) {
                return;
            }
            this.N = u0;
            this.O = u02;
            this.P = k;
            this.Q = this.K;
            d();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ru5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q54(t54 t54Var, Context context, int i, boolean z) {
        super(context);
        this.R = t54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(fqd.W(t54Var.k(), 8, 8));
        }
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.x = false;
        vg0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(vg0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q54(t54 t54Var, Context context, TLRPC.Document document) {
        super(context);
        this.R = t54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        n54 n54Var = new n54(this, context);
        this.d = n54Var;
        n54Var.x = false;
        this.s = document;
        this.c = true;
        n54Var.setColorFilter(t54Var.getEmojiColorFilter());
        addView(n54Var);
        int i = b19.P;
        o54 o54Var = new o54(1, t54Var.s, context);
        this.f = o54Var;
        o54Var.setAlpha(0.0f);
        o54Var.setScaleX(0.0f);
        o54Var.setScaleY(0.0f);
        f();
        addView(o54Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q54(t54 t54Var, Context context, long j) {
        super(context);
        this.R = t54Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        ee0 ee0Var = new ee0((byte) 4, context, this);
        this.d = ee0Var;
        ee0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        ee0Var.setColorFilter(t54Var.getEmojiColorFilter());
        addView(ee0Var);
        int i = b19.P;
        p54 p54Var = new p54(1, t54Var.s, context);
        this.f = p54Var;
        p54Var.setAlpha(0.0f);
        p54Var.setScaleX(0.0f);
        p54Var.setScaleY(0.0f);
        f();
        addView(p54Var);
        d();
    }
}
