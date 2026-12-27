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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m1a implements rod, ykd {
    public static Paint X;
    public final AtomicReference H;
    public wn I;
    public final dj6 J;
    public dj6 K;
    public un6 L;
    public kj6 M;
    public bx9 N;
    public boolean O;
    public s7b P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public ao T;
    public m0a U;
    public final RectF V;
    public View W;
    public final n1a a;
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

    public m1a(n1a n1aVar, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = n1aVar;
        TextPaint textPaint2 = n1aVar.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (g09.B(charSequence)) {
            for (k1a k1aVar : (k1a[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), k1a.class)) {
                int i4 = k1aVar.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    k1aVar.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = o24.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((ao[]) spanned.getSpans(0, spanned.length(), ao.class)).length != 0 || ((l24[]) spanned.getSpans(0, spanned.length(), l24.class)).length != 0 || ((m0a[]) spanned.getSpans(0, spanned.length(), m0a.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (ao aoVar : (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class)) {
                    aoVar.setPreserveFontMetrics(true);
                }
                for (l24 l24Var : (l24[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), l24.class)) {
                    l24Var.e = true;
                }
                for (m0a m0aVar : (m0a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), m0a.class)) {
                    if (m0aVar.a.a.s > 0) {
                        m0aVar.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    jf0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(i5, indexOf, ao.class);
                        int length = aoVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            ao aoVar2 = aoVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(aoVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                aoVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (l24 l24Var2 : (l24[]) spannableStringBuilder.getSpans(i5, indexOf, l24.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(l24Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                l24Var2.f = i3;
                            }
                        }
                        m0a[] m0aVarArr = (m0a[]) spannableStringBuilder.getSpans(i5, indexOf, m0a.class);
                        int length2 = m0aVarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            m0a m0aVar2 = m0aVarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(m0aVar2);
                            m0a[] m0aVarArr2 = m0aVarArr;
                            if (m0aVar2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                m0aVar2.f = i3;
                            }
                            i8++;
                            m0aVarArr = m0aVarArr2;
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
        int d = s2a.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            m0a[] m0aVarArr3 = (m0a[]) spanned2.getSpans(0, n.length(), m0a.class);
            if (m0aVarArr3.length > 0) {
                Arrays.sort(m0aVarArr3, new ko(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = m0aVarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = s2a.d(spannableStringBuilder2);
                        break;
                    }
                    m0a m0aVar3 = m0aVarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(m0aVar3);
                    int spanEnd = spanned2.getSpanEnd(m0aVar3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    m1a m1aVar = m0aVar3.a.a;
                    if (m1aVar.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, m1aVar.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (k1a k1aVar2 : (k1a[]) ((Spanned) n).getSpans(0, n.length(), k1a.class)) {
                if ((k1aVar2.b & 15) == 14) {
                    k1aVar2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            k1a[] k1aVarArr = (k1a[]) ((Spanned) n).getSpans(0, n.length(), k1a.class);
            int length4 = k1aVarArr.length;
            for (int i10 = 0; i10 < length4 && (k1aVarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = hh7.t5(n, n1aVar.w, i, f, 0.0f, false, alignment, false);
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
        dj6 dj6Var = null;
        s7b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (k1a k1aVar3 : (k1a[]) spanned3.getSpans(0, spanned3.length(), k1a.class)) {
                int i12 = k1aVar3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(k1aVar3);
                    int spanEnd2 = spanned3.getSpanEnd(k1aVar3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (dj6Var == null) {
                            dj6Var = new dj6(true);
                            i2 = 0;
                            dj6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        dj6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -an.M(6.0f) : TLObject.hasFlag(i12, 2048) ? an.M(2.0f) : i2;
                        dj6Var.o = M != 0 ? M + an.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, dj6Var);
                    }
                }
            }
            if (dj6Var != null) {
                dj6Var.n = true;
                this.J = dj6Var;
            }
        }
    }

    public static jf0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        m0a[] m0aVarArr;
        int i3;
        jf0 jf0Var = new jf0();
        int i4 = i2 - i;
        if (i4 > 0) {
            ao[] aoVarArr = (ao[]) spanned.getSpans(i, i2, ao.class);
            l24[] l24VarArr = (l24[]) spanned.getSpans(i, i2, l24.class);
            int[] iArr = (aoVarArr.length == 0 && l24VarArr.length == 0) ? null : new int[i4];
            int length = aoVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                ao aoVar = aoVarArr[i6];
                int spanStart = spanned.getSpanStart(aoVar);
                int min = Math.min(i2, spanned.getSpanEnd(aoVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    jf0Var.c = Math.max(jf0Var.c, aoVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (l24 l24Var : l24VarArr) {
                int spanStart2 = spanned.getSpanStart(l24Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(l24Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    jf0Var.c = Math.max(jf0Var.c, l24Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            m0a[] m0aVarArr2 = (m0a[]) spanned.getSpans(i, i2, m0a.class);
            if (m0aVarArr2.length > 0) {
                m0aVarArr = null;
                for (m0a m0aVar : m0aVarArr2) {
                    int spanStart3 = spanned.getSpanStart(m0aVar);
                    if (m0aVar.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (m0aVarArr == null) {
                            m0aVarArr = new m0a[i4];
                        }
                        m0aVarArr[spanStart3 - i] = m0aVar;
                    }
                }
            } else {
                m0aVarArr = null;
            }
            if (iArr != null || m0aVarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    m0a m0aVar2 = m0aVarArr == null ? null : m0aVarArr[i10];
                    if (m0aVar2 != null) {
                        k0a k0aVar = m0aVar2.a;
                        m1a m1aVar = k0aVar.a;
                        m1a m1aVar2 = k0aVar.a;
                        if (m1aVar.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) m1aVar2.b.getText();
                            jf0 s = s(spanned2, 0, spanned2.length(), m1aVar2.b.getPaint());
                            jf0Var.a += s.a;
                            jf0Var.b = Math.max(1, s.b) + jf0Var.b;
                            jf0Var.c = Math.max(jf0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(m0aVar2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        jf0Var.a++;
                        jf0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            jf0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return jf0Var;
    }

    @Override // rod
    public final Layout a() {
        return this.b;
    }

    @Override // ykd
    public final int b() {
        return this.s;
    }

    @Override // rod
    public final Rect c() {
        return null;
    }

    @Override // ykd
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        n1a n1aVar = this.a;
        boolean D = n1aVar.D();
        TextPaint textPaint = n1aVar.w;
        int u0 = fqd.u0(D ? fqd.Qc : fqd.Pc, n1aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = fqd.u0(n1aVar.D() ? fqd.Sc : fqd.Rc, n1aVar.D);
        dj6 dj6Var = this.J;
        if (dj6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(dj6.c());
            }
            X.setColor((n1aVar.y.h() & 16777215) | 855638016);
            canvas.drawPath(dj6Var, X);
        }
        View view2 = view != null ? view : this.W;
        kj6 kj6Var = this.M;
        if (kj6Var != null && kj6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        s7b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        c8b.a(canvas, staticLayout2);
        if (!n1aVar.E()) {
            ao.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = n1aVar.V;
        if (f > 0.0f) {
            hh7 hh7Var = n1aVar.b;
            boolean z = n1aVar.O || (hh7Var != null && wp7.w1(n1aVar.a).o4.B(hh7Var));
            if (this.L == null) {
                un6 un6Var = new un6();
                this.L = un6Var;
                un6Var.D = true;
                dj6 dj6Var2 = new dj6(true);
                this.K = dj6Var2;
                dj6Var2.c = true;
                this.L.m(dj6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                dj6 dj6Var3 = this.K;
                dj6Var3.n = true;
                dj6Var3.a();
                this.L.l();
            }
            un6 un6Var2 = this.L;
            if (z) {
                if (un6Var2.d() || this.L.c()) {
                    un6 un6Var3 = this.L;
                    un6Var3.b = -1L;
                    un6Var3.c = -1L;
                }
            } else if (!un6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            int u02 = fqd.u0(n1aVar.D() ? fqd.Sc : fqd.Rc, n1aVar.D);
            this.L.h(fqd.q1(0.05f, u02), fqd.q1(0.15f, u02), fqd.q1(0.1f, u02), fqd.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(m0a m0aVar, float f, float f2) {
        float M = an.M(8.0f);
        RectF rectF = m0aVar.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            m0a m0aVar2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                m0a[] m0aVarArr = (m0a[]) spanned.getSpans(0, spanned.length(), m0a.class);
                if (m0aVarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(m0aVarArr[0]);
                    int spanEnd = spanned.getSpanEnd(m0aVarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            m0aVar2 = m0aVarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (m0aVar != m0aVar2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        bx9 bx9Var = this.N;
        if (bx9Var != null) {
            an.r(bx9Var);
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
            n1a n1aVar = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof dbe) && url != null && url.startsWith("#")) {
                n1aVar.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) n1aVar.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = n1aVar.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = n1aVar.l(k3f.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                d01 h = dd9.h(1, n1aVar.D, context, true);
                                h.w0 = false;
                                h.x0 = false;
                                LinearLayout j = dd9.j(context, 1);
                                TextView k = dd9.k(context, 1, 16.0f);
                                k.setTypeface(an.o());
                                k.setText(oo6.M0(2131748834, null));
                                k.setGravity((oo6.a0 ? 5 : 3) | 16);
                                int i = fqd.d5;
                                hrd.X(k, i, n1aVar.D);
                                k.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                                j.addView(k, new LinearLayout.LayoutParams(-1, an.M(48.0f)));
                                nj6 nj6Var = new nj6(context, n1aVar.D);
                                nj6Var.setTextSize(1, pwa.S0);
                                hrd.X(nj6Var, i, n1aVar.D);
                                hrd.G(nj6Var, fqd.e5, n1aVar.D);
                                nj6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                nj6Var.setPadding(an.M(22.0f), 0, an.M(22.0f), an.M(16.0f));
                                nj6Var.setText(l);
                                j.addView(nj6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, hyg.c(-2.0f, -1));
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
                            Integer num = (Integer) n1aVar.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (n1aVar.E != null && intValue >= 0 && intValue < n1aVar.g.size()) {
                                    ViewParent parent = n1aVar.E.getParent();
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
                                        recyclerView.C0(0, (((n1aVar.E.getTop() + n1aVar.E.x0) + n1aVar.r(intValue, null)) - recyclerView.getPaddingTop()) - an.M(8.0f), null);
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
            CharacterStyle cbeVar = ((characterStyle instanceof k1a) && TLObject.hasFlag(((k1a) characterStyle).b, 256)) ? new cbe(this.b.getText(), this.R, this.S, n1aVar.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            of2 of2Var = n1aVar.F;
            vf2 vf2Var = n1aVar.E;
            if (of2Var != null && vf2Var != null) {
                View view4 = this.W;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                of2Var.K(vf2Var, cbeVar, z);
                return;
            }
            if (z || (view = this.W) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.W);
        }
    }

    @Override // rod
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // rod
    public final int getRow() {
        return this.e;
    }

    @Override // rod
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // rod
    public final int getX() {
        return this.c;
    }

    @Override // rod
    public final int getY() {
        return this.d;
    }

    @Override // ykd
    public final void h(View view) {
        View view2 = this.W;
        if (view2 != view || view2 == null) {
            return;
        }
        this.W = null;
        ao.release((View) null, this.I);
        this.I = null;
        kj6 kj6Var = this.M;
        if (kj6Var != null) {
            kj6Var.c = null;
        }
        m0a[] p = p();
        if (p != null) {
            for (m0a m0aVar : p) {
                View view3 = this.W;
                m0aVar.h = null;
                m0aVar.a.a.h(view3);
            }
        }
    }

    @Override // ykd
    public final void i(int i) {
        this.e = i;
    }

    @Override // ykd
    public final void j(int i) {
        this.d = i;
    }

    @Override // ykd
    public final void k(View view) {
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            this.I = ao.update(0, view, this.a.v && !this.w, this.I, this.b);
            kj6 kj6Var = this.M;
            if (kj6Var != null) {
                kj6Var.c = this.W;
            }
            m0a[] p = p();
            if (p != null) {
                for (m0a m0aVar : p) {
                    m0aVar.a(this.W);
                }
            }
        }
    }

    @Override // ykd
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        n1a n1aVar = this.a;
        boolean D = n1aVar.D();
        TextPaint textPaint = n1aVar.w;
        int u0 = fqd.u0(D ? fqd.Qc : fqd.Pc, n1aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = fqd.u0(n1aVar.D() ? fqd.Sc : fqd.Rc, n1aVar.D);
        xv7.b(canvas, this.b, i, f, new wg((Object) this, (Object) this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, b0a b0aVar) {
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
        b0aVar.a = staticLayout;
        b0aVar.b = spanStart;
        b0aVar.c = spanEnd;
        b0aVar.d = staticLayout.getWidth();
        return true;
    }

    public final m0a[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (m0a[]) spanned.getSpans(0, spanned.length(), m0a.class);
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
        k1a k1aVar;
        k1a k1aVar2;
        int spanEnd;
        k1a k1aVar3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        n1a n1aVar = this.a;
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
                s7b s7bVar = (s7b) obj;
                if (s7bVar.getBounds().contains(n, y)) {
                    this.P = s7bVar;
                    return true;
                }
            }
            m0a[] p = p();
            if (p != null) {
                for (m0a m0aVar : p) {
                    if (e(m0aVar, n, y)) {
                        k0a k0aVar = m0aVar.a;
                        if (k0aVar.b) {
                            return true;
                        }
                        this.U = m0aVar;
                        this.O = false;
                        k0aVar.m(true);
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
                        oj6 oj6Var = new oj6(this.Q, n1aVar.D, f, y, 0);
                        dj6 b = oj6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        kj6 kj6Var = this.M;
                        if (kj6Var == null) {
                            kj6Var = new kj6(this.W);
                            this.M = kj6Var;
                        }
                        kj6Var.a(oj6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    k1a[] k1aVarArr = (k1a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, k1a.class);
                    if (k1aVarArr != null) {
                        int length = k1aVarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            k1aVar = k1aVarArr[i3];
                            if (TLObject.hasFlag(k1aVar.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    k1aVar = null;
                    if (k1aVar != null) {
                        int spanStart2 = spannable.getSpanStart(k1aVar);
                        int spanEnd2 = spannable.getSpanEnd(k1aVar);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            k1a[] k1aVarArr2 = (k1a[]) spannable.getSpans(i4, i4, k1a.class);
                            int length2 = k1aVarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    k1aVar3 = null;
                                    break;
                                }
                                k1aVar3 = k1aVarArr2[i5];
                                if (TLObject.hasFlag(k1aVar3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (k1aVar3 == null || (spanStart = spannable.getSpanStart(k1aVar3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            k1a[] k1aVarArr3 = (k1a[]) spannable.getSpans(spanEnd2, spanEnd2, k1a.class);
                            int length3 = k1aVarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    k1aVar2 = null;
                                    break;
                                }
                                k1aVar2 = k1aVarArr3[i6];
                                if (TLObject.hasFlag(k1aVar2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (k1aVar2 == null || (spanEnd = spannable.getSpanEnd(k1aVar2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = k1aVar;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        oj6 oj6Var2 = new oj6(k1aVar, n1aVar.D, f, y, 0);
                        dj6 b2 = oj6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        kj6 kj6Var2 = this.M;
                        if (kj6Var2 == null) {
                            kj6Var2 = new kj6(this.W);
                            this.M = kj6Var2;
                        }
                        kj6Var2.a(oj6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    ao[] aoVarArr = (ao[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ao.class);
                    if (aoVarArr != null && aoVarArr.length > 0) {
                        this.T = aoVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            m0a m0aVar2 = this.U;
            if (m0aVar2 != null) {
                if (e(m0aVar2, n, y)) {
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
                    m0a m0aVar3 = this.U;
                    this.U = null;
                    m0aVar3.a.m(false);
                    if (this.O) {
                        z = false;
                    } else {
                        View view4 = this.W;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        vf2 vf2Var = n1aVar.E;
                        of2 of2Var = n1aVar.F;
                        if (vf2Var != null && of2Var != null) {
                            of2Var.H0(vf2Var, m0aVar3.b);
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
                    this.P.q = new l1a(this, view5, n1aVar);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((s7b) obj2).j(n, y, sqrt, false);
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
                    kj6 kj6Var3 = this.M;
                    if (kj6Var3 != null) {
                        kj6Var3.e(true);
                    }
                    this.Q = null;
                    this.O = false;
                    return true;
                }
                ao aoVar = this.T;
                if (aoVar == null) {
                    return false;
                }
                this.T = null;
                vf2 vf2Var2 = n1aVar.E;
                of2 of2Var2 = n1aVar.F;
                if (vf2Var2 == null || of2Var2 == null) {
                    return true;
                }
                View view6 = this.W;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                of2Var2.A1(aoVar);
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
                    kj6 kj6Var4 = this.M;
                    if (kj6Var4 != null) {
                        kj6Var4.e(true);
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
        bx9 bx9Var = new bx9(this, (byte) 6);
        this.N = bx9Var;
        an.i3(bx9Var, ViewConfiguration.getLongPressTimeout());
    }

    public m1a(n1a n1aVar, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(n1aVar, spannableStringBuilder, i, alignment, 1.0f);
    }

    public m1a(n1a n1aVar, SpannableStringBuilder spannableStringBuilder, int i) {
        this(n1aVar, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
