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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hm6 extends FrameLayout implements v66 {
    public final y7b H;
    public final TextView I;
    public final TextView J;
    public final gr2[] K;
    public final gr2[] L;
    public int M;
    public ValueAnimator N;
    public mm6 O;
    public final Paint P;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final dm6 h;
    public final LinearLayout n;
    public final y7b r;
    public final y7b s;
    public CharSequence w;
    public final vg0 x;
    public final je0 y;

    public hm6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.K = new gr2[1];
        this.L = new gr2[1];
        this.P = new Paint(1);
        this.c = i;
        this.d = z;
        dm6 dm6Var = new dm6(this, context);
        this.h = dm6Var;
        dm6Var.setOrientation(0);
        addView(dm6Var, hyg.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new je0((bqd) null);
        vg0 vg0Var = new vg0(context);
        this.x = vg0Var;
        vg0Var.setRoundRadius(an.M(11.0f));
        dm6Var.addView(vg0Var, hyg.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        dm6Var.addView(linearLayout, hyg.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, hyg.o(-2, -2));
        y7b y7bVar = new y7b(context);
        this.r = y7bVar;
        y7bVar.setTextColor(-1);
        y7bVar.setTextSize(1, 14.0f);
        y7bVar.setGravity(3);
        y7bVar.setTypeface(an.o());
        linearLayout2.addView(y7bVar, hyg.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        y7b y7bVar2 = new y7b(context);
        this.s = y7bVar2;
        y7bVar2.setTextColor(fqd.q1(0.55f, -1));
        y7bVar2.setTextSize(1, 12.0f);
        y7bVar2.setGravity(5);
        linearLayout2.addView(y7bVar2, hyg.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        y7b y7bVar3 = new y7b(context);
        this.H = y7bVar3;
        y7bVar3.setTextColor(-1);
        y7bVar3.setTextSize(1, 14.0f);
        y7bVar3.setShadowLayer(an.M(2.5f), 0.0f, an.M(1.5f), fqd.q1(0.6f, -16777216));
        q28.i(y7bVar3);
        linearLayout.addView(y7bVar3, hyg.o(-2, -2));
        TextView textView = new TextView(context);
        this.I = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(an.M(4.66f), 0, an.M(4.66f), 0);
        textView.setVisibility(8);
        dm6Var.addView(textView, hyg.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.J = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        dm6Var.addView(textView2, hyg.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        mm6 mm6Var = this.O;
        if (mm6Var == null || this.e == null) {
            return;
        }
        this.M = mm6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new jg6(this, (byte) 4));
        this.N.addListener(new io4((Object) this, (byte) 22));
        this.N.setDuration(350L);
        this.N.setInterpolator(c93.h);
        this.N.start();
    }

    @Override // v66
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // v66
    public final void e(Canvas canvas, float f) {
        dm6 dm6Var = this.h;
        if (dm6Var.getBackground() == null) {
            int q1 = fqd.q1(f * 0.5f, -16777216);
            Paint paint = this.P;
            paint.setColor(q1);
            RectF rectF = an.P;
            rectF.set(dm6Var.getX(), dm6Var.getY(), dm6Var.getX() + dm6Var.getWidth(), dm6Var.getY() + dm6Var.getHeight());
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

    public void set(mm6 mm6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.O = mm6Var;
        dm6 dm6Var = this.h;
        if ((mm6Var == null || this.M != mm6Var.a) && (valueAnimator = this.N) != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                dm6Var.invalidate();
            }
        }
        long j = mm6Var.c;
        vg0 vg0Var = this.x;
        je0 je0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User b2 = wp7.w1(i4).b2(Long.valueOf(mm6Var.c));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
            str = nee.l(b2);
        } else {
            TLRPC.Chat O0 = wp7.w1(i4).O0(Long.valueOf(-mm6Var.c));
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
            str = O0 == null ? "" : O0.title;
        }
        int b = es5.b(i4, (int) mm6Var.g, 3);
        int b3 = es5.b(i4, (int) mm6Var.g, 4);
        int b4 = es5.b(i4, (int) mm6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z2 = mm6Var.b;
        String str3 = " ";
        boolean z3 = this.d;
        y7b y7bVar = this.H;
        if (!z2 || mm6Var.g > 0) {
            if (mm6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + mm6Var.h));
                z = z3;
                gr2 gr2Var = new gr2(0, new bh1(getContext(), mm6Var.h));
                gr2Var.s = an.M(1.0f);
                spannableStringBuilder.setSpan(gr2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z3;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, y7bVar.getPaint(), an.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new fm6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new wae(an.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z3;
        }
        int b5 = es5.b(i4, (int) mm6Var.g, 1);
        int b6 = es5.b(i4, (int) mm6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = mm6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence k0 = hh7.k0(tL_textWithEntities, false, false, y7bVar.getPaint());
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
            if (subSequence.length() <= b5 || mm6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b5);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                ao[] aoVarArr = (ao[]) spannable.getSpans(i3, charSequence.length(), ao.class);
                l24[] l24VarArr = (l24[]) spannable.getSpans(i3, this.w.length(), l24.class);
                if (aoVarArr.length + l24VarArr.length > b6 && !mm6Var.b) {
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
                    while (i9 < l24VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(l24VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(l24VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new am6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b6; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!mm6Var.b) {
                this.w = an.O2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            str2 = " ";
            this.w = "";
        }
        y7bVar.setText(o24.m(spannableStringBuilder, y7bVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!mm6Var.b || mm6Var.g > 0) ? 8 : 0);
        long j2 = mm6Var.g;
        TextView textView = this.J;
        TextView textView2 = this.I;
        if (j2 > 0) {
            boolean z4 = j2 >= 250;
            this.a = z4;
            dm6Var.setWillNotDraw(!z4);
            dm6Var.invalidate();
            y7bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = an.M(13.0f);
            int i11 = fqd.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b3});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            dm6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (mm6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(fqd.Z(an.M(13.0f), fqd.q1(0.25f, b4)));
                textView2.setText(xhb.g1(false, "⭐️ ".concat(oo6.E(mm6Var.g, ',')), 0.75f, this.K, 0.0f, an.M(0.66f), 1.0f));
                gr2 gr2Var2 = this.K[0];
                if (gr2Var2 != null) {
                    gr2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(xhb.g1(false, "⭐️ ".concat(oo6.E(mm6Var.g, ',')), 0.75f, this.L, 0.0f, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (mm6Var.b) {
            this.a = false;
            dm6Var.setWillNotDraw(true);
            ShapeDrawable Z = fqd.Z(an.M(13.0f), -16777216);
            this.e = Z;
            dm6Var.setBackground(Z);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(q28.K1);
            y7bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) cm3.k(i4, mm6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) oo6.M0(2131748464, null));
            spannableStringBuilder2.setSpan(new em6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(oo6.M0(2131748467, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            dm6Var.setWillNotDraw(true);
            y7bVar.setShadowLayer(an.M(2.5f), 0.0f, an.M(1.5f), fqd.q1(0.6f, -16777216));
            this.e = null;
            dm6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        dm6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        gr2 gr2Var = this.K[0];
        if (gr2Var == null || gr2Var.a == z) {
            return;
        }
        gr2Var.a = z;
        this.I.invalidate();
    }

    @Override // v66
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        jl4.b(this, z);
    }
}
