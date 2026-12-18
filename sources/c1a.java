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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c1a implements u4c, b1c {
    public static Paint X;
    public final AtomicReference H;
    public ym I;
    public final ci6 J;
    public ci6 K;
    public um6 L;
    public ji6 M;
    public w0a N;
    public boolean O;
    public b7b P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public cn T;
    public b0a U;
    public final RectF V;
    public View W;
    public final d1a a;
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

    public c1a(d1a d1aVar, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = d1aVar;
        TextPaint textPaint2 = d1aVar.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (wz8.B(charSequence)) {
            for (a1a a1aVar : (a1a[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), a1a.class)) {
                int i4 = a1aVar.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    a1aVar.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = m14.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((cn[]) spanned.getSpans(0, spanned.length(), cn.class)).length != 0 || ((j14[]) spanned.getSpans(0, spanned.length(), j14.class)).length != 0 || ((b0a[]) spanned.getSpans(0, spanned.length(), b0a.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (cn cnVar : (cn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cn.class)) {
                    cnVar.setPreserveFontMetrics(true);
                }
                for (j14 j14Var : (j14[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), j14.class)) {
                    j14Var.e = true;
                }
                for (b0a b0aVar : (b0a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), b0a.class)) {
                    if (b0aVar.a.a.s > 0) {
                        b0aVar.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    le0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        cn[] cnVarArr = (cn[]) spannableStringBuilder.getSpans(i5, indexOf, cn.class);
                        int length = cnVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            cn cnVar2 = cnVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(cnVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                cnVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (j14 j14Var2 : (j14[]) spannableStringBuilder.getSpans(i5, indexOf, j14.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(j14Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                j14Var2.f = i3;
                            }
                        }
                        b0a[] b0aVarArr = (b0a[]) spannableStringBuilder.getSpans(i5, indexOf, b0a.class);
                        int length2 = b0aVarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            b0a b0aVar2 = b0aVarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(b0aVar2);
                            b0a[] b0aVarArr2 = b0aVarArr;
                            if (b0aVar2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                b0aVar2.f = i3;
                            }
                            i8++;
                            b0aVarArr = b0aVarArr2;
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
        int d = i2a.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            b0a[] b0aVarArr3 = (b0a[]) spanned2.getSpans(0, n.length(), b0a.class);
            if (b0aVarArr3.length > 0) {
                Arrays.sort(b0aVarArr3, new ln(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = b0aVarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = i2a.d(spannableStringBuilder2);
                        break;
                    }
                    b0a b0aVar3 = b0aVarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(b0aVar3);
                    int spanEnd = spanned2.getSpanEnd(b0aVar3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    c1a c1aVar = b0aVar3.a.a;
                    if (c1aVar.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, c1aVar.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (a1a a1aVar2 : (a1a[]) ((Spanned) n).getSpans(0, n.length(), a1a.class)) {
                if ((a1aVar2.b & 15) == 14) {
                    a1aVar2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            a1a[] a1aVarArr = (a1a[]) ((Spanned) n).getSpans(0, n.length(), a1a.class);
            int length4 = a1aVarArr.length;
            for (int i10 = 0; i10 < length4 && (a1aVarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = ug7.m5(n, d1aVar.w, i, f, 0.0f, false, alignment, false);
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
        ci6 ci6Var = null;
        b7b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (a1a a1aVar3 : (a1a[]) spanned3.getSpans(0, spanned3.length(), a1a.class)) {
                int i12 = a1aVar3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(a1aVar3);
                    int spanEnd2 = spanned3.getSpanEnd(a1aVar3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ci6Var == null) {
                            ci6Var = new ci6(true);
                            i2 = 0;
                            ci6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ci6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -cm.M(6.0f) : TLObject.hasFlag(i12, 2048) ? cm.M(2.0f) : i2;
                        ci6Var.o = M != 0 ? M + cm.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ci6Var);
                    }
                }
            }
            if (ci6Var != null) {
                ci6Var.n = true;
                this.J = ci6Var;
            }
        }
    }

    public static le0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        b0a[] b0aVarArr;
        int i3;
        le0 le0Var = new le0();
        int i4 = i2 - i;
        if (i4 > 0) {
            cn[] cnVarArr = (cn[]) spanned.getSpans(i, i2, cn.class);
            j14[] j14VarArr = (j14[]) spanned.getSpans(i, i2, j14.class);
            int[] iArr = (cnVarArr.length == 0 && j14VarArr.length == 0) ? null : new int[i4];
            int length = cnVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                cn cnVar = cnVarArr[i6];
                int spanStart = spanned.getSpanStart(cnVar);
                int min = Math.min(i2, spanned.getSpanEnd(cnVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    le0Var.c = Math.max(le0Var.c, cnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (j14 j14Var : j14VarArr) {
                int spanStart2 = spanned.getSpanStart(j14Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(j14Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    le0Var.c = Math.max(le0Var.c, j14Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            b0a[] b0aVarArr2 = (b0a[]) spanned.getSpans(i, i2, b0a.class);
            if (b0aVarArr2.length > 0) {
                b0aVarArr = null;
                for (b0a b0aVar : b0aVarArr2) {
                    int spanStart3 = spanned.getSpanStart(b0aVar);
                    if (b0aVar.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (b0aVarArr == null) {
                            b0aVarArr = new b0a[i4];
                        }
                        b0aVarArr[spanStart3 - i] = b0aVar;
                    }
                }
            } else {
                b0aVarArr = null;
            }
            if (iArr != null || b0aVarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    b0a b0aVar2 = b0aVarArr == null ? null : b0aVarArr[i10];
                    if (b0aVar2 != null) {
                        zz9 zz9Var = b0aVar2.a;
                        c1a c1aVar = zz9Var.a;
                        c1a c1aVar2 = zz9Var.a;
                        if (c1aVar.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) c1aVar2.b.getText();
                            le0 s = s(spanned2, 0, spanned2.length(), c1aVar2.b.getPaint());
                            le0Var.a += s.a;
                            le0Var.b = Math.max(1, s.b) + le0Var.b;
                            le0Var.c = Math.max(le0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(b0aVar2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        le0Var.a++;
                        le0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            le0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return le0Var;
    }

    @Override // u4c, cv7
    public final Layout a() {
        return this.b;
    }

    @Override // b1c
    public final int b() {
        return this.s;
    }

    @Override // u4c
    public final Rect c() {
        return null;
    }

    @Override // b1c
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        d1a d1aVar = this.a;
        boolean D = d1aVar.D();
        TextPaint textPaint = d1aVar.w;
        int u0 = j6c.u0(D ? j6c.Qc : j6c.Pc, d1aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = j6c.u0(d1aVar.D() ? j6c.Sc : j6c.Rc, d1aVar.D);
        ci6 ci6Var = this.J;
        if (ci6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(ci6.c());
            }
            X.setColor((d1aVar.y.h() & 16777215) | 855638016);
            canvas.drawPath(ci6Var, X);
        }
        View view2 = view != null ? view : this.W;
        ji6 ji6Var = this.M;
        if (ji6Var != null && ji6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        b7b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        l7b.a(canvas, staticLayout2);
        if (!d1aVar.E()) {
            cn.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = d1aVar.V;
        if (f > 0.0f) {
            ug7 ug7Var = d1aVar.b;
            boolean z = d1aVar.O || (ug7Var != null && ep7.s1(d1aVar.a).o4.A(ug7Var));
            if (this.L == null) {
                um6 um6Var = new um6();
                this.L = um6Var;
                um6Var.D = true;
                ci6 ci6Var2 = new ci6(true);
                this.K = ci6Var2;
                ci6Var2.c = true;
                this.L.m(ci6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                ci6 ci6Var3 = this.K;
                ci6Var3.n = true;
                ci6Var3.a();
                this.L.l();
            }
            um6 um6Var2 = this.L;
            if (z) {
                if (um6Var2.d() || this.L.c()) {
                    um6 um6Var3 = this.L;
                    um6Var3.b = -1L;
                    um6Var3.c = -1L;
                }
            } else if (!um6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            int u02 = j6c.u0(d1aVar.D() ? j6c.Sc : j6c.Rc, d1aVar.D);
            this.L.h(j6c.p1(0.05f, u02), j6c.p1(0.15f, u02), j6c.p1(0.1f, u02), j6c.p1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(b0a b0aVar, float f, float f2) {
        float M = cm.M(8.0f);
        RectF rectF = b0aVar.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            b0a b0aVar2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                b0a[] b0aVarArr = (b0a[]) spanned.getSpans(0, spanned.length(), b0a.class);
                if (b0aVarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(b0aVarArr[0]);
                    int spanEnd = spanned.getSpanEnd(b0aVarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            b0aVar2 = b0aVarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (b0aVar != b0aVar2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        w0a w0aVar = this.N;
        if (w0aVar != null) {
            cm.r(w0aVar);
            this.N = null;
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
            d1a d1aVar = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof drc) && url != null && url.startsWith("#")) {
                d1aVar.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) d1aVar.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = d1aVar.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = d1aVar.l(fjd.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                jz0 i = le9.i(1, d1aVar.D, context, true);
                                i.w0 = false;
                                i.x0 = false;
                                LinearLayout k = le9.k(context, 1);
                                TextView textView = new TextView(context);
                                textView.setTextSize(1, 16.0f);
                                textView.setTypeface(cm.o());
                                textView.setText(on6.M0(2131748877, null));
                                textView.setGravity((on6.a0 ? 5 : 3) | 16);
                                int i2 = j6c.d5;
                                m7c.X(textView, i2, d1aVar.D);
                                textView.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
                                k.addView(textView, new LinearLayout.LayoutParams(-1, cm.M(48.0f)));
                                mi6 mi6Var = new mi6(context, d1aVar.D);
                                mi6Var.setTextSize(1, hwa.S0);
                                m7c.X(mi6Var, i2, d1aVar.D);
                                m7c.G(mi6Var, j6c.e5, d1aVar.D);
                                mi6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                mi6Var.setPadding(cm.M(22.0f), 0, cm.M(22.0f), cm.M(16.0f));
                                mi6Var.setText(l);
                                k.addView(mi6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(k, zdf.c(-2.0f, -1));
                                i.Q = frameLayout;
                                i.show();
                                view2 = this.W;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) d1aVar.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (d1aVar.E != null && intValue >= 0 && intValue < d1aVar.g.size()) {
                                    ViewParent parent = d1aVar.E.getParent();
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
                                        recyclerView.C0(0, (((d1aVar.E.getTop() + d1aVar.E.x0) + d1aVar.r(intValue, null)) - recyclerView.getPaddingTop()) - cm.M(8.0f), null);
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
            CharacterStyle crcVar = ((characterStyle instanceof a1a) && TLObject.hasFlag(((a1a) characterStyle).b, 256)) ? new crc(this.b.getText(), this.R, this.S, d1aVar.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            ve2 ve2Var = d1aVar.F;
            bf2 bf2Var = d1aVar.E;
            if (ve2Var != null && bf2Var != null) {
                View view4 = this.W;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                ve2Var.J(bf2Var, crcVar, z);
                return;
            }
            if (z || (view = this.W) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.W);
        }
    }

    @Override // u4c
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // u4c
    public final int getRow() {
        return this.e;
    }

    @Override // u4c
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // u4c
    public final int getX() {
        return this.c;
    }

    @Override // u4c
    public final int getY() {
        return this.d;
    }

    @Override // b1c
    public final void h(View view) {
        View view2 = this.W;
        if (view2 != view || view2 == null) {
            return;
        }
        this.W = null;
        cn.release((View) null, this.I);
        this.I = null;
        ji6 ji6Var = this.M;
        if (ji6Var != null) {
            ji6Var.c = null;
        }
        b0a[] p = p();
        if (p != null) {
            for (b0a b0aVar : p) {
                View view3 = this.W;
                b0aVar.h = null;
                b0aVar.a.a.h(view3);
            }
        }
    }

    @Override // b1c
    public final void i(int i) {
        this.e = i;
    }

    @Override // b1c
    public final void j(int i) {
        this.d = i;
    }

    @Override // b1c
    public final void k(View view) {
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            this.I = cn.update(0, view, this.a.v && !this.w, this.I, this.b);
            ji6 ji6Var = this.M;
            if (ji6Var != null) {
                ji6Var.c = this.W;
            }
            b0a[] p = p();
            if (p != null) {
                for (b0a b0aVar : p) {
                    b0aVar.a(this.W);
                }
            }
        }
    }

    @Override // b1c
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        d1a d1aVar = this.a;
        boolean D = d1aVar.D();
        TextPaint textPaint = d1aVar.w;
        int u0 = j6c.u0(D ? j6c.Qc : j6c.Pc, d1aVar.D);
        textPaint.setColor(u0);
        textPaint.linkColor = j6c.u0(d1aVar.D() ? j6c.Sc : j6c.Rc, d1aVar.D);
        ev7.b(canvas, this.b, i, f, new xf((Object) this, (Object) this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, qz9 qz9Var) {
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
        qz9Var.a = staticLayout;
        qz9Var.b = spanStart;
        qz9Var.c = spanEnd;
        qz9Var.d = staticLayout.getWidth();
        return true;
    }

    public final b0a[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (b0a[]) spanned.getSpans(0, spanned.length(), b0a.class);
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
        a1a a1aVar;
        a1a a1aVar2;
        int spanEnd;
        a1a a1aVar3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        d1a d1aVar = this.a;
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
                b7b b7bVar = (b7b) obj;
                if (b7bVar.getBounds().contains(n, y)) {
                    this.P = b7bVar;
                    return true;
                }
            }
            b0a[] p = p();
            if (p != null) {
                for (b0a b0aVar : p) {
                    if (e(b0aVar, n, y)) {
                        zz9 zz9Var = b0aVar.a;
                        if (zz9Var.b) {
                            return true;
                        }
                        this.U = b0aVar;
                        this.O = false;
                        zz9Var.m(true);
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
                        ni6 ni6Var = new ni6(this.Q, d1aVar.D, f, y, 0);
                        ci6 b = ni6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        ji6 ji6Var = this.M;
                        if (ji6Var == null) {
                            ji6Var = new ji6(this.W);
                            this.M = ji6Var;
                        }
                        ji6Var.a(ni6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    a1a[] a1aVarArr = (a1a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, a1a.class);
                    if (a1aVarArr != null) {
                        int length = a1aVarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            a1aVar = a1aVarArr[i3];
                            if (TLObject.hasFlag(a1aVar.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    a1aVar = null;
                    if (a1aVar != null) {
                        int spanStart2 = spannable.getSpanStart(a1aVar);
                        int spanEnd2 = spannable.getSpanEnd(a1aVar);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            a1a[] a1aVarArr2 = (a1a[]) spannable.getSpans(i4, i4, a1a.class);
                            int length2 = a1aVarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    a1aVar3 = null;
                                    break;
                                }
                                a1aVar3 = a1aVarArr2[i5];
                                if (TLObject.hasFlag(a1aVar3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (a1aVar3 == null || (spanStart = spannable.getSpanStart(a1aVar3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            a1a[] a1aVarArr3 = (a1a[]) spannable.getSpans(spanEnd2, spanEnd2, a1a.class);
                            int length3 = a1aVarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    a1aVar2 = null;
                                    break;
                                }
                                a1aVar2 = a1aVarArr3[i6];
                                if (TLObject.hasFlag(a1aVar2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (a1aVar2 == null || (spanEnd = spannable.getSpanEnd(a1aVar2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = a1aVar;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        ni6 ni6Var2 = new ni6(a1aVar, d1aVar.D, f, y, 0);
                        ci6 b2 = ni6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        ji6 ji6Var2 = this.M;
                        if (ji6Var2 == null) {
                            ji6Var2 = new ji6(this.W);
                            this.M = ji6Var2;
                        }
                        ji6Var2.a(ni6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    cn[] cnVarArr = (cn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cn.class);
                    if (cnVarArr != null && cnVarArr.length > 0) {
                        this.T = cnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            b0a b0aVar2 = this.U;
            if (b0aVar2 != null) {
                if (e(b0aVar2, n, y)) {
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
                    b0a b0aVar3 = this.U;
                    this.U = null;
                    b0aVar3.a.m(false);
                    if (this.O) {
                        z = false;
                    } else {
                        View view4 = this.W;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        bf2 bf2Var = d1aVar.E;
                        ve2 ve2Var = d1aVar.F;
                        if (bf2Var != null && ve2Var != null) {
                            ve2Var.I0(bf2Var, b0aVar3.b);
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
                    this.P.q = new b1a(this, view5, d1aVar);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((b7b) obj2).j(n, y, sqrt, false);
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
                    ji6 ji6Var3 = this.M;
                    if (ji6Var3 != null) {
                        ji6Var3.e(true);
                    }
                    this.Q = null;
                    this.O = false;
                    return true;
                }
                cn cnVar = this.T;
                if (cnVar == null) {
                    return false;
                }
                this.T = null;
                bf2 bf2Var2 = d1aVar.E;
                ve2 ve2Var2 = d1aVar.F;
                if (bf2Var2 == null || ve2Var2 == null) {
                    return true;
                }
                View view6 = this.W;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                ve2Var2.z1(cnVar);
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
                    ji6 ji6Var4 = this.M;
                    if (ji6Var4 != null) {
                        ji6Var4.e(true);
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
        w0a w0aVar = new w0a(this, (byte) 1);
        this.N = w0aVar;
        cm.g3(w0aVar, ViewConfiguration.getLongPressTimeout());
    }

    public c1a(d1a d1aVar, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(d1aVar, spannableStringBuilder, i, alignment, 1.0f);
    }

    public c1a(d1a d1aVar, SpannableStringBuilder spannableStringBuilder, int i) {
        this(d1aVar, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
