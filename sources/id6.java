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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class id6 extends FrameLayout implements by5 {
    public final lva E;
    public final TextView F;
    public final TextView G;
    public final mo2[] H;
    public final mo2[] I;
    public int J;
    public ValueAnimator K;
    public nd6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final ed6 h;
    public final LinearLayout n;
    public final lva r;
    public final lva s;
    public CharSequence w;
    public final af0 x;
    public final oc0 y;

    public id6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new mo2[1];
        this.I = new mo2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        ed6 ed6Var = new ed6(this, context);
        this.h = ed6Var;
        ed6Var.setOrientation(0);
        addView(ed6Var, tye.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.x = af0Var;
        af0Var.setRoundRadius(ol.M(11.0f));
        ed6Var.addView(af0Var, tye.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ed6Var.addView(linearLayout, tye.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, tye.o(-2, -2));
        lva lvaVar = new lva(context);
        this.r = lvaVar;
        lvaVar.setTextColor(-1);
        lvaVar.setTextSize(1, 14.0f);
        lvaVar.setGravity(3);
        lvaVar.setTypeface(ol.o());
        linearLayout2.addView(lvaVar, tye.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        lva lvaVar2 = new lva(context);
        this.s = lvaVar2;
        lvaVar2.setTextColor(xtb.p1(0.55f, -1));
        lvaVar2.setTextSize(1, 12.0f);
        lvaVar2.setGravity(5);
        linearLayout2.addView(lvaVar2, tye.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        lva lvaVar3 = new lva(context);
        this.E = lvaVar3;
        lvaVar3.setTextColor(-1);
        lvaVar3.setTextSize(1, 14.0f);
        lvaVar3.setShadowLayer(ol.M(2.5f), 0.0f, ol.M(1.5f), xtb.p1(0.6f, -16777216));
        es7.i(lvaVar3);
        linearLayout.addView(lvaVar3, tye.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(4.66f), 0, ol.M(4.66f), 0);
        textView.setVisibility(8);
        ed6Var.addView(textView, tye.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        ed6Var.addView(textView2, tye.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        nd6 nd6Var = this.L;
        if (nd6Var == null || this.e == null) {
            return;
        }
        this.J = nd6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new yh4((Object) this, (byte) 25));
        this.K.addListener(new ae5((Object) this, (byte) 13));
        this.K.setDuration(350L);
        this.K.setInterpolator(j63.h);
        this.K.start();
    }

    @Override // by5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // by5
    public final void f(Canvas canvas, float f) {
        ed6 ed6Var = this.h;
        if (ed6Var.getBackground() == null) {
            int p1 = xtb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = ol.P;
            rectF.set(ed6Var.getX(), ed6Var.getY(), ed6Var.getX() + ed6Var.getWidth(), ed6Var.getY() + ed6Var.getHeight());
            canvas.drawRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(nd6 nd6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        boolean z2;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.L = nd6Var;
        ed6 ed6Var = this.h;
        if ((nd6Var == null || this.J != nd6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                ed6Var.invalidate();
            }
        }
        long j = nd6Var.c;
        af0 af0Var = this.x;
        oc0 oc0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User X1 = zg7.s1(i4).X1(Long.valueOf(nd6Var.c));
            oc0Var.q(X1);
            af0Var.g(X1, oc0Var);
            str = mhc.l(X1);
        } else {
            TLRPC.Chat M0 = zg7.s1(i4).M0(Long.valueOf(-nd6Var.c));
            oc0Var.p(M0);
            af0Var.g(M0, oc0Var);
            str = M0 == null ? "" : M0.title;
        }
        int b = yj5.b(i4, (int) nd6Var.g, 3);
        int b2 = yj5.b(i4, (int) nd6Var.g, 4);
        int b3 = yj5.b(i4, (int) nd6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = nd6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        lva lvaVar = this.E;
        if (!z3 || nd6Var.g > 0) {
            if (nd6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + nd6Var.h));
                z = z4;
                mo2 mo2Var = new mo2(0, new ff1(getContext(), nd6Var.h));
                mo2Var.s = ol.M(1.0f);
                spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, lvaVar.getPaint(), ol.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new gd6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z4;
        }
        int b4 = yj5.b(i4, (int) nd6Var.g, 1);
        int b5 = yj5.b(i4, (int) nd6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = nd6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = t87.j0(tL_textWithEntities, false, false, lvaVar.getPaint());
            this.w = j0;
            Typeface typeface = ol.a;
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
            if (subSequence.length() <= b4 || nd6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b4);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                om[] omVarArr = (om[]) spannable.getSpans(i3, charSequence.length(), om.class);
                px3[] px3VarArr = (px3[]) spannable.getSpans(i3, this.w.length(), px3.class);
                if (omVarArr.length + px3VarArr.length > b5 && !nd6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i7 = 0;
                    while (i7 < omVarArr.length) {
                        om[] omVarArr2 = omVarArr;
                        int i8 = i7;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(omVarArr2[i7])), Integer.valueOf(spannable.getSpanEnd(omVarArr2[i8]))));
                        i7 = i8 + 1;
                        omVarArr = omVarArr2;
                    }
                    int i9 = 0;
                    while (i9 < px3VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(px3VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(px3VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new dd6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!nd6Var.b) {
                this.w = ol.K2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        lvaVar.setText(sx3.m(spannableStringBuilder, lvaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!nd6Var.b || nd6Var.g > 0) ? 8 : 0);
        long j2 = nd6Var.g;
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (j2 > 0) {
            boolean z5 = j2 >= 250 ? z2 : false;
            this.a = z5;
            ed6Var.setWillNotDraw(!z5);
            ed6Var.invalidate();
            lvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = ol.M(13.0f);
            int i11 = xtb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            ed6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (nd6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(xtb.b0(ol.M(13.0f), xtb.p1(0.25f, b3)));
                textView2.setText(f5b.Y0(false, "⭐️ ".concat(pf6.E(nd6Var.g, ',')), 0.75f, this.H, ol.M(0.66f), 1.0f));
                mo2 mo2Var2 = this.H[0];
                if (mo2Var2 != null) {
                    mo2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(f5b.Y0(false, "⭐️ ".concat(pf6.E(nd6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (nd6Var.b) {
            this.a = false;
            ed6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = xtb.b0(ol.M(13.0f), -16777216);
            this.e = b0;
            ed6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(es7.K1);
            lvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) uh3.k(i4, nd6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) pf6.M0(2131748568, null));
            spannableStringBuilder2.setSpan(new fd6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(pf6.M0(2131748571, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            ed6Var.setWillNotDraw(true);
            lvaVar.setShadowLayer(ol.M(2.5f), 0.0f, ol.M(1.5f), xtb.p1(0.6f, -16777216));
            this.e = null;
            ed6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        ed6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        mo2 mo2Var = this.H[0];
        if (mo2Var == null || mo2Var.a == z) {
            return;
        }
        mo2Var.a = z;
        this.F.invalidate();
    }

    @Override // by5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        jg4.a(this, z);
    }
}
