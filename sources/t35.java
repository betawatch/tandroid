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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t35 extends FrameLayout implements xn6, wa4, kvb {
    public static final RectF c0 = new RectF();
    public s35 E;
    public TLRPC.TL_attachMenuBot F;
    public final TextPaint G;
    public boolean H;
    public float I;
    public boolean J;
    public float K;
    public boolean L;
    public Drawable M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public float W;
    public final TextView a;
    public TextPaint a0;
    public final g99 b;
    public uc0 b0;
    public gf0 c;
    public nvb d;
    public final Paint e;
    public final zn f;
    public final in0 h;
    public final in0 n;
    public final in0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public t35(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new in0(0, this, no.a, 320L, false);
        n63 n63Var = n63.h;
        this.n = new in0(1, this, n63Var, 380L, false);
        this.r = new in0(2, this, n63Var, 380L, false);
        this.W = 1.0f;
        g99 g99Var = new g99(context);
        this.b = g99Var;
        addView(g99Var, n0f.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        g99Var.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, n0f.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        zn znVar = new zn(false, false, false);
        this.f = znVar;
        znVar.x(ul.o());
        znVar.setCallback(this);
        znVar.b = 17;
        znVar.u(-1);
        znVar.w(ul.M(10.0f));
    }

    public static t35 c(Context context, nvb nvbVar, s35 s35Var, int i) {
        t35 t35Var = new t35(context);
        t35Var.d = nvbVar;
        t35Var.E = s35Var;
        t35Var.a.setText(fg6.M0(i, null));
        t35Var.b(false);
        t35Var.b.setLayoutParams(n0f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        t35Var.x = svb.w0(svb.Rl, nvbVar);
        t35Var.s = svb.w0(svb.Pl, nvbVar);
        t35Var.w = svb.w0(svb.Ql, nvbVar);
        t35Var.a();
        return t35Var;
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        in0 in0Var = this.h;
        int f = qo2.f(in0Var.e, i, i2);
        int f2 = qo2.f(in0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        gf0 gf0Var = this.c;
        if (gf0Var != null && this.N) {
            gf0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Rl));
        hashSet.add(Integer.valueOf(svb.Pl));
        hashSet.add(Integer.valueOf(svb.Ql));
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e1, code lost:
    
        if (r0 == false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z) {
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        TLRPC.Document document;
        boolean z2 = this.h.f;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.F;
        boolean z3 = true;
        if (tL_attachMenuBot != null) {
            Pattern pattern = yw6.U1;
            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList = tL_attachMenuBot.icons;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    tL_attachMenuBotIcon = null;
                    break;
                }
                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList.get(i);
                i++;
                tL_attachMenuBotIcon = tL_attachMenuBotIcon2;
                if (tL_attachMenuBotIcon.name.equals(z2 ? "android_active_animated" : "android_animated")) {
                    break;
                }
            }
            if (tL_attachMenuBotIcon == null) {
                tL_attachMenuBotIcon = yw6.l0(this.F);
                z3 = false;
            }
            if (tL_attachMenuBotIcon == null || (document = tL_attachMenuBotIcon.icon) == null) {
                this.c.c();
            } else if (this.Q != document.id) {
                this.c.k(sr5.b(document), "24_24_lastframe", sr5.b(document), "24_24_lastframe", z3 ? null : sr3.f(document, svb.a7, 1.0f, null), this.F);
                this.Q = document.id;
            }
            a();
            return;
        }
        s35 s35Var = this.E;
        if (s35Var != null) {
            int i2 = s35Var.c;
            if (i2 != -1) {
                this.b.setImageResource(i2);
                a();
                return;
            }
            if (!z && this.R) {
                d99 animatedDrawable = this.b.getAnimatedDrawable();
                if (this.S && this.T == z2 && animatedDrawable != null && !animatedDrawable.l0) {
                    this.b.i();
                    return;
                }
                s35 s35Var2 = this.E;
                int i3 = z2 ? s35Var2.a : s35Var2.b;
                this.b.a();
                this.b.f(i3, 24, 24, null);
                this.b.i();
                d99 animatedDrawable2 = this.b.getAnimatedDrawable();
                if (animatedDrawable2 != null) {
                    int i4 = (int) (animatedDrawable2.e[0] * 0.99f);
                    s35 s35Var3 = this.E;
                    int i5 = s35Var3.d;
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
                        if (s35Var3.a == s35Var3.b) {
                        }
                        animatedDrawable2.h = false;
                        animatedDrawable2.L(i4);
                        if (i4 > 0) {
                        }
                    }
                }
                this.P = i3;
                this.O = z2;
                this.S = true;
                this.T = z2;
                a();
                return;
            }
            this.S = false;
            int i6 = z2 ? s35Var.a : s35Var.b;
            if (s35Var.d != -1) {
                boolean z4 = this.O != z2;
                if (this.P != i6) {
                    this.P = i6;
                    this.b.f(i6, 24, 24, null);
                    z4 = true;
                }
                if (z4) {
                    d99 animatedDrawable3 = this.b.getAnimatedDrawable();
                    if (animatedDrawable3 == null) {
                        return;
                    }
                    if (z2) {
                        animatedDrawable3.L(this.E.d);
                        if (animatedDrawable3.b0 >= this.E.e - 2) {
                            animatedDrawable3.J(0, false, false);
                        }
                        int i7 = animatedDrawable3.b0;
                        int i8 = this.E.d;
                        if (i7 <= i8) {
                            animatedDrawable3.start();
                        } else {
                            animatedDrawable3.I(i8);
                        }
                    } else {
                        int i9 = animatedDrawable3.b0;
                        s35 s35Var4 = this.E;
                        if (i9 >= s35Var4.d - 1) {
                            animatedDrawable3.L(s35Var4.e - 1);
                            animatedDrawable3.start();
                        } else {
                            animatedDrawable3.L(0);
                            animatedDrawable3.I(0);
                        }
                    }
                }
                this.O = z2;
                return;
            }
            if (s35Var.a != s35Var.b) {
                if (this.P != i6) {
                    this.P = i6;
                    this.b.f(i6, 24, 24, null);
                    this.b.getAnimatedDrawable().h = false;
                    g99 g99Var = this.b;
                    if (!z) {
                        g99Var.getAnimatedDrawable().P(true, 0.99f);
                        return;
                    } else {
                        g99Var.getAnimatedDrawable().I(0);
                        this.b.d();
                        return;
                    }
                }
                return;
            }
            if (this.b.getAnimatedDrawable() == null) {
                this.b.f(this.E.a, 24, 24, null);
            }
            d99 animatedDrawable4 = this.b.getAnimatedDrawable();
            if (animatedDrawable4 == null || this.O == z2) {
                return;
            }
            this.O = z2;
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
        float measureText = this.G.measureText(this.a.getText().toString());
        return Math.min(ul.M(84.0f), (int) ((ul.T1(ul.O(16.0f), ul.M(8.0f), t1f.a((measureText - ul.M(40.0f)) / ul.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = this.H ? this.I : getWidth();
        float f = this.J ? this.K : this.h.e;
        RectF rectF = c0;
        Paint paint = this.e;
        if (f > 0.0f && !this.L) {
            paint.setColor(svb.r1(no.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, width, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = t1f.a(this.W, 0.0f, 1.0f) * ul.T1(0.6f, 1.0f, f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, min, min, paint);
            canvas.restore();
        }
        float f2 = (this.y ? 1.0f : this.n.e) * this.W;
        boolean z = f2 > 0.0f;
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, width, getHeight(), null);
        }
        super.dispatchDraw(canvas);
        if (f2 > 0.0f) {
            canvas.save();
            float O = ul.O(1.33f);
            float O2 = ul.O(11.0f) + (width / 2.0f);
            float O3 = ul.O(10.0f);
            float O4 = ul.O(16.0f);
            zn znVar = this.f;
            float max = Math.max(O4, znVar.c() + ul.M(8.0f));
            float O5 = ul.O(9.333f);
            float O6 = ul.O(8.0f);
            float f3 = max / 2.0f;
            float f4 = O4 / 2.0f;
            rectF.set((O2 - f3) - O, (O3 - f4) - O, f3 + O2 + O, f4 + O3 + O);
            canvas.scale(f2, f2, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, svb.Em);
            rectF.inset(O, O);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(R.drawable.star).mutate();
                }
                xr8.d().f(0.0f, 0.0f, ul.M(96.0f), ul.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, xr8.d().e());
                int O7 = (int) (O2 - ul.O(7.0f));
                int O8 = (int) (O3 - ul.O(7.0f));
                this.M.setBounds(O7, O8, ul.M(14.0f) + O7, ul.M(14.0f) + O8);
                this.M.draw(canvas);
            } else {
                paint.setColor(qo2.f(this.r.e, svb.x0(null, svb.Wl, false), svb.x0(null, svb.r7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                znVar.p(rectF);
                znVar.draw(canvas);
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
        this.a.setTypeface(z ? ul.p1("fonts/rextrabold.ttf") : ul.o());
    }

    public final void g() {
        this.x = svb.w0(svb.Rl, this.d);
        this.s = svb.w0(svb.Pl, this.d);
        this.w = svb.w0(svb.Ql, this.d);
        a();
        invalidate();
    }

    public gf0 getBackupImageView() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.U) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(((int) d()) + this.V, TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.H) {
            float measuredWidth = (this.I - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public void setAdditionalWidth(int i) {
        this.V = i;
        this.U = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        g99 g99Var = this.b;
        g99Var.setScaleX(f);
        g99Var.setScaleY(f);
        gf0 gf0Var = this.c;
        if (gf0Var != null) {
            gf0Var.setScaleX(f);
            this.c.setScaleY(f);
        }
        this.W = f;
        invalidate();
    }

    public void setPremiumBadge(boolean z) {
        this.y = z;
    }

    public void setSkipDrawSelector(boolean z) {
        if (this.L != z) {
            this.L = z;
            invalidate();
        }
    }

    public void setTabAnimation(s35 s35Var) {
        this.E = s35Var;
        this.F = null;
        this.P = 0;
        this.Q = 0L;
        this.S = false;
        this.b.a();
        b(false);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextSizeDp(float f) {
        float M = ul.M(f);
        TextView textView = this.a;
        if (textView.getTextSize() != M) {
            textView.setTextSize(1, f);
            this.G.setTextSize(M);
        }
    }

    public void setVisualWidth(float f) {
        this.H = true;
        if (this.I != f) {
            this.I = f;
            float measuredWidth = (f - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
            invalidate();
        }
    }

    @Override // kvb
    public final void updateColors() {
        if (this.x == svb.w0(svb.Rl, this.d) && this.s == svb.w0(svb.Pl, this.d) && this.w == svb.w0(svb.Ql, this.d)) {
            return;
        }
        g();
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
