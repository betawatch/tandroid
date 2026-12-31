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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ep9 implements kte, ype {
    public static Paint X;
    public final AtomicReference H;
    public ln I;
    public final q96 J;
    public q96 K;
    public ge6 L;
    public x96 M;
    public jj9 N;
    public boolean O;
    public ssa P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public pn T;
    public eo9 U;
    public final RectF V;
    public View W;
    public final fp9 a;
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

    public ep9(fp9 fp9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = fp9Var;
        TextPaint textPaint2 = fp9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (qp8.B(charSequence)) {
            for (cp9 cp9Var : (cp9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), cp9.class)) {
                int i4 = cp9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    cp9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = wx3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((pn[]) spanned.getSpans(0, spanned.length(), pn.class)).length != 0 || ((tx3[]) spanned.getSpans(0, spanned.length(), tx3.class)).length != 0 || ((eo9[]) spanned.getSpans(0, spanned.length(), eo9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (pn pnVar : (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class)) {
                    pnVar.setPreserveFontMetrics(true);
                }
                for (tx3 tx3Var : (tx3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tx3.class)) {
                    tx3Var.e = true;
                }
                for (eo9 eo9Var : (eo9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), eo9.class)) {
                    if (eo9Var.a.a.s > 0) {
                        eo9Var.e = true;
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
                        pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(i5, indexOf, pn.class);
                        int length = pnVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            pn pnVar2 = pnVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(pnVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                pnVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (tx3 tx3Var2 : (tx3[]) spannableStringBuilder.getSpans(i5, indexOf, tx3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(tx3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                tx3Var2.f = i3;
                            }
                        }
                        eo9[] eo9VarArr = (eo9[]) spannableStringBuilder.getSpans(i5, indexOf, eo9.class);
                        int length2 = eo9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            eo9 eo9Var2 = eo9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(eo9Var2);
                            eo9[] eo9VarArr2 = eo9VarArr;
                            if (eo9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                eo9Var2.f = i3;
                            }
                            i8++;
                            eo9VarArr = eo9VarArr2;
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
        int d = eq9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            eo9[] eo9VarArr3 = (eo9[]) spanned2.getSpans(0, n.length(), eo9.class);
            if (eo9VarArr3.length > 0) {
                Arrays.sort(eo9VarArr3, new yn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = eo9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = eq9.d(spannableStringBuilder2);
                        break;
                    }
                    eo9 eo9Var3 = eo9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(eo9Var3);
                    int spanEnd = spanned2.getSpanEnd(eo9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    ep9 ep9Var = eo9Var3.a.a;
                    if (ep9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, ep9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (cp9 cp9Var2 : (cp9[]) ((Spanned) n).getSpans(0, n.length(), cp9.class)) {
                if ((cp9Var2.b & 15) == 14) {
                    cp9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            cp9[] cp9VarArr = (cp9[]) ((Spanned) n).getSpans(0, n.length(), cp9.class);
            int length4 = cp9VarArr.length;
            for (int i10 = 0; i10 < length4 && (cp9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = z77.v5(n, fp9Var.w, i, f, 0.0f, false, alignment, false);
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
        q96 q96Var = null;
        ssa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (cp9 cp9Var3 : (cp9[]) spanned3.getSpans(0, spanned3.length(), cp9.class)) {
                int i12 = cp9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(cp9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(cp9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (q96Var == null) {
                            q96Var = new q96(true);
                            i2 = 0;
                            q96Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        q96Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -pm.M(6.0f) : TLObject.hasFlag(i12, 2048) ? pm.M(2.0f) : i2;
                        q96Var.o = M != 0 ? M + pm.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, q96Var);
                    }
                }
            }
            if (q96Var != null) {
                q96Var.n = true;
                this.J = q96Var;
            }
        }
    }

    public static le0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        eo9[] eo9VarArr;
        int i3;
        le0 le0Var = new le0();
        int i4 = i2 - i;
        if (i4 > 0) {
            pn[] pnVarArr = (pn[]) spanned.getSpans(i, i2, pn.class);
            tx3[] tx3VarArr = (tx3[]) spanned.getSpans(i, i2, tx3.class);
            int[] iArr = (pnVarArr.length == 0 && tx3VarArr.length == 0) ? null : new int[i4];
            int length = pnVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                pn pnVar = pnVarArr[i6];
                int spanStart = spanned.getSpanStart(pnVar);
                int min = Math.min(i2, spanned.getSpanEnd(pnVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    le0Var.c = Math.max(le0Var.c, pnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (tx3 tx3Var : tx3VarArr) {
                int spanStart2 = spanned.getSpanStart(tx3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(tx3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    le0Var.c = Math.max(le0Var.c, tx3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            eo9[] eo9VarArr2 = (eo9[]) spanned.getSpans(i, i2, eo9.class);
            if (eo9VarArr2.length > 0) {
                eo9VarArr = null;
                for (eo9 eo9Var : eo9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(eo9Var);
                    if (eo9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (eo9VarArr == null) {
                            eo9VarArr = new eo9[i4];
                        }
                        eo9VarArr[spanStart3 - i] = eo9Var;
                    }
                }
            } else {
                eo9VarArr = null;
            }
            if (iArr != null || eo9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    eo9 eo9Var2 = eo9VarArr == null ? null : eo9VarArr[i10];
                    if (eo9Var2 != null) {
                        co9 co9Var = eo9Var2.a;
                        ep9 ep9Var = co9Var.a;
                        ep9 ep9Var2 = co9Var.a;
                        if (ep9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) ep9Var2.b.getText();
                            le0 s = s(spanned2, 0, spanned2.length(), ep9Var2.b.getPaint());
                            le0Var.a += s.a;
                            le0Var.b = Math.max(1, s.b) + le0Var.b;
                            le0Var.c = Math.max(le0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(eo9Var2));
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

    @Override // kte
    public final Layout a() {
        return this.b;
    }

    @Override // ype
    public final int b() {
        return this.s;
    }

    @Override // kte
    public final Rect c() {
        return null;
    }

    @Override // ype
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        fp9 fp9Var = this.a;
        boolean D = fp9Var.D();
        TextPaint textPaint = fp9Var.w;
        int u0 = ave.u0(D ? ave.Qc : ave.Pc, fp9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = ave.u0(fp9Var.D() ? ave.Sc : ave.Rc, fp9Var.D);
        q96 q96Var = this.J;
        if (q96Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(q96.c());
            }
            X.setColor((fp9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(q96Var, X);
        }
        View view2 = view != null ? view : this.W;
        x96 x96Var = this.M;
        if (x96Var != null && x96Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        ssa.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        cta.a(canvas, staticLayout2);
        if (!fp9Var.E()) {
            pn.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = fp9Var.V;
        if (f > 0.0f) {
            z77 z77Var = fp9Var.b;
            boolean z = fp9Var.O || (z77Var != null && gg7.w1(fp9Var.a).o4.E(z77Var));
            if (this.L == null) {
                ge6 ge6Var = new ge6();
                this.L = ge6Var;
                ge6Var.D = true;
                q96 q96Var2 = new q96(true);
                this.K = q96Var2;
                q96Var2.c = true;
                this.L.l(q96Var2);
                this.L.j(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                q96 q96Var3 = this.K;
                q96Var3.n = true;
                q96Var3.a();
                this.L.k();
            }
            ge6 ge6Var2 = this.L;
            if (z) {
                if (ge6Var2.d() || this.L.c()) {
                    ge6 ge6Var3 = this.L;
                    ge6Var3.b = -1L;
                    ge6Var3.c = -1L;
                }
            } else if (!ge6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            int u02 = ave.u0(fp9Var.D() ? ave.Sc : ave.Rc, fp9Var.D);
            this.L.g(ave.q1(0.05f, u02), ave.q1(0.15f, u02), ave.q1(0.1f, u02), ave.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(eo9 eo9Var, float f, float f2) {
        float M = pm.M(8.0f);
        RectF rectF = eo9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            eo9 eo9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                eo9[] eo9VarArr = (eo9[]) spanned.getSpans(0, spanned.length(), eo9.class);
                if (eo9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(eo9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(eo9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            eo9Var2 = eo9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (eo9Var != eo9Var2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        jj9 jj9Var = this.N;
        if (jj9Var != null) {
            pm.r(jj9Var);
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
        urc urcVar;
        if (characterStyle != null) {
            fp9 fp9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof eff) && url != null && url.startsWith("#")) {
                fp9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        vrc vrcVar = (vrc) fp9Var.k.get(lowerCase);
                        if (vrcVar != null) {
                            View view3 = fp9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (urcVar = vrcVar.text) != null && !(urcVar instanceof isc)) {
                                String str = vrcVar.name;
                                SpannableStringBuilder l = fp9Var.l(x6g.d(vrcVar.text, "", str == null ? "" : str.toLowerCase()), 0);
                                sy0 g = dd8.g(1, fp9Var.D, context, true);
                                g.w0 = false;
                                g.x0 = false;
                                LinearLayout j = dd8.j(context, 1);
                                TextView k = dd8.k(context, 1, 16.0f);
                                k.setTypeface(pm.o());
                                k.setText(rf6.M0(2131748834, null));
                                k.setGravity((rf6.a0 ? 5 : 3) | 16);
                                int i = ave.d5;
                                bwe.X(k, i, fp9Var.D);
                                k.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                                j.addView(k, new LinearLayout.LayoutParams(-1, pm.M(48.0f)));
                                aa6 aa6Var = new aa6(context, fp9Var.D);
                                aa6Var.setTextSize(1, oia.S0);
                                bwe.X(aa6Var, i, fp9Var.D);
                                bwe.G(aa6Var, ave.e5, fp9Var.D);
                                aa6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                aa6Var.setPadding(pm.M(22.0f), 0, pm.M(22.0f), pm.M(16.0f));
                                aa6Var.setText(l);
                                j.addView(aa6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, g2i.c(-2.0f, -1));
                                g.Q = frameLayout;
                                g.show();
                                view2 = this.W;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) fp9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (fp9Var.E != null && intValue >= 0 && intValue < fp9Var.g.size()) {
                                    ViewParent parent = fp9Var.E.getParent();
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
                                        recyclerView.C0(0, (((fp9Var.E.getTop() + fp9Var.E.x0) + fp9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - pm.M(8.0f), null);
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
            CharacterStyle dffVar = ((characterStyle instanceof cp9) && TLObject.hasFlag(((cp9) characterStyle).b, 256)) ? new dff(this.b.getText(), this.R, this.S, fp9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            ac2 ac2Var = fp9Var.F;
            hc2 hc2Var = fp9Var.E;
            if (ac2Var != null && hc2Var != null) {
                View view4 = this.W;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                ac2Var.J(hc2Var, dffVar, z);
                return;
            }
            if (z || (view = this.W) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.W);
        }
    }

    @Override // kte
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // kte
    public final int getRow() {
        return this.e;
    }

    @Override // kte
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // kte
    public final int getX() {
        return this.c;
    }

    @Override // kte
    public final int getY() {
        return this.d;
    }

    @Override // ype
    public final void h(View view) {
        View view2 = this.W;
        if (view2 != view || view2 == null) {
            return;
        }
        this.W = null;
        pn.release((View) null, this.I);
        this.I = null;
        x96 x96Var = this.M;
        if (x96Var != null) {
            x96Var.c = null;
        }
        eo9[] p = p();
        if (p != null) {
            for (eo9 eo9Var : p) {
                View view3 = this.W;
                eo9Var.h = null;
                eo9Var.a.a.h(view3);
            }
        }
    }

    @Override // ype
    public final void i(int i) {
        this.e = i;
    }

    @Override // ype
    public final void j(int i) {
        this.d = i;
    }

    @Override // ype
    public final void k(View view) {
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            this.I = pn.update(0, view, this.a.v && !this.w, this.I, this.b);
            x96 x96Var = this.M;
            if (x96Var != null) {
                x96Var.c = this.W;
            }
            eo9[] p = p();
            if (p != null) {
                for (eo9 eo9Var : p) {
                    eo9Var.a(this.W);
                }
            }
        }
    }

    @Override // ype
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        fp9 fp9Var = this.a;
        boolean D = fp9Var.D();
        TextPaint textPaint = fp9Var.w;
        int u0 = ave.u0(D ? ave.Qc : ave.Pc, fp9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = ave.u0(fp9Var.D() ? ave.Sc : ave.Rc, fp9Var.D);
        gm7.b(canvas, this.b, i, f, new ug((Object) this, (Object) this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, un9 un9Var) {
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
        un9Var.a = staticLayout;
        un9Var.b = spanStart;
        un9Var.c = spanEnd;
        un9Var.d = staticLayout.getWidth();
        return true;
    }

    public final eo9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (eo9[]) spanned.getSpans(0, spanned.length(), eo9.class);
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
        cp9 cp9Var;
        cp9 cp9Var2;
        int spanEnd;
        cp9 cp9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        fp9 fp9Var = this.a;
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
                ssa ssaVar = (ssa) obj;
                if (ssaVar.getBounds().contains(n, y)) {
                    this.P = ssaVar;
                    return true;
                }
            }
            eo9[] p = p();
            if (p != null) {
                for (eo9 eo9Var : p) {
                    if (e(eo9Var, n, y)) {
                        co9 co9Var = eo9Var.a;
                        if (co9Var.b) {
                            return true;
                        }
                        this.U = eo9Var;
                        this.O = false;
                        co9Var.m(true);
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
                        ba6 ba6Var = new ba6(this.Q, fp9Var.D, f, y, 0);
                        q96 b = ba6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        x96 x96Var = this.M;
                        if (x96Var == null) {
                            x96Var = new x96(this.W);
                            this.M = x96Var;
                        }
                        x96Var.a(ba6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    cp9[] cp9VarArr = (cp9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cp9.class);
                    if (cp9VarArr != null) {
                        int length = cp9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            cp9Var = cp9VarArr[i3];
                            if (TLObject.hasFlag(cp9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    cp9Var = null;
                    if (cp9Var != null) {
                        int spanStart2 = spannable.getSpanStart(cp9Var);
                        int spanEnd2 = spannable.getSpanEnd(cp9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            cp9[] cp9VarArr2 = (cp9[]) spannable.getSpans(i4, i4, cp9.class);
                            int length2 = cp9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    cp9Var3 = null;
                                    break;
                                }
                                cp9Var3 = cp9VarArr2[i5];
                                if (TLObject.hasFlag(cp9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (cp9Var3 == null || (spanStart = spannable.getSpanStart(cp9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            cp9[] cp9VarArr3 = (cp9[]) spannable.getSpans(spanEnd2, spanEnd2, cp9.class);
                            int length3 = cp9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    cp9Var2 = null;
                                    break;
                                }
                                cp9Var2 = cp9VarArr3[i6];
                                if (TLObject.hasFlag(cp9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (cp9Var2 == null || (spanEnd = spannable.getSpanEnd(cp9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = cp9Var;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        ba6 ba6Var2 = new ba6(cp9Var, fp9Var.D, f, y, 0);
                        q96 b2 = ba6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        x96 x96Var2 = this.M;
                        if (x96Var2 == null) {
                            x96Var2 = new x96(this.W);
                            this.M = x96Var2;
                        }
                        x96Var2.a(ba6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    pn[] pnVarArr = (pn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, pn.class);
                    if (pnVarArr != null && pnVarArr.length > 0) {
                        this.T = pnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            eo9 eo9Var2 = this.U;
            if (eo9Var2 != null) {
                if (e(eo9Var2, n, y)) {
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
                    eo9 eo9Var3 = this.U;
                    this.U = null;
                    eo9Var3.a.m(false);
                    if (this.O) {
                        z = false;
                    } else {
                        View view4 = this.W;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        hc2 hc2Var = fp9Var.E;
                        ac2 ac2Var = fp9Var.F;
                        if (hc2Var != null && ac2Var != null) {
                            ac2Var.L0(hc2Var, eo9Var3.b);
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
                    this.P.q = new dp9(this, view5, fp9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((ssa) obj2).j(n, y, sqrt, false);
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
                    x96 x96Var3 = this.M;
                    if (x96Var3 != null) {
                        x96Var3.e(true);
                    }
                    this.Q = null;
                    this.O = false;
                    return true;
                }
                pn pnVar = this.T;
                if (pnVar == null) {
                    return false;
                }
                this.T = null;
                hc2 hc2Var2 = fp9Var.E;
                ac2 ac2Var2 = fp9Var.F;
                if (hc2Var2 == null || ac2Var2 == null) {
                    return true;
                }
                View view6 = this.W;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                ac2Var2.F1(pnVar);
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
                    x96 x96Var4 = this.M;
                    if (x96Var4 != null) {
                        x96Var4.e(true);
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
        jj9 jj9Var = new jj9(this, (byte) 8);
        this.N = jj9Var;
        pm.i3(jj9Var, ViewConfiguration.getLongPressTimeout());
    }

    public ep9(fp9 fp9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(fp9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public ep9(fp9 fp9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(fp9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
