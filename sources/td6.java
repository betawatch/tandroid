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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class td6 extends FrameLayout implements my5 {
    public final ywa E;
    public final TextView F;
    public final TextView G;
    public final no2[] H;
    public final no2[] I;
    public int J;
    public ValueAnimator K;
    public yd6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final od6 h;
    public final LinearLayout n;
    public final ywa r;
    public final ywa s;
    public CharSequence w;
    public final bf0 x;
    public final pc0 y;

    public td6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new no2[1];
        this.I = new no2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        od6 od6Var = new od6(this, context);
        this.h = od6Var;
        od6Var.setOrientation(0);
        addView(od6Var, j0f.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.x = bf0Var;
        bf0Var.setRoundRadius(pl.M(11.0f));
        od6Var.addView(bf0Var, j0f.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        od6Var.addView(linearLayout, j0f.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, j0f.o(-2, -2));
        ywa ywaVar = new ywa(context);
        this.r = ywaVar;
        ywaVar.setTextColor(-1);
        ywaVar.setTextSize(1, 14.0f);
        ywaVar.setGravity(3);
        ywaVar.setTypeface(pl.o());
        linearLayout2.addView(ywaVar, j0f.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        ywa ywaVar2 = new ywa(context);
        this.s = ywaVar2;
        ywaVar2.setTextColor(lvb.p1(0.55f, -1));
        ywaVar2.setTextSize(1, 12.0f);
        ywaVar2.setGravity(5);
        linearLayout2.addView(ywaVar2, j0f.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        ywa ywaVar3 = new ywa(context);
        this.E = ywaVar3;
        ywaVar3.setTextColor(-1);
        ywaVar3.setTextSize(1, 14.0f);
        ywaVar3.setShadowLayer(pl.M(2.5f), 0.0f, pl.M(1.5f), lvb.p1(0.6f, -16777216));
        rt7.i(ywaVar3);
        linearLayout.addView(ywaVar3, j0f.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pl.M(4.66f), 0, pl.M(4.66f), 0);
        textView.setVisibility(8);
        od6Var.addView(textView, j0f.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        od6Var.addView(textView2, j0f.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        yd6 yd6Var = this.L;
        if (yd6Var == null || this.e == null) {
            return;
        }
        this.J = yd6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new zb4((Object) this, (byte) 29));
        this.K.addListener(new sw4((Object) this, (byte) 17));
        this.K.setDuration(350L);
        this.K.setInterpolator(j63.h);
        this.K.start();
    }

    @Override // my5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // my5
    public final void f(Canvas canvas, float f) {
        od6 od6Var = this.h;
        if (od6Var.getBackground() == null) {
            int p1 = lvb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = pl.P;
            rectF.set(od6Var.getX(), od6Var.getY(), od6Var.getX() + od6Var.getWidth(), od6Var.getY() + od6Var.getHeight());
            canvas.drawRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(yd6 yd6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        boolean z2;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.L = yd6Var;
        od6 od6Var = this.h;
        if ((yd6Var == null || this.J != yd6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                od6Var.invalidate();
            }
        }
        long j = yd6Var.c;
        bf0 bf0Var = this.x;
        pc0 pc0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User X1 = kh7.s1(i4).X1(Long.valueOf(yd6Var.c));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
            str = bjc.l(X1);
        } else {
            TLRPC.Chat M0 = kh7.s1(i4).M0(Long.valueOf(-yd6Var.c));
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
            str = M0 == null ? "" : M0.title;
        }
        int b = hk5.b(i4, (int) yd6Var.g, 3);
        int b2 = hk5.b(i4, (int) yd6Var.g, 4);
        int b3 = hk5.b(i4, (int) yd6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = yd6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        ywa ywaVar = this.E;
        if (!z3 || yd6Var.g > 0) {
            if (yd6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + yd6Var.h));
                z = z4;
                no2 no2Var = new no2(0, new ff1(getContext(), yd6Var.h));
                no2Var.s = pl.M(1.0f);
                spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, ywaVar.getPaint(), pl.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new rd6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z4;
        }
        int b4 = hk5.b(i4, (int) yd6Var.g, 1);
        int b5 = hk5.b(i4, (int) yd6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = yd6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = e97.j0(tL_textWithEntities, false, false, ywaVar.getPaint());
            this.w = j0;
            Typeface typeface = pl.a;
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
            if (subSequence.length() <= b4 || yd6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b4);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                pm[] pmVarArr = (pm[]) spannable.getSpans(i3, charSequence.length(), pm.class);
                rx3[] rx3VarArr = (rx3[]) spannable.getSpans(i3, this.w.length(), rx3.class);
                if (pmVarArr.length + rx3VarArr.length > b5 && !yd6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i7 = 0;
                    while (i7 < pmVarArr.length) {
                        pm[] pmVarArr2 = pmVarArr;
                        int i8 = i7;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(pmVarArr2[i7])), Integer.valueOf(spannable.getSpanEnd(pmVarArr2[i8]))));
                        i7 = i8 + 1;
                        pmVarArr = pmVarArr2;
                    }
                    int i9 = 0;
                    while (i9 < rx3VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(rx3VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(rx3VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new nd6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!yd6Var.b) {
                this.w = pl.L2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        ywaVar.setText(ux3.m(spannableStringBuilder, ywaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!yd6Var.b || yd6Var.g > 0) ? 8 : 0);
        long j2 = yd6Var.g;
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (j2 > 0) {
            boolean z5 = j2 >= 250 ? z2 : false;
            this.a = z5;
            od6Var.setWillNotDraw(!z5);
            od6Var.invalidate();
            ywaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = pl.M(13.0f);
            int i11 = lvb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            od6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (yd6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(lvb.b0(pl.M(13.0f), lvb.p1(0.25f, b3)));
                textView2.setText(t6b.Y0(false, "⭐️ ".concat(ag6.E(yd6Var.g, ',')), 0.75f, this.H, pl.M(0.66f), 1.0f));
                no2 no2Var2 = this.H[0];
                if (no2Var2 != null) {
                    no2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(t6b.Y0(false, "⭐️ ".concat(ag6.E(yd6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (yd6Var.b) {
            this.a = false;
            od6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = lvb.b0(pl.M(13.0f), -16777216);
            this.e = b0;
            od6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(rt7.K1);
            ywaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) uh3.k(i4, yd6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) ag6.M0(2131748568, null));
            spannableStringBuilder2.setSpan(new qd6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(ag6.M0(2131748571, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            od6Var.setWillNotDraw(true);
            ywaVar.setShadowLayer(pl.M(2.5f), 0.0f, pl.M(1.5f), lvb.p1(0.6f, -16777216));
            this.e = null;
            od6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        od6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        no2 no2Var = this.H[0];
        if (no2Var == null || no2Var.a == z) {
            return;
        }
        no2Var.a = z;
        this.F.invalidate();
    }

    @Override // my5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        tg4.a(this, z);
    }
}
