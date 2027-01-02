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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ra6 extends FrameLayout implements tv5 {
    public final coa H;
    public final TextView I;
    public final TextView J;
    public final jm2[] K;
    public final jm2[] L;
    public int M;
    public ValueAnimator N;
    public wa6 O;
    public final Paint P;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final na6 h;
    public final LinearLayout n;
    public final coa r;
    public final coa s;
    public CharSequence w;
    public final vf0 x;
    public final md0 y;

    public ra6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.K = new jm2[1];
        this.L = new jm2[1];
        this.P = new Paint(1);
        this.c = i;
        this.d = z;
        na6 na6Var = new na6(this, context);
        this.h = na6Var;
        na6Var.setOrientation(0);
        addView(na6Var, f2i.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.x = vf0Var;
        vf0Var.setRoundRadius(pm.M(11.0f));
        na6Var.addView(vf0Var, f2i.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        na6Var.addView(linearLayout, f2i.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, f2i.o(-2, -2));
        coa coaVar = new coa(context);
        this.r = coaVar;
        coaVar.setTextColor(-1);
        coaVar.setTextSize(1, 14.0f);
        coaVar.setGravity(3);
        coaVar.setTypeface(pm.o());
        linearLayout2.addView(coaVar, f2i.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        coa coaVar2 = new coa(context);
        this.s = coaVar2;
        coaVar2.setTextColor(eve.q1(0.55f, -1));
        coaVar2.setTextSize(1, 12.0f);
        coaVar2.setGravity(5);
        linearLayout2.addView(coaVar2, f2i.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        coa coaVar3 = new coa(context);
        this.H = coaVar3;
        coaVar3.setTextColor(-1);
        coaVar3.setTextSize(1, 14.0f);
        coaVar3.setShadowLayer(pm.M(2.5f), 0.0f, pm.M(1.5f), eve.q1(0.6f, -16777216));
        jq7.i(coaVar3);
        linearLayout.addView(coaVar3, f2i.o(-2, -2));
        TextView textView = new TextView(context);
        this.I = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pm.M(4.66f), 0, pm.M(4.66f), 0);
        textView.setVisibility(8);
        na6Var.addView(textView, f2i.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.J = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        na6Var.addView(textView2, f2i.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        wa6 wa6Var = this.O;
        if (wa6Var == null || this.e == null) {
            return;
        }
        this.M = wa6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new x46(this, (byte) 4));
        this.N.addListener(new xe4((Object) this, (byte) 23));
        this.N.setDuration(350L);
        this.N.setInterpolator(q33.h);
        this.N.start();
    }

    @Override // tv5
    public final void c(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // tv5
    public final void d(Canvas canvas, float f) {
        na6 na6Var = this.h;
        if (na6Var.getBackground() == null) {
            int q1 = eve.q1(f * 0.5f, -16777216);
            Paint paint = this.P;
            paint.setColor(q1);
            RectF rectF = pm.P;
            rectF.set(na6Var.getX(), na6Var.getY(), na6Var.getX() + na6Var.getWidth(), na6Var.getY() + na6Var.getHeight());
            canvas.drawRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(wa6 wa6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        int i2;
        CharSequence charSequence;
        boolean z2;
        int i3;
        int i4;
        CharSequence subSequence;
        int i5;
        this.O = wa6Var;
        na6 na6Var = this.h;
        if ((wa6Var == null || this.M != wa6Var.a) && (valueAnimator = this.N) != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                na6Var.invalidate();
            }
        }
        long j = wa6Var.c;
        vf0 vf0Var = this.x;
        md0 md0Var = this.y;
        int i6 = this.c;
        if (j >= 0) {
            w8d b2 = rd7.w1(i6).b2(Long.valueOf(wa6Var.c));
            md0Var.p(b2);
            vf0Var.h(b2, md0Var);
            str = hif.l(b2);
        } else {
            jlb O0 = rd7.w1(i6).O0(Long.valueOf(-wa6Var.c));
            md0Var.o(O0);
            vf0Var.h(O0, md0Var);
            str = O0 == null ? "" : O0.title;
        }
        int b = czh.b(i6, (int) wa6Var.g, 3);
        int b3 = czh.b(i6, (int) wa6Var.g, 4);
        int b4 = czh.b(i6, (int) wa6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = wa6Var.b;
        boolean z4 = this.d;
        coa coaVar = this.H;
        if (!z3 || wa6Var.g > 0) {
            if (wa6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + wa6Var.h));
                z = z4;
                jm2 jm2Var = new jm2(0, new ze1(getContext(), wa6Var.h));
                jm2Var.s = pm.M(1.0f);
                spannableStringBuilder.setSpan(jm2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, coaVar.getPaint(), pm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 0;
                i2 = 33;
                spannableStringBuilder.setSpan(new pa6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 0;
                i2 = 33;
            }
            spannableStringBuilder.setSpan(new wef(pm.o()), i, spannableStringBuilder.length(), i2);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z4;
        }
        int b5 = czh.b(i6, (int) wa6Var.g, 1);
        int b6 = czh.b(i6, (int) wa6Var.g, 2);
        h1d h1dVar = wa6Var.f;
        if (h1dVar != null) {
            z2 = true;
            CharSequence k0 = n57.k0(h1dVar, false, false, coaVar.getPaint());
            this.w = k0;
            Typeface typeface = pm.a;
            if (k0 == null) {
                charSequence = " ";
                i3 = i6;
                subSequence = null;
            } else {
                int length = k0.length();
                charSequence = " ";
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        i4 = length;
                        break;
                    }
                    char charAt = k0.charAt(i7);
                    if (!Character.isWhitespace(charAt)) {
                        i4 = length;
                        if (charAt != 10240 && charAt != 12644 && charAt != 65440) {
                            break;
                        }
                    } else {
                        i4 = length;
                    }
                    i7++;
                    length = i4;
                }
                int i8 = i4;
                while (true) {
                    if (i7 >= i8) {
                        i3 = i6;
                        break;
                    }
                    char charAt2 = k0.charAt(i8 - 1);
                    if (!Character.isWhitespace(charAt2)) {
                        i3 = i6;
                        if (charAt2 != 10240 && charAt2 != 12644 && charAt2 != 65440) {
                            break;
                        }
                    } else {
                        i3 = i6;
                    }
                    i8--;
                    i6 = i3;
                }
                subSequence = (i7 > 0 || i8 < k0.length()) ? k0.subSequence(i7, i8) : k0;
            }
            this.w = subSequence;
            if (subSequence.length() <= b5 || wa6Var.b) {
                i5 = 0;
            } else {
                i5 = 0;
                this.w = this.w.subSequence(0, b5);
            }
            CharSequence charSequence2 = this.w;
            if (charSequence2 instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence2;
                pn[] pnVarArr = (pn[]) spannable.getSpans(i5, charSequence2.length(), pn.class);
                iw3[] iw3VarArr = (iw3[]) spannable.getSpans(i5, this.w.length(), iw3.class);
                if (pnVarArr.length + iw3VarArr.length > b6 && !wa6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < pnVarArr.length) {
                        pn[] pnVarArr2 = pnVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(pnVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(pnVarArr2[i10]))));
                        i9 = i10 + 1;
                        pnVarArr = pnVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < iw3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(iw3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(iw3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new ia6((byte) 3));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b6; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!wa6Var.b) {
                this.w = pm.O2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            charSequence = " ";
            z2 = true;
            i3 = i6;
            this.w = "";
        }
        coaVar.setText(lw3.m(spannableStringBuilder, coaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!wa6Var.b || wa6Var.g > 0) ? 8 : 0);
        long j2 = wa6Var.g;
        TextView textView = this.J;
        TextView textView2 = this.I;
        if (j2 > 0) {
            boolean z5 = j2 >= 250 ? z2 : false;
            this.a = z5;
            na6Var.setWillNotDraw(!z5);
            na6Var.invalidate();
            coaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = pm.M(13.0f);
            int i13 = eve.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b3});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            na6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = !z ? 0.65f : 1.0f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (wa6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(eve.Z(pm.M(13.0f), eve.q1(0.25f, b4)));
                textView2.setText(oxa.g1(false, "⭐️ ".concat(md6.E(wa6Var.g, ',')), 0.75f, this.K, 0.0f, pm.M(0.66f), 1.0f));
                jm2 jm2Var2 = this.K[0];
                if (jm2Var2 != null) {
                    jm2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(oxa.g1(false, "⭐️ ".concat(md6.E(wa6Var.g, ',')), 0.75f, this.L, 0.0f, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (wa6Var.b) {
            this.a = false;
            na6Var.setWillNotDraw(z2);
            ShapeDrawable Z = eve.Z(pm.M(13.0f), -16777216);
            this.e = Z;
            na6Var.setBackground(Z);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(jq7.K1);
            coaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) pth.k(i3, wa6Var.c));
            spannableStringBuilder2.append(charSequence);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) md6.M0(2131748461, null));
            spannableStringBuilder2.setSpan(new oa6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(md6.M0(2131748464, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            na6Var.setWillNotDraw(true);
            coaVar.setShadowLayer(pm.M(2.5f), 0.0f, pm.M(1.5f), eve.q1(0.6f, -16777216));
            this.e = null;
            na6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        na6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        jm2 jm2Var = this.K[0];
        if (jm2Var == null || jm2Var.a == z) {
            return;
        }
        jm2Var.a = z;
        this.I.invalidate();
    }

    @Override // tv5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        vd4.a(this, z);
    }
}
