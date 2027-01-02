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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ez3 extends ViewGroup implements xue {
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
    public final /* synthetic */ hz3 R;
    public Long a;
    public boolean b;
    public final boolean c;
    public final vf0 d;
    public final n39 e;
    public final ln8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public dsb s;
    public x04 w;
    public en x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez3(hz3 hz3Var, Context context, int i) {
        super(context);
        this.R = hz3Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(eve.L(hz3Var.k(), 0, 0));
        n39 n39Var = new n39(i, pm.M(24.0f), pm.M(24.0f), false, null);
        this.e = n39Var;
        n39Var.setBounds(pm.M(3.0f), pm.M(3.0f), pm.M(27.0f), pm.M(27.0f));
        n39Var.N(this);
        n39Var.F(true);
        n39Var.start();
        d();
    }

    private void setColor(int i) {
        hz3 hz3Var = this.R;
        int i2 = hz3Var.W;
        if (i2 == 5 || i2 == 7) {
            i = hz3Var.T;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        vf0 vf0Var = this.d;
        if (vf0Var != null && !this.c) {
            vf0Var.setColorFilter(porterDuffColorFilter);
            vf0Var.invalidate();
        }
        n39 n39Var = this.e;
        if (n39Var != null) {
            n39Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        ln8 ln8Var = this.f;
        if (ln8Var == null) {
            return;
        }
        this.I = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            ln8Var.setImageResource(R.drawable.msg_mini_lockedemoji);
            return;
        }
        Drawable mutate = getResources().getDrawable(R.drawable.msg_mini_addemoji).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        ln8Var.setImageDrawable(mutate);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.yf));
        hashSet.add(Integer.valueOf(eve.Af));
        hashSet.add(Integer.valueOf(eve.Fl));
    }

    public final void b() {
        vm vmVar;
        en enVar = this.x;
        if (enVar == null || (vmVar = enVar.k) == null) {
            return;
        }
        if (vmVar.x() != null) {
            vmVar.x().I(0);
            vmVar.x().stop();
        } else if (vmVar.l() != null) {
            vmVar.l().stop();
        }
    }

    public final void c() {
        vo5 vo5Var;
        qnc y;
        a5c m5cVar;
        en m;
        vf0 vf0Var = this.d;
        if (vf0Var == null) {
            return;
        }
        if (this.y && this.H) {
            en enVar = this.x;
            if (enVar != null) {
                enVar.o(vf0Var);
                this.x = null;
            } else if (this.s != null || this.r != null) {
                vf0Var.c();
                dsb dsbVar = this.s;
                int i = yhf.w0;
                hz3 hz3Var = this.R;
                if (dsbVar != null) {
                    m = en.l(i, hz3Var.V, dsbVar);
                    this.x = m;
                } else {
                    m = en.m(i, this.r.longValue(), null, hz3Var.V);
                    this.x = m;
                }
                m.b(vf0Var);
                vf0Var.setImageDrawable(this.x);
            }
            vf0Var.c();
            x04 x04Var = this.w;
            if (x04Var != null) {
                uzc uzcVar = x04Var.b;
                if (uzcVar == null || (y = sc4.y(uzcVar.thumbs, 90, false, null, false)) == null) {
                    vo5Var = null;
                } else {
                    if (uzcVar.access_hash != 0) {
                        m5cVar = new k5c();
                        m5cVar.id = uzcVar.id;
                        m5cVar.access_hash = uzcVar.access_hash;
                    } else {
                        m5cVar = new m5c();
                        m5cVar.short_name = uzcVar.short_name;
                    }
                    a5c a5cVar = m5cVar;
                    TLRPC.FileLocation fileLocation = y.location;
                    vo5Var = vo5.j(fileLocation, y.size, null, null, null, 1, fileLocation.dc_id, a5cVar, y.type);
                }
                this.d.n(vo5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    ut6.e0(yhf.w0).o0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            en enVar2 = this.x;
            if (enVar2 != null) {
                enVar2.o(vf0Var);
                this.x = null;
            }
            vf0Var.c();
        }
        if (this.y && this.H) {
            vf0Var.onAttachedToWindow();
        } else {
            vf0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        hz3 hz3Var = this.R;
        int k = hz3Var.k();
        ave aveVar = hz3Var.s;
        eve.G1(background, k, false);
        if (hz3Var.S) {
            setColor(im2.p(eve.u0(eve.Fl, aveVar), (int) (pm.V1(0.4f, 0.8f, this.K) * 255.0f)));
        } else {
            setColor(im2.f(this.K, eve.u0(eve.yf, aveVar), eve.u0(eve.Af, aveVar)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        n39 n39Var = this.e;
        if (n39Var == null || !this.H) {
            return;
        }
        n39Var.draw(canvas);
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
        ln8 ln8Var = this.f;
        ln8Var.setScaleX(f);
        ln8Var.setScaleY(this.J);
        ln8Var.setAlpha(this.J);
        ln8Var.setVisibility(z ? 0 : 8);
    }

    public final void f() {
        ln8 ln8Var = this.f;
        if (ln8Var == null || ln8Var.h || !(getDrawable() instanceof en)) {
            return;
        }
        if (((en) getDrawable()).c()) {
            ln8Var.setImageReceiver(null);
            ln8Var.setColor(this.R.T);
            return;
        }
        vm vmVar = ((en) getDrawable()).k;
        if (vmVar != null) {
            ln8Var.setImageReceiver(vmVar);
            ln8Var.invalidate();
        }
    }

    public final void g(boolean z, boolean z2) {
        vf0 vf0Var = this.d;
        if ((vf0Var == null || vf0Var.getImageReceiver().W != null || this.R.S) && this.L != z) {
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
            ofFloat.addUpdateListener(new ds1(this, (byte) 26));
            this.M.addListener(new a8((Object) this, z, (byte) 28));
            this.M.setDuration(ek5.d() ? 0L : 350L);
            this.M.setInterpolator(q33.h);
            this.M.start();
        }
    }

    public Drawable getDrawable() {
        vf0 vf0Var = this.d;
        if (vf0Var != null) {
            return vf0Var.getImageReceiver().W;
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ek5.b(this)) {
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
        dsb e;
        uzc uzcVar;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null) {
            x04 x04Var = this.w;
            if (x04Var == null || (uzcVar = x04Var.b) == null || (str = uzcVar.title) == null) {
                dsb dsbVar = this.s;
                if (dsbVar != null) {
                    contentDescription = n57.W(dsbVar, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = en.e(yhf.w0, l.longValue())) != null) {
                        contentDescription = n57.W(e, null, null);
                    }
                }
            } else {
                contentDescription = str;
            }
        }
        Boolean bool = this.I;
        if (bool != null && !bool.booleanValue()) {
            String M0 = md6.M0(2131750754, null);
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
        vf0 vf0Var = this.d;
        if (vf0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            vf0Var.layout(i5 - (vf0Var.getMeasuredWidth() / 2), i6 - (vf0Var.getMeasuredHeight() / 2), (vf0Var.getMeasuredWidth() / 2) + i5, (vf0Var.getMeasuredHeight() / 2) + i6);
        }
        ln8 ln8Var = this.f;
        if (ln8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            ln8Var.layout(i7 - ln8Var.getMeasuredWidth(), i8 - ln8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pm.M(30.0f), pm.M(30.0f));
        vf0 vf0Var = this.d;
        if (vf0Var != null) {
            vf0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
        }
        ln8 ln8Var = this.f;
        if (ln8Var != null) {
            ln8Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(12.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(12.0f), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        vm vmVar;
        en enVar = this.x;
        if (enVar != null && (vmVar = enVar.k) != null) {
            if (vmVar.l() != null) {
                vmVar.l().y(0L, true, false);
            }
            vmVar.u0(false);
        }
        return super.performClick();
    }

    public void setAnimatedEmojiDocument(dsb dsbVar) {
        dsb dsbVar2 = this.s;
        if ((dsbVar2 != null || this.r != null) && dsbVar != null) {
            Long l = this.r;
            if ((l != null ? l.longValue() : dsbVar2.id) == dsbVar.id) {
                return;
            }
        }
        en enVar = this.x;
        vf0 vf0Var = this.d;
        if (enVar != null) {
            enVar.o(vf0Var);
            this.x = null;
        }
        vf0Var.c();
        this.s = dsbVar;
        this.r = null;
        c();
    }

    public void setAnimatedEmojiDocumentId(long j) {
        dsb dsbVar = this.s;
        if ((dsbVar != null || this.r != null) && j != 0) {
            Long l = this.r;
            if ((l != null ? l.longValue() : dsbVar.id) == j) {
                return;
            }
        }
        en enVar = this.x;
        vf0 vf0Var = this.d;
        if (enVar != null) {
            enVar.o(vf0Var);
            this.x = null;
        }
        vf0Var.c();
        this.s = null;
        this.r = j != 0 ? Long.valueOf(j) : null;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(x04 x04Var) {
        if (x04Var != null && x04Var.b == null) {
            x04Var = null;
        }
        x04 x04Var2 = this.w;
        if (x04Var2 == null || x04Var == null || x04Var2.b.id != x04Var.b.id) {
            en enVar = this.x;
            vf0 vf0Var = this.d;
            if (enVar != null && this.s == null && this.r == null) {
                enVar.o(vf0Var);
                this.x = null;
            }
            vf0Var.c();
            this.w = x04Var;
            c();
        }
    }

    @Override // xue
    public final void updateColors() {
        hz3 hz3Var = this.R;
        try {
            int u0 = eve.u0(eve.yf, hz3Var.s);
            int u02 = eve.u0(eve.Af, hz3Var.s);
            int k = hz3Var.k();
            if (u0 == this.N && u02 == this.O && k == this.P && this.Q == this.K) {
                return;
            }
            this.N = u0;
            this.O = u02;
            this.P = k;
            this.Q = this.K;
            d();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ek5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez3(hz3 hz3Var, Context context, int i, boolean z) {
        super(context);
        this.R = hz3Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(eve.W(hz3Var.k(), 8, 8));
        }
        vf0 vf0Var = new vf0(context);
        this.d = vf0Var;
        vf0Var.x = false;
        vf0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(vf0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez3(hz3 hz3Var, Context context, dsb dsbVar) {
        super(context);
        this.R = hz3Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        cz3 cz3Var = new cz3(this, context, (byte) 0);
        this.d = cz3Var;
        cz3Var.x = false;
        this.s = dsbVar;
        this.c = true;
        cz3Var.setColorFilter(hz3Var.getEmojiColorFilter());
        addView(cz3Var);
        int i = ln8.P;
        dz3 dz3Var = new dz3(context, 1, hz3Var.s, (byte) 0);
        this.f = dz3Var;
        dz3Var.setAlpha(0.0f);
        dz3Var.setScaleX(0.0f);
        dz3Var.setScaleY(0.0f);
        f();
        addView(dz3Var);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez3(hz3 hz3Var, Context context, long j) {
        super(context);
        this.R = hz3Var;
        setFocusable(true);
        this.Q = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        cz3 cz3Var = new cz3(this, context, (byte) 1);
        this.d = cz3Var;
        cz3Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        cz3Var.setColorFilter(hz3Var.getEmojiColorFilter());
        addView(cz3Var);
        int i = ln8.P;
        dz3 dz3Var = new dz3(context, 1, hz3Var.s, (byte) 1);
        this.f = dz3Var;
        dz3Var.setAlpha(0.0f);
        dz3Var.setScaleX(0.0f);
        dz3Var.setScaleY(0.0f);
        f();
        addView(dz3Var);
        d();
    }
}
