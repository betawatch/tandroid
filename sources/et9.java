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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class et9 implements mhe, zde {
    public static Paint X;
    public final AtomicReference H;
    public jn I;
    public final ad6 J;
    public ad6 K;
    public qh6 L;
    public hd6 M;
    public vm9 N;
    public boolean O;
    public pxa P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public nn T;
    public es9 U;
    public final RectF V;
    public View W;
    public final ft9 a;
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

    public et9(ft9 ft9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        boolean z;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        Class<nn> cls;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = ft9Var;
        TextPaint textPaint = ft9Var.w;
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (charSequence instanceof Spanned) {
            for (ct9 ct9Var : (ct9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ct9.class)) {
                int i4 = ct9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint2 = new TextPaint(textPaint);
                    ct9Var.a(textPaint2);
                    fontMetricsInt = textPaint2.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        z = false;
        CharSequence n = nz3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            Class<nn> cls2 = nn.class;
            if (((nn[]) spanned.getSpans(0, spanned.length(), cls2)).length != 0 || ((kz3[]) spanned.getSpans(0, spanned.length(), kz3.class)).length != 0 || ((es9[]) spanned.getSpans(0, spanned.length(), es9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                for (nn nnVar : (nn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), cls2)) {
                    nnVar.setPreserveFontMetrics(true);
                }
                for (kz3 kz3Var : (kz3[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), kz3.class)) {
                    kz3Var.e = true;
                }
                for (es9 es9Var : (es9[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), es9.class)) {
                    if (es9Var.a.a.s > 0) {
                        es9Var.e = true;
                    }
                }
                int i5 = 0;
                while (true) {
                    if (i5 >= spannableStringBuilder2.length()) {
                        spannableStringBuilder = spannableStringBuilder2;
                        break;
                    }
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder2, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder2.length();
                    qe0 s = s(spannableStringBuilder2, i5, indexOf, textPaint);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        spannableStringBuilder = spannableStringBuilder2;
                        cls = cls2;
                    } else {
                        nn[] nnVarArr = (nn[]) spannableStringBuilder2.getSpans(i5, indexOf, cls2);
                        int length = nnVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            nn nnVar2 = nnVarArr[i7];
                            Class<nn> cls3 = cls2;
                            int spanStart = spannableStringBuilder2.getSpanStart(nnVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                nnVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            cls2 = cls3;
                        }
                        cls = cls2;
                        for (kz3 kz3Var2 : (kz3[]) spannableStringBuilder2.getSpans(i5, indexOf, kz3.class)) {
                            int spanStart2 = spannableStringBuilder2.getSpanStart(kz3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                kz3Var2.f = i3;
                            }
                        }
                        es9[] es9VarArr = (es9[]) spannableStringBuilder2.getSpans(i5, indexOf, es9.class);
                        int length2 = es9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            es9 es9Var2 = es9VarArr[i8];
                            int spanStart3 = spannableStringBuilder2.getSpanStart(es9Var2);
                            SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                            if (es9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                es9Var2.f = i3;
                            }
                            i8++;
                            spannableStringBuilder2 = spannableStringBuilder3;
                        }
                        spannableStringBuilder = spannableStringBuilder2;
                    }
                    if (!z4) {
                        break;
                    }
                    i5 = indexOf + 1;
                    cls2 = cls;
                    spannableStringBuilder2 = spannableStringBuilder;
                    z2 = true;
                    z3 = false;
                }
                n = spannableStringBuilder;
            }
        }
        int d = ju9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            es9[] es9VarArr2 = (es9[]) spanned2.getSpans(0, n.length(), es9.class);
            if (es9VarArr2.length > 0) {
                Arrays.sort(es9VarArr2, new wn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(n);
                int length3 = es9VarArr2.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = ju9.d(spannableStringBuilder4);
                        break;
                    }
                    es9 es9Var3 = es9VarArr2[i9];
                    int spanStart4 = spanned2.getSpanStart(es9Var3);
                    int spanEnd = spanned2.getSpanEnd(es9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    et9 et9Var = es9Var3.a.a;
                    if (et9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder4.replace(spanStart4, spanEnd, et9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (ct9 ct9Var2 : (ct9[]) ((Spanned) n).getSpans(0, n.length(), ct9.class)) {
                if ((ct9Var2.b & 15) == 14) {
                    ct9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            ct9[] ct9VarArr = (ct9[]) ((Spanned) n).getSpans(0, n.length(), ct9.class);
            int length4 = ct9VarArr.length;
            for (int i10 = 0; i10 < length4 && (ct9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = xa7.u5(n, ft9Var.w, i, f, 0.0f, false, alignment, false);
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
        ad6 ad6Var = null;
        pxa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (ct9 ct9Var3 : (ct9[]) spanned3.getSpans(0, spanned3.length(), ct9.class)) {
                int i12 = ct9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(ct9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(ct9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ad6Var == null) {
                            ad6Var = new ad6(true);
                            i2 = 0;
                            ad6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ad6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -nm.M(6.0f) : TLObject.hasFlag(i12, 2048) ? nm.M(2.0f) : i2;
                        ad6Var.o = M != 0 ? M + nm.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ad6Var);
                    }
                }
            }
            if (ad6Var != null) {
                ad6Var.n = true;
                this.J = ad6Var;
            }
        }
    }

    public static qe0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        es9[] es9VarArr;
        int i3;
        qe0 qe0Var = new qe0();
        int i4 = i2 - i;
        if (i4 > 0) {
            nn[] nnVarArr = (nn[]) spanned.getSpans(i, i2, nn.class);
            kz3[] kz3VarArr = (kz3[]) spanned.getSpans(i, i2, kz3.class);
            int[] iArr = (nnVarArr.length == 0 && kz3VarArr.length == 0) ? null : new int[i4];
            int length = nnVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                nn nnVar = nnVarArr[i6];
                int spanStart = spanned.getSpanStart(nnVar);
                int min = Math.min(i2, spanned.getSpanEnd(nnVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    qe0Var.c = Math.max(qe0Var.c, nnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (kz3 kz3Var : kz3VarArr) {
                int spanStart2 = spanned.getSpanStart(kz3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(kz3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    qe0Var.c = Math.max(qe0Var.c, kz3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            es9[] es9VarArr2 = (es9[]) spanned.getSpans(i, i2, es9.class);
            if (es9VarArr2.length > 0) {
                es9VarArr = null;
                for (es9 es9Var : es9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(es9Var);
                    if (es9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (es9VarArr == null) {
                            es9VarArr = new es9[i4];
                        }
                        es9VarArr[spanStart3 - i] = es9Var;
                    }
                }
            } else {
                es9VarArr = null;
            }
            if (iArr != null || es9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    es9 es9Var2 = es9VarArr == null ? null : es9VarArr[i10];
                    if (es9Var2 != null) {
                        cs9 cs9Var = es9Var2.a;
                        et9 et9Var = cs9Var.a;
                        et9 et9Var2 = cs9Var.a;
                        if (et9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) et9Var2.b.getText();
                            qe0 s = s(spanned2, 0, spanned2.length(), et9Var2.b.getPaint());
                            qe0Var.a += s.a;
                            qe0Var.b = Math.max(1, s.b) + qe0Var.b;
                            qe0Var.c = Math.max(qe0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(es9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        qe0Var.a++;
                        qe0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            qe0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return qe0Var;
    }

    @Override // mhe
    public final Layout a() {
        return this.b;
    }

    @Override // zde
    public final int b() {
        return this.s;
    }

    @Override // mhe
    public final Rect c() {
        return null;
    }

    @Override // zde
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        ft9 ft9Var = this.a;
        boolean D = ft9Var.D();
        TextPaint textPaint = ft9Var.w;
        int u0 = aje.u0(D ? aje.Qc : aje.Pc, ft9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = aje.u0(ft9Var.D() ? aje.Sc : aje.Rc, ft9Var.D);
        ad6 ad6Var = this.J;
        if (ad6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(ad6.c());
            }
            X.setColor((ft9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(ad6Var, X);
        }
        View view2 = view != null ? view : this.W;
        hd6 hd6Var = this.M;
        if (hd6Var != null && hd6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        pxa.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        zxa.a(canvas, staticLayout2);
        if (!ft9Var.E()) {
            nn.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = ft9Var.V;
        if (f > 0.0f) {
            xa7 xa7Var = ft9Var.b;
            boolean z = ft9Var.O || (xa7Var != null && gj7.w1(ft9Var.a).o4.B(xa7Var));
            if (this.L == null) {
                qh6 qh6Var = new qh6();
                this.L = qh6Var;
                qh6Var.D = true;
                ad6 ad6Var2 = new ad6(true);
                this.K = ad6Var2;
                ad6Var2.c = true;
                this.L.m(ad6Var2);
                this.L.k(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                ad6 ad6Var3 = this.K;
                ad6Var3.n = true;
                ad6Var3.a();
                this.L.l();
            }
            qh6 qh6Var2 = this.L;
            if (z) {
                if (qh6Var2.d() || this.L.c()) {
                    qh6 qh6Var3 = this.L;
                    qh6Var3.b = -1L;
                    qh6Var3.c = -1L;
                }
            } else if (!qh6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            int u02 = aje.u0(ft9Var.D() ? aje.Sc : aje.Rc, ft9Var.D);
            this.L.h(aje.q1(0.05f, u02), aje.q1(0.15f, u02), aje.q1(0.1f, u02), aje.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(es9 es9Var, float f, float f2) {
        float M = nm.M(8.0f);
        RectF rectF = es9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            es9 es9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                es9[] es9VarArr = (es9[]) spanned.getSpans(0, spanned.length(), es9.class);
                if (es9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(es9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(es9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            es9Var2 = es9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (es9Var != es9Var2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        vm9 vm9Var = this.N;
        if (vm9Var != null) {
            nm.r(vm9Var);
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
            ft9 ft9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof h3f) && url != null && url.startsWith("#")) {
                ft9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) ft9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = ft9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = ft9Var.l(jvf.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                dz0 h = g59.h(1, ft9Var.D, context, true);
                                h.w0 = false;
                                h.x0 = false;
                                LinearLayout j = g59.j(context, 1);
                                TextView k = g59.k(context, 1, 16.0f);
                                k.setTypeface(nm.o());
                                k.setText(ki6.M0(2131748834, null));
                                k.setGravity((ki6.a0 ? 5 : 3) | 16);
                                int i = aje.d5;
                                cke.X(k, i, ft9Var.D);
                                k.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                                j.addView(k, new LinearLayout.LayoutParams(-1, nm.M(48.0f)));
                                kd6 kd6Var = new kd6(context, ft9Var.D);
                                kd6Var.setTextSize(1, fna.S0);
                                cke.X(kd6Var, i, ft9Var.D);
                                cke.G(kd6Var, aje.e5, ft9Var.D);
                                kd6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                kd6Var.setPadding(nm.M(22.0f), 0, nm.M(22.0f), nm.M(16.0f));
                                kd6Var.setText(l);
                                j.addView(kd6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, nqh.c(-2.0f, -1));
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
                            Integer num = (Integer) ft9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (ft9Var.E != null && intValue >= 0 && intValue < ft9Var.g.size()) {
                                    ViewParent parent = ft9Var.E.getParent();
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
                                        recyclerView.C0(0, (((ft9Var.E.getTop() + ft9Var.E.x0) + ft9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - nm.M(8.0f), null);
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
            CharacterStyle g3fVar = ((characterStyle instanceof ct9) && TLObject.hasFlag(((ct9) characterStyle).b, 256)) ? new g3f(this.b.getText(), this.R, this.S, ft9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            hd2 hd2Var = ft9Var.F;
            od2 od2Var = ft9Var.E;
            if (hd2Var != null && od2Var != null) {
                View view4 = this.W;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                hd2Var.K(od2Var, g3fVar, z);
                return;
            }
            if (z || (view = this.W) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.W);
        }
    }

    @Override // mhe
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // mhe
    public final int getRow() {
        return this.e;
    }

    @Override // mhe
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // mhe
    public final int getX() {
        return this.c;
    }

    @Override // mhe
    public final int getY() {
        return this.d;
    }

    @Override // zde
    public final void h(View view) {
        View view2 = this.W;
        if (view2 != view || view2 == null) {
            return;
        }
        this.W = null;
        nn.release((View) null, this.I);
        this.I = null;
        hd6 hd6Var = this.M;
        if (hd6Var != null) {
            hd6Var.c = null;
        }
        es9[] p = p();
        if (p != null) {
            for (es9 es9Var : p) {
                View view3 = this.W;
                es9Var.h = null;
                es9Var.a.a.h(view3);
            }
        }
    }

    @Override // zde
    public final void i(int i) {
        this.e = i;
    }

    @Override // zde
    public final void j(int i) {
        this.d = i;
    }

    @Override // zde
    public final void k(View view) {
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            this.I = nn.update(0, view, this.a.v && !this.w, this.I, this.b);
            hd6 hd6Var = this.M;
            if (hd6Var != null) {
                hd6Var.c = this.W;
            }
            es9[] p = p();
            if (p != null) {
                for (es9 es9Var : p) {
                    es9Var.a(this.W);
                }
            }
        }
    }

    @Override // zde
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        ft9 ft9Var = this.a;
        boolean D = ft9Var.D();
        TextPaint textPaint = ft9Var.w;
        int u0 = aje.u0(D ? aje.Qc : aje.Pc, ft9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = aje.u0(ft9Var.D() ? aje.Sc : aje.Rc, ft9Var.D);
        hp7.b(canvas, this.b, i, f, new tg((Object) this, (Object) this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, tr9 tr9Var) {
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
        tr9Var.a = staticLayout;
        tr9Var.b = spanStart;
        tr9Var.c = spanEnd;
        tr9Var.d = staticLayout.getWidth();
        return true;
    }

    public final es9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (es9[]) spanned.getSpans(0, spanned.length(), es9.class);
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
        ct9 ct9Var;
        ct9 ct9Var2;
        int spanEnd;
        ct9 ct9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        ft9 ft9Var = this.a;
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
                pxa pxaVar = (pxa) obj;
                if (pxaVar.getBounds().contains(n, y)) {
                    this.P = pxaVar;
                    return true;
                }
            }
            es9[] p = p();
            if (p != null) {
                for (es9 es9Var : p) {
                    if (e(es9Var, n, y)) {
                        cs9 cs9Var = es9Var.a;
                        if (cs9Var.b) {
                            return true;
                        }
                        this.U = es9Var;
                        this.O = false;
                        cs9Var.m(true);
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
                        ld6 ld6Var = new ld6(this.Q, ft9Var.D, f, y, 0);
                        ad6 b = ld6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        hd6 hd6Var = this.M;
                        if (hd6Var == null) {
                            hd6Var = new hd6(this.W);
                            this.M = hd6Var;
                        }
                        hd6Var.a(ld6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    ct9[] ct9VarArr = (ct9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ct9.class);
                    if (ct9VarArr != null) {
                        int length = ct9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            ct9Var = ct9VarArr[i3];
                            if (TLObject.hasFlag(ct9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    ct9Var = null;
                    if (ct9Var != null) {
                        int spanStart2 = spannable.getSpanStart(ct9Var);
                        int spanEnd2 = spannable.getSpanEnd(ct9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            ct9[] ct9VarArr2 = (ct9[]) spannable.getSpans(i4, i4, ct9.class);
                            int length2 = ct9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    ct9Var3 = null;
                                    break;
                                }
                                ct9Var3 = ct9VarArr2[i5];
                                if (TLObject.hasFlag(ct9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (ct9Var3 == null || (spanStart = spannable.getSpanStart(ct9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            ct9[] ct9VarArr3 = (ct9[]) spannable.getSpans(spanEnd2, spanEnd2, ct9.class);
                            int length3 = ct9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    ct9Var2 = null;
                                    break;
                                }
                                ct9Var2 = ct9VarArr3[i6];
                                if (TLObject.hasFlag(ct9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (ct9Var2 == null || (spanEnd = spannable.getSpanEnd(ct9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = ct9Var;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        ld6 ld6Var2 = new ld6(ct9Var, ft9Var.D, f, y, 0);
                        ad6 b2 = ld6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        hd6 hd6Var2 = this.M;
                        if (hd6Var2 == null) {
                            hd6Var2 = new hd6(this.W);
                            this.M = hd6Var2;
                        }
                        hd6Var2.a(ld6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    nn[] nnVarArr = (nn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nn.class);
                    if (nnVarArr != null && nnVarArr.length > 0) {
                        this.T = nnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            es9 es9Var2 = this.U;
            if (es9Var2 != null) {
                if (e(es9Var2, n, y)) {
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
                    es9 es9Var3 = this.U;
                    this.U = null;
                    es9Var3.a.m(false);
                    if (this.O) {
                        z = false;
                    } else {
                        View view4 = this.W;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        od2 od2Var = ft9Var.E;
                        hd2 hd2Var = ft9Var.F;
                        if (od2Var != null && hd2Var != null) {
                            hd2Var.P0(od2Var, es9Var3.b);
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
                    this.P.q = new dt9(this, view5, ft9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((pxa) obj2).j(n, y, sqrt, false);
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
                    hd6 hd6Var3 = this.M;
                    if (hd6Var3 != null) {
                        hd6Var3.e(true);
                    }
                    this.Q = null;
                    this.O = false;
                    return true;
                }
                nn nnVar = this.T;
                if (nnVar == null) {
                    return false;
                }
                this.T = null;
                od2 od2Var2 = ft9Var.E;
                hd2 hd2Var2 = ft9Var.F;
                if (od2Var2 == null || hd2Var2 == null) {
                    return true;
                }
                View view6 = this.W;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                hd2Var2.J1(nnVar);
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
                    hd6 hd6Var4 = this.M;
                    if (hd6Var4 != null) {
                        hd6Var4.e(true);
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
        vm9 vm9Var = new vm9(this, (byte) 9);
        this.N = vm9Var;
        nm.i3(vm9Var, ViewConfiguration.getLongPressTimeout());
    }

    public et9(ft9 ft9Var, CharSequence charSequence, int i, Layout.Alignment alignment) {
        this(ft9Var, charSequence, i, alignment, 1.0f);
    }

    public et9(ft9 ft9Var, CharSequence charSequence, int i) {
        this(ft9Var, charSequence, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
