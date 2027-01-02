// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n0a extends View {
    public Drawable H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public m0a L;
    public hw3 M;
    public boolean N;
    public boolean O;
    public float P;
    public float Q;
    public int R;
    public boolean S;
    public float T;
    public float U;
    public float V;
    public final wa2 W;
    public boolean a;
    public final /* synthetic */ d1a a0;
    public boolean b;
    public int c;
    public dsb d;
    public pn e;
    public ImageReceiver f;
    public final ImageReceiver h;
    public ImageReceiver n;
    public boolean r;
    public kxc s;
    public Integer w;
    public a69 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0a(d1a d1aVar, Context context) {
        super(context);
        this.a0 = d1aVar;
        this.a = false;
        this.b = false;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        this.V = 1.0f;
        this.W = new wa2(this, (byte) 2);
        imageReceiver.y = true;
        setFocusable(true);
    }

    public final void a(g0a g0aVar) {
        if (this.f == null) {
            ImageReceiver imageReceiver = new ImageReceiver(g0aVar);
            this.f = imageReceiver;
            imageReceiver.k0(7);
            if (this.J) {
                this.f.H();
            }
            this.f.V0 = true;
        }
    }

    public final void b() {
        Paint paint;
        m0a m0aVar = this.L;
        if (m0aVar != null) {
            m0aVar.h = false;
            m0aVar.n = -1;
            if (m0aVar.a != 2 || (paint = m0aVar.y) == null) {
                return;
            }
            paint.setColor(eve.v0(null, eve.U6, false));
            return;
        }
        Context context = getContext();
        int i = ln8.P;
        this.L = new m0a(this, context);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(16.66f), TLObject.FLAG_30);
        this.L.measure(makeMeasureSpec, makeMeasureSpec);
        m0a m0aVar2 = this.L;
        m0aVar2.layout(0, 0, m0aVar2.getMeasuredWidth(), this.L.getMeasuredHeight());
    }

    public final void c(dsb dsbVar, g0a g0aVar) {
        this.d = dsbVar;
        a(g0aVar);
        aeb e = iuh.e(dsbVar, eve.g6, 0.2f, null);
        int i = this.a0.d0;
        ImageReceiver imageReceiver = this.f;
        if (i == 6) {
            imageReceiver.X(vo5.b(dsbVar), !a3i.e(16388) ? "34_34_firstframe" : "34_34", null, null, e, dsbVar.size, null, dsbVar, 0);
        } else {
            imageReceiver.X(vo5.b(dsbVar), "100_100_firstframe", null, null, e, 0L, "tgs", dsbVar, 0);
        }
        this.S = true;
        this.e = null;
    }

    public final void d(boolean z, boolean z2) {
        if (this.N != z) {
            this.N = z;
            if (z2) {
                return;
            }
            this.T = z ? 1.0f : 0.0f;
            this.U = z ? 1.0f : 0.0f;
        }
    }

    public final void e(boolean z, boolean z2) {
        if (this.N || !z || !z2 || this.a0.d0 == 14) {
            this.O = false;
            d(z, z2);
            return;
        }
        byte b = 1;
        this.O = true;
        this.U = 1.0f;
        this.T = 1.0f;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.P, 1.6f, 0.7f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new k0a(this, b));
        this.K.addListener(new l0a(this, (byte) 2));
        this.K.setInterpolator(new LinearInterpolator());
        this.K.setDuration(200L);
        this.K.start();
    }

    public final void f() {
        if (!this.N || this.a0.d0 == 14) {
            return;
        }
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.K.cancel();
        }
        this.P = 1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new k0a(this, (byte) 2));
        this.K.addListener(new l0a(this, (byte) 1));
        b50.p(5.0f, this.K);
        this.K.setDuration(350L);
        this.K.start();
        d(false, true);
    }

    public float getAnimatedScale() {
        return this.V;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ek5.b || getParent() == null) {
            return;
        }
        ((View) getParent()).invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.J) {
            return;
        }
        this.J = true;
        Drawable drawable = this.H;
        if (drawable instanceof en) {
            ((en) drawable).a(this.W);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.n0((View) getParent());
            this.f.H();
        }
        this.h.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.J) {
            this.J = false;
            Drawable drawable = this.H;
            if (drawable instanceof en) {
                ((en) drawable).n(this.W);
                vm vmVar = ((en) this.H).k;
                if (vmVar != null) {
                    vmVar.Q(false);
                }
            }
            ImageReceiver imageReceiver = this.f;
            if (imageReceiver != null) {
                imageReceiver.J();
                this.f.Q(false);
            }
            this.h.J();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        pn pnVar;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str2 = null;
        if (this.a) {
            str2 = md6.M0(2131745819, null);
        } else {
            a69 a69Var = this.x;
            if (a69Var == null || (str = a69Var.f) == null) {
                dsb dsbVar = this.d;
                if (dsbVar == null && (pnVar = this.e) != null && (dsbVar = pnVar.document) == null) {
                    dsbVar = en.e(this.a0.c0, pnVar.getDocumentId());
                }
                if (dsbVar != null) {
                    str2 = n57.W(dsbVar, null, null);
                }
            } else {
                str2 = str;
            }
        }
        if (str2 != null) {
            accessibilityNodeInfo.setContentDescription(str2);
        }
        accessibilityNodeInfo.setSelected(this.N);
        accessibilityNodeInfo.setClickable(true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30));
    }

    public void setAnimatedScale(float f) {
        this.V = f;
    }

    public void setDrawable(Drawable drawable) {
        Drawable drawable2 = this.H;
        if (drawable2 != drawable) {
            boolean z = this.J;
            wa2 wa2Var = this.W;
            if (z && drawable2 != null && (drawable2 instanceof en)) {
                ((en) drawable2).n(wa2Var);
            }
            this.H = drawable;
            if (this.J && (drawable instanceof en)) {
                ((en) drawable).a(wa2Var);
            }
        }
    }

    public void setEmojicon(String str) {
        if (TextUtils.isEmpty(str)) {
            this.M = null;
        } else {
            this.M = lw3.g(str);
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.K) != null) {
                valueAnimator.removeAllListeners();
                this.K.cancel();
            }
            if (z) {
                return;
            }
            float f = this.P;
            if (f == 0.0f || this.a0.d0 == 14) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new k0a(this, (byte) 0));
            this.K.addListener(new l0a(this, (byte) 0));
            b50.p(5.0f, this.K);
            this.K.setDuration(350L);
            this.K.start();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ek5.b) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
