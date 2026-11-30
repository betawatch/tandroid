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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class la6 extends FrameLayout implements fv5 {
    public final fsa E;
    public final TextView F;
    public final TextView G;
    public final fn2[] H;
    public final fn2[] I;
    public int J;
    public ValueAnimator K;
    public qa6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final ha6 h;
    public final LinearLayout n;
    public final fsa r;
    public final fsa s;
    public CharSequence w;
    public final de0 x;
    public final rb0 y;

    public la6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new fn2[1];
        this.I = new fn2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        ha6 ha6Var = new ha6(this, context);
        this.h = ha6Var;
        ha6Var.setOrientation(0);
        addView(ha6Var, que.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.x = de0Var;
        de0Var.setRoundRadius(gl.M(11.0f));
        ha6Var.addView(de0Var, que.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ha6Var.addView(linearLayout, que.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, que.o(-2, -2));
        fsa fsaVar = new fsa(context);
        this.r = fsaVar;
        fsaVar.setTextColor(-1);
        fsaVar.setTextSize(1, 14.0f);
        fsaVar.setGravity(3);
        fsaVar.setTypeface(gl.o());
        linearLayout2.addView(fsaVar, que.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        fsa fsaVar2 = new fsa(context);
        this.s = fsaVar2;
        fsaVar2.setTextColor(pqb.p1(0.55f, -1));
        fsaVar2.setTextSize(1, 12.0f);
        fsaVar2.setGravity(5);
        linearLayout2.addView(fsaVar2, que.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        fsa fsaVar3 = new fsa(context);
        this.E = fsaVar3;
        fsaVar3.setTextColor(-1);
        fsaVar3.setTextSize(1, 14.0f);
        fsaVar3.setShadowLayer(gl.M(2.5f), 0.0f, gl.M(1.5f), pqb.p1(0.6f, -16777216));
        ep7.i(fsaVar3);
        linearLayout.addView(fsaVar3, que.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(4.66f), 0, gl.M(4.66f), 0);
        textView.setVisibility(8);
        ha6Var.addView(textView, que.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        ha6Var.addView(textView2, que.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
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
        qa6 qa6Var = this.L;
        if (qa6Var == null || this.e == null) {
            return;
        }
        this.J = qa6Var.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new zh4((Object) this, (byte) 22));
        this.K.addListener(new yd5((Object) this, (byte) 11));
        this.K.setDuration(350L);
        this.K.setInterpolator(t43.h);
        this.K.start();
    }

    @Override // fv5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // fv5
    public final void f(Canvas canvas, float f) {
        ha6 ha6Var = this.h;
        if (ha6Var.getBackground() == null) {
            int p1 = pqb.p1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(p1);
            RectF rectF = gl.P;
            rectF.set(ha6Var.getX(), ha6Var.getY(), ha6Var.getX() + ha6Var.getWidth(), ha6Var.getY() + ha6Var.getHeight());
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

    public void set(qa6 qa6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        boolean z2;
        String str2;
        int i2;
        CharSequence subSequence;
        int i3;
        this.L = qa6Var;
        ha6 ha6Var = this.h;
        if ((qa6Var == null || this.J != qa6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                ha6Var.invalidate();
            }
        }
        long j = qa6Var.c;
        de0 de0Var = this.x;
        rb0 rb0Var = this.y;
        int i4 = this.c;
        if (j >= 0) {
            TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(qa6Var.c));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
            str = cec.l(X1);
        } else {
            TLRPC.Chat M0 = ce7.s1(i4).M0(Long.valueOf(-qa6Var.c));
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
            str = M0 == null ? "" : M0.title;
        }
        int b = ch5.b(i4, (int) qa6Var.g, 3);
        int b2 = ch5.b(i4, (int) qa6Var.g, 4);
        int b3 = ch5.b(i4, (int) qa6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z3 = qa6Var.b;
        String str3 = " ";
        boolean z4 = this.d;
        fsa fsaVar = this.E;
        if (!z3 || qa6Var.g > 0) {
            if (qa6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + qa6Var.h));
                z = z4;
                fn2 fn2Var = new fn2(0, new ge1(getContext(), qa6Var.h));
                fn2Var.s = gl.M(1.0f);
                spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z4;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, fsaVar.getPaint(), gl.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new ja6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            z = z4;
        }
        int b4 = ch5.b(i4, (int) qa6Var.g, 1);
        int b5 = ch5.b(i4, (int) qa6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = qa6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = y57.j0(tL_textWithEntities, false, false, fsaVar.getPaint());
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
            if (subSequence.length() <= b4 || qa6Var.b) {
                i3 = 0;
            } else {
                i3 = 0;
                this.w = this.w.subSequence(0, b4);
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                gm[] gmVarArr = (gm[]) spannable.getSpans(i3, charSequence.length(), gm.class);
                vv3[] vv3VarArr = (vv3[]) spannable.getSpans(i3, this.w.length(), vv3.class);
                if (gmVarArr.length + vv3VarArr.length > b5 && !qa6Var.b) {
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
                    while (i9 < vv3VarArr.length) {
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(vv3VarArr[i9])), Integer.valueOf(spannable.getSpanEnd(vv3VarArr[i10]))));
                        i9 = i10 + 1;
                    }
                    Collections.sort(arrayList, new o03((byte) 28));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!qa6Var.b) {
                this.w = gl.K2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        fsaVar.setText(yv3.m(spannableStringBuilder, fsaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        this.n.setVisibility((!qa6Var.b || qa6Var.g > 0) ? 8 : 0);
        long j2 = qa6Var.g;
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (j2 > 0) {
            boolean z5 = j2 >= 250 ? z2 : false;
            this.a = z5;
            ha6Var.setWillNotDraw(!z5);
            ha6Var.invalidate();
            fsaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = gl.M(13.0f);
            int i11 = pqb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            ha6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            float f = z ? 1.0f : 0.65f;
            this.f = f;
            drawable2.setAlpha((int) (f * 255.0f));
            if (qa6Var.e) {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(pqb.b0(gl.M(13.0f), pqb.p1(0.25f, b3)));
                textView2.setText(b2b.X0(false, "⭐️ ".concat(sc6.E(qa6Var.g, ',')), 0.75f, this.H, gl.M(0.66f), 1.0f));
                fn2 fn2Var2 = this.H[0];
                if (fn2Var2 != null) {
                    fn2Var2.a = this.b;
                }
            } else {
                textView.setVisibility(0);
                textView.setText(b2b.X0(false, "⭐️ ".concat(sc6.E(qa6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            }
        } else if (qa6Var.b) {
            this.a = false;
            ha6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = pqb.b0(gl.M(13.0f), -16777216);
            this.e = b0;
            ha6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(ep7.K1);
            fsaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) fg3.k(i4, qa6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) sc6.M0(2131748571, null));
            spannableStringBuilder2.setSpan(new ia6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(sc6.M0(2131748574, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            ha6Var.setWillNotDraw(true);
            fsaVar.setShadowLayer(gl.M(2.5f), 0.0f, gl.M(1.5f), pqb.p1(0.6f, -16777216));
            this.e = null;
            ha6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        ha6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        fn2 fn2Var = this.H[0];
        if (fn2Var == null || fn2Var.a == z) {
            return;
        }
        fn2Var.a = z;
        this.F.invalidate();
    }

    @Override // fv5
    public /* bridge */ /* synthetic */ void setScrimHidden(boolean z) {
        me4.a(this, z);
    }
}
