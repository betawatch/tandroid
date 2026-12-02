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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class c04 extends ViewGroup implements xsb {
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
    public final /* synthetic */ f04 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final ne0 d;
    public final t69 e;
    public final tp8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public k24 w;
    public vl x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c04(f04 f04Var, Context context, int i) {
        super(context);
        this.O = f04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(etb.N(f04Var.k(), 0, 0));
        t69 t69Var = new t69(i, gl.M(24.0f), gl.M(24.0f), false, null);
        this.e = t69Var;
        t69Var.setBounds(gl.M(3.0f), gl.M(3.0f), gl.M(27.0f), gl.M(27.0f));
        t69Var.M(this);
        t69Var.E(true);
        t69Var.start();
        d();
    }

    private void setColor(int i) {
        f04 f04Var = this.O;
        int i2 = f04Var.T;
        if (i2 == 5 || i2 == 7) {
            i = f04Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        ne0 ne0Var = this.d;
        if (ne0Var != null && !this.c) {
            ne0Var.setColorFilter(porterDuffColorFilter);
            ne0Var.invalidate();
        }
        t69 t69Var = this.e;
        if (t69Var != null) {
            t69Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        tp8 tp8Var = this.f;
        if (tp8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            tp8Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        tp8Var.setImageDrawable(mutate);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Ef));
        hashSet.add(Integer.valueOf(etb.Gf));
        hashSet.add(Integer.valueOf(etb.Nl));
    }

    public final void b() {
        ml mlVar;
        vl vlVar = this.x;
        if (vlVar == null || (mlVar = vlVar.k) == null) {
            return;
        }
        if (mlVar.y() != null) {
            mlVar.y().H(0);
            mlVar.y().stop();
        } else if (mlVar.m() != null) {
            mlVar.m().stop();
        }
    }

    public final void c() {
        iq5 iq5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        vl m;
        ne0 ne0Var = this.d;
        if (ne0Var == null) {
            return;
        }
        if (this.y && this.E) {
            vl vlVar = this.x;
            if (vlVar != null) {
                vlVar.o(ne0Var);
                this.x = null;
            } else if (this.s != null || this.r != null) {
                ne0Var.b();
                TLRPC.Document document = this.s;
                int i = dgc.t0;
                f04 f04Var = this.O;
                if (document != null) {
                    m = vl.l(i, f04Var.S, document);
                    this.x = m;
                } else {
                    m = vl.m(i, this.r.longValue(), null, f04Var.S);
                    this.x = m;
                }
                m.b(ne0Var);
                ne0Var.setImageDrawable(this.x);
            }
            ne0Var.b();
            k24 k24Var = this.w;
            if (k24Var != null) {
                TLRPC.StickerSet stickerSet = k24Var.b;
                if (stickerSet == null || (x = ud4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    iq5Var = null;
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
                    iq5Var = iq5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(iq5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    nv6.d0(dgc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            vl vlVar2 = this.x;
            if (vlVar2 != null) {
                vlVar2.o(ne0Var);
                this.x = null;
            }
            ne0Var.b();
        }
        if (this.y && this.E) {
            ne0Var.onAttachedToWindow();
        } else {
            ne0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        f04 f04Var = this.O;
        int k = f04Var.k();
        atb atbVar = f04Var.s;
        etb.F1(background, k, false);
        if (f04Var.P) {
            setColor(yn2.o(etb.v0(etb.Nl, atbVar), (int) (gl.S1(0.4f, 0.8f, this.H) * 255.0f)));
        } else {
            setColor(yn2.f(this.H, etb.v0(etb.Ef, atbVar), etb.v0(etb.Gf, atbVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        t69 t69Var = this.e;
        if (t69Var == null || !this.E) {
            return;
        }
        t69Var.draw(canvas);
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
        tp8 tp8Var = this.f;
        tp8Var.setScaleX(f);
        tp8Var.setScaleY(this.G);
        tp8Var.setAlpha(this.G);
        tp8Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        tp8 tp8Var = this.f;
        if (tp8Var == null || tp8Var.h || !(getDrawable() instanceof vl)) {
            return;
        }
        if (((vl) getDrawable()).c()) {
            tp8Var.setImageReceiver(null);
            tp8Var.setColor(this.O.Q);
            return;
        }
        ml mlVar = ((vl) getDrawable()).k;
        if (mlVar != null) {
            tp8Var.setImageReceiver(mlVar);
            tp8Var.invalidate();
        }
    }

    public final void g(boolean z, boolean z2) {
        ne0 ne0Var = this.d;
        if ((ne0Var == null || ne0Var.getImageReceiver().T != null || this.O.P) && this.I != z) {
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
            ofFloat.addUpdateListener(new ts1(this, (byte) 25));
            this.J.addListener(new y7((byte) 29, (Object) this, z));
            this.J.setDuration(rl5.d() ? 0L : 350L);
            this.J.setInterpolator(q53.h);
            this.J.start();
        }
    }

    public Drawable getDrawable() {
        ne0 ne0Var = this.d;
        if (ne0Var != null) {
            return ne0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (rl5.b(this)) {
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
            k24 k24Var = this.w;
            if (k24Var == null || (stickerSet = k24Var.b) == null || (str = stickerSet.title) == null) {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = z77.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = vl.e(dgc.t0, l.longValue())) != null) {
                        contentDescription = z77.V(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = ue6.M0(2131750788, null);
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
        ne0 ne0Var = this.d;
        if (ne0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            ne0Var.layout(i5 - (ne0Var.getMeasuredWidth() / 2), i6 - (ne0Var.getMeasuredHeight() / 2), (ne0Var.getMeasuredWidth() / 2) + i5, (ne0Var.getMeasuredHeight() / 2) + i6);
        }
        tp8 tp8Var = this.f;
        if (tp8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            tp8Var.layout(i7 - tp8Var.getMeasuredWidth(), i8 - tp8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(gl.M(30.0f), gl.M(30.0f));
        ne0 ne0Var = this.d;
        if (ne0Var != null) {
            ne0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), TLObject.FLAG_30));
        }
        tp8 tp8Var = this.f;
        if (tp8Var != null) {
            tp8Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        ml mlVar;
        vl vlVar = this.x;
        if (vlVar != null && (mlVar = vlVar.k) != null) {
            if (mlVar.m() != null) {
                mlVar.m().y(0L, true, false);
            }
            mlVar.w0(false);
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
        vl vlVar = this.x;
        ne0 ne0Var = this.d;
        if (vlVar != null) {
            vlVar.o(ne0Var);
            this.x = null;
        }
        ne0Var.b();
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
        vl vlVar = this.x;
        ne0 ne0Var = this.d;
        if (vlVar != null) {
            vlVar.o(ne0Var);
            this.x = null;
        }
        ne0Var.b();
        this.s = null;
        this.r = j != 0 ? Long.valueOf(j) : null;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(k24 k24Var) {
        if (k24Var != null && k24Var.b == null) {
            k24Var = null;
        }
        k24 k24Var2 = this.w;
        if (k24Var2 == null || k24Var == null || k24Var2.b.id != k24Var.b.id) {
            vl vlVar = this.x;
            ne0 ne0Var = this.d;
            if (vlVar != null && this.s == null && this.r == null) {
                vlVar.o(ne0Var);
                this.x = null;
            }
            ne0Var.b();
            this.w = k24Var;
            c();
        }
    }

    @Override // xsb
    public final void updateColors() {
        f04 f04Var = this.O;
        try {
            int v0 = etb.v0(etb.Ef, f04Var.s);
            int v02 = etb.v0(etb.Gf, f04Var.s);
            int k = f04Var.k();
            if (v0 == this.K && v02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = v0;
            this.L = v02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (rl5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c04(f04 f04Var, Context context, int i, boolean z) {
        super(context);
        this.O = f04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(etb.Y(f04Var.k(), 8, 8));
        }
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.x = false;
        ne0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(ne0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c04(f04 f04Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = f04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        zz3 zz3Var = new zz3(this, context);
        this.d = zz3Var;
        zz3Var.x = false;
        this.s = document;
        this.c = true;
        zz3Var.setColorFilter(f04Var.getEmojiColorFilter());
        addView(zz3Var);
        int i = tp8.M;
        a04 a04Var = new a04(1, f04Var.s, context);
        this.f = a04Var;
        a04Var.setAlpha(0.0f);
        a04Var.setScaleX(0.0f);
        a04Var.setScaleY(0.0f);
        f();
        addView(a04Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c04(f04 f04Var, Context context, long j) {
        super(context);
        this.O = f04Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        wb0 wb0Var = new wb0((byte) 4, context, this);
        this.d = wb0Var;
        wb0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        wb0Var.setColorFilter(f04Var.getEmojiColorFilter());
        addView(wb0Var);
        int i = tp8.M;
        b04 b04Var = new b04(1, f04Var.s, context);
        this.f = b04Var;
        b04Var.setAlpha(0.0f);
        b04Var.setScaleX(0.0f);
        b04Var.setScaleY(0.0f);
        f();
        addView(b04Var);
        d();
    }
}
