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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hl6 extends FrameLayout implements x56 {
    public final h7b H;
    public final TextView I;
    public final TextView J;
    public final mq2[] K;
    public final mq2[] L;
    public int M;
    public ValueAnimator N;
    public ml6 O;
    public final Paint P;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final dl6 h;
    public final LinearLayout n;
    public final h7b r;
    public final h7b s;
    public CharSequence w;
    public final xf0 x;
    public final ld0 y;

    public hl6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.K = new mq2[1];
        this.L = new mq2[1];
        this.P = new Paint(1);
        this.c = i;
        this.d = z;
        dl6 dl6Var = new dl6(this, context);
        this.h = dl6Var;
        dl6Var.setOrientation(0);
        addView(dl6Var, zdf.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.x = xf0Var;
        xf0Var.setRoundRadius(cm.M(11.0f));
        dl6Var.addView(xf0Var, zdf.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        dl6Var.addView(linearLayout, zdf.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, zdf.o(-2, -2));
        h7b h7bVar = new h7b(context);
        this.r = h7bVar;
        h7bVar.setTextColor(-1);
        h7bVar.setTextSize(1, 14.0f);
        h7bVar.setGravity(3);
        h7bVar.setTypeface(cm.o());
        linearLayout2.addView(h7bVar, zdf.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        h7b h7bVar2 = new h7b(context);
        this.s = h7bVar2;
        h7bVar2.setTextColor(j6c.p1(0.55f, -1));
        h7bVar2.setTextSize(1, 12.0f);
        h7bVar2.setGravity(5);
        linearLayout2.addView(h7bVar2, zdf.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        h7b h7bVar3 = new h7b(context);
        this.H = h7bVar3;
        h7bVar3.setTextColor(-1);
        h7bVar3.setTextSize(1, 14.0f);
        h7bVar3.setShadowLayer(cm.M(2.5f), 0.0f, cm.M(1.5f), j6c.p1(0.6f, -16777216));
        v18.i(h7bVar3);
        linearLayout.addView(h7bVar3, zdf.o(-2, -2));
        TextView textView = new TextView(context);
        this.I = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(cm.M(4.66f), 0, cm.M(4.66f), 0);
        textView.setVisibility(8);
        dl6Var.addView(textView, zdf.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.J = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        dl6Var.addView(textView2, zdf.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        ml6 ml6Var = this.O;
        if (ml6Var == null || this.e == null) {
            return;
        }
        this.M = ml6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new yk6(this, (byte) 2));
        this.N.addListener(new g15((Object) this, (byte) 20));
        this.N.setDuration(350L);
        this.N.setInterpolator(i83.h);
        this.N.start();
    }

    @Override // x56
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // x56
    public final void f(Canvas canvas, float f) {
        dl6 dl6Var = this.h;
        if (dl6Var.getBackground() == null) {
            int p1 = j6c.p1(f * 0.5f, -16777216);
            Paint paint = this.P;
            paint.setColor(p1);
            RectF rectF = cm.P;
            rectF.set(dl6Var.getX(), dl6Var.getY(), dl6Var.getX() + dl6Var.getWidth(), dl6Var.getY() + dl6Var.getHeight());
            canvas.drawRoundRect(rectF, cm.M(13.0f), cm.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(ml6 ml6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.O = ml6Var;
        dl6 dl6Var = this.h;
        if ((ml6Var == null || this.M != ml6Var.a) && (valueAnimator = this.N) != null) {
            valueAnimator.cancel();
            this.N = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                dl6Var.invalidate();
            }
        }
        long j = ml6Var.c;
        xf0 xf0Var = this.x;
        ld0 ld0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(ml6Var.c));
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
            str = muc.l(X1);
        } else {
            TLRPC.Chat M0 = ep7.s1(i4).M0(Long.valueOf(-ml6Var.c));
            ld0Var.p(M0);
            xf0Var.g(M0, ld0Var);
            str = M0 == null ? "" : M0.title;
        }
        int b = ir5.b(i4, (int) ml6Var.g, 3);
        int b2 = ir5.b(i4, (int) ml6Var.g, 4);
        int b3 = ir5.b(i4, (int) ml6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z2 = ml6Var.b;
        String str3 = " ";
        boolean z3 = this.d;
        h7b h7bVar = this.H;
        if (!z2 || ml6Var.g > 0) {
            if (ml6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + ml6Var.h));
                z = z3;
                mq2 mq2Var = new mq2(0, new kg1(getContext(), ml6Var.h));
                mq2Var.s = cm.M(1.0f);
                spannableStringBuilder.setSpan(mq2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z3;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, h7bVar.getPaint(), cm.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new fl6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z3;
        }
        int b4 = ir5.b(i4, (int) ml6Var.g, 1);
        int b5 = ir5.b(i4, (int) ml6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = ml6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = ug7.j0(tL_textWithEntities, false, false, h7bVar.getPaint());
            this.w = j0;
            Typeface typeface = cm.a;
            if (j0 == null) {
                str2 = " ";
                subSequence = null;
            } else {
                int length = j0.length();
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
            if (subSequence.length() <= b4 || ml6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b4);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                cn[] cnVarArr = (cn[]) spannable.getSpans(i3, charSequence.length(), cn.class);
                j14[] j14VarArr = (j14[]) spannable.getSpans(i3, this.w.length(), j14.class);
                if (cnVarArr.length + j14VarArr.length > b5 && !ml6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i7 = 0;
                    while (i7 < cnVarArr.length) {
                        cn[] cnVarArr2 = cnVarArr;
                        int i8 = i7;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(cnVarArr2[i7])), Integer.valueOf(spannable.getSpanEnd(cnVarArr2[i8]))));
                        i7 = i8 + 1;
                        cnVarArr = cnVarArr2;
                    }
                    int i9 = 0;
                    while (i9 < j14VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(j14VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(j14VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new al6((byte) 1));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!ml6Var.b) {
                this.w = cm.M2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            str2 = " ";
            this.w = "";
        }
        h7bVar.setText(m14.m(spannableStringBuilder, h7bVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!ml6Var.b || ml6Var.g > 0) ? 8 : 0);
        long j2 = ml6Var.g;
        TextView textView = this.J;
        TextView textView2 = this.I;
        if (j2 > 0) {
            boolean z4 = j2 >= 250;
            this.a = z4;
            dl6Var.setWillNotDraw(!z4);
            dl6Var.invalidate();
            h7bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = cm.M(13.0f);
            int i11 = j6c.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            dl6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (ml6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(j6c.Y(cm.M(13.0f), j6c.p1(0.25f, b3)));
                textView2.setText(fhb.g1(false, "⭐️ ".concat(on6.E(ml6Var.g, ',')), 0.75f, this.K, cm.M(0.66f), 1.0f));
                mq2 mq2Var2 = this.K[0];
                if (mq2Var2 != null) {
                    mq2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(fhb.g1(false, "⭐️ ".concat(on6.E(ml6Var.g, ',')), 0.75f, this.L, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (ml6Var.b) {
            this.a = false;
            dl6Var.setWillNotDraw(true);
            ShapeDrawable Y = j6c.Y(cm.M(13.0f), -16777216);
            this.e = Y;
            dl6Var.setBackground(Y);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(v18.K1);
            h7bVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) gl3.k(i4, ml6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) on6.M0(2131748507, null));
            spannableStringBuilder2.setSpan(new el6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(on6.M0(2131748510, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            dl6Var.setWillNotDraw(true);
            h7bVar.setShadowLayer(cm.M(2.5f), 0.0f, cm.M(1.5f), j6c.p1(0.6f, -16777216));
            this.e = null;
            dl6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        dl6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        mq2 mq2Var = this.K[0];
        if (mq2Var == null || mq2Var.a == z) {
            return;
        }
        mq2Var.a = z;
        this.I.invalidate();
    }

    @Override // x56
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        nk4.b(this, z);
    }
}
