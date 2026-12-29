// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h75 extends FrameLayout implements zq6, lc4, rle {
    public static final RectF f0 = new RectF();
    public g75 H;
    public wrb I;
    public final TextPaint J;
    public boolean K;
    public float L;
    public boolean M;
    public float N;
    public boolean O;
    public Drawable P;
    public boolean Q;
    public boolean R;
    public int S;
    public long T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final TextView a;
    public boolean a0;
    public final lc9 b;
    public int b0;
    public cg0 c;
    public float c0;
    public ule d;
    public TextPaint d0;
    public final Paint e;
    public sd0 e0;
    public final uo f;
    public final fo0 h;
    public final fo0 n;
    public final fo0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public h75(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new fo0(0, this, hp.a, 320L, false);
        i63 i63Var = i63.h;
        this.n = new fo0(1, this, i63Var, 380L, false);
        this.r = new fo0(2, this, i63Var, 380L, false);
        this.c0 = 1.0f;
        lc9 lc9Var = new lc9(context);
        this.b = lc9Var;
        addView(lc9Var, euh.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        lc9Var.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        this.J = new TextPaint(textView.getPaint());
        addView(textView, euh.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        uo uoVar = new uo(false, false, false);
        this.f = uoVar;
        uoVar.x(nm.o());
        uoVar.setCallback(this);
        uoVar.b = 17;
        uoVar.u(-1);
        uoVar.w(nm.M(10.0f));
    }

    public static h75 c(Context context, ule uleVar, g75 g75Var, int i) {
        h75 h75Var = new h75(context);
        h75Var.d = uleVar;
        h75Var.H = g75Var;
        h75Var.a.setText(fj6.M0(i, null));
        h75Var.b(false);
        h75Var.b.setLayoutParams(euh.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        h75Var.x = yle.u0(yle.Ll, uleVar);
        h75Var.s = yle.u0(yle.Jl, uleVar);
        h75Var.w = yle.u0(yle.Kl, uleVar);
        h75Var.a();
        return h75Var;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        fo0 fo0Var = this.h;
        int f = so2.f(fo0Var.e, i, i2);
        int f2 = so2.f(fo0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        cg0 cg0Var = this.c;
        if (cg0Var != null && this.Q) {
            cg0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Ll));
        hashSet.add(Integer.valueOf(yle.Jl));
        hashSet.add(Integer.valueOf(yle.Kl));
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e1, code lost:
    
        if (r0 == false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z) {
        yrb yrbVar;
        TLRPC.Document document;
        boolean z2 = this.h.f;
        wrb wrbVar = this.I;
        boolean z3 = true;
        if (wrbVar != null) {
            Pattern pattern = zz6.X1;
            ArrayList<yrb> arrayList = wrbVar.icons;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    yrbVar = null;
                    break;
                }
                yrb yrbVar2 = arrayList.get(i);
                i++;
                yrbVar = yrbVar2;
                if (yrbVar.name.equals(z2 ? "android_active_animated" : "android_animated")) {
                    break;
                }
            }
            if (yrbVar == null) {
                yrbVar = zz6.m0(this.I);
                z3 = false;
            }
            if (yrbVar == null || (document = yrbVar.icon) == null) {
                this.c.c();
            } else if (this.T != document.id) {
                this.c.k(au5.b(document), "24_24_lastframe", au5.b(document), "24_24_lastframe", z3 ? null : bt3.f(document, yle.U6, 1.0f, null), this.I);
                this.T = document.id;
            }
            a();
            return;
        }
        g75 g75Var = this.H;
        if (g75Var != null) {
            int i2 = g75Var.c;
            if (i2 != -1) {
                this.b.setImageResource(i2);
                a();
                return;
            }
            if (!z && this.U) {
                ic9 animatedDrawable = this.b.getAnimatedDrawable();
                if (this.V && this.W == z2 && animatedDrawable != null && !animatedDrawable.m0) {
                    this.b.i();
                    return;
                }
                g75 g75Var2 = this.H;
                int i3 = z2 ? g75Var2.a : g75Var2.b;
                this.b.a();
                this.b.f(i3, 24, 24, null);
                this.b.i();
                ic9 animatedDrawable2 = this.b.getAnimatedDrawable();
                if (animatedDrawable2 != null) {
                    int i4 = (int) (animatedDrawable2.e[0] * 0.99f);
                    g75 g75Var3 = this.H;
                    int i5 = g75Var3.d;
                    if (i5 != -1) {
                        if (z2) {
                            i4 = i5;
                            animatedDrawable2.h = false;
                            animatedDrawable2.L(i4);
                            if (i4 > 0) {
                                animatedDrawable2.J(i4, false, false);
                            }
                        }
                        i4 = 0;
                        animatedDrawable2.h = false;
                        animatedDrawable2.L(i4);
                        if (i4 > 0) {
                        }
                    } else {
                        if (g75Var3.a == g75Var3.b) {
                        }
                        animatedDrawable2.h = false;
                        animatedDrawable2.L(i4);
                        if (i4 > 0) {
                        }
                    }
                }
                this.S = i3;
                this.R = z2;
                this.V = true;
                this.W = z2;
                a();
                return;
            }
            this.V = false;
            int i6 = z2 ? g75Var.a : g75Var.b;
            if (g75Var.d != -1) {
                boolean z4 = this.R != z2;
                if (this.S != i6) {
                    this.S = i6;
                    this.b.f(i6, 24, 24, null);
                    z4 = true;
                }
                if (z4) {
                    ic9 animatedDrawable3 = this.b.getAnimatedDrawable();
                    if (animatedDrawable3 == null) {
                        return;
                    }
                    if (z2) {
                        animatedDrawable3.L(this.H.d);
                        if (animatedDrawable3.e0 >= this.H.e - 2) {
                            animatedDrawable3.J(0, false, false);
                        }
                        int i7 = animatedDrawable3.e0;
                        int i8 = this.H.d;
                        if (i7 <= i8) {
                            animatedDrawable3.start();
                        } else {
                            animatedDrawable3.I(i8);
                        }
                    } else {
                        int i9 = animatedDrawable3.e0;
                        g75 g75Var4 = this.H;
                        if (i9 >= g75Var4.d - 1) {
                            animatedDrawable3.L(g75Var4.e - 1);
                            animatedDrawable3.start();
                        } else {
                            animatedDrawable3.L(0);
                            animatedDrawable3.I(0);
                        }
                    }
                }
                this.R = z2;
                return;
            }
            if (g75Var.a != g75Var.b) {
                if (this.S != i6) {
                    this.S = i6;
                    this.b.f(i6, 24, 24, null);
                    this.b.getAnimatedDrawable().h = false;
                    lc9 lc9Var = this.b;
                    if (!z) {
                        lc9Var.getAnimatedDrawable().P(true, 0.99f);
                        return;
                    } else {
                        lc9Var.getAnimatedDrawable().I(0);
                        this.b.d();
                        return;
                    }
                }
                return;
            }
            if (this.b.getAnimatedDrawable() == null) {
                this.b.f(this.H.a, 24, 24, null);
            }
            ic9 animatedDrawable4 = this.b.getAnimatedDrawable();
            if (animatedDrawable4 == null || this.R == z2) {
                return;
            }
            this.R = z2;
            if (z2) {
                animatedDrawable4.h = false;
                animatedDrawable4.I(0);
                animatedDrawable4.L(animatedDrawable4.e[0]);
            } else {
                animatedDrawable4.h = true;
                animatedDrawable4.I(animatedDrawable4.e[0]);
                animatedDrawable4.L(0);
            }
            this.b.d();
        }
    }

    public final float d() {
        float e = nu8.e(this.a, this.J);
        return Math.min(nm.M(84.0f), (int) ((nm.V1(nm.O(16.0f), nm.M(8.0f), mvh.a((e - nm.M(40.0f)) / nm.M(16.0f), 0.0f, 1.0f)) * 2.0f) + e));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = this.K ? this.L : getWidth();
        float f = this.M ? this.N : this.h.e;
        RectF rectF = f0;
        Paint paint = this.e;
        if (f > 0.0f && !this.O) {
            paint.setColor(yle.q1(hp.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, width, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = mvh.a(this.c0, 0.0f, 1.0f) * nm.V1(0.6f, 1.0f, f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, min, min, paint);
            canvas.restore();
        }
        float f2 = (this.y ? 1.0f : this.n.e) * this.c0;
        boolean z = f2 > 0.0f;
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, width, getHeight(), null);
        }
        super.dispatchDraw(canvas);
        if (f2 > 0.0f) {
            canvas.save();
            float O = nm.O(1.33f);
            float O2 = nm.O(11.0f) + (width / 2.0f);
            float O3 = nm.O(10.0f);
            float O4 = nm.O(16.0f);
            uo uoVar = this.f;
            float max = Math.max(O4, uoVar.c() + nm.M(8.0f));
            float O5 = nm.O(9.333f);
            float O6 = nm.O(8.0f);
            float f3 = max / 2.0f;
            float f4 = O4 / 2.0f;
            rectF.set((O2 - f3) - O, (O3 - f4) - O, f3 + O2 + O, f4 + O3 + O);
            canvas.scale(f2, f2, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, yle.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.P == null) {
                    this.P = getContext().getResources().getDrawable(R.drawable.star).mutate();
                }
                hv8.d().f(0.0f, 0.0f, nm.M(96.0f), nm.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, hv8.d().e());
                int O7 = (int) (O2 - nm.O(7.0f));
                int O8 = (int) (O3 - nm.O(7.0f));
                this.P.setBounds(O7, O8, nm.M(14.0f) + O7, nm.M(14.0f) + O8);
                this.P.draw(canvas);
            } else {
                paint.setColor(so2.f(this.r.e, yle.v0(null, yle.Ql, false), yle.v0(null, yle.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                uoVar.p(rectF);
                uoVar.draw(canvas);
            }
            canvas.restore();
        }
        if (z) {
            canvas.restore();
        }
    }

    public final void e(String str, boolean z, boolean z2) {
        this.f.t(str, z2, true);
        this.n.a(!TextUtils.isEmpty(str), z2);
        this.r.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.h.a(z, z2);
        b(z2);
        this.a.setTypeface(z ? nm.r1("fonts/rextrabold.ttf") : nm.o());
    }

    public final void g() {
        this.x = yle.u0(yle.Ll, this.d);
        this.s = yle.u0(yle.Jl, this.d);
        this.w = yle.u0(yle.Kl, this.d);
        a();
        invalidate();
    }

    public cg0 getBackupImageView() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.a0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(((int) d()) + this.b0, TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.K) {
            float measuredWidth = (this.L - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
        }
    }

    public void setAdditionalWidth(int i) {
        this.b0 = i;
        this.a0 = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        lc9 lc9Var = this.b;
        lc9Var.setScaleX(f);
        lc9Var.setScaleY(f);
        cg0 cg0Var = this.c;
        if (cg0Var != null) {
            cg0Var.setScaleX(f);
            this.c.setScaleY(f);
        }
        this.c0 = f;
        invalidate();
    }

    public void setPremiumBadge(boolean z) {
        this.y = z;
    }

    public void setSkipDrawSelector(boolean z) {
        if (this.O != z) {
            this.O = z;
            invalidate();
        }
    }

    public void setTabAnimation(g75 g75Var) {
        this.H = g75Var;
        this.I = null;
        this.S = 0;
        this.T = 0L;
        this.V = false;
        this.b.a();
        b(false);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextSizeDp(float f) {
        float M = nm.M(f);
        TextView textView = this.a;
        if (textView.getTextSize() != M) {
            textView.setTextSize(1, f);
            this.J.setTextSize(M);
        }
    }

    public void setVisualWidth(float f) {
        this.K = true;
        if (this.L != f) {
            this.L = f;
            float measuredWidth = (f - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
            invalidate();
        }
    }

    @Override // rle
    public final void updateColors() {
        if (this.x == yle.u0(yle.Ll, this.d) && this.s == yle.u0(yle.Jl, this.d) && this.w == yle.u0(yle.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
