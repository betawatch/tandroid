// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nc6 extends FrameLayout implements gx5 {
    public final sua E;
    public final TextView F;
    public final TextView G;
    public final zn2[] H;
    public final zn2[] I;
    public int J;
    public ValueAnimator K;
    public sc6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final jc6 h;
    public final LinearLayout n;
    public final sua r;
    public final sua s;
    public CharSequence w;
    public final ne0 x;
    public final bc0 y;

    public nc6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new zn2[1];
        this.I = new zn2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        jc6 jc6Var = new jc6(this, context);
        this.h = jc6Var;
        jc6Var.setOrientation(0);
        addView(jc6Var, vxe.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.x = ne0Var;
        ne0Var.setRoundRadius(gl.M(11.0f));
        jc6Var.addView(ne0Var, vxe.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        jc6Var.addView(linearLayout, vxe.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, vxe.o(-2, -2));
        sua suaVar = new sua(context);
        this.r = suaVar;
        suaVar.setTextColor(-1);
        suaVar.setTextSize(1, 14.0f);
        suaVar.setGravity(3);
        suaVar.setTypeface(gl.o());
        linearLayout2.addView(suaVar, vxe.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        sua suaVar2 = new sua(context);
        this.s = suaVar2;
        suaVar2.setTextColor(etb.p1(0.55f, -1));
        suaVar2.setTextSize(1, 12.0f);
        suaVar2.setGravity(5);
        linearLayout2.addView(suaVar2, vxe.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        sua suaVar3 = new sua(context);
        this.E = suaVar3;
        suaVar3.setTextColor(-1);
        suaVar3.setTextSize(1, 14.0f);
        suaVar3.setShadowLayer(gl.M(2.5f), 0.0f, gl.M(1.5f), etb.p1(0.6f, -16777216));
        or7.i(suaVar3);
        linearLayout.addView(suaVar3, vxe.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(4.66f), 0, gl.M(4.66f), 0);
        textView.setVisibility(8);
        jc6Var.addView(textView, vxe.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        jc6Var.addView(textView2, vxe.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                this.h.invalidate();
            }
        }
        sc6 sc6Var = this.L;
        if (sc6Var == null || this.e == null) {
            return;
        }
        this.J = sc6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new ch4((Object) this, (byte) 25));
        this.K.addListener(new fd5((Object) this, (byte) 13));
        this.K.setDuration(350L);
        this.K.setInterpolator(q53.h);
        this.K.start();
    }

    @Override // gx5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // gx5
    public final void f(Canvas canvas, float f) {
        jc6 jc6Var = this.h;
        if (jc6Var.getBackground() == null) {
            int p1 = etb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = gl.P;
            rectF.set(jc6Var.getX(), jc6Var.getY(), jc6Var.getX() + jc6Var.getWidth(), jc6Var.getY() + jc6Var.getHeight());
            canvas.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(sc6 sc6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        boolean z2;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.L = sc6Var;
        jc6 jc6Var = this.h;
        if ((sc6Var == null || this.J != sc6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                jc6Var.invalidate();
            }
        }
        long j = sc6Var.c;
        ne0 ne0Var = this.x;
        bc0 bc0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(sc6Var.c));
            bc0Var.q(X1);
            ne0Var.g(X1, bc0Var);
            str = rgc.l(X1);
        } else {
            TLRPC.Chat M0 = fg7.s1(i4).M0(Long.valueOf(-sc6Var.c));
            bc0Var.p(M0);
            ne0Var.g(M0, bc0Var);
            str = M0 == null ? "" : M0.title;
        }
        int b = dj5.b(i4, (int) sc6Var.g, 3);
        int b2 = dj5.b(i4, (int) sc6Var.g, 4);
        int b3 = dj5.b(i4, (int) sc6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = sc6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        sua suaVar = this.E;
        if (!z3 || sc6Var.g > 0) {
            if (sc6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + sc6Var.h));
                z = z4;
                zn2 zn2Var = new zn2(0, new se1(getContext(), sc6Var.h));
                zn2Var.s = gl.M(1.0f);
                spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, suaVar.getPaint(), gl.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new lc6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new edc(gl.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z4;
        }
        int b4 = dj5.b(i4, (int) sc6Var.g, 1);
        int b5 = dj5.b(i4, (int) sc6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = sc6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = z77.j0(tL_textWithEntities, false, false, suaVar.getPaint());
            this.w = j0;
            Typeface typeface = gl.a;
            if (j0 == null) {
                z2 = true;
                str2 = " ";
                subSequence = null;
            } else {
                int length = j0.length();
                z2 = true;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        i2 = length;
                        break;
                    }
                    char charAt = j0.charAt(i5);
                    if (!Character.isWhitespace(charAt)) {
                        i2 = length;
                        if (charAt != 10240 && charAt != 12644 && charAt != 65440) {
                            break;
                        }
                    } else {
                        i2 = length;
                    }
                    i5++;
                    length = i2;
                }
                int i6 = i2;
                while (true) {
                    if (i5 >= i6) {
                        str2 = str3;
                        break;
                    }
                    char charAt2 = j0.charAt(i6 - 1);
                    if (!Character.isWhitespace(charAt2)) {
                        str2 = str3;
                        if (charAt2 != 10240 && charAt2 != 12644 && charAt2 != 65440) {
                            break;
                        }
                    } else {
                        str2 = str3;
                    }
                    i6--;
                    str3 = str2;
                }
                subSequence = (i5 > 0 || i6 < j0.length()) ? j0.subSequence(i5, i6) : j0;
            }
            this.w = subSequence;
            if (subSequence.length() <= b4 || sc6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b4);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                gm[] gmVarArr = (gm[]) spannable.getSpans(i3, charSequence.length(), gm.class);
                vw3[] vw3VarArr = (vw3[]) spannable.getSpans(i3, this.w.length(), vw3.class);
                if (gmVarArr.length + vw3VarArr.length > b5 && !sc6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i7 = 0;
                    while (i7 < gmVarArr.length) {
                        gm[] gmVarArr2 = gmVarArr;
                        int i8 = i7;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(gmVarArr2[i7])), Integer.valueOf(spannable.getSpanEnd(gmVarArr2[i8]))));
                        i7 = i8 + 1;
                        gmVarArr = gmVarArr2;
                    }
                    int i9 = 0;
                    while (i9 < vw3VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(vw3VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(vw3VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new ic6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!sc6Var.b) {
                this.w = gl.K2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        suaVar.setText(yw3.m(spannableStringBuilder, suaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!sc6Var.b || sc6Var.g > 0) ? 8 : 0);
        long j2 = sc6Var.g;
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (j2 > 0) {
            boolean z5 = j2 >= 250 ? z2 : false;
            this.a = z5;
            jc6Var.setWillNotDraw(!z5);
            jc6Var.invalidate();
            suaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = gl.M(13.0f);
            int i11 = etb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            jc6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (sc6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(etb.b0(gl.M(13.0f), etb.p1(0.25f, b3)));
                textView2.setText(m4b.Y0(false, "⭐️ ".concat(ue6.E(sc6Var.g, ',')), 0.75f, this.H, gl.M(0.66f), 1.0f));
                zn2 zn2Var2 = this.H[0];
                if (zn2Var2 != null) {
                    zn2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(m4b.Y0(false, "⭐️ ".concat(ue6.E(sc6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (sc6Var.b) {
            this.a = false;
            jc6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = etb.b0(gl.M(13.0f), -16777216);
            this.e = b0;
            jc6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(or7.K1);
            suaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) bh3.k(i4, sc6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) ue6.M0(2131748568, null));
            spannableStringBuilder2.setSpan(new kc6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(ue6.M0(2131748571, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            jc6Var.setWillNotDraw(true);
            suaVar.setShadowLayer(gl.M(2.5f), 0.0f, gl.M(1.5f), etb.p1(0.6f, -16777216));
            this.e = null;
            jc6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        jc6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        zn2 zn2Var = this.H[0];
        if (zn2Var == null || zn2Var.a == z) {
            return;
        }
        zn2Var.a = z;
        this.F.invalidate();
    }

    @Override // gx5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        nf4.a(this, z);
    }
}
