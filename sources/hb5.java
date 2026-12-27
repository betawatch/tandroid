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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hb5 extends FrameLayout implements kw6, zf4, ypd {
    public static final RectF f0 = new RectF();
    public gb5 H;
    public TLRPC.TL_attachMenuBot I;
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
    public final ti9 b;
    public int b0;
    public vg0 c;
    public float c0;
    public bqd d;
    public TextPaint d0;
    public final Paint e;
    public je0 e0;
    public final hp f;
    public final bp0 h;
    public final bp0 n;
    public final bp0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public hb5(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new bp0(0, this, up.a, 320L, false);
        c93 c93Var = c93.h;
        this.n = new bp0(1, this, c93Var, 380L, false);
        this.r = new bp0(2, this, c93Var, 380L, false);
        this.c0 = 1.0f;
        ti9 ti9Var = new ti9(context);
        this.b = ti9Var;
        addView(ti9Var, hyg.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        ti9Var.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        this.J = new TextPaint(textView.getPaint());
        addView(textView, hyg.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        hp hpVar = new hp(false, false, false);
        this.f = hpVar;
        hpVar.x(an.o());
        hpVar.setCallback(this);
        hpVar.b = 17;
        hpVar.u(-1);
        hpVar.w(an.M(10.0f));
    }

    public static hb5 c(Context context, bqd bqdVar, gb5 gb5Var, int i) {
        hb5 hb5Var = new hb5(context);
        hb5Var.d = bqdVar;
        hb5Var.H = gb5Var;
        hb5Var.a.setText(oo6.M0(i, null));
        hb5Var.b(false);
        hb5Var.b.setLayoutParams(hyg.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        hb5Var.x = fqd.u0(fqd.Ll, bqdVar);
        hb5Var.s = fqd.u0(fqd.Jl, bqdVar);
        hb5Var.w = fqd.u0(fqd.Kl, bqdVar);
        hb5Var.a();
        return hb5Var;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        bp0 bp0Var = this.h;
        int f = fr2.f(bp0Var.e, i, i2);
        int f2 = fr2.f(bp0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        vg0 vg0Var = this.c;
        if (vg0Var != null && this.Q) {
            vg0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.Ll));
        hashSet.add(Integer.valueOf(fqd.Jl));
        hashSet.add(Integer.valueOf(fqd.Kl));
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
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.I;
        boolean z3 = true;
        if (tL_attachMenuBot != null) {
            Pattern pattern = c57.X1;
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
                tL_attachMenuBotIcon = c57.m0(this.I);
                z3 = false;
            }
            if (tL_attachMenuBotIcon == null || (document = tL_attachMenuBotIcon.icon) == null) {
                this.c.c();
            } else if (this.T != document.id) {
                this.c.k(mz5.b(document), "24_24_lastframe", mz5.b(document), "24_24_lastframe", z3 ? null : aw3.f(document, fqd.U6, 1.0f, null), this.I);
                this.T = document.id;
            }
            a();
            return;
        }
        gb5 gb5Var = this.H;
        if (gb5Var != null) {
            int i2 = gb5Var.c;
            if (i2 != -1) {
                this.b.setImageResource(i2);
                a();
                return;
            }
            if (!z && this.U) {
                qi9 animatedDrawable = this.b.getAnimatedDrawable();
                if (this.V && this.W == z2 && animatedDrawable != null && !animatedDrawable.m0) {
                    this.b.i();
                    return;
                }
                gb5 gb5Var2 = this.H;
                int i3 = z2 ? gb5Var2.a : gb5Var2.b;
                this.b.a();
                this.b.f(i3, 24, 24, null);
                this.b.i();
                qi9 animatedDrawable2 = this.b.getAnimatedDrawable();
                if (animatedDrawable2 != null) {
                    int i4 = (int) (animatedDrawable2.e[0] * 0.99f);
                    gb5 gb5Var3 = this.H;
                    int i5 = gb5Var3.d;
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
                        if (gb5Var3.a == gb5Var3.b) {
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
            int i6 = z2 ? gb5Var.a : gb5Var.b;
            if (gb5Var.d != -1) {
                boolean z4 = this.R != z2;
                if (this.S != i6) {
                    this.S = i6;
                    this.b.f(i6, 24, 24, null);
                    z4 = true;
                }
                if (z4) {
                    qi9 animatedDrawable3 = this.b.getAnimatedDrawable();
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
                        gb5 gb5Var4 = this.H;
                        if (i9 >= gb5Var4.d - 1) {
                            animatedDrawable3.L(gb5Var4.e - 1);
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
            if (gb5Var.a != gb5Var.b) {
                if (this.S != i6) {
                    this.S = i6;
                    this.b.f(i6, 24, 24, null);
                    this.b.getAnimatedDrawable().h = false;
                    ti9 ti9Var = this.b;
                    if (!z) {
                        ti9Var.getAnimatedDrawable().P(true, 0.99f);
                        return;
                    } else {
                        ti9Var.getAnimatedDrawable().I(0);
                        this.b.d();
                        return;
                    }
                }
                return;
            }
            if (this.b.getAnimatedDrawable() == null) {
                this.b.f(this.H.a, 24, 24, null);
            }
            qi9 animatedDrawable4 = this.b.getAnimatedDrawable();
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
        float e = g09.e(this.a, this.J);
        return Math.min(an.M(84.0f), (int) ((an.V1(an.O(16.0f), an.M(8.0f), lzg.a((e - an.M(40.0f)) / an.M(16.0f), 0.0f, 1.0f)) * 2.0f) + e));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = this.K ? this.L : getWidth();
        float f = this.M ? this.N : this.h.e;
        RectF rectF = f0;
        Paint paint = this.e;
        if (f > 0.0f && !this.O) {
            paint.setColor(fqd.q1(up.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, width, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = lzg.a(this.c0, 0.0f, 1.0f) * an.V1(0.6f, 1.0f, f);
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
            float O = an.O(1.33f);
            float O2 = an.O(11.0f) + (width / 2.0f);
            float O3 = an.O(10.0f);
            float O4 = an.O(16.0f);
            hp hpVar = this.f;
            float max = Math.max(O4, hpVar.c() + an.M(8.0f));
            float O5 = an.O(9.333f);
            float O6 = an.O(8.0f);
            float f3 = max / 2.0f;
            float f4 = O4 / 2.0f;
            rectF.set((O2 - f3) - O, (O3 - f4) - O, f3 + O2 + O, f4 + O3 + O);
            canvas.scale(f2, f2, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, fqd.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.P == null) {
                    this.P = getContext().getResources().getDrawable(R.drawable.star).mutate();
                }
                a19.d().f(0.0f, 0.0f, an.M(96.0f), an.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, a19.d().e());
                int O7 = (int) (O2 - an.O(7.0f));
                int O8 = (int) (O3 - an.O(7.0f));
                this.P.setBounds(O7, O8, an.M(14.0f) + O7, an.M(14.0f) + O8);
                this.P.draw(canvas);
            } else {
                paint.setColor(fr2.f(this.r.e, fqd.v0(null, fqd.Ql, false), fqd.v0(null, fqd.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                hpVar.p(rectF);
                hpVar.draw(canvas);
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
        this.a.setTypeface(z ? an.r1("fonts/rextrabold.ttf") : an.o());
    }

    public final void g() {
        this.x = fqd.u0(fqd.Ll, this.d);
        this.s = fqd.u0(fqd.Jl, this.d);
        this.w = fqd.u0(fqd.Kl, this.d);
        a();
        invalidate();
    }

    public vg0 getBackupImageView() {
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
        ti9 ti9Var = this.b;
        ti9Var.setScaleX(f);
        ti9Var.setScaleY(f);
        vg0 vg0Var = this.c;
        if (vg0Var != null) {
            vg0Var.setScaleX(f);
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

    public void setTabAnimation(gb5 gb5Var) {
        this.H = gb5Var;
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
        float M = an.M(f);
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

    @Override // ypd
    public final void updateColors() {
        if (this.x == fqd.u0(fqd.Ll, this.d) && this.s == fqd.u0(fqd.Jl, this.d) && this.w == fqd.u0(fqd.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
