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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cu9 implements rwb, xsb {
    public static Paint U;
    public final AtomicReference E;
    public xm F;
    public final wc6 G;
    public wc6 H;
    public oh6 I;
    public dd6 J;
    public j49 K;
    public boolean L;
    public dza M;
    public CharacterStyle N;
    public int O;
    public int P;
    public bn Q;
    public ct9 R;
    public final RectF S;
    public View T;
    public final du9 a;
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

    public cu9(du9 du9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = du9Var;
        TextPaint textPaint2 = du9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (dt8.B(charSequence)) {
            for (au9 au9Var : (au9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), au9.class)) {
                int i4 = au9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    au9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = ry3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((bn[]) spanned.getSpans(0, spanned.length(), bn.class)).length != 0 || ((oy3[]) spanned.getSpans(0, spanned.length(), oy3.class)).length != 0 || ((ct9[]) spanned.getSpans(0, spanned.length(), ct9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    bnVar.setPreserveFontMetrics(true);
                }
                for (oy3 oy3Var : (oy3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), oy3.class)) {
                    oy3Var.e = true;
                }
                for (ct9 ct9Var : (ct9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ct9.class)) {
                    if (ct9Var.a.a.s > 0) {
                        ct9Var.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    ae0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(i5, indexOf, bn.class);
                        int length = bnVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            bn bnVar2 = bnVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(bnVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                bnVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (oy3 oy3Var2 : (oy3[]) spannableStringBuilder.getSpans(i5, indexOf, oy3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(oy3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                oy3Var2.f = i3;
                            }
                        }
                        ct9[] ct9VarArr = (ct9[]) spannableStringBuilder.getSpans(i5, indexOf, ct9.class);
                        int length2 = ct9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            ct9 ct9Var2 = ct9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(ct9Var2);
                            ct9[] ct9VarArr2 = ct9VarArr;
                            if (ct9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                ct9Var2.f = i3;
                            }
                            i8++;
                            ct9VarArr = ct9VarArr2;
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
        int d = iv9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            ct9[] ct9VarArr3 = (ct9[]) spanned2.getSpans(0, n.length(), ct9.class);
            if (ct9VarArr3.length > 0) {
                Arrays.sort(ct9VarArr3, new kn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = ct9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = iv9.d(spannableStringBuilder2);
                        break;
                    }
                    ct9 ct9Var3 = ct9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(ct9Var3);
                    int spanEnd = spanned2.getSpanEnd(ct9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    cu9 cu9Var = ct9Var3.a.a;
                    if (cu9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, cu9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (au9 au9Var2 : (au9[]) ((Spanned) n).getSpans(0, n.length(), au9.class)) {
                if ((au9Var2.b & 15) == 14) {
                    au9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            au9[] au9VarArr = (au9[]) ((Spanned) n).getSpans(0, n.length(), au9.class);
            int length4 = au9VarArr.length;
            for (int i10 = 0; i10 < length4 && (au9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = bb7.j5(n, du9Var.w, i, f, 0.0f, false, alignment, false);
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
        wc6 wc6Var = null;
        dza.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (au9 au9Var3 : (au9[]) spanned3.getSpans(0, spanned3.length(), au9.class)) {
                int i12 = au9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(au9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(au9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (wc6Var == null) {
                            wc6Var = new wc6(true);
                            i2 = 0;
                            wc6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        wc6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -bm.M(6.0f) : TLObject.hasFlag(i12, 2048) ? bm.M(2.0f) : i2;
                        wc6Var.o = M != 0 ? M + bm.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, wc6Var);
                    }
                }
            }
            if (wc6Var != null) {
                wc6Var.n = true;
                this.G = wc6Var;
            }
        }
    }

    public static ae0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        ct9[] ct9VarArr;
        int i3;
        ae0 ae0Var = new ae0();
        int i4 = i2 - i;
        if (i4 > 0) {
            bn[] bnVarArr = (bn[]) spanned.getSpans(i, i2, bn.class);
            oy3[] oy3VarArr = (oy3[]) spanned.getSpans(i, i2, oy3.class);
            int[] iArr = (bnVarArr.length == 0 && oy3VarArr.length == 0) ? null : new int[i4];
            int length = bnVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                bn bnVar = bnVarArr[i6];
                int spanStart = spanned.getSpanStart(bnVar);
                int min = Math.min(i2, spanned.getSpanEnd(bnVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    ae0Var.c = Math.max(ae0Var.c, bnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (oy3 oy3Var : oy3VarArr) {
                int spanStart2 = spanned.getSpanStart(oy3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(oy3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    ae0Var.c = Math.max(ae0Var.c, oy3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            ct9[] ct9VarArr2 = (ct9[]) spanned.getSpans(i, i2, ct9.class);
            if (ct9VarArr2.length > 0) {
                ct9VarArr = null;
                for (ct9 ct9Var : ct9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(ct9Var);
                    if (ct9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (ct9VarArr == null) {
                            ct9VarArr = new ct9[i4];
                        }
                        ct9VarArr[spanStart3 - i] = ct9Var;
                    }
                }
            } else {
                ct9VarArr = null;
            }
            if (iArr != null || ct9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    ct9 ct9Var2 = ct9VarArr == null ? null : ct9VarArr[i10];
                    if (ct9Var2 != null) {
                        at9 at9Var = ct9Var2.a;
                        cu9 cu9Var = at9Var.a;
                        cu9 cu9Var2 = at9Var.a;
                        if (cu9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) cu9Var2.b.getText();
                            ae0 s = s(spanned2, 0, spanned2.length(), cu9Var2.b.getPaint());
                            ae0Var.a += s.a;
                            ae0Var.b = Math.max(1, s.b) + ae0Var.b;
                            ae0Var.c = Math.max(ae0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(ct9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        ae0Var.a++;
                        ae0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            ae0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return ae0Var;
    }

    @Override // rwb
    public final Layout a() {
        return this.b;
    }

    @Override // xsb
    public final int b() {
        return this.s;
    }

    @Override // rwb
    public final Rect c() {
        return null;
    }

    @Override // xsb
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        du9 du9Var = this.a;
        boolean D = du9Var.D();
        TextPaint textPaint = du9Var.w;
        int u0 = eyb.u0(D ? eyb.Qc : eyb.Pc, du9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = eyb.u0(du9Var.D() ? eyb.Sc : eyb.Rc, du9Var.D);
        wc6 wc6Var = this.G;
        if (wc6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(wc6.c());
            }
            U.setColor((du9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(wc6Var, U);
        }
        View view2 = view != null ? view : this.T;
        dd6 dd6Var = this.J;
        if (dd6Var != null && dd6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        dza.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        pza.a(canvas, staticLayout2);
        if (!du9Var.E()) {
            bn.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = du9Var.V;
        if (f > 0.0f) {
            bb7 bb7Var = du9Var.b;
            boolean z = du9Var.O || (bb7Var != null && mj7.s1(du9Var.a).l4.A(bb7Var));
            if (this.I == null) {
                oh6 oh6Var = new oh6();
                this.I = oh6Var;
                oh6Var.D = true;
                wc6 wc6Var2 = new wc6(true);
                this.H = wc6Var2;
                wc6Var2.c = true;
                this.I.m(wc6Var2);
                this.I.k(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                wc6 wc6Var3 = this.H;
                wc6Var3.n = true;
                wc6Var3.a();
                this.I.l();
            }
            oh6 oh6Var2 = this.I;
            if (z) {
                if (oh6Var2.d() || this.I.c()) {
                    oh6 oh6Var3 = this.I;
                    oh6Var3.b = -1L;
                    oh6Var3.c = -1L;
                }
            } else if (!oh6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            int u02 = eyb.u0(du9Var.D() ? eyb.Sc : eyb.Rc, du9Var.D);
            this.I.h(eyb.p1(0.05f, u02), eyb.p1(0.15f, u02), eyb.p1(0.1f, u02), eyb.p1(0.3f, u02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(ct9 ct9Var, float f, float f2) {
        float M = bm.M(8.0f);
        RectF rectF = ct9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            ct9 ct9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                ct9[] ct9VarArr = (ct9[]) spanned.getSpans(0, spanned.length(), ct9.class);
                if (ct9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(ct9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(ct9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            ct9Var2 = ct9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (ct9Var != ct9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        j49 j49Var = this.K;
        if (j49Var != null) {
            bm.r(j49Var);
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
            du9 du9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof mic) && url != null && url.startsWith("#")) {
                du9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) du9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = du9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = du9Var.l(w8d.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                vy0 g = qs9.g(1, du9Var.D, context, true);
                                g.t0 = false;
                                g.u0 = false;
                                LinearLayout i = qs9.i(context, 1);
                                TextView textView = new TextView(context);
                                textView.setTextSize(1, 16.0f);
                                textView.setTypeface(bm.o());
                                textView.setText(ii6.M0(2131748913, null));
                                textView.setGravity((ii6.a0 ? 5 : 3) | 16);
                                int i2 = eyb.d5;
                                gzb.X(textView, i2, du9Var.D);
                                textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                                i.addView(textView, new LinearLayout.LayoutParams(-1, bm.M(48.0f)));
                                gd6 gd6Var = new gd6(context, du9Var.D);
                                gd6Var.setTextSize(1, hoa.S0);
                                gzb.X(gd6Var, i2, du9Var.D);
                                gzb.G(gd6Var, eyb.e5, du9Var.D);
                                gd6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                gd6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), bm.M(16.0f));
                                gd6Var.setText(l);
                                i.addView(gd6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(i, j3f.c(-2.0f, -1));
                                g.N = frameLayout;
                                g.show();
                                view2 = this.T;
                                if (view2 == null) {
                                    view2.playSoundEffect(0);
                                    return;
                                }
                                return;
                            }
                        } else {
                            Integer num = (Integer) du9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (du9Var.E != null && intValue >= 0 && intValue < du9Var.g.size()) {
                                    ViewParent parent = du9Var.E.getParent();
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
                                        recyclerView.B0(0, (((du9Var.E.getTop() + du9Var.E.u0) + du9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - bm.M(8.0f), null);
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
            CharacterStyle licVar = ((characterStyle instanceof au9) && TLObject.hasFlag(((au9) characterStyle).b, 256)) ? new lic(this.b.getText(), this.O, this.P, du9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            sd2 sd2Var = du9Var.F;
            yd2 yd2Var = du9Var.E;
            if (sd2Var != null && yd2Var != null) {
                View view4 = this.T;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                sd2Var.Q(yd2Var, licVar, z);
                return;
            }
            if (z || (view = this.T) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.T);
        }
    }

    @Override // rwb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // rwb
    public final int getRow() {
        return this.e;
    }

    @Override // rwb
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // rwb
    public final int getX() {
        return this.c;
    }

    @Override // rwb
    public final int getY() {
        return this.d;
    }

    @Override // xsb
    public final void h(View view) {
        View view2 = this.T;
        if (view2 != view || view2 == null) {
            return;
        }
        this.T = null;
        bn.release((View) null, this.F);
        this.F = null;
        dd6 dd6Var = this.J;
        if (dd6Var != null) {
            dd6Var.c = null;
        }
        ct9[] p = p();
        if (p != null) {
            for (ct9 ct9Var : p) {
                View view3 = this.T;
                ct9Var.h = null;
                ct9Var.a.a.h(view3);
            }
        }
    }

    @Override // xsb
    public final void i(int i) {
        this.e = i;
    }

    @Override // xsb
    public final void j(int i) {
        this.d = i;
    }

    @Override // xsb
    public final void k(View view) {
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.T = view;
            this.F = bn.update(0, view, this.a.v && !this.w, this.F, this.b);
            dd6 dd6Var = this.J;
            if (dd6Var != null) {
                dd6Var.c = this.T;
            }
            ct9[] p = p();
            if (p != null) {
                for (ct9 ct9Var : p) {
                    View view3 = this.T;
                    ct9Var.h = view3;
                    ct9Var.a.a(view3);
                }
            }
        }
    }

    @Override // xsb
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        du9 du9Var = this.a;
        boolean D = du9Var.D();
        TextPaint textPaint = du9Var.w;
        int u0 = eyb.u0(D ? eyb.Qc : eyb.Pc, du9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = eyb.u0(du9Var.D() ? eyb.Sc : eyb.Rc, du9Var.D);
        hp7.b(canvas, this.b, i, f, new wf((Object) this, (Object) this.T, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, rs9 rs9Var) {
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
        rs9Var.a = staticLayout;
        rs9Var.b = spanStart;
        rs9Var.c = spanEnd;
        rs9Var.d = staticLayout.getWidth();
        return true;
    }

    public final ct9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (ct9[]) spanned.getSpans(0, spanned.length(), ct9.class);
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
        au9 au9Var;
        au9 au9Var2;
        int spanEnd;
        au9 au9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        du9 du9Var = this.a;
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
                dza dzaVar = (dza) obj;
                if (dzaVar.getBounds().contains(n, y)) {
                    this.M = dzaVar;
                    return true;
                }
            }
            ct9[] p = p();
            if (p != null) {
                for (ct9 ct9Var : p) {
                    if (e(ct9Var, n, y)) {
                        at9 at9Var = ct9Var.a;
                        if (at9Var.b) {
                            return true;
                        }
                        this.R = ct9Var;
                        this.L = false;
                        at9Var.n(true);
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
                        hd6 hd6Var = new hd6(this.N, du9Var.D, f, y, 0);
                        wc6 b = hd6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        dd6 dd6Var = this.J;
                        if (dd6Var == null) {
                            dd6Var = new dd6(this.T);
                            this.J = dd6Var;
                        }
                        dd6Var.a(hd6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    au9[] au9VarArr = (au9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, au9.class);
                    if (au9VarArr != null) {
                        int length = au9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            au9Var = au9VarArr[i3];
                            if (TLObject.hasFlag(au9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    au9Var = null;
                    if (au9Var != null) {
                        int spanStart2 = spannable.getSpanStart(au9Var);
                        int spanEnd2 = spannable.getSpanEnd(au9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            au9[] au9VarArr2 = (au9[]) spannable.getSpans(i4, i4, au9.class);
                            int length2 = au9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    au9Var3 = null;
                                    break;
                                }
                                au9Var3 = au9VarArr2[i5];
                                if (TLObject.hasFlag(au9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (au9Var3 == null || (spanStart = spannable.getSpanStart(au9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            au9[] au9VarArr3 = (au9[]) spannable.getSpans(spanEnd2, spanEnd2, au9.class);
                            int length3 = au9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    au9Var2 = null;
                                    break;
                                }
                                au9Var2 = au9VarArr3[i6];
                                if (TLObject.hasFlag(au9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (au9Var2 == null || (spanEnd = spannable.getSpanEnd(au9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = au9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        hd6 hd6Var2 = new hd6(au9Var, du9Var.D, f, y, 0);
                        wc6 b2 = hd6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        dd6 dd6Var2 = this.J;
                        if (dd6Var2 == null) {
                            dd6Var2 = new dd6(this.T);
                            this.J = dd6Var2;
                        }
                        dd6Var2.a(hd6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    bn[] bnVarArr = (bn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bn.class);
                    if (bnVarArr != null && bnVarArr.length > 0) {
                        this.Q = bnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            ct9 ct9Var2 = this.R;
            if (ct9Var2 != null) {
                if (e(ct9Var2, n, y)) {
                    return true;
                }
                f();
                this.R.a.n(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else {
            if (actionMasked == 1) {
                if (this.R != null) {
                    f();
                    ct9 ct9Var3 = this.R;
                    this.R = null;
                    ct9Var3.a.n(false);
                    if (this.L) {
                        z = false;
                    } else {
                        View view4 = this.T;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        yd2 yd2Var = du9Var.E;
                        sd2 sd2Var = du9Var.F;
                        if (yd2Var != null && sd2Var != null) {
                            sd2Var.Z0(yd2Var, ct9Var3.b);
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
                    this.M.q = new bu9(this, view5, du9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((dza) obj2).j(n, y, sqrt, false);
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
                    dd6 dd6Var3 = this.J;
                    if (dd6Var3 != null) {
                        dd6Var3.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return true;
                }
                bn bnVar = this.Q;
                if (bnVar == null) {
                    return false;
                }
                this.Q = null;
                yd2 yd2Var2 = du9Var.E;
                sd2 sd2Var2 = du9Var.F;
                if (yd2Var2 == null || sd2Var2 == null) {
                    return true;
                }
                View view6 = this.T;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                sd2Var2.S1(bnVar);
                return true;
            }
            if (actionMasked == 3) {
                this.M = null;
                this.Q = null;
                if (this.R != null) {
                    f();
                    this.R.a.n(false);
                    this.R = null;
                    this.L = false;
                }
                if (this.N != null) {
                    f();
                    dd6 dd6Var4 = this.J;
                    if (dd6Var4 != null) {
                        dd6Var4.e(true);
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
        j49 j49Var = new j49(this, (byte) 29);
        this.K = j49Var;
        bm.g3(j49Var, ViewConfiguration.getLongPressTimeout());
    }

    public cu9(du9 du9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(du9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public cu9(du9 du9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(du9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
