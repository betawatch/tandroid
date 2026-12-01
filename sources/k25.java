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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k25 extends FrameLayout implements nm6, z94, vsb {
    public static final RectF c0 = new RectF();
    public j25 E;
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
    public final u69 b;
    public bc0 b0;
    public ne0 c;
    public ysb d;
    public final Paint e;
    public final gn f;
    public final qm0 h;
    public final qm0 n;
    public final qm0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public k25(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new qm0(0, this, tn.a, 320L, false);
        q53 q53Var = q53.h;
        this.n = new qm0(1, this, q53Var, 380L, false);
        this.r = new qm0(2, this, q53Var, 380L, false);
        this.W = 1.0f;
        u69 u69Var = new u69(context);
        this.b = u69Var;
        addView(u69Var, uxe.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        u69Var.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, uxe.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        gn gnVar = new gn(false, false, false);
        this.f = gnVar;
        gnVar.x(gl.o());
        gnVar.setCallback(this);
        gnVar.b = 17;
        gnVar.u(-1);
        gnVar.w(gl.M(10.0f));
    }

    public static k25 c(Context context, ysb ysbVar, j25 j25Var, int i) {
        k25 k25Var = new k25(context);
        k25Var.d = ysbVar;
        k25Var.E = j25Var;
        k25Var.a.setText(ve6.M0(i, null));
        k25Var.b(false);
        k25Var.b.setLayoutParams(uxe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        k25Var.x = ctb.v0(ctb.Tl, ysbVar);
        k25Var.s = ctb.v0(ctb.Rl, ysbVar);
        k25Var.w = ctb.v0(ctb.Sl, ysbVar);
        k25Var.a();
        return k25Var;
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        qm0 qm0Var = this.h;
        int f = yn2.f(qm0Var.e, i, i2);
        int f2 = yn2.f(qm0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        ne0 ne0Var = this.c;
        if (ne0Var != null && this.N) {
            ne0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Tl));
        hashSet.add(Integer.valueOf(ctb.Rl));
        hashSet.add(Integer.valueOf(ctb.Sl));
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
            Pattern pattern = ov6.U1;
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
                tL_attachMenuBotIcon = ov6.l0(this.F);
                z3 = false;
            }
            if (tL_attachMenuBotIcon == null || (document = tL_attachMenuBotIcon.icon) == null) {
                this.c.b();
            } else if (this.Q != document.id) {
                this.c.k(jq5.b(document), "24_24_lastframe", jq5.b(document), "24_24_lastframe", z3 ? null : sq3.f(document, ctb.a7, 1.0f, null), this.F);
                this.Q = document.id;
            }
            a();
            return;
        }
        j25 j25Var = this.E;
        if (j25Var != null) {
            int i2 = j25Var.c;
            if (i2 != -1) {
                this.b.setImageResource(i2);
                a();
                return;
            }
            if (!z && this.R) {
                r69 animatedDrawable = this.b.getAnimatedDrawable();
                if (this.S && this.T == z2 && animatedDrawable != null && !animatedDrawable.l0) {
                    this.b.i();
                    return;
                }
                j25 j25Var2 = this.E;
                int i3 = z2 ? j25Var2.a : j25Var2.b;
                this.b.a();
                this.b.f(i3, 24, 24, null);
                this.b.i();
                r69 animatedDrawable2 = this.b.getAnimatedDrawable();
                if (animatedDrawable2 != null) {
                    int i4 = (int) (animatedDrawable2.e[0] * 0.99f);
                    j25 j25Var3 = this.E;
                    int i5 = j25Var3.d;
                    if (i5 != -1) {
                        if (z2) {
                            i4 = i5;
                            animatedDrawable2.h = false;
                            animatedDrawable2.K(i4);
                            if (i4 > 0) {
                                animatedDrawable2.I(i4, false, false);
                            }
                        }
                        i4 = 0;
                        animatedDrawable2.h = false;
                        animatedDrawable2.K(i4);
                        if (i4 > 0) {
                        }
                    } else {
                        if (j25Var3.a == j25Var3.b) {
                        }
                        animatedDrawable2.h = false;
                        animatedDrawable2.K(i4);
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
            int i6 = z2 ? j25Var.a : j25Var.b;
            if (j25Var.d != -1) {
                boolean z4 = this.O != z2;
                if (this.P != i6) {
                    this.P = i6;
                    this.b.f(i6, 24, 24, null);
                    z4 = true;
                }
                if (z4) {
                    r69 animatedDrawable3 = this.b.getAnimatedDrawable();
                    if (animatedDrawable3 == null) {
                        return;
                    }
                    if (z2) {
                        animatedDrawable3.K(this.E.d);
                        if (animatedDrawable3.b0 >= this.E.e - 2) {
                            animatedDrawable3.I(0, false, false);
                        }
                        int i7 = animatedDrawable3.b0;
                        int i8 = this.E.d;
                        if (i7 <= i8) {
                            animatedDrawable3.start();
                        } else {
                            animatedDrawable3.H(i8);
                        }
                    } else {
                        int i9 = animatedDrawable3.b0;
                        j25 j25Var4 = this.E;
                        if (i9 >= j25Var4.d - 1) {
                            animatedDrawable3.K(j25Var4.e - 1);
                            animatedDrawable3.start();
                        } else {
                            animatedDrawable3.K(0);
                            animatedDrawable3.H(0);
                        }
                    }
                }
                this.O = z2;
                return;
            }
            if (j25Var.a != j25Var.b) {
                if (this.P != i6) {
                    this.P = i6;
                    this.b.f(i6, 24, 24, null);
                    this.b.getAnimatedDrawable().h = false;
                    u69 u69Var = this.b;
                    if (!z) {
                        u69Var.getAnimatedDrawable().O(true, 0.99f);
                        return;
                    } else {
                        u69Var.getAnimatedDrawable().H(0);
                        this.b.d();
                        return;
                    }
                }
                return;
            }
            if (this.b.getAnimatedDrawable() == null) {
                this.b.f(this.E.a, 24, 24, null);
            }
            r69 animatedDrawable4 = this.b.getAnimatedDrawable();
            if (animatedDrawable4 == null || this.O == z2) {
                return;
            }
            this.O = z2;
            if (z2) {
                animatedDrawable4.h = false;
                animatedDrawable4.H(0);
                animatedDrawable4.K(animatedDrawable4.e[0]);
            } else {
                animatedDrawable4.h = true;
                animatedDrawable4.H(animatedDrawable4.e[0]);
                animatedDrawable4.K(0);
            }
            this.b.d();
        }
    }

    public final float d() {
        float measureText = this.G.measureText(this.a.getText().toString());
        return Math.min(gl.M(84.0f), (int) ((gl.S1(gl.O(16.0f), gl.M(8.0f), aze.a((measureText - gl.M(40.0f)) / gl.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = this.H ? this.I : getWidth();
        float f = this.J ? this.K : this.h.e;
        RectF rectF = c0;
        Paint paint = this.e;
        if (f > 0.0f && !this.L) {
            paint.setColor(ctb.p1(tn.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, width, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = aze.a(this.W, 0.0f, 1.0f) * gl.S1(0.6f, 1.0f, f);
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
            float O = gl.O(1.33f);
            float O2 = gl.O(11.0f) + (width / 2.0f);
            float O3 = gl.O(10.0f);
            float O4 = gl.O(16.0f);
            gn gnVar = this.f;
            float max = Math.max(O4, gnVar.c() + gl.M(8.0f));
            float O5 = gl.O(9.333f);
            float O6 = gl.O(8.0f);
            float f3 = max / 2.0f;
            float f4 = O4 / 2.0f;
            rectF.set((O2 - f3) - O, (O3 - f4) - O, f3 + O2 + O, f4 + O3 + O);
            canvas.scale(f2, f2, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, ctb.Gm);
            rectF.inset(O, O);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(R.drawable.star).mutate();
                }
                rp8.d().f(0.0f, 0.0f, gl.M(96.0f), gl.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, rp8.d().e());
                int O7 = (int) (O2 - gl.O(7.0f));
                int O8 = (int) (O3 - gl.O(7.0f));
                this.M.setBounds(O7, O8, gl.M(14.0f) + O7, gl.M(14.0f) + O8);
                this.M.draw(canvas);
            } else {
                paint.setColor(yn2.f(this.r.e, ctb.w0(null, ctb.Yl, false), ctb.w0(null, ctb.r7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                gnVar.p(rectF);
                gnVar.draw(canvas);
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
        this.a.setTypeface(z ? gl.o1("fonts/rextrabold.ttf") : gl.o());
    }

    public final void g() {
        this.x = ctb.v0(ctb.Tl, this.d);
        this.s = ctb.v0(ctb.Rl, this.d);
        this.w = ctb.v0(ctb.Sl, this.d);
        a();
        invalidate();
    }

    public ne0 getBackupImageView() {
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
        u69 u69Var = this.b;
        u69Var.setScaleX(f);
        u69Var.setScaleY(f);
        ne0 ne0Var = this.c;
        if (ne0Var != null) {
            ne0Var.setScaleX(f);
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

    public void setTabAnimation(j25 j25Var) {
        this.E = j25Var;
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
        float M = gl.M(f);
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

    @Override // vsb
    public final void updateColors() {
        if (this.x == ctb.v0(ctb.Tl, this.d) && this.s == ctb.v0(ctb.Rl, this.d) && this.w == ctb.v0(ctb.Sl, this.d)) {
            return;
        }
        g();
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
