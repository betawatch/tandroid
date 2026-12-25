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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r1a implements p5c, w1c {
    public static Paint X;
    public final AtomicReference H;
    public yn I;
    public final jj6 J;
    public jj6 K;
    public ao6 L;
    public qj6 M;
    public ov9 N;
    public boolean O;
    public z7b P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public co T;
    public r0a U;
    public final RectF V;
    public View W;
    public final s1a a;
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

    public r1a(s1a s1aVar, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = s1aVar;
        TextPaint textPaint2 = s1aVar.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (k09.B(charSequence)) {
            for (p1a p1aVar : (p1a[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), p1a.class)) {
                int i4 = p1aVar.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    p1aVar.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = s24.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((co[]) spanned.getSpans(0, spanned.length(), co.class)).length != 0 || ((p24[]) spanned.getSpans(0, spanned.length(), p24.class)).length != 0 || ((r0a[]) spanned.getSpans(0, spanned.length(), r0a.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (co coVar : (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class)) {
                    coVar.setPreserveFontMetrics(true);
                }
                for (p24 p24Var : (p24[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p24.class)) {
                    p24Var.e = true;
                }
                for (r0a r0aVar : (r0a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), r0a.class)) {
                    if (r0aVar.a.a.s > 0) {
                        r0aVar.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    lf0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        co[] coVarArr = (co[]) spannableStringBuilder.getSpans(i5, indexOf, co.class);
                        int length = coVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            co coVar2 = coVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(coVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                coVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (p24 p24Var2 : (p24[]) spannableStringBuilder.getSpans(i5, indexOf, p24.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(p24Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                p24Var2.f = i3;
                            }
                        }
                        r0a[] r0aVarArr = (r0a[]) spannableStringBuilder.getSpans(i5, indexOf, r0a.class);
                        int length2 = r0aVarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            r0a r0aVar2 = r0aVarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(r0aVar2);
                            r0a[] r0aVarArr2 = r0aVarArr;
                            if (r0aVar2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                r0aVar2.f = i3;
                            }
                            i8++;
                            r0aVarArr = r0aVarArr2;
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
        int d = x2a.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            r0a[] r0aVarArr3 = (r0a[]) spanned2.getSpans(0, n.length(), r0a.class);
            if (r0aVarArr3.length > 0) {
                Arrays.sort(r0aVarArr3, new mo(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = r0aVarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = x2a.d(spannableStringBuilder2);
                        break;
                    }
                    r0a r0aVar3 = r0aVarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(r0aVar3);
                    int spanEnd = spanned2.getSpanEnd(r0aVar3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    r1a r1aVar = r0aVar3.a.a;
                    if (r1aVar.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, r1aVar.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (p1a p1aVar2 : (p1a[]) ((Spanned) n).getSpans(0, n.length(), p1a.class)) {
                if ((p1aVar2.b & 15) == 14) {
                    p1aVar2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            p1a[] p1aVarArr = (p1a[]) ((Spanned) n).getSpans(0, n.length(), p1a.class);
            int length4 = p1aVarArr.length;
            for (int i10 = 0; i10 < length4 && (p1aVarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = qh7.t5(n, s1aVar.w, i, f, 0.0f, false, alignment, false);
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
        jj6 jj6Var = null;
        z7b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (p1a p1aVar3 : (p1a[]) spanned3.getSpans(0, spanned3.length(), p1a.class)) {
                int i12 = p1aVar3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(p1aVar3);
                    int spanEnd2 = spanned3.getSpanEnd(p1aVar3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (jj6Var == null) {
                            jj6Var = new jj6(true);
                            i2 = 0;
                            jj6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        jj6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -cn.M(6.0f) : TLObject.hasFlag(i12, 2048) ? cn.M(2.0f) : i2;
                        jj6Var.o = M != 0 ? M + cn.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, jj6Var);
                    }
                }
            }
            if (jj6Var != null) {
                jj6Var.n = true;
                this.J = jj6Var;
            }
        }
    }

    public static lf0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        r0a[] r0aVarArr;
        int i3;
        lf0 lf0Var = new lf0();
        int i4 = i2 - i;
        if (i4 > 0) {
            co[] coVarArr = (co[]) spanned.getSpans(i, i2, co.class);
            p24[] p24VarArr = (p24[]) spanned.getSpans(i, i2, p24.class);
            int[] iArr = (coVarArr.length == 0 && p24VarArr.length == 0) ? null : new int[i4];
            int length = coVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                co coVar = coVarArr[i6];
                int spanStart = spanned.getSpanStart(coVar);
                int min = Math.min(i2, spanned.getSpanEnd(coVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    lf0Var.c = Math.max(lf0Var.c, coVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (p24 p24Var : p24VarArr) {
                int spanStart2 = spanned.getSpanStart(p24Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(p24Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    lf0Var.c = Math.max(lf0Var.c, p24Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            r0a[] r0aVarArr2 = (r0a[]) spanned.getSpans(i, i2, r0a.class);
            if (r0aVarArr2.length > 0) {
                r0aVarArr = null;
                for (r0a r0aVar : r0aVarArr2) {
                    int spanStart3 = spanned.getSpanStart(r0aVar);
                    if (r0aVar.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (r0aVarArr == null) {
                            r0aVarArr = new r0a[i4];
                        }
                        r0aVarArr[spanStart3 - i] = r0aVar;
                    }
                }
            } else {
                r0aVarArr = null;
            }
            if (iArr != null || r0aVarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    r0a r0aVar2 = r0aVarArr == null ? null : r0aVarArr[i10];
                    if (r0aVar2 != null) {
                        p0a p0aVar = r0aVar2.a;
                        r1a r1aVar = p0aVar.a;
                        r1a r1aVar2 = p0aVar.a;
                        if (r1aVar.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) r1aVar2.b.getText();
                            lf0 s = s(spanned2, 0, spanned2.length(), r1aVar2.b.getPaint());
                            lf0Var.a += s.a;
                            lf0Var.b = Math.max(1, s.b) + lf0Var.b;
                            lf0Var.c = Math.max(lf0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(r0aVar2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        lf0Var.a++;
                        lf0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            lf0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return lf0Var;
    }

    @Override // p5c, zv7
    public final Layout a() {
        return this.b;
    }

    @Override // w1c
    public final int b() {
        return this.s;
    }

    @Override // p5c
    public final Rect c() {
        return null;
    }

    @Override // w1c
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        s1a s1aVar = this.a;
        boolean D = s1aVar.D();
        TextPaint textPaint = s1aVar.w;
        int u0 = d7c.u0(D ? d7c.Qc : d7c.Pc, s1aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = d7c.u0(s1aVar.D() ? d7c.Sc : d7c.Rc, s1aVar.D);
        jj6 jj6Var = this.J;
        if (jj6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(jj6.c());
            }
            X.setColor((s1aVar.y.h() & 16777215) | 855638016);
            canvas.drawPath(jj6Var, X);
        }
        View view2 = view != null ? view : this.W;
        qj6 qj6Var = this.M;
        if (qj6Var != null && qj6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        z7b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        j8b.a(canvas, staticLayout2);
        if (!s1aVar.E()) {
            co.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = s1aVar.V;
        if (f > 0.0f) {
            qh7 qh7Var = s1aVar.b;
            boolean z = s1aVar.O || (qh7Var != null && cq7.w1(s1aVar.a).o4.A(qh7Var));
            if (this.L == null) {
                ao6 ao6Var = new ao6();
                this.L = ao6Var;
                ao6Var.D = true;
                jj6 jj6Var2 = new jj6(true);
                this.K = jj6Var2;
                jj6Var2.c = true;
                this.L.m(jj6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                jj6 jj6Var3 = this.K;
                jj6Var3.n = true;
                jj6Var3.a();
                this.L.l();
            }
            ao6 ao6Var2 = this.L;
            if (z) {
                if (ao6Var2.d() || this.L.c()) {
                    ao6 ao6Var3 = this.L;
                    ao6Var3.b = -1L;
                    ao6Var3.c = -1L;
                }
            } else if (!ao6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            int u02 = d7c.u0(s1aVar.D() ? d7c.Sc : d7c.Rc, s1aVar.D);
            this.L.h(d7c.q1(0.05f, u02), d7c.q1(0.15f, u02), d7c.q1(0.1f, u02), d7c.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(r0a r0aVar, float f, float f2) {
        float M = cn.M(8.0f);
        RectF rectF = r0aVar.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            r0a r0aVar2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                r0a[] r0aVarArr = (r0a[]) spanned.getSpans(0, spanned.length(), r0a.class);
                if (r0aVarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(r0aVarArr[0]);
                    int spanEnd = spanned.getSpanEnd(r0aVarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            r0aVar2 = r0aVarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (r0aVar != r0aVar2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        ov9 ov9Var = this.N;
        if (ov9Var != null) {
            cn.r(ov9Var);
            this.N = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        r2 = ((android.text.style.URLSpan) r13).getURL();
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016f  */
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
            s1a s1aVar = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof csc) && url != null && url.startsWith("#")) {
                s1aVar.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) s1aVar.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = s1aVar.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = s1aVar.l(jkd.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                h01 h = hd9.h(1, s1aVar.D, context, true);
                                h.w0 = false;
                                h.x0 = false;
                                LinearLayout j = hd9.j(context, 1);
                                TextView k = hd9.k(context, 1, 16.0f);
                                k.setTypeface(cn.o());
                                k.setText(uo6.M0(2131748834, null));
                                k.setGravity((uo6.a0 ? 5 : 3) | 16);
                                int i = d7c.d5;
                                f8c.X(k, i, s1aVar.D);
                                k.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                                j.addView(k, new LinearLayout.LayoutParams(-1, cn.M(48.0f)));
                                tj6 tj6Var = new tj6(context, s1aVar.D);
                                tj6Var.setTextSize(1, xwa.S0);
                                f8c.X(tj6Var, i, s1aVar.D);
                                f8c.G(tj6Var, d7c.e5, s1aVar.D);
                                tj6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                tj6Var.setPadding(cn.M(22.0f), 0, cn.M(22.0f), cn.M(16.0f));
                                tj6Var.setText(l);
                                j.addView(tj6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, eff.c(-2.0f, -1));
                                h.Q = frameLayout;
                                h.show();
                                view2 = this.W;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) s1aVar.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (s1aVar.E != null && intValue >= 0 && intValue < s1aVar.g.size()) {
                                    ViewParent parent = s1aVar.E.getParent();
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
                                        recyclerView.C0(0, (((s1aVar.E.getTop() + s1aVar.E.x0) + s1aVar.r(intValue, null)) - recyclerView.getPaddingTop()) - cn.M(8.0f), null);
                                    }
                                }
                            }
                            view2 = this.W;
                            if (view2 == null) {
                            }
                        }
                    }
                }
            }
            CharacterStyle bscVar = ((characterStyle instanceof p1a) && TLObject.hasFlag(((p1a) characterStyle).b, 256)) ? new bsc(this.b.getText(), this.R, this.S, s1aVar.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            wf2 wf2Var = s1aVar.F;
            dg2 dg2Var = s1aVar.E;
            if (wf2Var != null && dg2Var != null) {
                View view4 = this.W;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                wf2Var.H(dg2Var, bscVar, z);
                return;
            }
            if (z || (view = this.W) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.W);
        }
    }

    @Override // p5c
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // p5c
    public final int getRow() {
        return this.e;
    }

    @Override // p5c
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // p5c
    public final int getX() {
        return this.c;
    }

    @Override // p5c
    public final int getY() {
        return this.d;
    }

    @Override // w1c
    public final void h(View view) {
        View view2 = this.W;
        if (view2 != view || view2 == null) {
            return;
        }
        this.W = null;
        co.release((View) null, this.I);
        this.I = null;
        qj6 qj6Var = this.M;
        if (qj6Var != null) {
            qj6Var.c = null;
        }
        r0a[] p = p();
        if (p != null) {
            for (r0a r0aVar : p) {
                View view3 = this.W;
                r0aVar.h = null;
                r0aVar.a.a.h(view3);
            }
        }
    }

    @Override // w1c
    public final void i(int i) {
        this.e = i;
    }

    @Override // w1c
    public final void j(int i) {
        this.d = i;
    }

    @Override // w1c
    public final void k(View view) {
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            this.I = co.update(0, view, this.a.v && !this.w, this.I, this.b);
            qj6 qj6Var = this.M;
            if (qj6Var != null) {
                qj6Var.c = this.W;
            }
            r0a[] p = p();
            if (p != null) {
                for (r0a r0aVar : p) {
                    r0aVar.a(this.W);
                }
            }
        }
    }

    @Override // w1c
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        s1a s1aVar = this.a;
        boolean D = s1aVar.D();
        TextPaint textPaint = s1aVar.w;
        int u0 = d7c.u0(D ? d7c.Qc : d7c.Pc, s1aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = d7c.u0(s1aVar.D() ? d7c.Sc : d7c.Rc, s1aVar.D);
        bw7.b(canvas, this.b, i, f, new xg((Object) this, (Object) this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, g0a g0aVar) {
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
        g0aVar.a = staticLayout;
        g0aVar.b = spanStart;
        g0aVar.c = spanEnd;
        g0aVar.d = staticLayout.getWidth();
        return true;
    }

    public final r0a[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (r0a[]) spanned.getSpans(0, spanned.length(), r0a.class);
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
        p1a p1aVar;
        p1a p1aVar2;
        int spanEnd;
        p1a p1aVar3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        s1a s1aVar = this.a;
        StaticLayout staticLayout = this.b;
        boolean z3 = true;
        int i = 0;
        if (actionMasked == 0) {
            this.P = null;
            this.Q = null;
            this.T = null;
            this.U = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                z7b z7bVar = (z7b) obj;
                if (z7bVar.getBounds().contains(n, y)) {
                    this.P = z7bVar;
                    return true;
                }
            }
            r0a[] p = p();
            if (p != null) {
                for (r0a r0aVar : p) {
                    if (e(r0aVar, n, y)) {
                        p0a p0aVar = r0aVar.a;
                        if (p0aVar.b) {
                            return true;
                        }
                        this.U = r0aVar;
                        this.O = false;
                        p0aVar.m(true);
                        View view = this.W;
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
                        this.Q = clickableSpan;
                        this.R = spannable.getSpanStart(clickableSpan);
                        this.S = spannable.getSpanEnd(this.Q);
                        this.O = false;
                        uj6 uj6Var = new uj6(this.Q, s1aVar.D, f, y, 0);
                        jj6 b = uj6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        qj6 qj6Var = this.M;
                        if (qj6Var == null) {
                            qj6Var = new qj6(this.W);
                            this.M = qj6Var;
                        }
                        qj6Var.a(uj6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    p1a[] p1aVarArr = (p1a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, p1a.class);
                    if (p1aVarArr != null) {
                        int length = p1aVarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            p1aVar = p1aVarArr[i3];
                            if (TLObject.hasFlag(p1aVar.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    p1aVar = null;
                    if (p1aVar != null) {
                        int spanStart2 = spannable.getSpanStart(p1aVar);
                        int spanEnd2 = spannable.getSpanEnd(p1aVar);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            p1a[] p1aVarArr2 = (p1a[]) spannable.getSpans(i4, i4, p1a.class);
                            int length2 = p1aVarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    p1aVar3 = null;
                                    break;
                                }
                                p1aVar3 = p1aVarArr2[i5];
                                if (TLObject.hasFlag(p1aVar3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (p1aVar3 == null || (spanStart = spannable.getSpanStart(p1aVar3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            p1a[] p1aVarArr3 = (p1a[]) spannable.getSpans(spanEnd2, spanEnd2, p1a.class);
                            int length3 = p1aVarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    p1aVar2 = null;
                                    break;
                                }
                                p1aVar2 = p1aVarArr3[i6];
                                if (TLObject.hasFlag(p1aVar2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (p1aVar2 == null || (spanEnd = spannable.getSpanEnd(p1aVar2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = p1aVar;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        uj6 uj6Var2 = new uj6(p1aVar, s1aVar.D, f, y, 0);
                        jj6 b2 = uj6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        qj6 qj6Var2 = this.M;
                        if (qj6Var2 == null) {
                            qj6Var2 = new qj6(this.W);
                            this.M = qj6Var2;
                        }
                        qj6Var2.a(uj6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    co[] coVarArr = (co[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, co.class);
                    if (coVarArr != null && coVarArr.length > 0) {
                        this.T = coVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            r0a r0aVar2 = this.U;
            if (r0aVar2 != null) {
                if (e(r0aVar2, n, y)) {
                    return true;
                }
                f();
                this.U.a.m(false);
                this.U = null;
                this.O = false;
                return true;
            }
        } else {
            if (actionMasked == 1) {
                if (this.U != null) {
                    f();
                    r0a r0aVar3 = this.U;
                    this.U = null;
                    r0aVar3.a.m(false);
                    if (this.O) {
                        z = false;
                    } else {
                        View view4 = this.W;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        dg2 dg2Var = s1aVar.E;
                        wf2 wf2Var = s1aVar.F;
                        if (dg2Var != null && wf2Var != null) {
                            wf2Var.H0(dg2Var, r0aVar3.b);
                        }
                        z = false;
                    }
                    this.O = z;
                    return true;
                }
                if (this.P != null) {
                    float width = staticLayout.getWidth();
                    float height = staticLayout.getHeight();
                    float sqrt = (float) Math.sqrt((height * height) + (width * width));
                    View view5 = this.W;
                    this.P.q = new q1a(this, view5, s1aVar);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((z7b) obj2).j(n, y, sqrt, false);
                    }
                    if (view5 != null) {
                        view5.playSoundEffect(0);
                    }
                    this.P = null;
                    return true;
                }
                if (this.Q != null) {
                    f();
                    if (!this.O) {
                        g(this.Q, false);
                    }
                    qj6 qj6Var3 = this.M;
                    if (qj6Var3 != null) {
                        qj6Var3.e(true);
                    }
                    this.Q = null;
                    this.O = false;
                    return true;
                }
                co coVar = this.T;
                if (coVar == null) {
                    return false;
                }
                this.T = null;
                dg2 dg2Var2 = s1aVar.E;
                wf2 wf2Var2 = s1aVar.F;
                if (dg2Var2 == null || wf2Var2 == null) {
                    return true;
                }
                View view6 = this.W;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                wf2Var2.x1(coVar);
                return true;
            }
            if (actionMasked == 3) {
                this.P = null;
                this.T = null;
                if (this.U != null) {
                    f();
                    this.U.a.m(false);
                    this.U = null;
                    this.O = false;
                }
                if (this.Q != null) {
                    f();
                    qj6 qj6Var4 = this.M;
                    if (qj6Var4 != null) {
                        qj6Var4.e(true);
                    }
                    this.Q = null;
                    this.O = false;
                    return false;
                }
            }
        }
        return false;
    }

    public final void u() {
        f();
        ov9 ov9Var = new ov9(this, (byte) 8);
        this.N = ov9Var;
        cn.h3(ov9Var, ViewConfiguration.getLongPressTimeout());
    }

    public r1a(s1a s1aVar, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(s1aVar, spannableStringBuilder, i, alignment, 1.0f);
    }

    public r1a(s1a s1aVar, SpannableStringBuilder spannableStringBuilder, int i) {
        this(s1aVar, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
