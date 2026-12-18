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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fa5 extends FrameLayout implements jv6, df4, c6c {
    public static final RectF f0 = new RectF();
    public ea5 H;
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
    public final ei9 b;
    public int b0;
    public xf0 c;
    public float c0;
    public f6c d;
    public TextPaint d0;
    public final Paint e;
    public ld0 e0;
    public final jo f;
    public final fo0 h;
    public final fo0 n;
    public final fo0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public fa5(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new fo0(0, this, wo.a, 320L, false);
        i83 i83Var = i83.h;
        this.n = new fo0(1, this, i83Var, 380L, false);
        this.r = new fo0(2, this, i83Var, 380L, false);
        this.c0 = 1.0f;
        ei9 ei9Var = new ei9(context);
        this.b = ei9Var;
        addView(ei9Var, zdf.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        ei9Var.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        this.J = new TextPaint(textView.getPaint());
        addView(textView, zdf.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        jo joVar = new jo(false, false, false);
        this.f = joVar;
        joVar.x(cm.o());
        joVar.setCallback(this);
        joVar.b = 17;
        joVar.u(-1);
        joVar.w(cm.M(10.0f));
    }

    public static fa5 c(Context context, f6c f6cVar, ea5 ea5Var, int i) {
        fa5 fa5Var = new fa5(context);
        fa5Var.d = f6cVar;
        fa5Var.H = ea5Var;
        fa5Var.a.setText(on6.M0(i, null));
        fa5Var.b(false);
        fa5Var.b.setLayoutParams(zdf.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        fa5Var.x = j6c.u0(j6c.Ll, f6cVar);
        fa5Var.s = j6c.u0(j6c.Jl, f6cVar);
        fa5Var.w = j6c.u0(j6c.Kl, f6cVar);
        fa5Var.a();
        return fa5Var;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        fo0 fo0Var = this.h;
        int f = lq2.f(fo0Var.e, i, i2);
        int f2 = lq2.f(fo0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        xf0 xf0Var = this.c;
        if (xf0Var != null && this.Q) {
            xf0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Ll));
        hashSet.add(Integer.valueOf(j6c.Jl));
        hashSet.add(Integer.valueOf(j6c.Kl));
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
            Pattern pattern = l47.X1;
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
                tL_attachMenuBotIcon = l47.l0(this.I);
                z3 = false;
            }
            if (tL_attachMenuBotIcon == null || (document = tL_attachMenuBotIcon.icon) == null) {
                this.c.c();
            } else if (this.T != document.id) {
                this.c.k(qy5.b(document), "24_24_lastframe", qy5.b(document), "24_24_lastframe", z3 ? null : av3.f(document, j6c.U6, 1.0f, null), this.I);
                this.T = document.id;
            }
            a();
            return;
        }
        ea5 ea5Var = this.H;
        if (ea5Var != null) {
            int i2 = ea5Var.c;
            if (i2 != -1) {
                this.b.setImageResource(i2);
                a();
                return;
            }
            if (!z && this.U) {
                bi9 animatedDrawable = this.b.getAnimatedDrawable();
                if (this.V && this.W == z2 && animatedDrawable != null && !animatedDrawable.m0) {
                    this.b.i();
                    return;
                }
                ea5 ea5Var2 = this.H;
                int i3 = z2 ? ea5Var2.a : ea5Var2.b;
                this.b.a();
                this.b.f(i3, 24, 24, null);
                this.b.i();
                bi9 animatedDrawable2 = this.b.getAnimatedDrawable();
                if (animatedDrawable2 != null) {
                    int i4 = (int) (animatedDrawable2.e[0] * 0.99f);
                    ea5 ea5Var3 = this.H;
                    int i5 = ea5Var3.d;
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
                        if (ea5Var3.a == ea5Var3.b) {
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
            int i6 = z2 ? ea5Var.a : ea5Var.b;
            if (ea5Var.d != -1) {
                boolean z4 = this.R != z2;
                if (this.S != i6) {
                    this.S = i6;
                    this.b.f(i6, 24, 24, null);
                    z4 = true;
                }
                if (z4) {
                    bi9 animatedDrawable3 = this.b.getAnimatedDrawable();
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
                        ea5 ea5Var4 = this.H;
                        if (i9 >= ea5Var4.d - 1) {
                            animatedDrawable3.L(ea5Var4.e - 1);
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
            if (ea5Var.a != ea5Var.b) {
                if (this.S != i6) {
                    this.S = i6;
                    this.b.f(i6, 24, 24, null);
                    this.b.getAnimatedDrawable().h = false;
                    ei9 ei9Var = this.b;
                    if (!z) {
                        ei9Var.getAnimatedDrawable().P(true, 0.99f);
                        return;
                    } else {
                        ei9Var.getAnimatedDrawable().I(0);
                        this.b.d();
                        return;
                    }
                }
                return;
            }
            if (this.b.getAnimatedDrawable() == null) {
                this.b.f(this.H.a, 24, 24, null);
            }
            bi9 animatedDrawable4 = this.b.getAnimatedDrawable();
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
        float measureText = this.J.measureText(this.a.getText().toString());
        return Math.min(cm.M(84.0f), (int) ((cm.U1(cm.O(16.0f), cm.M(8.0f), dff.a((measureText - cm.M(40.0f)) / cm.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = this.K ? this.L : getWidth();
        float f = this.M ? this.N : this.h.e;
        RectF rectF = f0;
        Paint paint = this.e;
        if (f > 0.0f && !this.O) {
            paint.setColor(j6c.p1(wo.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, width, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = dff.a(this.c0, 0.0f, 1.0f) * cm.U1(0.6f, 1.0f, f);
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
            float O = cm.O(1.33f);
            float O2 = cm.O(11.0f) + (width / 2.0f);
            float O3 = cm.O(10.0f);
            float O4 = cm.O(16.0f);
            jo joVar = this.f;
            float max = Math.max(O4, joVar.c() + cm.M(8.0f));
            float O5 = cm.O(9.333f);
            float O6 = cm.O(8.0f);
            float f3 = max / 2.0f;
            float f4 = O4 / 2.0f;
            rectF.set((O2 - f3) - O, (O3 - f4) - O, f3 + O2 + O, f4 + O3 + O);
            canvas.scale(f2, f2, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, j6c.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.P == null) {
                    this.P = getContext().getResources().getDrawable(R.drawable.star).mutate();
                }
                q09.d().f(0.0f, 0.0f, cm.M(96.0f), cm.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, q09.d().e());
                int O7 = (int) (O2 - cm.O(7.0f));
                int O8 = (int) (O3 - cm.O(7.0f));
                this.P.setBounds(O7, O8, cm.M(14.0f) + O7, cm.M(14.0f) + O8);
                this.P.draw(canvas);
            } else {
                paint.setColor(lq2.f(this.r.e, j6c.v0(null, j6c.Ql, false), j6c.v0(null, j6c.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                joVar.p(rectF);
                joVar.draw(canvas);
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
        this.a.setTypeface(z ? cm.q1("fonts/rextrabold.ttf") : cm.o());
    }

    public final void g() {
        this.x = j6c.u0(j6c.Ll, this.d);
        this.s = j6c.u0(j6c.Jl, this.d);
        this.w = j6c.u0(j6c.Kl, this.d);
        a();
        invalidate();
    }

    public xf0 getBackupImageView() {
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
        ei9 ei9Var = this.b;
        ei9Var.setScaleX(f);
        ei9Var.setScaleY(f);
        xf0 xf0Var = this.c;
        if (xf0Var != null) {
            xf0Var.setScaleX(f);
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

    public void setTabAnimation(ea5 ea5Var) {
        this.H = ea5Var;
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
        float M = cm.M(f);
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

    @Override // c6c
    public final void updateColors() {
        if (this.x == j6c.u0(j6c.Ll, this.d) && this.s == j6c.u0(j6c.Jl, this.d) && this.w == j6c.u0(j6c.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
