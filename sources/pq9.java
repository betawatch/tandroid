// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pq9 implements isb, nob {
    public static Paint U;
    public final AtomicReference E;
    public km F;
    public final ca6 G;
    public ca6 H;
    public ue6 I;
    public ja6 J;
    public ta9 K;
    public boolean L;
    public eva M;
    public CharacterStyle N;
    public int O;
    public int P;
    public om Q;
    public pp9 R;
    public final RectF S;
    public View T;
    public final qq9 a;
    public final StaticLayout b;
    public int c;
    public int d;
    public int e;
    public final int f;
    public final int h;
    public final int n;
    public boolean r;
    public final int s;
    public boolean w;
    public final ArrayList x;
    public final Stack y;

    public pq9(qq9 qq9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = qq9Var;
        TextPaint textPaint2 = qq9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (np8.A(charSequence)) {
            for (nq9 nq9Var : (nq9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), nq9.class)) {
                int i4 = nq9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    nq9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = sx3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((om[]) spanned.getSpans(0, spanned.length(), om.class)).length != 0 || ((px3[]) spanned.getSpans(0, spanned.length(), px3.class)).length != 0 || ((pp9[]) spanned.getSpans(0, spanned.length(), pp9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (om omVar : (om[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), om.class)) {
                    omVar.setPreserveFontMetrics(true);
                }
                for (px3 px3Var : (px3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), px3.class)) {
                    px3Var.e = true;
                }
                for (pp9 pp9Var : (pp9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pp9.class)) {
                    if (pp9Var.a.a.s > 0) {
                        pp9Var.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    od0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        om[] omVarArr = (om[]) spannableStringBuilder.getSpans(i5, indexOf, om.class);
                        int length = omVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            om omVar2 = omVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(omVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                omVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (px3 px3Var2 : (px3[]) spannableStringBuilder.getSpans(i5, indexOf, px3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(px3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                px3Var2.f = i3;
                            }
                        }
                        pp9[] pp9VarArr = (pp9[]) spannableStringBuilder.getSpans(i5, indexOf, pp9.class);
                        int length2 = pp9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            pp9 pp9Var2 = pp9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(pp9Var2);
                            pp9[] pp9VarArr2 = pp9VarArr;
                            if (pp9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                pp9Var2.f = i3;
                            }
                            i8++;
                            pp9VarArr = pp9VarArr2;
                        }
                    }
                    if (!z4) {
                        break;
                    }
                    i5 = indexOf + 1;
                    textPaint2 = textPaint;
                    z2 = true;
                    z3 = false;
                }
                n = spannableStringBuilder;
            }
        }
        int d = vr9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            pp9[] pp9VarArr3 = (pp9[]) spanned2.getSpans(0, n.length(), pp9.class);
            if (pp9VarArr3.length > 0) {
                Arrays.sort(pp9VarArr3, new xm(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = pp9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = vr9.d(spannableStringBuilder2);
                        break;
                    }
                    pp9 pp9Var3 = pp9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(pp9Var3);
                    int spanEnd = spanned2.getSpanEnd(pp9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    pq9 pq9Var = pp9Var3.a.a;
                    if (pq9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, pq9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (nq9 nq9Var2 : (nq9[]) ((Spanned) n).getSpans(0, n.length(), nq9.class)) {
                if ((nq9Var2.b & 15) == 14) {
                    nq9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            nq9[] nq9VarArr = (nq9[]) ((Spanned) n).getSpans(0, n.length(), nq9.class);
            int length4 = nq9VarArr.length;
            for (int i10 = 0; i10 < length4 && (nq9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = s87.f5(n, qq9Var.w, i, f, 0.0f, false, alignment, false);
        this.f = i;
        this.h = 0;
        for (int i11 = 0; i11 < this.b.getLineCount(); i11++) {
            this.f = Math.min(this.f, (int) Math.floor(this.b.getLineLeft(i11)));
            this.h = Math.max(this.h, (int) Math.ceil(this.b.getLineRight(i11)));
        }
        this.n = 0;
        if (this.b.getLineCount() > 0) {
            StaticLayout staticLayout = this.b;
            this.n = (int) Math.ceil(staticLayout.getLineRight(staticLayout.getLineCount() - 1));
        }
        ca6 ca6Var = null;
        eva.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (nq9 nq9Var3 : (nq9[]) spanned3.getSpans(0, spanned3.length(), nq9.class)) {
                int i12 = nq9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(nq9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(nq9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ca6Var == null) {
                            ca6Var = new ca6(true);
                            i2 = 0;
                            ca6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ca6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -ol.M(6.0f) : TLObject.hasFlag(i12, 2048) ? ol.M(2.0f) : i2;
                        ca6Var.o = M != 0 ? M + ol.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ca6Var);
                    }
                }
            }
            if (ca6Var != null) {
                ca6Var.n = true;
                this.G = ca6Var;
            }
        }
    }

    public static od0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        pp9[] pp9VarArr;
        int i3;
        od0 od0Var = new od0();
        int i4 = i2 - i;
        if (i4 > 0) {
            om[] omVarArr = (om[]) spanned.getSpans(i, i2, om.class);
            px3[] px3VarArr = (px3[]) spanned.getSpans(i, i2, px3.class);
            int[] iArr = (omVarArr.length == 0 && px3VarArr.length == 0) ? null : new int[i4];
            int length = omVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                om omVar = omVarArr[i6];
                int spanStart = spanned.getSpanStart(omVar);
                int min = Math.min(i2, spanned.getSpanEnd(omVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    od0Var.c = Math.max(od0Var.c, omVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (px3 px3Var : px3VarArr) {
                int spanStart2 = spanned.getSpanStart(px3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(px3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    od0Var.c = Math.max(od0Var.c, px3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            pp9[] pp9VarArr2 = (pp9[]) spanned.getSpans(i, i2, pp9.class);
            if (pp9VarArr2.length > 0) {
                pp9VarArr = null;
                for (pp9 pp9Var : pp9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(pp9Var);
                    if (pp9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (pp9VarArr == null) {
                            pp9VarArr = new pp9[i4];
                        }
                        pp9VarArr[spanStart3 - i] = pp9Var;
                    }
                }
            } else {
                pp9VarArr = null;
            }
            if (iArr != null || pp9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    pp9 pp9Var2 = pp9VarArr == null ? null : pp9VarArr[i10];
                    if (pp9Var2 != null) {
                        np9 np9Var = pp9Var2.a;
                        pq9 pq9Var = np9Var.a;
                        pq9 pq9Var2 = np9Var.a;
                        if (pq9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) pq9Var2.b.getText();
                            od0 s = s(spanned2, 0, spanned2.length(), pq9Var2.b.getPaint());
                            od0Var.a += s.a;
                            od0Var.b = Math.max(1, s.b) + od0Var.b;
                            od0Var.c = Math.max(od0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(pp9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        od0Var.a++;
                        od0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            od0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return od0Var;
    }

    @Override // isb
    public final Layout a() {
        return this.b;
    }

    @Override // nob
    public final int b() {
        return this.s;
    }

    @Override // isb
    public final Rect c() {
        return null;
    }

    @Override // nob
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        qq9 qq9Var = this.a;
        boolean D = qq9Var.D();
        TextPaint textPaint = qq9Var.w;
        int v0 = wtb.v0(D ? wtb.Wc : wtb.Vc, qq9Var.D);
        textPaint.setColor(v0);
        textPaint.linkColor = wtb.v0(qq9Var.D() ? wtb.Yc : wtb.Xc, qq9Var.D);
        ca6 ca6Var = this.G;
        if (ca6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(ca6.c());
            }
            U.setColor((qq9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(ca6Var, U);
        }
        View view2 = view != null ? view : this.T;
        ja6 ja6Var = this.J;
        if (ja6Var != null && ja6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        eva.h(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        ova.a(canvas, staticLayout2);
        if (!qq9Var.E()) {
            om.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = qq9Var.V;
        if (f > 0.0f) {
            s87 s87Var = qq9Var.b;
            boolean z = qq9Var.O || (s87Var != null && yg7.s1(qq9Var.a).j4.z(s87Var));
            if (this.I == null) {
                ue6 ue6Var = new ue6();
                this.I = ue6Var;
                ue6Var.D = true;
                ca6 ca6Var2 = new ca6(true);
                this.H = ca6Var2;
                ca6Var2.c = true;
                this.I.l(ca6Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                ca6 ca6Var3 = this.H;
                ca6Var3.n = true;
                ca6Var3.a();
                this.I.k();
            }
            ue6 ue6Var2 = this.I;
            if (z) {
                if (ue6Var2.d() || this.I.c()) {
                    ue6 ue6Var3 = this.I;
                    ue6Var3.b = -1L;
                    ue6Var3.c = -1L;
                }
            } else if (!ue6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            int v02 = wtb.v0(qq9Var.D() ? wtb.Yc : wtb.Xc, qq9Var.D);
            this.I.g(wtb.p1(0.05f, v02), wtb.p1(0.15f, v02), wtb.p1(0.1f, v02), wtb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(pp9 pp9Var, float f, float f2) {
        float M = ol.M(8.0f);
        RectF rectF = pp9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            pp9 pp9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                pp9[] pp9VarArr = (pp9[]) spanned.getSpans(0, spanned.length(), pp9.class);
                if (pp9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(pp9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(pp9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            pp9Var2 = pp9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (pp9Var != pp9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        ta9 ta9Var = this.K;
        if (ta9Var != null) {
            ol.r(ta9Var);
            this.K = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        r2 = ((android.text.style.URLSpan) r13).getURL();
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(CharacterStyle characterStyle, boolean z) {
        View view;
        String url;
        String substring;
        RecyclerView recyclerView;
        View view2;
        Context context;
        TL_iv.RichText richText;
        if (characterStyle != null) {
            qq9 qq9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof fec) && url != null && url.startsWith("#")) {
                qq9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) qq9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = qq9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = qq9Var.l(i4d.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                ky0 h = cn9.h(1, qq9Var.D, context, true);
                                h.t0 = false;
                                h.u0 = false;
                                LinearLayout j = cn9.j(context, 1);
                                TextView textView = new TextView(context);
                                textView.setTextSize(1, 16.0f);
                                textView.setTypeface(ol.o());
                                textView.setText(of6.M0(2131748938, null));
                                textView.setGravity((of6.a0 ? 5 : 3) | 16);
                                int i = wtb.j5;
                                uub.X(textView, i, qq9Var.D);
                                textView.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
                                j.addView(textView, new LinearLayout.LayoutParams(-1, ol.M(48.0f)));
                                ma6 ma6Var = new ma6(context, qq9Var.D);
                                ma6Var.setTextSize(1, lka.R0);
                                uub.X(ma6Var, i, qq9Var.D);
                                uub.G(ma6Var, wtb.k5, qq9Var.D);
                                ma6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                ma6Var.setPadding(ol.M(22.0f), 0, ol.M(22.0f), ol.M(16.0f));
                                ma6Var.setText(l);
                                j.addView(ma6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, sye.c(-2.0f, -1));
                                h.N = frameLayout;
                                h.show();
                                view2 = this.T;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) qq9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (qq9Var.E != null && intValue >= 0 && intValue < qq9Var.g.size()) {
                                    ViewParent parent = qq9Var.E.getParent();
                                    while (true) {
                                        if (parent == null) {
                                            recyclerView = null;
                                            break;
                                        } else {
                                            if (parent instanceof RecyclerView) {
                                                recyclerView = (RecyclerView) parent;
                                                break;
                                            }
                                            parent = parent.getParent();
                                        }
                                    }
                                    if (recyclerView != null) {
                                        recyclerView.A0(0, (((qq9Var.E.getTop() + qq9Var.E.u0) + qq9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - ol.M(8.0f), null);
                                    }
                                }
                            }
                            view2 = this.T;
                            if (view2 == null) {
                            }
                        }
                    }
                }
            }
            CharacterStyle eecVar = ((characterStyle instanceof nq9) && TLObject.hasFlag(((nq9) characterStyle).b, 256)) ? new eec(this.b.getText(), this.O, this.P, qq9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            fd2 fd2Var = qq9Var.F;
            ld2 ld2Var = qq9Var.E;
            if (fd2Var != null && ld2Var != null) {
                View view4 = this.T;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                fd2Var.L(ld2Var, eecVar, z);
                return;
            }
            if (z || (view = this.T) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.T);
        }
    }

    @Override // isb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // isb
    public final int getRow() {
        return this.e;
    }

    @Override // isb
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // isb
    public final int getX() {
        return this.c;
    }

    @Override // isb
    public final int getY() {
        return this.d;
    }

    @Override // nob
    public final void h(View view) {
        View view2 = this.T;
        if (view2 != view || view2 == null) {
            return;
        }
        this.T = null;
        om.release((View) null, this.F);
        this.F = null;
        ja6 ja6Var = this.J;
        if (ja6Var != null) {
            ja6Var.c = null;
        }
        pp9[] p = p();
        if (p != null) {
            for (pp9 pp9Var : p) {
                View view3 = this.T;
                pp9Var.h = null;
                pp9Var.a.a.h(view3);
            }
        }
    }

    @Override // nob
    public final void i(int i) {
        this.e = i;
    }

    @Override // nob
    public final void j(int i) {
        this.d = i;
    }

    @Override // nob
    public final void k(View view) {
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.T = view;
            this.F = om.update(0, view, this.a.v && !this.w, this.F, this.b);
            ja6 ja6Var = this.J;
            if (ja6Var != null) {
                ja6Var.c = this.T;
            }
            pp9[] p = p();
            if (p != null) {
                for (pp9 pp9Var : p) {
                    pp9Var.a(this.T);
                }
            }
        }
    }

    @Override // nob
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        qq9 qq9Var = this.a;
        boolean D = qq9Var.D();
        TextPaint textPaint = qq9Var.w;
        int v0 = wtb.v0(D ? wtb.Wc : wtb.Vc, qq9Var.D);
        textPaint.setColor(v0);
        textPaint.linkColor = wtb.v0(qq9Var.D() ? wtb.Yc : wtb.Xc, qq9Var.D);
        vm7.b(canvas, this.b, i, f, new jf((Object) this, (Object) this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, ep9 ep9Var) {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return false;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        int spanStart = spanned.getSpanStart(characterStyle);
        int spanEnd = spanned.getSpanEnd(characterStyle);
        if (spanStart < 0 || spanEnd <= spanStart) {
            return false;
        }
        ep9Var.a = staticLayout;
        ep9Var.b = spanStart;
        ep9Var.c = spanEnd;
        ep9Var.d = staticLayout.getWidth();
        return true;
    }

    public final pp9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (pp9[]) spanned.getSpans(0, spanned.length(), pp9.class);
    }

    public final int q() {
        return Math.max(0, this.n - this.f);
    }

    public final int r() {
        return Math.max(0, this.h - this.f);
    }

    public final boolean t(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        nq9 nq9Var;
        nq9 nq9Var2;
        int spanEnd;
        nq9 nq9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        qq9 qq9Var = this.a;
        StaticLayout staticLayout = this.b;
        boolean z3 = true;
        int i = 0;
        if (actionMasked == 0) {
            this.M = null;
            this.N = null;
            this.Q = null;
            this.R = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                eva evaVar = (eva) obj;
                if (evaVar.getBounds().contains(n, y)) {
                    this.M = evaVar;
                    return true;
                }
            }
            pp9[] p = p();
            if (p != null) {
                for (pp9 pp9Var : p) {
                    if (e(pp9Var, n, y)) {
                        np9 np9Var = pp9Var.a;
                        if (np9Var.b) {
                            return true;
                        }
                        this.R = pp9Var;
                        this.L = false;
                        np9Var.m(true);
                        View view = this.T;
                        if (view != null) {
                            view.invalidate();
                        }
                        u();
                        return true;
                    }
                }
            }
            if ((staticLayout.getText() instanceof Spannable) && y >= 0 && y < staticLayout.getHeight()) {
                int lineForVertical = staticLayout.getLineForVertical(y);
                float lineLeft = staticLayout.getLineLeft(lineForVertical);
                float lineWidth = staticLayout.getLineWidth(lineForVertical) + lineLeft;
                float f = n;
                if (f >= lineLeft && f <= lineWidth) {
                    int offsetForHorizontal = staticLayout.getOffsetForHorizontal(lineForVertical, f);
                    Spannable spannable = (Spannable) staticLayout.getText();
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                        ClickableSpan clickableSpan = clickableSpanArr[0];
                        this.N = clickableSpan;
                        this.O = spannable.getSpanStart(clickableSpan);
                        this.P = spannable.getSpanEnd(this.N);
                        this.L = false;
                        na6 na6Var = new na6(this.N, qq9Var.D, f, y, 0);
                        ca6 b = na6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        ja6 ja6Var = this.J;
                        if (ja6Var == null) {
                            ja6Var = new ja6(this.T);
                            this.J = ja6Var;
                        }
                        ja6Var.a(na6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    nq9[] nq9VarArr = (nq9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nq9.class);
                    if (nq9VarArr != null) {
                        int length = nq9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            nq9Var = nq9VarArr[i3];
                            if (TLObject.hasFlag(nq9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    nq9Var = null;
                    if (nq9Var != null) {
                        int spanStart2 = spannable.getSpanStart(nq9Var);
                        int spanEnd2 = spannable.getSpanEnd(nq9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            nq9[] nq9VarArr2 = (nq9[]) spannable.getSpans(i4, i4, nq9.class);
                            int length2 = nq9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    nq9Var3 = null;
                                    break;
                                }
                                nq9Var3 = nq9VarArr2[i5];
                                if (TLObject.hasFlag(nq9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (nq9Var3 == null || (spanStart = spannable.getSpanStart(nq9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            nq9[] nq9VarArr3 = (nq9[]) spannable.getSpans(spanEnd2, spanEnd2, nq9.class);
                            int length3 = nq9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    nq9Var2 = null;
                                    break;
                                }
                                nq9Var2 = nq9VarArr3[i6];
                                if (TLObject.hasFlag(nq9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (nq9Var2 == null || (spanEnd = spannable.getSpanEnd(nq9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = nq9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        na6 na6Var2 = new na6(nq9Var, qq9Var.D, f, y, 0);
                        ca6 b2 = na6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        ja6 ja6Var2 = this.J;
                        if (ja6Var2 == null) {
                            ja6Var2 = new ja6(this.T);
                            this.J = ja6Var2;
                        }
                        ja6Var2.a(na6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    om[] omVarArr = (om[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, om.class);
                    if (omVarArr != null && omVarArr.length > 0) {
                        this.Q = omVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            pp9 pp9Var2 = this.R;
            if (pp9Var2 != null) {
                if (e(pp9Var2, n, y)) {
                    return true;
                }
                f();
                this.R.a.m(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else {
            if (actionMasked == 1) {
                if (this.R != null) {
                    f();
                    pp9 pp9Var3 = this.R;
                    this.R = null;
                    pp9Var3.a.m(false);
                    if (this.L) {
                        z = false;
                    } else {
                        View view4 = this.T;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        ld2 ld2Var = qq9Var.E;
                        fd2 fd2Var = qq9Var.F;
                        if (ld2Var != null && fd2Var != null) {
                            fd2Var.I0(ld2Var, pp9Var3.b);
                        }
                        z = false;
                    }
                    this.L = z;
                    return true;
                }
                if (this.M != null) {
                    float width = staticLayout.getWidth();
                    float height = staticLayout.getHeight();
                    float sqrt = (float) Math.sqrt((height * height) + (width * width));
                    View view5 = this.T;
                    this.M.q = new oq9(this, view5, qq9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((eva) obj2).k(n, y, sqrt, false);
                    }
                    if (view5 != null) {
                        view5.playSoundEffect(0);
                    }
                    this.M = null;
                    return true;
                }
                if (this.N != null) {
                    f();
                    if (!this.L) {
                        g(this.N, false);
                    }
                    ja6 ja6Var3 = this.J;
                    if (ja6Var3 != null) {
                        ja6Var3.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return true;
                }
                om omVar = this.Q;
                if (omVar == null) {
                    return false;
                }
                this.Q = null;
                ld2 ld2Var2 = qq9Var.E;
                fd2 fd2Var2 = qq9Var.F;
                if (ld2Var2 == null || fd2Var2 == null) {
                    return true;
                }
                View view6 = this.T;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                fd2Var2.A1(omVar);
                return true;
            }
            if (actionMasked == 3) {
                this.M = null;
                this.Q = null;
                if (this.R != null) {
                    f();
                    this.R.a.m(false);
                    this.R = null;
                    this.L = false;
                }
                if (this.N != null) {
                    f();
                    ja6 ja6Var4 = this.J;
                    if (ja6Var4 != null) {
                        ja6Var4.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return false;
                }
            }
        }
        return false;
    }

    public final void u() {
        f();
        ta9 ta9Var = new ta9(this, (byte) 17);
        this.K = ta9Var;
        ol.e3(ta9Var, ViewConfiguration.getLongPressTimeout());
    }

    public pq9(qq9 qq9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(qq9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public pq9(qq9 qq9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(qq9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
