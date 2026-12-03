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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jd6 extends FrameLayout implements cy5 {
    public final lva E;
    public final TextView F;
    public final TextView G;
    public final no2[] H;
    public final no2[] I;
    public int J;
    public ValueAnimator K;
    public od6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final fd6 h;
    public final LinearLayout n;
    public final lva r;
    public final lva s;
    public CharSequence w;
    public final bf0 x;
    public final pc0 y;

    public jd6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new no2[1];
        this.I = new no2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        fd6 fd6Var = new fd6(this, context);
        this.h = fd6Var;
        fd6Var.setOrientation(0);
        addView(fd6Var, sye.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.x = bf0Var;
        bf0Var.setRoundRadius(pl.M(11.0f));
        fd6Var.addView(bf0Var, sye.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        fd6Var.addView(linearLayout, sye.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, sye.o(-2, -2));
        lva lvaVar = new lva(context);
        this.r = lvaVar;
        lvaVar.setTextColor(-1);
        lvaVar.setTextSize(1, 14.0f);
        lvaVar.setGravity(3);
        lvaVar.setTypeface(pl.o());
        linearLayout2.addView(lvaVar, sye.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        lva lvaVar2 = new lva(context);
        this.s = lvaVar2;
        lvaVar2.setTextColor(wtb.p1(0.55f, -1));
        lvaVar2.setTextSize(1, 12.0f);
        lvaVar2.setGravity(5);
        linearLayout2.addView(lvaVar2, sye.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        lva lvaVar3 = new lva(context);
        this.E = lvaVar3;
        lvaVar3.setTextColor(-1);
        lvaVar3.setTextSize(1, 14.0f);
        lvaVar3.setShadowLayer(pl.M(2.5f), 0.0f, pl.M(1.5f), wtb.p1(0.6f, -16777216));
        es7.i(lvaVar3);
        linearLayout.addView(lvaVar3, sye.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(pl.M(4.66f), 0, pl.M(4.66f), 0);
        textView.setVisibility(8);
        fd6Var.addView(textView, sye.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        fd6Var.addView(textView2, sye.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        od6 od6Var = this.L;
        if (od6Var == null || this.e == null) {
            return;
        }
        this.J = od6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new yh4((Object) this, (byte) 25));
        this.K.addListener(new be5((Object) this, (byte) 13));
        this.K.setDuration(350L);
        this.K.setInterpolator(k63.h);
        this.K.start();
    }

    @Override // cy5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // cy5
    public final void f(Canvas canvas, float f) {
        fd6 fd6Var = this.h;
        if (fd6Var.getBackground() == null) {
            int p1 = wtb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = pl.P;
            rectF.set(fd6Var.getX(), fd6Var.getY(), fd6Var.getX() + fd6Var.getWidth(), fd6Var.getY() + fd6Var.getHeight());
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

    public void set(od6 od6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        boolean z2;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.L = od6Var;
        fd6 fd6Var = this.h;
        if ((od6Var == null || this.J != od6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                fd6Var.invalidate();
            }
        }
        long j = od6Var.c;
        bf0 bf0Var = this.x;
        pc0 pc0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(od6Var.c));
            pc0Var.q(X1);
            bf0Var.g(X1, pc0Var);
            str = mhc.l(X1);
        } else {
            TLRPC.Chat M0 = ah7.s1(i4).M0(Long.valueOf(-od6Var.c));
            pc0Var.p(M0);
            bf0Var.g(M0, pc0Var);
            str = M0 == null ? "" : M0.title;
        }
        int b = zj5.b(i4, (int) od6Var.g, 3);
        int b2 = zj5.b(i4, (int) od6Var.g, 4);
        int b3 = zj5.b(i4, (int) od6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = od6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        lva lvaVar = this.E;
        if (!z3 || od6Var.g > 0) {
            if (od6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + od6Var.h));
                z = z4;
                no2 no2Var = new no2(0, new gf1(getContext(), od6Var.h));
                no2Var.s = pl.M(1.0f);
                spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, lvaVar.getPaint(), pl.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new hd6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z4;
        }
        int b4 = zj5.b(i4, (int) od6Var.g, 1);
        int b5 = zj5.b(i4, (int) od6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = od6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = u87.j0(tL_textWithEntities, false, false, lvaVar.getPaint());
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
            if (subSequence.length() <= b4 || od6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b4);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                pm[] pmVarArr = (pm[]) spannable.getSpans(i3, charSequence.length(), pm.class);
                qx3[] qx3VarArr = (qx3[]) spannable.getSpans(i3, this.w.length(), qx3.class);
                if (pmVarArr.length + qx3VarArr.length > b5 && !od6Var.b) {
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
                    while (i9 < qx3VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(qx3VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(qx3VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new ed6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!od6Var.b) {
                this.w = pl.L2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        lvaVar.setText(tx3.m(spannableStringBuilder, lvaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!od6Var.b || od6Var.g > 0) ? 8 : 0);
        long j2 = od6Var.g;
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (j2 > 0) {
            boolean z5 = j2 >= 250 ? z2 : false;
            this.a = z5;
            fd6Var.setWillNotDraw(!z5);
            fd6Var.invalidate();
            lvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = pl.M(13.0f);
            int i11 = wtb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            fd6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (od6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(wtb.b0(pl.M(13.0f), wtb.p1(0.25f, b3)));
                textView2.setText(f5b.Y0(false, "⭐️ ".concat(qf6.E(od6Var.g, ',')), 0.75f, this.H, pl.M(0.66f), 1.0f));
                no2 no2Var2 = this.H[0];
                if (no2Var2 != null) {
                    no2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(f5b.Y0(false, "⭐️ ".concat(qf6.E(od6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (od6Var.b) {
            this.a = false;
            fd6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = wtb.b0(pl.M(13.0f), -16777216);
            this.e = b0;
            fd6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(es7.K1);
            lvaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) vh3.k(i4, od6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) qf6.M0(2131748568, null));
            spannableStringBuilder2.setSpan(new gd6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(qf6.M0(2131748571, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            fd6Var.setWillNotDraw(true);
            lvaVar.setShadowLayer(pl.M(2.5f), 0.0f, pl.M(1.5f), wtb.p1(0.6f, -16777216));
            this.e = null;
            fd6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        fd6Var.invalidate();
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

    @Override // cy5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        en4.a(this, z);
    }
}
