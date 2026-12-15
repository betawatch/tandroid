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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s55 extends FrameLayout implements cq6, qb4, zxb {
    public static final RectF c0 = new RectF();
    public r55 E;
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
    public final jb9 b;
    public ad0 b0;
    public mf0 c;
    public cyb d;
    public final Paint e;
    public final io f;
    public final on0 h;
    public final on0 n;
    public final on0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public s55(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new on0(0, this, vo.a, 320L, false);
        f73 f73Var = f73.h;
        this.n = new on0(1, this, f73Var, 380L, false);
        this.r = new on0(2, this, f73Var, 380L, false);
        this.W = 1.0f;
        jb9 jb9Var = new jb9(context);
        this.b = jb9Var;
        addView(jb9Var, l3f.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        jb9Var.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, l3f.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        io ioVar = new io(false, false, false);
        this.f = ioVar;
        ioVar.x(bm.o());
        ioVar.setCallback(this);
        ioVar.b = 17;
        ioVar.u(-1);
        ioVar.w(bm.M(10.0f));
    }

    public static s55 c(Context context, cyb cybVar, r55 r55Var, int i) {
        s55 s55Var = new s55(context);
        s55Var.d = cybVar;
        s55Var.E = r55Var;
        s55Var.a.setText(ki6.M0(i, null));
        s55Var.b(false);
        s55Var.b.setLayoutParams(l3f.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        s55Var.x = gyb.u0(gyb.Ll, cybVar);
        s55Var.s = gyb.u0(gyb.Jl, cybVar);
        s55Var.w = gyb.u0(gyb.Kl, cybVar);
        s55Var.a();
        return s55Var;
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        on0 on0Var = this.h;
        int f = hp2.f(on0Var.e, i, i2);
        int f2 = hp2.f(on0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        mf0 mf0Var = this.c;
        if (mf0Var != null && this.N) {
            mf0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.Ll));
        hashSet.add(Integer.valueOf(gyb.Jl));
        hashSet.add(Integer.valueOf(gyb.Kl));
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
            Pattern pattern = sy6.U1;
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
                tL_attachMenuBotIcon = sy6.l0(this.F);
                z3 = false;
            }
            if (tL_attachMenuBotIcon == null || (document = tL_attachMenuBotIcon.icon) == null) {
                this.c.c();
            } else if (this.Q != document.id) {
                this.c.k(vt5.b(document), "24_24_lastframe", vt5.b(document), "24_24_lastframe", z3 ? null : ls3.f(document, gyb.U6, 1.0f, null), this.F);
                this.Q = document.id;
            }
            a();
            return;
        }
        r55 r55Var = this.E;
        if (r55Var != null) {
            int i2 = r55Var.c;
            if (i2 != -1) {
                this.b.setImageResource(i2);
                a();
                return;
            }
            if (!z && this.R) {
                gb9 animatedDrawable = this.b.getAnimatedDrawable();
                if (this.S && this.T == z2 && animatedDrawable != null && !animatedDrawable.l0) {
                    this.b.i();
                    return;
                }
                r55 r55Var2 = this.E;
                int i3 = z2 ? r55Var2.a : r55Var2.b;
                this.b.a();
                this.b.f(i3, 24, 24, null);
                this.b.i();
                gb9 animatedDrawable2 = this.b.getAnimatedDrawable();
                if (animatedDrawable2 != null) {
                    int i4 = (int) (animatedDrawable2.e[0] * 0.99f);
                    r55 r55Var3 = this.E;
                    int i5 = r55Var3.d;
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
                        if (r55Var3.a == r55Var3.b) {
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
            int i6 = z2 ? r55Var.a : r55Var.b;
            if (r55Var.d != -1) {
                boolean z4 = this.O != z2;
                if (this.P != i6) {
                    this.P = i6;
                    this.b.f(i6, 24, 24, null);
                    z4 = true;
                }
                if (z4) {
                    gb9 animatedDrawable3 = this.b.getAnimatedDrawable();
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
                        r55 r55Var4 = this.E;
                        if (i9 >= r55Var4.d - 1) {
                            animatedDrawable3.L(r55Var4.e - 1);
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
            if (r55Var.a != r55Var.b) {
                if (this.P != i6) {
                    this.P = i6;
                    this.b.f(i6, 24, 24, null);
                    this.b.getAnimatedDrawable().h = false;
                    jb9 jb9Var = this.b;
                    if (!z) {
                        jb9Var.getAnimatedDrawable().P(true, 0.99f);
                        return;
                    } else {
                        jb9Var.getAnimatedDrawable().I(0);
                        this.b.d();
                        return;
                    }
                }
                return;
            }
            if (this.b.getAnimatedDrawable() == null) {
                this.b.f(this.E.a, 24, 24, null);
            }
            gb9 animatedDrawable4 = this.b.getAnimatedDrawable();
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
        return Math.min(bm.M(84.0f), (int) ((bm.U1(bm.O(16.0f), bm.M(8.0f), q4f.a((measureText - bm.M(40.0f)) / bm.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = this.H ? this.I : getWidth();
        float f = this.J ? this.K : this.h.e;
        RectF rectF = c0;
        Paint paint = this.e;
        if (f > 0.0f && !this.L) {
            paint.setColor(gyb.p1(vo.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, width, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = q4f.a(this.W, 0.0f, 1.0f) * bm.U1(0.6f, 1.0f, f);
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
            float O = bm.O(1.33f);
            float O2 = bm.O(11.0f) + (width / 2.0f);
            float O3 = bm.O(10.0f);
            float O4 = bm.O(16.0f);
            io ioVar = this.f;
            float max = Math.max(O4, ioVar.c() + bm.M(8.0f));
            float O5 = bm.O(9.333f);
            float O6 = bm.O(8.0f);
            float f3 = max / 2.0f;
            float f4 = O4 / 2.0f;
            rectF.set((O2 - f3) - O, (O3 - f4) - O, f3 + O2 + O, f4 + O3 + O);
            canvas.scale(f2, f2, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, gyb.ym);
            rectF.inset(O, O);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(R.drawable.star).mutate();
                }
                yt8.d().f(0.0f, 0.0f, bm.M(96.0f), bm.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, yt8.d().e());
                int O7 = (int) (O2 - bm.O(7.0f));
                int O8 = (int) (O3 - bm.O(7.0f));
                this.M.setBounds(O7, O8, bm.M(14.0f) + O7, bm.M(14.0f) + O8);
                this.M.draw(canvas);
            } else {
                paint.setColor(hp2.f(this.r.e, gyb.v0(null, gyb.Ql, false), gyb.v0(null, gyb.l7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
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
        this.a.setTypeface(z ? bm.q1("fonts/rextrabold.ttf") : bm.o());
    }

    public final void g() {
        this.x = gyb.u0(gyb.Ll, this.d);
        this.s = gyb.u0(gyb.Jl, this.d);
        this.w = gyb.u0(gyb.Kl, this.d);
        a();
        invalidate();
    }

    public mf0 getBackupImageView() {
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

    public void setAdditionalWidth(int i) {
        this.V = i;
        this.U = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        jb9 jb9Var = this.b;
        jb9Var.setScaleX(f);
        jb9Var.setScaleY(f);
        mf0 mf0Var = this.c;
        if (mf0Var != null) {
            mf0Var.setScaleX(f);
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

    public void setTabAnimation(r55 r55Var) {
        this.E = r55Var;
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
        float M = bm.M(f);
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

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    @Override // zxb
    public final void updateColors() {
        if (this.x == gyb.u0(gyb.Ll, this.d) && this.s == gyb.u0(gyb.Jl, this.d) && this.w == gyb.u0(gyb.Kl, this.d)) {
            return;
        }
        g();
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
