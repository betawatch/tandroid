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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class nm6 extends FrameLayout implements c76 {
    public final f8b H;
    public final TextView I;
    public final TextView J;
    public final nr2[] K;
    public final nr2[] L;
    public int M;
    public ValueAnimator N;
    public sm6 O;
    public final Paint P;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final jm6 h;
    public final LinearLayout n;
    public final f8b r;
    public final f8b s;
    public CharSequence w;
    public final yg0 x;
    public final le0 y;

    public nm6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.K = new nr2[1];
        this.L = new nr2[1];
        this.P = new Paint(1);
        this.c = i;
        this.d = z;
        jm6 jm6Var = new jm6(this, context);
        this.h = jm6Var;
        jm6Var.setOrientation(0);
        addView(jm6Var, eff.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.x = yg0Var;
        yg0Var.setRoundRadius(cn.M(11.0f));
        jm6Var.addView(yg0Var, eff.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        jm6Var.addView(linearLayout, eff.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, eff.o(-2, -2));
        f8b f8bVar = new f8b(context);
        this.r = f8bVar;
        f8bVar.setTextColor(-1);
        f8bVar.setTextSize(1, 14.0f);
        f8bVar.setGravity(3);
        f8bVar.setTypeface(cn.o());
        linearLayout2.addView(f8bVar, eff.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        f8b f8bVar2 = new f8b(context);
        this.s = f8bVar2;
        f8bVar2.setTextColor(d7c.q1(0.55f, -1));
        f8bVar2.setTextSize(1, 12.0f);
        f8bVar2.setGravity(5);
        linearLayout2.addView(f8bVar2, eff.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        f8b f8bVar3 = new f8b(context);
        this.H = f8bVar3;
        f8bVar3.setTextColor(-1);
        f8bVar3.setTextSize(1, 14.0f);
        f8bVar3.setShadowLayer(cn.M(2.5f), 0.0f, cn.M(1.5f), d7c.q1(0.6f, -16777216));
        v28.i(f8bVar3);
        linearLayout.addView(f8bVar3, eff.o(-2, -2));
        TextView textView = new TextView(context);
        this.I = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cn.M(4.66f), 0, cn.M(4.66f), 0);
        textView.setVisibility(8);
        jm6Var.addView(textView, eff.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.J = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        jm6Var.addView(textView2, eff.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                this.h.invalidate();
            }
        }
        sm6 sm6Var = this.O;
        if (sm6Var == null || this.e == null) {
            return;
        }
        this.M = sm6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new qg6(this, (byte) 4));
        this.N.addListener(new qo4((Object) this, (byte) 22));
        this.N.setDuration(350L);
        this.N.setInterpolator(k93.h);
        this.N.start();
    }

    @Override // c76
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // c76
    public final void e(Canvas canvas, float f) {
        jm6 jm6Var = this.h;
        if (jm6Var.getBackground() == null) {
            int q1 = d7c.q1(f * 0.5f, -16777216);
            Paint paint = this.P;
            paint.setColor(q1);
            RectF rectF = cn.P;
            rectF.set(jm6Var.getX(), jm6Var.getY(), jm6Var.getX() + jm6Var.getWidth(), jm6Var.getY() + jm6Var.getHeight());
            canvas.drawRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(sm6 sm6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.O = sm6Var;
        jm6 jm6Var = this.h;
        if ((sm6Var == null || this.M != sm6Var.a) && (valueAnimator = this.N) != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                jm6Var.invalidate();
            }
        }
        long j = sm6Var.c;
        yg0 yg0Var = this.x;
        le0 le0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User b2 = cq7.w1(i4).b2(Long.valueOf(sm6Var.c));
            le0Var.q(b2);
            yg0Var.g(b2, le0Var);
            str = lvc.l(b2);
        } else {
            TLRPC.Chat O0 = cq7.w1(i4).O0(Long.valueOf(-sm6Var.c));
            le0Var.p(O0);
            yg0Var.g(O0, le0Var);
            str = O0 == null ? "" : O0.title;
        }
        int b = ls5.b(i4, (int) sm6Var.g, 3);
        int b3 = ls5.b(i4, (int) sm6Var.g, 4);
        int b4 = ls5.b(i4, (int) sm6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z2 = sm6Var.b;
        String str3 = " ";
        boolean z3 = this.d;
        f8b f8bVar = this.H;
        if (!z2 || sm6Var.g > 0) {
            if (sm6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + sm6Var.h));
                z = z3;
                nr2 nr2Var = new nr2(0, new gh1(getContext(), sm6Var.h));
                nr2Var.s = cn.M(1.0f);
                spannableStringBuilder.setSpan(nr2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z3;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, f8bVar.getPaint(), cn.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new lm6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z3;
        }
        int b5 = ls5.b(i4, (int) sm6Var.g, 1);
        int b6 = ls5.b(i4, (int) sm6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = sm6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence k0 = qh7.k0(tL_textWithEntities, false, false, f8bVar.getPaint());
            this.w = k0;
            Typeface typeface = cn.a;
            if (k0 == null) {
                str2 = " ";
                subSequence = null;
            } else {
                int length = k0.length();
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        i2 = length;
                        break;
                    }
                    char charAt = k0.charAt(i5);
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
                    char charAt2 = k0.charAt(i6 - 1);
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
                subSequence = (i5 > 0 || i6 < k0.length()) ? k0.subSequence(i5, i6) : k0;
            }
            this.w = subSequence;
            if (subSequence.length() <= b5 || sm6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b5);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                co[] coVarArr = (co[]) spannable.getSpans(i3, charSequence.length(), co.class);
                p24[] p24VarArr = (p24[]) spannable.getSpans(i3, this.w.length(), p24.class);
                if (coVarArr.length + p24VarArr.length > b6 && !sm6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i7 = 0;
                    while (i7 < coVarArr.length) {
                        co[] coVarArr2 = coVarArr;
                        int i8 = i7;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(coVarArr2[i7])), Integer.valueOf(spannable.getSpanEnd(coVarArr2[i8]))));
                        i7 = i8 + 1;
                        coVarArr = coVarArr2;
                    }
                    int i9 = 0;
                    while (i9 < p24VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(p24VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(p24VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new gm6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b6; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!sm6Var.b) {
                this.w = cn.N2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            str2 = " ";
            this.w = "";
        }
        f8bVar.setText(s24.m(spannableStringBuilder, f8bVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!sm6Var.b || sm6Var.g > 0) ? 8 : 0);
        long j2 = sm6Var.g;
        TextView textView = this.J;
        TextView textView2 = this.I;
        if (j2 > 0) {
            boolean z4 = j2 >= 250;
            this.a = z4;
            jm6Var.setWillNotDraw(!z4);
            jm6Var.invalidate();
            f8bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = cn.M(13.0f);
            int i11 = d7c.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b3});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            jm6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (sm6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(d7c.Z(cn.M(13.0f), d7c.q1(0.25f, b4)));
                textView2.setText(eib.g1(false, "⭐️ ".concat(uo6.E(sm6Var.g, ',')), 0.75f, this.K, 0.0f, cn.M(0.66f), 1.0f));
                nr2 nr2Var2 = this.K[0];
                if (nr2Var2 != null) {
                    nr2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(eib.g1(false, "⭐️ ".concat(uo6.E(sm6Var.g, ',')), 0.75f, this.L, 0.0f, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (sm6Var.b) {
            this.a = false;
            jm6Var.setWillNotDraw(true);
            ShapeDrawable Z = d7c.Z(cn.M(13.0f), -16777216);
            this.e = Z;
            jm6Var.setBackground(Z);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(v28.K1);
            f8bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) im3.k(i4, sm6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) uo6.M0(2131748464, null));
            spannableStringBuilder2.setSpan(new km6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(uo6.M0(2131748467, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            jm6Var.setWillNotDraw(true);
            f8bVar.setShadowLayer(cn.M(2.5f), 0.0f, cn.M(1.5f), d7c.q1(0.6f, -16777216));
            this.e = null;
            jm6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        jm6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        nr2 nr2Var = this.K[0];
        if (nr2Var == null || nr2Var.a == z) {
            return;
        }
        nr2Var.a = z;
        this.I.invalidate();
    }

    @Override // c76
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        pl4.b(this, z);
    }
}
