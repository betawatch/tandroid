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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l2a implements aqd, hmd {
    public static Paint X;
    public final AtomicReference H;
    public wn I;
    public final fj6 J;
    public fj6 K;
    public wn6 L;
    public mj6 M;
    public ay9 N;
    public boolean O;
    public r8b P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public ao T;
    public l1a U;
    public final RectF V;
    public View W;
    public final m2a a;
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

    public l2a(m2a m2aVar, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = m2aVar;
        TextPaint textPaint2 = m2aVar.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (g19.B(charSequence)) {
            for (j2a j2aVar : (j2a[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), j2a.class)) {
                int i4 = j2aVar.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    j2aVar.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = p24.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((ao[]) spanned.getSpans(0, spanned.length(), ao.class)).length != 0 || ((m24[]) spanned.getSpans(0, spanned.length(), m24.class)).length != 0 || ((l1a[]) spanned.getSpans(0, spanned.length(), l1a.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (ao aoVar : (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class)) {
                    aoVar.setPreserveFontMetrics(true);
                }
                for (m24 m24Var : (m24[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), m24.class)) {
                    m24Var.e = true;
                }
                for (l1a l1aVar : (l1a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), l1a.class)) {
                    if (l1aVar.a.a.s > 0) {
                        l1aVar.e = true;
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
                        for (m24 m24Var2 : (m24[]) spannableStringBuilder.getSpans(i5, indexOf, m24.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(m24Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                m24Var2.f = i3;
                            }
                        }
                        l1a[] l1aVarArr = (l1a[]) spannableStringBuilder.getSpans(i5, indexOf, l1a.class);
                        int length2 = l1aVarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            l1a l1aVar2 = l1aVarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(l1aVar2);
                            l1a[] l1aVarArr2 = l1aVarArr;
                            if (l1aVar2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                l1aVar2.f = i3;
                            }
                            i8++;
                            l1aVarArr = l1aVarArr2;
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
        int d = r3a.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            l1a[] l1aVarArr3 = (l1a[]) spanned2.getSpans(0, n.length(), l1a.class);
            if (l1aVarArr3.length > 0) {
                Arrays.sort(l1aVarArr3, new ko(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = l1aVarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = r3a.d(spannableStringBuilder2);
                        break;
                    }
                    l1a l1aVar3 = l1aVarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(l1aVar3);
                    int spanEnd = spanned2.getSpanEnd(l1aVar3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    l2a l2aVar = l1aVar3.a.a;
                    if (l2aVar.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, l2aVar.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (j2a j2aVar2 : (j2a[]) ((Spanned) n).getSpans(0, n.length(), j2a.class)) {
                if ((j2aVar2.b & 15) == 14) {
                    j2aVar2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            j2a[] j2aVarArr = (j2a[]) ((Spanned) n).getSpans(0, n.length(), j2a.class);
            int length4 = j2aVarArr.length;
            for (int i10 = 0; i10 < length4 && (j2aVarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = vh7.t5(n, m2aVar.w, i, f, 0.0f, false, alignment, false);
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
        fj6 fj6Var = null;
        r8b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (j2a j2aVar3 : (j2a[]) spanned3.getSpans(0, spanned3.length(), j2a.class)) {
                int i12 = j2aVar3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(j2aVar3);
                    int spanEnd2 = spanned3.getSpanEnd(j2aVar3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (fj6Var == null) {
                            fj6Var = new fj6(true);
                            i2 = 0;
                            fj6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        fj6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -an.M(6.0f) : TLObject.hasFlag(i12, 2048) ? an.M(2.0f) : i2;
                        fj6Var.o = M != 0 ? M + an.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, fj6Var);
                    }
                }
            }
            if (fj6Var != null) {
                fj6Var.n = true;
                this.J = fj6Var;
            }
        }
    }

    public static jf0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        l1a[] l1aVarArr;
        int i3;
        jf0 jf0Var = new jf0();
        int i4 = i2 - i;
        if (i4 > 0) {
            ao[] aoVarArr = (ao[]) spanned.getSpans(i, i2, ao.class);
            m24[] m24VarArr = (m24[]) spanned.getSpans(i, i2, m24.class);
            int[] iArr = (aoVarArr.length == 0 && m24VarArr.length == 0) ? null : new int[i4];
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
            for (m24 m24Var : m24VarArr) {
                int spanStart2 = spanned.getSpanStart(m24Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(m24Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    jf0Var.c = Math.max(jf0Var.c, m24Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            l1a[] l1aVarArr2 = (l1a[]) spanned.getSpans(i, i2, l1a.class);
            if (l1aVarArr2.length > 0) {
                l1aVarArr = null;
                for (l1a l1aVar : l1aVarArr2) {
                    int spanStart3 = spanned.getSpanStart(l1aVar);
                    if (l1aVar.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (l1aVarArr == null) {
                            l1aVarArr = new l1a[i4];
                        }
                        l1aVarArr[spanStart3 - i] = l1aVar;
                    }
                }
            } else {
                l1aVarArr = null;
            }
            if (iArr != null || l1aVarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    l1a l1aVar2 = l1aVarArr == null ? null : l1aVarArr[i10];
                    if (l1aVar2 != null) {
                        j1a j1aVar = l1aVar2.a;
                        l2a l2aVar = j1aVar.a;
                        l2a l2aVar2 = j1aVar.a;
                        if (l2aVar.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) l2aVar2.b.getText();
                            jf0 s = s(spanned2, 0, spanned2.length(), l2aVar2.b.getPaint());
                            jf0Var.a += s.a;
                            jf0Var.b = Math.max(1, s.b) + jf0Var.b;
                            jf0Var.c = Math.max(jf0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(l1aVar2));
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

    @Override // aqd
    public final Layout a() {
        return this.b;
    }

    @Override // hmd
    public final int b() {
        return this.s;
    }

    @Override // aqd
    public final Rect c() {
        return null;
    }

    @Override // hmd
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        m2a m2aVar = this.a;
        boolean D = m2aVar.D();
        TextPaint textPaint = m2aVar.w;
        int u0 = ord.u0(D ? ord.Qc : ord.Pc, m2aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = ord.u0(m2aVar.D() ? ord.Sc : ord.Rc, m2aVar.D);
        fj6 fj6Var = this.J;
        if (fj6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(fj6.c());
            }
            X.setColor((m2aVar.y.h() & 16777215) | 855638016);
            canvas.drawPath(fj6Var, X);
        }
        View view2 = view != null ? view : this.W;
        mj6 mj6Var = this.M;
        if (mj6Var != null && mj6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        r8b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        b9b.a(canvas, staticLayout2);
        if (!m2aVar.E()) {
            ao.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = m2aVar.V;
        if (f > 0.0f) {
            vh7 vh7Var = m2aVar.b;
            boolean z = m2aVar.O || (vh7Var != null && kq7.w1(m2aVar.a).o4.B(vh7Var));
            if (this.L == null) {
                wn6 wn6Var = new wn6();
                this.L = wn6Var;
                wn6Var.D = true;
                fj6 fj6Var2 = new fj6(true);
                this.K = fj6Var2;
                fj6Var2.c = true;
                this.L.m(fj6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                fj6 fj6Var3 = this.K;
                fj6Var3.n = true;
                fj6Var3.a();
                this.L.l();
            }
            wn6 wn6Var2 = this.L;
            if (z) {
                if (wn6Var2.d() || this.L.c()) {
                    wn6 wn6Var3 = this.L;
                    wn6Var3.b = -1L;
                    wn6Var3.c = -1L;
                }
            } else if (!wn6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            int u02 = ord.u0(m2aVar.D() ? ord.Sc : ord.Rc, m2aVar.D);
            this.L.h(ord.q1(0.05f, u02), ord.q1(0.15f, u02), ord.q1(0.1f, u02), ord.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(l1a l1aVar, float f, float f2) {
        float M = an.M(8.0f);
        RectF rectF = l1aVar.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            l1a l1aVar2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                l1a[] l1aVarArr = (l1a[]) spanned.getSpans(0, spanned.length(), l1a.class);
                if (l1aVarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(l1aVarArr[0]);
                    int spanEnd = spanned.getSpanEnd(l1aVarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            l1aVar2 = l1aVarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (l1aVar != l1aVar2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        ay9 ay9Var = this.N;
        if (ay9Var != null) {
            an.r(ay9Var);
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
            m2a m2aVar = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof pce) && url != null && url.startsWith("#")) {
                m2aVar.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) m2aVar.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = m2aVar.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = m2aVar.l(z4f.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                d01 h = de9.h(1, m2aVar.D, context, true);
                                h.w0 = false;
                                h.x0 = false;
                                LinearLayout j = de9.j(context, 1);
                                TextView k = de9.k(context, 1, 16.0f);
                                k.setTypeface(an.o());
                                k.setText(qo6.M0(2131748834, null));
                                k.setGravity((qo6.a0 ? 5 : 3) | 16);
                                int i = ord.d5;
                                qsd.X(k, i, m2aVar.D);
                                k.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                                j.addView(k, new LinearLayout.LayoutParams(-1, an.M(48.0f)));
                                pj6 pj6Var = new pj6(context, m2aVar.D);
                                pj6Var.setTextSize(1, pxa.S0);
                                qsd.X(pj6Var, i, m2aVar.D);
                                qsd.G(pj6Var, ord.e5, m2aVar.D);
                                pj6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                pj6Var.setPadding(an.M(22.0f), 0, an.M(22.0f), an.M(16.0f));
                                pj6Var.setText(l);
                                j.addView(pj6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, tzg.c(-2.0f, -1));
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
                            Integer num = (Integer) m2aVar.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (m2aVar.E != null && intValue >= 0 && intValue < m2aVar.g.size()) {
                                    ViewParent parent = m2aVar.E.getParent();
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
                                        recyclerView.C0(0, (((m2aVar.E.getTop() + m2aVar.E.x0) + m2aVar.r(intValue, null)) - recyclerView.getPaddingTop()) - an.M(8.0f), null);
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
            CharacterStyle oceVar = ((characterStyle instanceof j2a) && TLObject.hasFlag(((j2a) characterStyle).b, 256)) ? new oce(this.b.getText(), this.R, this.S, m2aVar.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            pf2 pf2Var = m2aVar.F;
            wf2 wf2Var = m2aVar.E;
            if (pf2Var != null && wf2Var != null) {
                View view4 = this.W;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                pf2Var.K(wf2Var, oceVar, z);
                return;
            }
            if (z || (view = this.W) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.W);
        }
    }

    @Override // aqd
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // aqd
    public final int getRow() {
        return this.e;
    }

    @Override // aqd
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // aqd
    public final int getX() {
        return this.c;
    }

    @Override // aqd
    public final int getY() {
        return this.d;
    }

    @Override // hmd
    public final void h(View view) {
        View view2 = this.W;
        if (view2 != view || view2 == null) {
            return;
        }
        this.W = null;
        ao.release((View) null, this.I);
        this.I = null;
        mj6 mj6Var = this.M;
        if (mj6Var != null) {
            mj6Var.c = null;
        }
        l1a[] p = p();
        if (p != null) {
            for (l1a l1aVar : p) {
                View view3 = this.W;
                l1aVar.h = null;
                l1aVar.a.a.h(view3);
            }
        }
    }

    @Override // hmd
    public final void i(int i) {
        this.e = i;
    }

    @Override // hmd
    public final void j(int i) {
        this.d = i;
    }

    @Override // hmd
    public final void k(View view) {
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            this.I = ao.update(0, view, this.a.v && !this.w, this.I, this.b);
            mj6 mj6Var = this.M;
            if (mj6Var != null) {
                mj6Var.c = this.W;
            }
            l1a[] p = p();
            if (p != null) {
                for (l1a l1aVar : p) {
                    l1aVar.a(this.W);
                }
            }
        }
    }

    @Override // hmd
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        m2a m2aVar = this.a;
        boolean D = m2aVar.D();
        TextPaint textPaint = m2aVar.w;
        int u0 = ord.u0(D ? ord.Qc : ord.Pc, m2aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = ord.u0(m2aVar.D() ? ord.Sc : ord.Rc, m2aVar.D);
        lw7.b(canvas, this.b, i, f, new wg((Object) this, (Object) this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, a1a a1aVar) {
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
        a1aVar.a = staticLayout;
        a1aVar.b = spanStart;
        a1aVar.c = spanEnd;
        a1aVar.d = staticLayout.getWidth();
        return true;
    }

    public final l1a[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (l1a[]) spanned.getSpans(0, spanned.length(), l1a.class);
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
        j2a j2aVar;
        j2a j2aVar2;
        int spanEnd;
        j2a j2aVar3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        m2a m2aVar = this.a;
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
                r8b r8bVar = (r8b) obj;
                if (r8bVar.getBounds().contains(n, y)) {
                    this.P = r8bVar;
                    return true;
                }
            }
            l1a[] p = p();
            if (p != null) {
                for (l1a l1aVar : p) {
                    if (e(l1aVar, n, y)) {
                        j1a j1aVar = l1aVar.a;
                        if (j1aVar.b) {
                            return true;
                        }
                        this.U = l1aVar;
                        this.O = false;
                        j1aVar.m(true);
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
                        qj6 qj6Var = new qj6(this.Q, m2aVar.D, f, y, 0);
                        fj6 b = qj6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        mj6 mj6Var = this.M;
                        if (mj6Var == null) {
                            mj6Var = new mj6(this.W);
                            this.M = mj6Var;
                        }
                        mj6Var.a(qj6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    j2a[] j2aVarArr = (j2a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, j2a.class);
                    if (j2aVarArr != null) {
                        int length = j2aVarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            j2aVar = j2aVarArr[i3];
                            if (TLObject.hasFlag(j2aVar.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    j2aVar = null;
                    if (j2aVar != null) {
                        int spanStart2 = spannable.getSpanStart(j2aVar);
                        int spanEnd2 = spannable.getSpanEnd(j2aVar);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            j2a[] j2aVarArr2 = (j2a[]) spannable.getSpans(i4, i4, j2a.class);
                            int length2 = j2aVarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    j2aVar3 = null;
                                    break;
                                }
                                j2aVar3 = j2aVarArr2[i5];
                                if (TLObject.hasFlag(j2aVar3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (j2aVar3 == null || (spanStart = spannable.getSpanStart(j2aVar3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            j2a[] j2aVarArr3 = (j2a[]) spannable.getSpans(spanEnd2, spanEnd2, j2a.class);
                            int length3 = j2aVarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    j2aVar2 = null;
                                    break;
                                }
                                j2aVar2 = j2aVarArr3[i6];
                                if (TLObject.hasFlag(j2aVar2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (j2aVar2 == null || (spanEnd = spannable.getSpanEnd(j2aVar2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = j2aVar;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        qj6 qj6Var2 = new qj6(j2aVar, m2aVar.D, f, y, 0);
                        fj6 b2 = qj6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        mj6 mj6Var2 = this.M;
                        if (mj6Var2 == null) {
                            mj6Var2 = new mj6(this.W);
                            this.M = mj6Var2;
                        }
                        mj6Var2.a(qj6Var2, null);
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
            l1a l1aVar2 = this.U;
            if (l1aVar2 != null) {
                if (e(l1aVar2, n, y)) {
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
                    l1a l1aVar3 = this.U;
                    this.U = null;
                    l1aVar3.a.m(false);
                    if (this.O) {
                        z = false;
                    } else {
                        View view4 = this.W;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        wf2 wf2Var = m2aVar.E;
                        pf2 pf2Var = m2aVar.F;
                        if (wf2Var != null && pf2Var != null) {
                            pf2Var.I0(wf2Var, l1aVar3.b);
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
                    this.P.q = new k2a(this, view5, m2aVar);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((r8b) obj2).j(n, y, sqrt, false);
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
                    mj6 mj6Var3 = this.M;
                    if (mj6Var3 != null) {
                        mj6Var3.e(true);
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
                wf2 wf2Var2 = m2aVar.E;
                pf2 pf2Var2 = m2aVar.F;
                if (wf2Var2 == null || pf2Var2 == null) {
                    return true;
                }
                View view6 = this.W;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                pf2Var2.B1(aoVar);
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
                    mj6 mj6Var4 = this.M;
                    if (mj6Var4 != null) {
                        mj6Var4.e(true);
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
        ay9 ay9Var = new ay9(this, (byte) 6);
        this.N = ay9Var;
        an.i3(ay9Var, ViewConfiguration.getLongPressTimeout());
    }

    public l2a(m2a m2aVar, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(m2aVar, spannableStringBuilder, i, alignment, 1.0f);
    }

    public l2a(m2a m2aVar, SpannableStringBuilder spannableStringBuilder, int i) {
        this(m2aVar, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
