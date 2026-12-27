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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jm6 extends FrameLayout implements x66 {
    public final x8b H;
    public final TextView I;
    public final TextView J;
    public final hr2[] K;
    public final hr2[] L;
    public int M;
    public ValueAnimator N;
    public om6 O;
    public final Paint P;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final fm6 h;
    public final LinearLayout n;
    public final x8b r;
    public final x8b s;
    public CharSequence w;
    public final vg0 x;
    public final je0 y;

    public jm6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.K = new hr2[1];
        this.L = new hr2[1];
        this.P = new Paint(1);
        this.c = i;
        this.d = z;
        fm6 fm6Var = new fm6(this, context);
        this.h = fm6Var;
        fm6Var.setOrientation(0);
        addView(fm6Var, tzg.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.x = vg0Var;
        vg0Var.setRoundRadius(an.M(11.0f));
        fm6Var.addView(vg0Var, tzg.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        fm6Var.addView(linearLayout, tzg.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, tzg.o(-2, -2));
        x8b x8bVar = new x8b(context);
        this.r = x8bVar;
        x8bVar.setTextColor(-1);
        x8bVar.setTextSize(1, 14.0f);
        x8bVar.setGravity(3);
        x8bVar.setTypeface(an.o());
        linearLayout2.addView(x8bVar, tzg.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        x8b x8bVar2 = new x8b(context);
        this.s = x8bVar2;
        x8bVar2.setTextColor(ord.q1(0.55f, -1));
        x8bVar2.setTextSize(1, 12.0f);
        x8bVar2.setGravity(5);
        linearLayout2.addView(x8bVar2, tzg.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        x8b x8bVar3 = new x8b(context);
        this.H = x8bVar3;
        x8bVar3.setTextColor(-1);
        x8bVar3.setTextSize(1, 14.0f);
        x8bVar3.setShadowLayer(an.M(2.5f), 0.0f, an.M(1.5f), ord.q1(0.6f, -16777216));
        e38.i(x8bVar3);
        linearLayout.addView(x8bVar3, tzg.o(-2, -2));
        TextView textView = new TextView(context);
        this.I = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(an.M(4.66f), 0, an.M(4.66f), 0);
        textView.setVisibility(8);
        fm6Var.addView(textView, tzg.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.J = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        fm6Var.addView(textView2, tzg.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        om6 om6Var = this.O;
        if (om6Var == null || this.e == null) {
            return;
        }
        this.M = om6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new lg6(this, (byte) 4));
        this.N.addListener(new jo4((Object) this, (byte) 22));
        this.N.setDuration(350L);
        this.N.setInterpolator(d93.h);
        this.N.start();
    }

    @Override // x66
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // x66
    public final void e(Canvas canvas, float f) {
        fm6 fm6Var = this.h;
        if (fm6Var.getBackground() == null) {
            int q1 = ord.q1(f * 0.5f, -16777216);
            Paint paint = this.P;
            paint.setColor(q1);
            RectF rectF = an.P;
            rectF.set(fm6Var.getX(), fm6Var.getY(), fm6Var.getX() + fm6Var.getWidth(), fm6Var.getY() + fm6Var.getHeight());
            canvas.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(om6 om6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.O = om6Var;
        fm6 fm6Var = this.h;
        if ((om6Var == null || this.M != om6Var.a) && (valueAnimator = this.N) != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                fm6Var.invalidate();
            }
        }
        long j = om6Var.c;
        vg0 vg0Var = this.x;
        je0 je0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User b2 = kq7.w1(i4).b2(Long.valueOf(om6Var.c));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
            str = zfe.l(b2);
        } else {
            TLRPC.Chat O0 = kq7.w1(i4).O0(Long.valueOf(-om6Var.c));
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
            str = O0 == null ? "" : O0.title;
        }
        int b = gs5.b(i4, (int) om6Var.g, 3);
        int b3 = gs5.b(i4, (int) om6Var.g, 4);
        int b4 = gs5.b(i4, (int) om6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z2 = om6Var.b;
        String str3 = " ";
        boolean z3 = this.d;
        x8b x8bVar = this.H;
        if (!z2 || om6Var.g > 0) {
            if (om6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + om6Var.h));
                z = z3;
                hr2 hr2Var = new hr2(0, new ch1(getContext(), om6Var.h));
                hr2Var.s = an.M(1.0f);
                spannableStringBuilder.setSpan(hr2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z3;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, x8bVar.getPaint(), an.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new hm6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z3;
        }
        int b5 = gs5.b(i4, (int) om6Var.g, 1);
        int b6 = gs5.b(i4, (int) om6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = om6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence k0 = vh7.k0(tL_textWithEntities, false, false, x8bVar.getPaint());
            this.w = k0;
            Typeface typeface = an.a;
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
            if (subSequence.length() <= b5 || om6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b5);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                ao[] aoVarArr = (ao[]) spannable.getSpans(i3, charSequence.length(), ao.class);
                m24[] m24VarArr = (m24[]) spannable.getSpans(i3, this.w.length(), m24.class);
                if (aoVarArr.length + m24VarArr.length > b6 && !om6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i7 = 0;
                    while (i7 < aoVarArr.length) {
                        ao[] aoVarArr2 = aoVarArr;
                        int i8 = i7;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(aoVarArr2[i7])), Integer.valueOf(spannable.getSpanEnd(aoVarArr2[i8]))));
                        i7 = i8 + 1;
                        aoVarArr = aoVarArr2;
                    }
                    int i9 = 0;
                    while (i9 < m24VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(m24VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(m24VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new cm6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b6; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!om6Var.b) {
                this.w = an.O2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            str2 = " ";
            this.w = "";
        }
        x8bVar.setText(p24.m(spannableStringBuilder, x8bVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!om6Var.b || om6Var.g > 0) ? 8 : 0);
        long j2 = om6Var.g;
        TextView textView = this.J;
        TextView textView2 = this.I;
        if (j2 > 0) {
            boolean z4 = j2 >= 250;
            this.a = z4;
            fm6Var.setWillNotDraw(!z4);
            fm6Var.invalidate();
            x8bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = an.M(13.0f);
            int i11 = ord.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b3});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            fm6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (om6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(ord.Z(an.M(13.0f), ord.q1(0.25f, b4)));
                textView2.setText(wib.g1(false, "⭐️ ".concat(qo6.E(om6Var.g, ',')), 0.75f, this.K, 0.0f, an.M(0.66f), 1.0f));
                hr2 hr2Var2 = this.K[0];
                if (hr2Var2 != null) {
                    hr2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(wib.g1(false, "⭐️ ".concat(qo6.E(om6Var.g, ',')), 0.75f, this.L, 0.0f, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (om6Var.b) {
            this.a = false;
            fm6Var.setWillNotDraw(true);
            ShapeDrawable Z = ord.Z(an.M(13.0f), -16777216);
            this.e = Z;
            fm6Var.setBackground(Z);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(e38.K1);
            x8bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) dm3.k(i4, om6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) qo6.M0(2131748464, null));
            spannableStringBuilder2.setSpan(new gm6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(qo6.M0(2131748467, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            fm6Var.setWillNotDraw(true);
            x8bVar.setShadowLayer(an.M(2.5f), 0.0f, an.M(1.5f), ord.q1(0.6f, -16777216));
            this.e = null;
            fm6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        fm6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        hr2 hr2Var = this.K[0];
        if (hr2Var == null || hr2Var.a == z) {
            return;
        }
        hr2Var.a = z;
        this.I.invalidate();
    }

    @Override // x66
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        kl4.b(this, z);
    }
}
