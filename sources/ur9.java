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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ur9 implements wtb, bqb {
    public static Paint U;
    public final AtomicReference E;
    public lm F;
    public final oa6 G;
    public oa6 H;
    public gf6 I;
    public va6 J;
    public l79 K;
    public boolean L;
    public swa M;
    public CharacterStyle N;
    public int O;
    public int P;
    public pm Q;
    public uq9 R;
    public final RectF S;
    public View T;
    public final vr9 a;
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

    public ur9(vr9 vr9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = vr9Var;
        TextPaint textPaint2 = vr9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (xq8.A(charSequence)) {
            for (sr9 sr9Var : (sr9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), sr9.class)) {
                int i4 = sr9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    sr9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = ux3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((pm[]) spanned.getSpans(0, spanned.length(), pm.class)).length != 0 || ((rx3[]) spanned.getSpans(0, spanned.length(), rx3.class)).length != 0 || ((uq9[]) spanned.getSpans(0, spanned.length(), uq9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (pm pmVar : (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class)) {
                    pmVar.setPreserveFontMetrics(true);
                }
                for (rx3 rx3Var : (rx3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), rx3.class)) {
                    rx3Var.e = true;
                }
                for (uq9 uq9Var : (uq9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), uq9.class)) {
                    if (uq9Var.a.a.s > 0) {
                        uq9Var.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    pd0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        pm[] pmVarArr = (pm[]) spannableStringBuilder.getSpans(i5, indexOf, pm.class);
                        int length = pmVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            pm pmVar2 = pmVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(pmVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                pmVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (rx3 rx3Var2 : (rx3[]) spannableStringBuilder.getSpans(i5, indexOf, rx3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(rx3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                rx3Var2.f = i3;
                            }
                        }
                        uq9[] uq9VarArr = (uq9[]) spannableStringBuilder.getSpans(i5, indexOf, uq9.class);
                        int length2 = uq9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            uq9 uq9Var2 = uq9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(uq9Var2);
                            uq9[] uq9VarArr2 = uq9VarArr;
                            if (uq9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                uq9Var2.f = i3;
                            }
                            i8++;
                            uq9VarArr = uq9VarArr2;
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
        int d = bt9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            uq9[] uq9VarArr3 = (uq9[]) spanned2.getSpans(0, n.length(), uq9.class);
            if (uq9VarArr3.length > 0) {
                Arrays.sort(uq9VarArr3, new ym(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = uq9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = bt9.d(spannableStringBuilder2);
                        break;
                    }
                    uq9 uq9Var3 = uq9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(uq9Var3);
                    int spanEnd = spanned2.getSpanEnd(uq9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    ur9 ur9Var = uq9Var3.a.a;
                    if (ur9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, ur9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (sr9 sr9Var2 : (sr9[]) ((Spanned) n).getSpans(0, n.length(), sr9.class)) {
                if ((sr9Var2.b & 15) == 14) {
                    sr9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            sr9[] sr9VarArr = (sr9[]) ((Spanned) n).getSpans(0, n.length(), sr9.class);
            int length4 = sr9VarArr.length;
            for (int i10 = 0; i10 < length4 && (sr9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = e97.g5(n, vr9Var.w, i, f, 0.0f, false, alignment, false);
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
        oa6 oa6Var = null;
        swa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (sr9 sr9Var3 : (sr9[]) spanned3.getSpans(0, spanned3.length(), sr9.class)) {
                int i12 = sr9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(sr9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(sr9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (oa6Var == null) {
                            oa6Var = new oa6(true);
                            i2 = 0;
                            oa6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        oa6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -pl.M(6.0f) : TLObject.hasFlag(i12, 2048) ? pl.M(2.0f) : i2;
                        oa6Var.o = M != 0 ? M + pl.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, oa6Var);
                    }
                }
            }
            if (oa6Var != null) {
                oa6Var.n = true;
                this.G = oa6Var;
            }
        }
    }

    public static pd0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        uq9[] uq9VarArr;
        int i3;
        pd0 pd0Var = new pd0();
        int i4 = i2 - i;
        if (i4 > 0) {
            pm[] pmVarArr = (pm[]) spanned.getSpans(i, i2, pm.class);
            rx3[] rx3VarArr = (rx3[]) spanned.getSpans(i, i2, rx3.class);
            int[] iArr = (pmVarArr.length == 0 && rx3VarArr.length == 0) ? null : new int[i4];
            int length = pmVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                pm pmVar = pmVarArr[i6];
                int spanStart = spanned.getSpanStart(pmVar);
                int min = Math.min(i2, spanned.getSpanEnd(pmVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    pd0Var.c = Math.max(pd0Var.c, pmVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (rx3 rx3Var : rx3VarArr) {
                int spanStart2 = spanned.getSpanStart(rx3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(rx3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    pd0Var.c = Math.max(pd0Var.c, rx3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            uq9[] uq9VarArr2 = (uq9[]) spanned.getSpans(i, i2, uq9.class);
            if (uq9VarArr2.length > 0) {
                uq9VarArr = null;
                for (uq9 uq9Var : uq9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(uq9Var);
                    if (uq9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (uq9VarArr == null) {
                            uq9VarArr = new uq9[i4];
                        }
                        uq9VarArr[spanStart3 - i] = uq9Var;
                    }
                }
            } else {
                uq9VarArr = null;
            }
            if (iArr != null || uq9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    uq9 uq9Var2 = uq9VarArr == null ? null : uq9VarArr[i10];
                    if (uq9Var2 != null) {
                        sq9 sq9Var = uq9Var2.a;
                        ur9 ur9Var = sq9Var.a;
                        ur9 ur9Var2 = sq9Var.a;
                        if (ur9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) ur9Var2.b.getText();
                            pd0 s = s(spanned2, 0, spanned2.length(), ur9Var2.b.getPaint());
                            pd0Var.a += s.a;
                            pd0Var.b = Math.max(1, s.b) + pd0Var.b;
                            pd0Var.c = Math.max(pd0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(uq9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        pd0Var.a++;
                        pd0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            pd0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return pd0Var;
    }

    @Override // wtb
    public final Layout a() {
        return this.b;
    }

    @Override // bqb
    public final int b() {
        return this.s;
    }

    @Override // wtb
    public final Rect c() {
        return null;
    }

    @Override // bqb
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        vr9 vr9Var = this.a;
        boolean D = vr9Var.D();
        TextPaint textPaint = vr9Var.w;
        int v0 = lvb.v0(D ? lvb.Wc : lvb.Vc, vr9Var.D);
        textPaint.setColor(v0);
        textPaint.linkColor = lvb.v0(vr9Var.D() ? lvb.Yc : lvb.Xc, vr9Var.D);
        oa6 oa6Var = this.G;
        if (oa6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(oa6.c());
            }
            U.setColor((vr9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(oa6Var, U);
        }
        View view2 = view != null ? view : this.T;
        va6 va6Var = this.J;
        if (va6Var != null && va6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        swa.h(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        cxa.a(canvas, staticLayout2);
        if (!vr9Var.E()) {
            pm.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = vr9Var.V;
        if (f > 0.0f) {
            e97 e97Var = vr9Var.b;
            boolean z = vr9Var.O || (e97Var != null && kh7.s1(vr9Var.a).l4.A(e97Var));
            if (this.I == null) {
                gf6 gf6Var = new gf6();
                this.I = gf6Var;
                gf6Var.D = true;
                oa6 oa6Var2 = new oa6(true);
                this.H = oa6Var2;
                oa6Var2.c = true;
                this.I.l(oa6Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                oa6 oa6Var3 = this.H;
                oa6Var3.n = true;
                oa6Var3.a();
                this.I.k();
            }
            gf6 gf6Var2 = this.I;
            if (z) {
                if (gf6Var2.d() || this.I.c()) {
                    gf6 gf6Var3 = this.I;
                    gf6Var3.b = -1L;
                    gf6Var3.c = -1L;
                }
            } else if (!gf6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            int v02 = lvb.v0(vr9Var.D() ? lvb.Yc : lvb.Xc, vr9Var.D);
            this.I.g(lvb.p1(0.05f, v02), lvb.p1(0.15f, v02), lvb.p1(0.1f, v02), lvb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(uq9 uq9Var, float f, float f2) {
        float M = pl.M(8.0f);
        RectF rectF = uq9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            uq9 uq9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                uq9[] uq9VarArr = (uq9[]) spanned.getSpans(0, spanned.length(), uq9.class);
                if (uq9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(uq9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(uq9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            uq9Var2 = uq9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (uq9Var != uq9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        l79 l79Var = this.K;
        if (l79Var != null) {
            pl.r(l79Var);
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
            vr9 vr9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof vfc) && url != null && url.startsWith("#")) {
                vr9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) vr9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = vr9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = vr9Var.l(y5d.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                ly0 h = io9.h(1, vr9Var.D, context, true);
                                h.t0 = false;
                                h.u0 = false;
                                LinearLayout i = io9.i(context, 1);
                                TextView textView = new TextView(context);
                                textView.setTextSize(1, 16.0f);
                                textView.setTypeface(pl.o());
                                textView.setText(ag6.M0(2131748938, null));
                                textView.setGravity((ag6.a0 ? 5 : 3) | 16);
                                int i2 = lvb.j5;
                                jwb.X(textView, i2, vr9Var.D);
                                textView.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
                                i.addView(textView, new LinearLayout.LayoutParams(-1, pl.M(48.0f)));
                                ya6 ya6Var = new ya6(context, vr9Var.D);
                                ya6Var.setTextSize(1, tla.R0);
                                jwb.X(ya6Var, i2, vr9Var.D);
                                jwb.G(ya6Var, lvb.k5, vr9Var.D);
                                ya6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                ya6Var.setPadding(pl.M(22.0f), 0, pl.M(22.0f), pl.M(16.0f));
                                ya6Var.setText(l);
                                i.addView(ya6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(i, j0f.c(-2.0f, -1));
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
                            Integer num = (Integer) vr9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (vr9Var.E != null && intValue >= 0 && intValue < vr9Var.g.size()) {
                                    ViewParent parent = vr9Var.E.getParent();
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
                                        recyclerView.A0(0, (((vr9Var.E.getTop() + vr9Var.E.u0) + vr9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - pl.M(8.0f), null);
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
            CharacterStyle ufcVar = ((characterStyle instanceof sr9) && TLObject.hasFlag(((sr9) characterStyle).b, 256)) ? new ufc(this.b.getText(), this.O, this.P, vr9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            fd2 fd2Var = vr9Var.F;
            ld2 ld2Var = vr9Var.E;
            if (fd2Var != null && ld2Var != null) {
                View view4 = this.T;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                fd2Var.M(ld2Var, ufcVar, z);
                return;
            }
            if (z || (view = this.T) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.T);
        }
    }

    @Override // wtb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // wtb
    public final int getRow() {
        return this.e;
    }

    @Override // wtb
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // wtb
    public final int getX() {
        return this.c;
    }

    @Override // wtb
    public final int getY() {
        return this.d;
    }

    @Override // bqb
    public final void h(View view) {
        View view2 = this.T;
        if (view2 != view || view2 == null) {
            return;
        }
        this.T = null;
        pm.release((View) null, this.F);
        this.F = null;
        va6 va6Var = this.J;
        if (va6Var != null) {
            va6Var.c = null;
        }
        uq9[] p = p();
        if (p != null) {
            for (uq9 uq9Var : p) {
                View view3 = this.T;
                uq9Var.h = null;
                uq9Var.a.a.h(view3);
            }
        }
    }

    @Override // bqb
    public final void i(int i) {
        this.e = i;
    }

    @Override // bqb
    public final void j(int i) {
        this.d = i;
    }

    @Override // bqb
    public final void k(View view) {
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.T = view;
            this.F = pm.update(0, view, this.a.v && !this.w, this.F, this.b);
            va6 va6Var = this.J;
            if (va6Var != null) {
                va6Var.c = this.T;
            }
            uq9[] p = p();
            if (p != null) {
                for (uq9 uq9Var : p) {
                    uq9Var.a(this.T);
                }
            }
        }
    }

    @Override // bqb
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        vr9 vr9Var = this.a;
        boolean D = vr9Var.D();
        TextPaint textPaint = vr9Var.w;
        int v0 = lvb.v0(D ? lvb.Wc : lvb.Vc, vr9Var.D);
        textPaint.setColor(v0);
        textPaint.linkColor = lvb.v0(vr9Var.D() ? lvb.Yc : lvb.Xc, vr9Var.D);
        hn7.b(canvas, this.b, i, f, new kf((Object) this, (Object) this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, jq9 jq9Var) {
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
        jq9Var.a = staticLayout;
        jq9Var.b = spanStart;
        jq9Var.c = spanEnd;
        jq9Var.d = staticLayout.getWidth();
        return true;
    }

    public final uq9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (uq9[]) spanned.getSpans(0, spanned.length(), uq9.class);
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
        sr9 sr9Var;
        sr9 sr9Var2;
        int spanEnd;
        sr9 sr9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        vr9 vr9Var = this.a;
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
                swa swaVar = (swa) obj;
                if (swaVar.getBounds().contains(n, y)) {
                    this.M = swaVar;
                    return true;
                }
            }
            uq9[] p = p();
            if (p != null) {
                for (uq9 uq9Var : p) {
                    if (e(uq9Var, n, y)) {
                        sq9 sq9Var = uq9Var.a;
                        if (sq9Var.b) {
                            return true;
                        }
                        this.R = uq9Var;
                        this.L = false;
                        sq9Var.m(true);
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
                        za6 za6Var = new za6(this.N, vr9Var.D, f, y, 0);
                        oa6 b = za6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        va6 va6Var = this.J;
                        if (va6Var == null) {
                            va6Var = new va6(this.T);
                            this.J = va6Var;
                        }
                        va6Var.a(za6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    sr9[] sr9VarArr = (sr9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, sr9.class);
                    if (sr9VarArr != null) {
                        int length = sr9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            sr9Var = sr9VarArr[i3];
                            if (TLObject.hasFlag(sr9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    sr9Var = null;
                    if (sr9Var != null) {
                        int spanStart2 = spannable.getSpanStart(sr9Var);
                        int spanEnd2 = spannable.getSpanEnd(sr9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            sr9[] sr9VarArr2 = (sr9[]) spannable.getSpans(i4, i4, sr9.class);
                            int length2 = sr9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    sr9Var3 = null;
                                    break;
                                }
                                sr9Var3 = sr9VarArr2[i5];
                                if (TLObject.hasFlag(sr9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (sr9Var3 == null || (spanStart = spannable.getSpanStart(sr9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            sr9[] sr9VarArr3 = (sr9[]) spannable.getSpans(spanEnd2, spanEnd2, sr9.class);
                            int length3 = sr9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    sr9Var2 = null;
                                    break;
                                }
                                sr9Var2 = sr9VarArr3[i6];
                                if (TLObject.hasFlag(sr9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (sr9Var2 == null || (spanEnd = spannable.getSpanEnd(sr9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = sr9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        za6 za6Var2 = new za6(sr9Var, vr9Var.D, f, y, 0);
                        oa6 b2 = za6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        va6 va6Var2 = this.J;
                        if (va6Var2 == null) {
                            va6Var2 = new va6(this.T);
                            this.J = va6Var2;
                        }
                        va6Var2.a(za6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    pm[] pmVarArr = (pm[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, pm.class);
                    if (pmVarArr != null && pmVarArr.length > 0) {
                        this.Q = pmVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            uq9 uq9Var2 = this.R;
            if (uq9Var2 != null) {
                if (e(uq9Var2, n, y)) {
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
                    uq9 uq9Var3 = this.R;
                    this.R = null;
                    uq9Var3.a.m(false);
                    if (this.L) {
                        z = false;
                    } else {
                        View view4 = this.T;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        ld2 ld2Var = vr9Var.E;
                        fd2 fd2Var = vr9Var.F;
                        if (ld2Var != null && fd2Var != null) {
                            fd2Var.J0(ld2Var, uq9Var3.b);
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
                    this.M.q = new tr9(this, view5, vr9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((swa) obj2).k(n, y, sqrt, false);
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
                    va6 va6Var3 = this.J;
                    if (va6Var3 != null) {
                        va6Var3.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return true;
                }
                pm pmVar = this.Q;
                if (pmVar == null) {
                    return false;
                }
                this.Q = null;
                ld2 ld2Var2 = vr9Var.E;
                fd2 fd2Var2 = vr9Var.F;
                if (ld2Var2 == null || fd2Var2 == null) {
                    return true;
                }
                View view6 = this.T;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                fd2Var2.B1(pmVar);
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
                    va6 va6Var4 = this.J;
                    if (va6Var4 != null) {
                        va6Var4.e(true);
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
        l79 l79Var = new l79(this, (byte) 22);
        this.K = l79Var;
        pl.f3(l79Var, ViewConfiguration.getLongPressTimeout());
    }

    public ur9(vr9 vr9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(vr9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public ur9(vr9 vr9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(vr9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
