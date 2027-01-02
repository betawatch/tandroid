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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r25 extends FrameLayout implements s84, xue {
    public static final RectF f0 = new RectF();
    public q25 H;
    public efb I;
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
    public final p39 b;
    public int b0;
    public vf0 c;
    public float c0;
    public ave d;
    public TextPaint d0;
    public final Paint e;
    public md0 e0;
    public final wo f;
    public final wn0 h;
    public final wn0 n;
    public final wn0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public r25(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new wn0(0, this, jp.a, 320L, false);
        q33 q33Var = q33.h;
        this.n = new wn0(1, this, q33Var, 380L, false);
        this.r = new wn0(2, this, q33Var, 380L, false);
        this.c0 = 1.0f;
        p39 p39Var = new p39(context);
        this.b = p39Var;
        addView(p39Var, f2i.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        p39Var.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        this.J = new TextPaint(textView.getPaint());
        addView(textView, f2i.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        wo woVar = new wo(false, false, false);
        this.f = woVar;
        woVar.x(pm.o());
        woVar.setCallback(this);
        woVar.b = 17;
        woVar.u(-1);
        woVar.w(pm.M(10.0f));
    }

    public static r25 c(Context context, ave aveVar, q25 q25Var, int i) {
        r25 r25Var = new r25(context);
        r25Var.d = aveVar;
        r25Var.H = q25Var;
        r25Var.a.setText(md6.M0(i, null));
        r25Var.b(false);
        r25Var.b.setLayoutParams(f2i.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        r25Var.x = eve.u0(eve.Ll, aveVar);
        r25Var.s = eve.u0(eve.Jl, aveVar);
        r25Var.w = eve.u0(eve.Kl, aveVar);
        r25Var.a();
        return r25Var;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        wn0 wn0Var = this.h;
        int f = im2.f(wn0Var.e, i, i2);
        int f2 = im2.f(wn0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        vf0 vf0Var = this.c;
        if (vf0Var != null && this.Q) {
            vf0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.Ll));
        hashSet.add(Integer.valueOf(eve.Jl));
        hashSet.add(Integer.valueOf(eve.Kl));
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e1, code lost:
    
        if (r0 == false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z) {
        gfb gfbVar;
        dsb dsbVar;
        boolean z2 = this.h.f;
        efb efbVar = this.I;
        boolean z3 = true;
        if (efbVar != null) {
            Pattern pattern = ut6.X1;
            ArrayList<gfb> arrayList = efbVar.icons;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    gfbVar = null;
                    break;
                }
                gfb gfbVar2 = arrayList.get(i);
                i++;
                gfbVar = gfbVar2;
                if (gfbVar.name.equals(z2 ? "android_active_animated" : "android_animated")) {
                    break;
                }
            }
            if (gfbVar == null) {
                gfbVar = ut6.m0(this.I);
                z3 = false;
            }
            if (gfbVar == null || (dsbVar = gfbVar.icon) == null) {
                this.c.c();
            } else if (this.T != dsbVar.id) {
                this.c.k(vo5.b(dsbVar), "24_24_lastframe", vo5.b(dsbVar), "24_24_lastframe", z3 ? null : iuh.e(dsbVar, eve.U6, 1.0f, null), this.I);
                this.T = dsbVar.id;
            }
            a();
            return;
        }
        q25 q25Var = this.H;
        if (q25Var != null) {
            int i2 = q25Var.c;
            if (i2 != -1) {
                this.b.setImageResource(i2);
                a();
                return;
            }
            if (!z && this.U) {
                n39 animatedDrawable = this.b.getAnimatedDrawable();
                if (this.V && this.W == z2 && animatedDrawable != null && !animatedDrawable.m0) {
                    this.b.i();
                    return;
                }
                q25 q25Var2 = this.H;
                int i3 = z2 ? q25Var2.a : q25Var2.b;
                this.b.a();
                this.b.f(i3, 24, 24, null);
                this.b.i();
                n39 animatedDrawable2 = this.b.getAnimatedDrawable();
                if (animatedDrawable2 != null) {
                    int i4 = (int) (animatedDrawable2.e[0] * 0.99f);
                    q25 q25Var3 = this.H;
                    int i5 = q25Var3.d;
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
                        if (q25Var3.a == q25Var3.b) {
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
            int i6 = z2 ? q25Var.a : q25Var.b;
            if (q25Var.d != -1) {
                boolean z4 = this.R != z2;
                if (this.S != i6) {
                    this.S = i6;
                    this.b.f(i6, 24, 24, null);
                    z4 = true;
                }
                if (z4) {
                    n39 animatedDrawable3 = this.b.getAnimatedDrawable();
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
                        q25 q25Var4 = this.H;
                        if (i9 >= q25Var4.d - 1) {
                            animatedDrawable3.L(q25Var4.e - 1);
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
            if (q25Var.a != q25Var.b) {
                if (this.S != i6) {
                    this.S = i6;
                    this.b.f(i6, 24, 24, null);
                    this.b.getAnimatedDrawable().h = false;
                    p39 p39Var = this.b;
                    if (!z) {
                        p39Var.getAnimatedDrawable().P(true, 0.99f);
                        return;
                    } else {
                        p39Var.getAnimatedDrawable().I(0);
                        this.b.d();
                        return;
                    }
                }
                return;
            }
            if (this.b.getAnimatedDrawable() == null) {
                this.b.f(this.H.a, 24, 24, null);
            }
            n39 animatedDrawable4 = this.b.getAnimatedDrawable();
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
        float e = qm8.e(this.a, this.J);
        return Math.min(pm.M(84.0f), (int) ((pm.V1(pm.O(16.0f), pm.M(8.0f), s3i.a((e - pm.M(40.0f)) / pm.M(16.0f), 0.0f, 1.0f)) * 2.0f) + e));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = this.K ? this.L : getWidth();
        float f = this.M ? this.N : this.h.e;
        RectF rectF = f0;
        Paint paint = this.e;
        if (f > 0.0f && !this.O) {
            paint.setColor(eve.q1(jp.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, width, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = s3i.a(this.c0, 0.0f, 1.0f) * pm.V1(0.6f, 1.0f, f);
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
            float O = pm.O(1.33f);
            float O2 = pm.O(11.0f) + (width / 2.0f);
            float O3 = pm.O(10.0f);
            float O4 = pm.O(16.0f);
            wo woVar = this.f;
            float max = Math.max(O4, woVar.c() + pm.M(8.0f));
            float O5 = pm.O(9.333f);
            float O6 = pm.O(8.0f);
            float f3 = max / 2.0f;
            float f4 = O4 / 2.0f;
            rectF.set((O2 - f3) - O, (O3 - f4) - O, f3 + O2 + O, f4 + O3 + O);
            canvas.scale(f2, f2, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, eve.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.P == null) {
                    this.P = getContext().getResources().getDrawable(R.drawable.star).mutate();
                }
                kn8.d().f(0.0f, 0.0f, pm.M(96.0f), pm.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, kn8.d().e());
                int O7 = (int) (O2 - pm.O(7.0f));
                int O8 = (int) (O3 - pm.O(7.0f));
                this.P.setBounds(O7, O8, pm.M(14.0f) + O7, pm.M(14.0f) + O8);
                this.P.draw(canvas);
            } else {
                paint.setColor(im2.f(this.r.e, eve.v0(null, eve.Ql, false), eve.v0(null, eve.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                woVar.p(rectF);
                woVar.draw(canvas);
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
        this.a.setTypeface(z ? pm.r1("fonts/rextrabold.ttf") : pm.o());
    }

    public final void g() {
        this.x = eve.u0(eve.Ll, this.d);
        this.s = eve.u0(eve.Jl, this.d);
        this.w = eve.u0(eve.Kl, this.d);
        a();
        invalidate();
    }

    public vf0 getBackupImageView() {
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
        p39 p39Var = this.b;
        p39Var.setScaleX(f);
        p39Var.setScaleY(f);
        vf0 vf0Var = this.c;
        if (vf0Var != null) {
            vf0Var.setScaleX(f);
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

    public void setTabAnimation(q25 q25Var) {
        this.H = q25Var;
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
        float M = pm.M(f);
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

    @Override // xue
    public final void updateColors() {
        if (this.x == eve.u0(eve.Ll, this.d) && this.s == eve.u0(eve.Jl, this.d) && this.w == eve.u0(eve.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
