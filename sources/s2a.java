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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s2a implements w6c, c3c {
    public static Paint X;
    public final AtomicReference H;
    public yn I;
    public final lj6 J;
    public lj6 K;
    public do6 L;
    public sj6 M;
    public hy9 N;
    public boolean O;
    public y8b P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public co T;
    public s1a U;
    public final RectF V;
    public View W;
    public final t2a a;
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

    public s2a(t2a t2aVar, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = t2aVar;
        TextPaint textPaint2 = t2aVar.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (j19.B(charSequence)) {
            for (q2a q2aVar : (q2a[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), q2a.class)) {
                int i4 = q2aVar.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    q2aVar.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = u24.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((co[]) spanned.getSpans(0, spanned.length(), co.class)).length != 0 || ((r24[]) spanned.getSpans(0, spanned.length(), r24.class)).length != 0 || ((s1a[]) spanned.getSpans(0, spanned.length(), s1a.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (co coVar : (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class)) {
                    coVar.setPreserveFontMetrics(true);
                }
                for (r24 r24Var : (r24[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), r24.class)) {
                    r24Var.e = true;
                }
                for (s1a s1aVar : (s1a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), s1a.class)) {
                    if (s1aVar.a.a.s > 0) {
                        s1aVar.e = true;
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
                        for (r24 r24Var2 : (r24[]) spannableStringBuilder.getSpans(i5, indexOf, r24.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(r24Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                r24Var2.f = i3;
                            }
                        }
                        s1a[] s1aVarArr = (s1a[]) spannableStringBuilder.getSpans(i5, indexOf, s1a.class);
                        int length2 = s1aVarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            s1a s1aVar2 = s1aVarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(s1aVar2);
                            s1a[] s1aVarArr2 = s1aVarArr;
                            if (s1aVar2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                s1aVar2.f = i3;
                            }
                            i8++;
                            s1aVarArr = s1aVarArr2;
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
        int d = y3a.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            s1a[] s1aVarArr3 = (s1a[]) spanned2.getSpans(0, n.length(), s1a.class);
            if (s1aVarArr3.length > 0) {
                Arrays.sort(s1aVarArr3, new mo(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = s1aVarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = y3a.d(spannableStringBuilder2);
                        break;
                    }
                    s1a s1aVar3 = s1aVarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(s1aVar3);
                    int spanEnd = spanned2.getSpanEnd(s1aVar3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    s2a s2aVar = s1aVar3.a.a;
                    if (s2aVar.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, s2aVar.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (q2a q2aVar2 : (q2a[]) ((Spanned) n).getSpans(0, n.length(), q2a.class)) {
                if ((q2aVar2.b & 15) == 14) {
                    q2aVar2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            q2a[] q2aVarArr = (q2a[]) ((Spanned) n).getSpans(0, n.length(), q2a.class);
            int length4 = q2aVarArr.length;
            for (int i10 = 0; i10 < length4 && (q2aVarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = fi7.t5(n, t2aVar.w, i, f, 0.0f, false, alignment, false);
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
        lj6 lj6Var = null;
        y8b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (q2a q2aVar3 : (q2a[]) spanned3.getSpans(0, spanned3.length(), q2a.class)) {
                int i12 = q2aVar3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(q2aVar3);
                    int spanEnd2 = spanned3.getSpanEnd(q2aVar3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (lj6Var == null) {
                            lj6Var = new lj6(true);
                            i2 = 0;
                            lj6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        lj6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -cn.M(6.0f) : TLObject.hasFlag(i12, 2048) ? cn.M(2.0f) : i2;
                        lj6Var.o = M != 0 ? M + cn.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, lj6Var);
                    }
                }
            }
            if (lj6Var != null) {
                lj6Var.n = true;
                this.J = lj6Var;
            }
        }
    }

    public static lf0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        s1a[] s1aVarArr;
        int i3;
        lf0 lf0Var = new lf0();
        int i4 = i2 - i;
        if (i4 > 0) {
            co[] coVarArr = (co[]) spanned.getSpans(i, i2, co.class);
            r24[] r24VarArr = (r24[]) spanned.getSpans(i, i2, r24.class);
            int[] iArr = (coVarArr.length == 0 && r24VarArr.length == 0) ? null : new int[i4];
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
            for (r24 r24Var : r24VarArr) {
                int spanStart2 = spanned.getSpanStart(r24Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(r24Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    lf0Var.c = Math.max(lf0Var.c, r24Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            s1a[] s1aVarArr2 = (s1a[]) spanned.getSpans(i, i2, s1a.class);
            if (s1aVarArr2.length > 0) {
                s1aVarArr = null;
                for (s1a s1aVar : s1aVarArr2) {
                    int spanStart3 = spanned.getSpanStart(s1aVar);
                    if (s1aVar.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (s1aVarArr == null) {
                            s1aVarArr = new s1a[i4];
                        }
                        s1aVarArr[spanStart3 - i] = s1aVar;
                    }
                }
            } else {
                s1aVarArr = null;
            }
            if (iArr != null || s1aVarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    s1a s1aVar2 = s1aVarArr == null ? null : s1aVarArr[i10];
                    if (s1aVar2 != null) {
                        q1a q1aVar = s1aVar2.a;
                        s2a s2aVar = q1aVar.a;
                        s2a s2aVar2 = q1aVar.a;
                        if (s2aVar.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) s2aVar2.b.getText();
                            lf0 s = s(spanned2, 0, spanned2.length(), s2aVar2.b.getPaint());
                            lf0Var.a += s.a;
                            lf0Var.b = Math.max(1, s.b) + lf0Var.b;
                            lf0Var.c = Math.max(lf0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(s1aVar2));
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

    @Override // w6c, nw7
    public final Layout a() {
        return this.b;
    }

    @Override // c3c
    public final int b() {
        return this.s;
    }

    @Override // w6c
    public final Rect c() {
        return null;
    }

    @Override // c3c
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        t2a t2aVar = this.a;
        boolean D = t2aVar.D();
        TextPaint textPaint = t2aVar.w;
        int u0 = l8c.u0(D ? l8c.Qc : l8c.Pc, t2aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = l8c.u0(t2aVar.D() ? l8c.Sc : l8c.Rc, t2aVar.D);
        lj6 lj6Var = this.J;
        if (lj6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(lj6.c());
            }
            X.setColor((t2aVar.y.h() & 16777215) | 855638016);
            canvas.drawPath(lj6Var, X);
        }
        View view2 = view != null ? view : this.W;
        sj6 sj6Var = this.M;
        if (sj6Var != null && sj6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        y8b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        i9b.a(canvas, staticLayout2);
        if (!t2aVar.E()) {
            co.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = t2aVar.V;
        if (f > 0.0f) {
            fi7 fi7Var = t2aVar.b;
            boolean z = t2aVar.O || (fi7Var != null && pq7.v1(t2aVar.a).o4.A(fi7Var));
            if (this.L == null) {
                do6 do6Var = new do6();
                this.L = do6Var;
                do6Var.D = true;
                lj6 lj6Var2 = new lj6(true);
                this.K = lj6Var2;
                lj6Var2.c = true;
                this.L.m(lj6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                lj6 lj6Var3 = this.K;
                lj6Var3.n = true;
                lj6Var3.a();
                this.L.l();
            }
            do6 do6Var2 = this.L;
            if (z) {
                if (do6Var2.d() || this.L.c()) {
                    do6 do6Var3 = this.L;
                    do6Var3.b = -1L;
                    do6Var3.c = -1L;
                }
            } else if (!do6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            int u02 = l8c.u0(t2aVar.D() ? l8c.Sc : l8c.Rc, t2aVar.D);
            this.L.h(l8c.q1(0.05f, u02), l8c.q1(0.15f, u02), l8c.q1(0.1f, u02), l8c.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(s1a s1aVar, float f, float f2) {
        float M = cn.M(8.0f);
        RectF rectF = s1aVar.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            s1a s1aVar2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                s1a[] s1aVarArr = (s1a[]) spanned.getSpans(0, spanned.length(), s1a.class);
                if (s1aVarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(s1aVarArr[0]);
                    int spanEnd = spanned.getSpanEnd(s1aVarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            s1aVar2 = s1aVarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (s1aVar != s1aVar2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        hy9 hy9Var = this.N;
        if (hy9Var != null) {
            cn.r(hy9Var);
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
            t2a t2aVar = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof ltc) && url != null && url.startsWith("#")) {
                t2aVar.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) t2aVar.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = t2aVar.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = t2aVar.l(sld.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                i01 h = dg9.h(1, t2aVar.D, context, true);
                                h.w0 = false;
                                h.x0 = false;
                                LinearLayout j = dg9.j(context, 1);
                                TextView k = dg9.k(context, 1, 16.0f);
                                k.setTypeface(cn.o());
                                k.setText(xo6.M0(2131748831, null));
                                k.setGravity((xo6.a0 ? 5 : 3) | 16);
                                int i = l8c.d5;
                                n9c.X(k, i, t2aVar.D);
                                k.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                                j.addView(k, new LinearLayout.LayoutParams(-1, cn.M(48.0f)));
                                vj6 vj6Var = new vj6(context, t2aVar.D);
                                vj6Var.setTextSize(1, yxa.S0);
                                n9c.X(vj6Var, i, t2aVar.D);
                                n9c.G(vj6Var, l8c.e5, t2aVar.D);
                                vj6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                vj6Var.setPadding(cn.M(22.0f), 0, cn.M(22.0f), cn.M(16.0f));
                                vj6Var.setText(l);
                                j.addView(vj6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, mgf.c(-2.0f, -1));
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
                            Integer num = (Integer) t2aVar.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (t2aVar.E != null && intValue >= 0 && intValue < t2aVar.g.size()) {
                                    ViewParent parent = t2aVar.E.getParent();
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
                                        recyclerView.C0(0, (((t2aVar.E.getTop() + t2aVar.E.x0) + t2aVar.r(intValue, null)) - recyclerView.getPaddingTop()) - cn.M(8.0f), null);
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
            CharacterStyle ktcVar = ((characterStyle instanceof q2a) && TLObject.hasFlag(((q2a) characterStyle).b, 256)) ? new ktc(this.b.getText(), this.R, this.S, t2aVar.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            xf2 xf2Var = t2aVar.F;
            eg2 eg2Var = t2aVar.E;
            if (xf2Var != null && eg2Var != null) {
                View view4 = this.W;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                xf2Var.H(eg2Var, ktcVar, z);
                return;
            }
            if (z || (view = this.W) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.W);
        }
    }

    @Override // w6c
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // w6c
    public final int getRow() {
        return this.e;
    }

    @Override // w6c
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // w6c
    public final int getX() {
        return this.c;
    }

    @Override // w6c
    public final int getY() {
        return this.d;
    }

    @Override // c3c
    public final void h(View view) {
        View view2 = this.W;
        if (view2 != view || view2 == null) {
            return;
        }
        this.W = null;
        co.release((View) null, this.I);
        this.I = null;
        sj6 sj6Var = this.M;
        if (sj6Var != null) {
            sj6Var.c = null;
        }
        s1a[] p = p();
        if (p != null) {
            for (s1a s1aVar : p) {
                View view3 = this.W;
                s1aVar.h = null;
                s1aVar.a.a.h(view3);
            }
        }
    }

    @Override // c3c
    public final void i(int i) {
        this.e = i;
    }

    @Override // c3c
    public final void j(int i) {
        this.d = i;
    }

    @Override // c3c
    public final void k(View view) {
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            this.I = co.update(0, view, this.a.v && !this.w, this.I, this.b);
            sj6 sj6Var = this.M;
            if (sj6Var != null) {
                sj6Var.c = this.W;
            }
            s1a[] p = p();
            if (p != null) {
                for (s1a s1aVar : p) {
                    s1aVar.a(this.W);
                }
            }
        }
    }

    @Override // c3c
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        t2a t2aVar = this.a;
        boolean D = t2aVar.D();
        TextPaint textPaint = t2aVar.w;
        int u0 = l8c.u0(D ? l8c.Qc : l8c.Pc, t2aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = l8c.u0(t2aVar.D() ? l8c.Sc : l8c.Rc, t2aVar.D);
        pw7.b(canvas, this.b, i, f, new xg((Object) this, (Object) this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, h1a h1aVar) {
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
        h1aVar.a = staticLayout;
        h1aVar.b = spanStart;
        h1aVar.c = spanEnd;
        h1aVar.d = staticLayout.getWidth();
        return true;
    }

    public final s1a[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (s1a[]) spanned.getSpans(0, spanned.length(), s1a.class);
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
        q2a q2aVar;
        q2a q2aVar2;
        int spanEnd;
        q2a q2aVar3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        t2a t2aVar = this.a;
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
                y8b y8bVar = (y8b) obj;
                if (y8bVar.getBounds().contains(n, y)) {
                    this.P = y8bVar;
                    return true;
                }
            }
            s1a[] p = p();
            if (p != null) {
                for (s1a s1aVar : p) {
                    if (e(s1aVar, n, y)) {
                        q1a q1aVar = s1aVar.a;
                        if (q1aVar.b) {
                            return true;
                        }
                        this.U = s1aVar;
                        this.O = false;
                        q1aVar.m(true);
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
                        wj6 wj6Var = new wj6(this.Q, t2aVar.D, f, y, 0);
                        lj6 b = wj6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        sj6 sj6Var = this.M;
                        if (sj6Var == null) {
                            sj6Var = new sj6(this.W);
                            this.M = sj6Var;
                        }
                        sj6Var.a(wj6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    q2a[] q2aVarArr = (q2a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, q2a.class);
                    if (q2aVarArr != null) {
                        int length = q2aVarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            q2aVar = q2aVarArr[i3];
                            if (TLObject.hasFlag(q2aVar.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    q2aVar = null;
                    if (q2aVar != null) {
                        int spanStart2 = spannable.getSpanStart(q2aVar);
                        int spanEnd2 = spannable.getSpanEnd(q2aVar);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            q2a[] q2aVarArr2 = (q2a[]) spannable.getSpans(i4, i4, q2a.class);
                            int length2 = q2aVarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    q2aVar3 = null;
                                    break;
                                }
                                q2aVar3 = q2aVarArr2[i5];
                                if (TLObject.hasFlag(q2aVar3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (q2aVar3 == null || (spanStart = spannable.getSpanStart(q2aVar3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            q2a[] q2aVarArr3 = (q2a[]) spannable.getSpans(spanEnd2, spanEnd2, q2a.class);
                            int length3 = q2aVarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    q2aVar2 = null;
                                    break;
                                }
                                q2aVar2 = q2aVarArr3[i6];
                                if (TLObject.hasFlag(q2aVar2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (q2aVar2 == null || (spanEnd = spannable.getSpanEnd(q2aVar2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = q2aVar;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        wj6 wj6Var2 = new wj6(q2aVar, t2aVar.D, f, y, 0);
                        lj6 b2 = wj6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        sj6 sj6Var2 = this.M;
                        if (sj6Var2 == null) {
                            sj6Var2 = new sj6(this.W);
                            this.M = sj6Var2;
                        }
                        sj6Var2.a(wj6Var2, null);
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
            s1a s1aVar2 = this.U;
            if (s1aVar2 != null) {
                if (e(s1aVar2, n, y)) {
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
                    s1a s1aVar3 = this.U;
                    this.U = null;
                    s1aVar3.a.m(false);
                    if (this.O) {
                        z = false;
                    } else {
                        View view4 = this.W;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        eg2 eg2Var = t2aVar.E;
                        xf2 xf2Var = t2aVar.F;
                        if (eg2Var != null && xf2Var != null) {
                            xf2Var.I0(eg2Var, s1aVar3.b);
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
                    this.P.q = new r2a(this, view5, t2aVar);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((y8b) obj2).j(n, y, sqrt, false);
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
                    sj6 sj6Var3 = this.M;
                    if (sj6Var3 != null) {
                        sj6Var3.e(true);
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
                eg2 eg2Var2 = t2aVar.E;
                xf2 xf2Var2 = t2aVar.F;
                if (eg2Var2 == null || xf2Var2 == null) {
                    return true;
                }
                View view6 = this.W;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                xf2Var2.y1(coVar);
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
                    sj6 sj6Var4 = this.M;
                    if (sj6Var4 != null) {
                        sj6Var4.e(true);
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
        hy9 hy9Var = new hy9(this, (byte) 6);
        this.N = hy9Var;
        cn.h3(hy9Var, ViewConfiguration.getLongPressTimeout());
    }

    public s2a(t2a t2aVar, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(t2aVar, spannableStringBuilder, i, alignment, 1.0f);
    }

    public s2a(t2a t2aVar, SpannableStringBuilder spannableStringBuilder, int i) {
        this(t2aVar, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
