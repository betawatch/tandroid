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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n15 extends FrameLayout implements gl6, v94, tqb {
    public static final RectF W = new RectF();
    public m15 E;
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
    public int S;
    public float T;
    public TextPaint U;
    public rc0 V;
    public final TextView a;
    public final t49 b;
    public df0 c;
    public wqb d;
    public final Paint e;
    public final io f;
    public final fn0 h;
    public final fn0 n;
    public final fn0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public n15(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new fn0(0, this, vo.a, 320L, false);
        r53 r53Var = r53.h;
        this.n = new fn0(1, this, r53Var, 380L, false);
        this.r = new fn0(2, this, r53Var, 380L, false);
        this.T = 1.0f;
        t49 t49Var = new t49(context);
        this.b = t49Var;
        addView(t49Var, dve.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        t49Var.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, dve.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        io ioVar = new io(false, false, false);
        this.f = ioVar;
        ioVar.x(hm.o());
        ioVar.setCallback(this);
        ioVar.b = 17;
        ioVar.u(-1);
        ioVar.w(hm.L(10.0f));
    }

    public static n15 c(Context context, wqb wqbVar, m15 m15Var, int i) {
        n15 n15Var = new n15(context);
        n15Var.d = wqbVar;
        n15Var.E = m15Var;
        n15Var.a.setText(nd6.M0(i, null));
        n15Var.b(false);
        n15Var.b.setLayoutParams(dve.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        n15Var.x = brb.v0(brb.Tl, wqbVar);
        n15Var.s = brb.v0(brb.Rl, wqbVar);
        n15Var.w = brb.v0(brb.Sl, wqbVar);
        n15Var.a();
        return n15Var;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        fn0 fn0Var = this.h;
        int f = co2.f(fn0Var.e, i, i2);
        int f2 = co2.f(fn0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        df0 df0Var = this.c;
        if (df0Var != null && this.N) {
            df0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Tl));
        hashSet.add(Integer.valueOf(brb.Rl));
        hashSet.add(Integer.valueOf(brb.Sl));
    }

    public final void b(boolean z) {
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        TLRPC.Document document;
        boolean z2 = this.h.f;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.F;
        boolean z3 = true;
        if (tL_attachMenuBot != null) {
            Pattern pattern = iu6.U1;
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
                tL_attachMenuBotIcon = iu6.l0(this.F);
                z3 = false;
            }
            if (tL_attachMenuBotIcon == null || (document = tL_attachMenuBotIcon.icon) == null) {
                this.c.b();
            } else if (this.Q != document.id) {
                this.c.k(ep5.b(document), "24_24_lastframe", ep5.b(document), "24_24_lastframe", z3 ? null : sq3.f(document, brb.a7, 1.0f, null), this.F);
                this.Q = document.id;
            }
            a();
            return;
        }
        m15 m15Var = this.E;
        if (m15Var != null) {
            int i2 = m15Var.b;
            int i3 = m15Var.a;
            int i4 = m15Var.c;
            t49 t49Var = this.b;
            if (i4 != -1) {
                t49Var.setImageResource(i4);
                a();
                return;
            }
            int i5 = z2 ? i3 : i2;
            if (m15Var.d != -1) {
                boolean z4 = this.O != z2;
                if (this.P != i5) {
                    this.P = i5;
                    t49Var.f(i5, 24, 24, null);
                    z4 = true;
                }
                if (z4) {
                    q49 animatedDrawable = t49Var.getAnimatedDrawable();
                    if (animatedDrawable == null) {
                        return;
                    }
                    if (z2) {
                        animatedDrawable.K(this.E.d);
                        if (animatedDrawable.b0 >= this.E.e - 2) {
                            animatedDrawable.I(0, false, false);
                        }
                        int i6 = animatedDrawable.b0;
                        int i7 = this.E.d;
                        if (i6 <= i7) {
                            animatedDrawable.start();
                        } else {
                            animatedDrawable.H(i7);
                        }
                    } else {
                        int i8 = animatedDrawable.b0;
                        m15 m15Var2 = this.E;
                        if (i8 >= m15Var2.d - 1) {
                            animatedDrawable.K(m15Var2.e - 1);
                            animatedDrawable.start();
                        } else {
                            animatedDrawable.K(0);
                            animatedDrawable.H(0);
                        }
                    }
                }
                this.O = z2;
                return;
            }
            if (i3 != i2) {
                if (this.P != i5) {
                    this.P = i5;
                    t49Var.f(i5, 24, 24, null);
                    t49Var.getAnimatedDrawable().h = false;
                    if (!z) {
                        t49Var.getAnimatedDrawable().O(true, 0.99f);
                        return;
                    } else {
                        t49Var.getAnimatedDrawable().H(0);
                        t49Var.d();
                        return;
                    }
                }
                return;
            }
            if (t49Var.getAnimatedDrawable() == null) {
                t49Var.f(this.E.a, 24, 24, null);
            }
            q49 animatedDrawable2 = t49Var.getAnimatedDrawable();
            if (animatedDrawable2 != null) {
                int[] iArr = animatedDrawable2.e;
                if (this.O != z2) {
                    this.O = z2;
                    if (z2) {
                        animatedDrawable2.h = false;
                        animatedDrawable2.H(0);
                        animatedDrawable2.K(iArr[0]);
                    } else {
                        animatedDrawable2.h = true;
                        animatedDrawable2.H(iArr[0]);
                        animatedDrawable2.K(0);
                    }
                    t49Var.d();
                }
            }
        }
    }

    public final float d() {
        float measureText = this.G.measureText(this.a.getText().toString());
        return Math.min(hm.L(84.0f), (int) ((hm.R1(hm.N(16.0f), hm.L(8.0f), owe.a((measureText - hm.L(40.0f)) / hm.L(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = this.H ? this.I : getWidth();
        float f = this.J ? this.K : this.h.e;
        RectF rectF = W;
        Paint paint = this.e;
        if (f > 0.0f && !this.L) {
            paint.setColor(brb.p1(vo.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, width, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = owe.a(this.T, 0.0f, 1.0f) * hm.R1(0.6f, 1.0f, f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, min, min, paint);
            canvas.restore();
        }
        float f2 = (this.y ? 1.0f : this.n.e) * this.T;
        boolean z = f2 > 0.0f;
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, width, getHeight(), null);
        }
        super.dispatchDraw(canvas);
        if (f2 > 0.0f) {
            canvas.save();
            float N = hm.N(1.33f);
            float N2 = hm.N(11.0f) + (width / 2.0f);
            float N3 = hm.N(10.0f);
            float N4 = hm.N(16.0f);
            io ioVar = this.f;
            float max = Math.max(N4, ioVar.c() + hm.L(8.0f));
            float N5 = hm.N(9.333f);
            float N6 = hm.N(8.0f);
            float f3 = max / 2.0f;
            float f4 = N4 / 2.0f;
            rectF.set((N2 - f3) - N, (N3 - f4) - N, f3 + N2 + N, f4 + N3 + N);
            canvas.scale(f2, f2, N2, N3);
            canvas.drawRoundRect(rectF, N5, N5, brb.Gm);
            rectF.inset(N, N);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(R.drawable.star).mutate();
                }
                nn8.d().f(0.0f, 0.0f, hm.L(96.0f), hm.L(16.0f));
                canvas.drawRoundRect(rectF, N6, N6, nn8.d().e());
                int N7 = (int) (N2 - hm.N(7.0f));
                int N8 = (int) (N3 - hm.N(7.0f));
                this.M.setBounds(N7, N8, hm.L(14.0f) + N7, hm.L(14.0f) + N8);
                this.M.draw(canvas);
            } else {
                paint.setColor(co2.f(this.r.e, brb.w0(null, brb.Yl, false), brb.w0(null, brb.r7, false)));
                canvas.drawRoundRect(rectF, N6, N6, paint);
                ioVar.p(rectF);
                ioVar.draw(canvas);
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
        this.a.setTypeface(z ? hm.n1("fonts/rextrabold.ttf") : hm.o());
    }

    public final void g() {
        this.x = brb.v0(brb.Tl, this.d);
        this.s = brb.v0(brb.Rl, this.d);
        this.w = brb.v0(brb.Sl, this.d);
        a();
        invalidate();
    }

    public df0 getBackupImageView() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.R) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(((int) d()) + this.S, TLObject.FLAG_30), i2);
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

    public void setAdditionalWidth(int i) {
        this.S = i;
        this.R = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        t49 t49Var = this.b;
        t49Var.setScaleX(f);
        t49Var.setScaleY(f);
        df0 df0Var = this.c;
        if (df0Var != null) {
            df0Var.setScaleX(f);
            this.c.setScaleY(f);
        }
        this.T = f;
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

    public void setTabAnimation(m15 m15Var) {
        this.E = m15Var;
        this.F = null;
        this.P = 0;
        this.Q = 0L;
        this.b.a();
        b(false);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextSizeDp(float f) {
        float L = hm.L(f);
        TextView textView = this.a;
        if (textView.getTextSize() != L) {
            textView.setTextSize(1, f);
            this.G.setTextSize(L);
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

    @Override // tqb
    public final void updateColors() {
        if (this.x == brb.v0(brb.Tl, this.d) && this.s == brb.v0(brb.Rl, this.d) && this.w == brb.v0(brb.Sl, this.d)) {
            return;
        }
        g();
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
