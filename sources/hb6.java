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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hb6 extends FrameLayout implements aw5 {
    public final osa E;
    public final TextView F;
    public final TextView G;
    public final do2[] H;
    public final do2[] I;
    public int J;
    public ValueAnimator K;
    public mb6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final db6 h;
    public final LinearLayout n;
    public final osa r;
    public final osa s;
    public CharSequence w;
    public final df0 x;
    public final rc0 y;

    public hb6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new do2[1];
        this.I = new do2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        db6 db6Var = new db6(this, context);
        this.h = db6Var;
        db6Var.setOrientation(0);
        addView(db6Var, dve.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.x = df0Var;
        df0Var.setRoundRadius(hm.L(11.0f));
        db6Var.addView(df0Var, dve.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        db6Var.addView(linearLayout, dve.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, dve.o(-2, -2));
        osa osaVar = new osa(context);
        this.r = osaVar;
        osaVar.setTextColor(-1);
        osaVar.setTextSize(1, 14.0f);
        osaVar.setGravity(3);
        osaVar.setTypeface(hm.o());
        linearLayout2.addView(osaVar, dve.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        osa osaVar2 = new osa(context);
        this.s = osaVar2;
        osaVar2.setTextColor(brb.p1(0.55f, -1));
        osaVar2.setTextSize(1, 12.0f);
        osaVar2.setGravity(5);
        linearLayout2.addView(osaVar2, dve.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        osa osaVar3 = new osa(context);
        this.E = osaVar3;
        osaVar3.setTextColor(-1);
        osaVar3.setTextSize(1, 14.0f);
        osaVar3.setShadowLayer(hm.L(2.5f), 0.0f, hm.L(1.5f), brb.p1(0.6f, -16777216));
        op7.i(osaVar3);
        linearLayout.addView(osaVar3, dve.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(hm.L(4.66f), 0, hm.L(4.66f), 0);
        textView.setVisibility(8);
        db6Var.addView(textView, dve.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        db6Var.addView(textView2, dve.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        mb6 mb6Var = this.L;
        if (mb6Var == null || this.e == null) {
            return;
        }
        this.J = mb6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new ah4(this, (byte) 23));
        this.K.addListener(new zb5(this, (byte) 13));
        this.K.setDuration(350L);
        this.K.setInterpolator(r53.h);
        this.K.start();
    }

    @Override // aw5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // aw5
    public final void f(Canvas canvas, float f) {
        db6 db6Var = this.h;
        if (db6Var.getBackground() == null) {
            int p1 = brb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = hm.P;
            rectF.set(db6Var.getX(), db6Var.getY(), db6Var.getX() + db6Var.getWidth(), db6Var.getY() + db6Var.getHeight());
            canvas.drawRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), paint);
        }
        draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(mb6 mb6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        boolean z2;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.L = mb6Var;
        db6 db6Var = this.h;
        if ((mb6Var == null || this.J != mb6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                db6Var.invalidate();
            }
        }
        long j = mb6Var.c;
        df0 df0Var = this.x;
        rc0 rc0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(mb6Var.c));
            rc0Var.q(Y1);
            df0Var.g(Y1, rc0Var);
            str = nec.l(Y1);
        } else {
            TLRPC.Chat N0 = ye7.t1(i4).N0(Long.valueOf(-mb6Var.c));
            rc0Var.p(N0);
            df0Var.g(N0, rc0Var);
            str = N0 == null ? "" : N0.title;
        }
        int b = xh5.b(i4, (int) mb6Var.g, 3);
        int b2 = xh5.b(i4, (int) mb6Var.g, 4);
        int b3 = xh5.b(i4, (int) mb6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = mb6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        osa osaVar = this.E;
        if (!z3 || mb6Var.g > 0) {
            if (mb6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + mb6Var.h));
                z = z4;
                do2 do2Var = new do2(0, new ef1(getContext(), mb6Var.h));
                do2Var.s = hm.L(1.0f);
                spannableStringBuilder.setSpan(do2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, osaVar.getPaint(), hm.L(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new fb6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z4;
        }
        int b4 = xh5.b(i4, (int) mb6Var.g, 1);
        int b5 = xh5.b(i4, (int) mb6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = mb6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = s67.j0(tL_textWithEntities, false, false, osaVar.getPaint());
            this.w = j0;
            Typeface typeface = hm.a;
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
            if (subSequence.length() <= b4 || mb6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b4);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                hn[] hnVarArr = (hn[]) spannable.getSpans(i3, charSequence.length(), hn.class);
                rw3[] rw3VarArr = (rw3[]) spannable.getSpans(i3, this.w.length(), rw3.class);
                if (hnVarArr.length + rw3VarArr.length > b5 && !mb6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i7 = 0;
                    while (i7 < hnVarArr.length) {
                        hn[] hnVarArr2 = hnVarArr;
                        int i8 = i7;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(hnVarArr2[i7])), Integer.valueOf(spannable.getSpanEnd(hnVarArr2[i8]))));
                        i7 = i8 + 1;
                        hnVarArr = hnVarArr2;
                    }
                    int i9 = 0;
                    while (i9 < rw3VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(rw3VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(rw3VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new cb6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!mb6Var.b) {
                this.w = hm.J2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        osaVar.setText(uw3.m(spannableStringBuilder, osaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!mb6Var.b || mb6Var.g > 0) ? 8 : 0);
        long j2 = mb6Var.g;
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (j2 > 0) {
            boolean z5 = j2 >= 250 ? z2 : false;
            this.a = z5;
            db6Var.setWillNotDraw(!z5);
            db6Var.invalidate();
            osaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int L = hm.L(13.0f);
            int i11 = brb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(L);
            this.e = gradientDrawable;
            db6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (mb6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(brb.b0(hm.L(13.0f), brb.p1(0.25f, b3)));
                textView2.setText(h2b.Y0(false, "⭐️ ".concat(nd6.E(mb6Var.g, ',')), 0.75f, this.H, hm.L(0.66f), 1.0f));
                do2 do2Var2 = this.H[0];
                if (do2Var2 != null) {
                    do2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(h2b.Y0(false, "⭐️ ".concat(nd6.E(mb6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (mb6Var.b) {
            this.a = false;
            db6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = brb.b0(hm.L(13.0f), -16777216);
            this.e = b0;
            db6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(op7.K1);
            osaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) fh3.k(i4, mb6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) nd6.M0(2131748547, null));
            spannableStringBuilder2.setSpan(new eb6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(nd6.M0(2131748550, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            db6Var.setWillNotDraw(true);
            osaVar.setShadowLayer(hm.L(2.5f), 0.0f, hm.L(1.5f), brb.p1(0.6f, -16777216));
            this.e = null;
            db6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        db6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        do2 do2Var = this.H[0];
        if (do2Var == null || do2Var.a == z) {
            return;
        }
        do2Var.a = z;
        this.F.invalidate();
    }

    @Override // aw5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        te4.a(this, z);
    }
}
