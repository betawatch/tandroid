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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fs9 implements dub, jqb {
    public static Paint U;
    public final AtomicReference E;
    public qm F;
    public final ta6 G;
    public ta6 H;
    public lf6 I;
    public ab6 J;
    public u79 K;
    public boolean L;
    public axa M;
    public CharacterStyle N;
    public int O;
    public int P;
    public um Q;
    public fr9 R;
    public final RectF S;
    public View T;
    public final gs9 a;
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

    public fs9(gs9 gs9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = gs9Var;
        TextPaint textPaint2 = gs9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (er8.A(charSequence)) {
            for (ds9 ds9Var : (ds9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ds9.class)) {
                int i4 = ds9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    ds9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = yx3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((um[]) spanned.getSpans(0, spanned.length(), um.class)).length != 0 || ((vx3[]) spanned.getSpans(0, spanned.length(), vx3.class)).length != 0 || ((fr9[]) spanned.getSpans(0, spanned.length(), fr9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (um umVar : (um[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), um.class)) {
                    umVar.setPreserveFontMetrics(true);
                }
                for (vx3 vx3Var : (vx3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), vx3.class)) {
                    vx3Var.e = true;
                }
                for (fr9 fr9Var : (fr9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fr9.class)) {
                    if (fr9Var.a.a.s > 0) {
                        fr9Var.e = true;
                    }
                }
                int i5 = 0;
                while (i5 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i5);
                    boolean z4 = indexOf >= 0 ? z2 : z3;
                    indexOf = z4 ? indexOf : spannableStringBuilder.length();
                    ud0 s = s(spannableStringBuilder, i5, indexOf, textPaint2);
                    int i6 = s.b;
                    if (i6 <= 0 || s.a * 100 < i6 * 70 || (i3 = s.c) <= 0) {
                        textPaint = textPaint2;
                    } else {
                        um[] umVarArr = (um[]) spannableStringBuilder.getSpans(i5, indexOf, um.class);
                        int length = umVarArr.length;
                        int i7 = 0;
                        while (i7 < length) {
                            um umVar2 = umVarArr[i7];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(umVar2);
                            if (spanStart >= i5 && spanStart < indexOf) {
                                umVar2.setMinimumLineHeight(i3);
                            }
                            i7++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (vx3 vx3Var2 : (vx3[]) spannableStringBuilder.getSpans(i5, indexOf, vx3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(vx3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                vx3Var2.f = i3;
                            }
                        }
                        fr9[] fr9VarArr = (fr9[]) spannableStringBuilder.getSpans(i5, indexOf, fr9.class);
                        int length2 = fr9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            fr9 fr9Var2 = fr9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(fr9Var2);
                            fr9[] fr9VarArr2 = fr9VarArr;
                            if (fr9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                fr9Var2.f = i3;
                            }
                            i8++;
                            fr9VarArr = fr9VarArr2;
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
        int d = mt9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            fr9[] fr9VarArr3 = (fr9[]) spanned2.getSpans(0, n.length(), fr9.class);
            if (fr9VarArr3.length > 0) {
                Arrays.sort(fr9VarArr3, new dn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = fr9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = mt9.d(spannableStringBuilder2);
                        break;
                    }
                    fr9 fr9Var3 = fr9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(fr9Var3);
                    int spanEnd = spanned2.getSpanEnd(fr9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    fs9 fs9Var = fr9Var3.a.a;
                    if (fs9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, fs9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (ds9 ds9Var2 : (ds9[]) ((Spanned) n).getSpans(0, n.length(), ds9.class)) {
                if ((ds9Var2.b & 15) == 14) {
                    ds9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            ds9[] ds9VarArr = (ds9[]) ((Spanned) n).getSpans(0, n.length(), ds9.class);
            int length4 = ds9VarArr.length;
            for (int i10 = 0; i10 < length4 && (ds9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = k97.g5(n, gs9Var.w, i, f, 0.0f, false, alignment, false);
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
        ta6 ta6Var = null;
        axa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (ds9 ds9Var3 : (ds9[]) spanned3.getSpans(0, spanned3.length(), ds9.class)) {
                int i12 = ds9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(ds9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(ds9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ta6Var == null) {
                            ta6Var = new ta6(true);
                            i2 = 0;
                            ta6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ta6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -ul.M(6.0f) : TLObject.hasFlag(i12, 2048) ? ul.M(2.0f) : i2;
                        ta6Var.o = M != 0 ? M + ul.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ta6Var);
                    }
                }
            }
            if (ta6Var != null) {
                ta6Var.n = true;
                this.G = ta6Var;
            }
        }
    }

    public static ud0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        fr9[] fr9VarArr;
        int i3;
        ud0 ud0Var = new ud0();
        int i4 = i2 - i;
        if (i4 > 0) {
            um[] umVarArr = (um[]) spanned.getSpans(i, i2, um.class);
            vx3[] vx3VarArr = (vx3[]) spanned.getSpans(i, i2, vx3.class);
            int[] iArr = (umVarArr.length == 0 && vx3VarArr.length == 0) ? null : new int[i4];
            int length = umVarArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = i5;
                um umVar = umVarArr[i6];
                int spanStart = spanned.getSpanStart(umVar);
                int min = Math.min(i2, spanned.getSpanEnd(umVar));
                if (spanStart < i || spanStart >= i2 || min <= spanStart) {
                    i3 = i6;
                } else {
                    int i7 = spanStart - i;
                    iArr[i7] = Math.max(iArr[i7], min);
                    i3 = i6;
                    ud0Var.c = Math.max(ud0Var.c, umVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                }
                i5 = i3 + 1;
            }
            for (vx3 vx3Var : vx3VarArr) {
                int spanStart2 = spanned.getSpanStart(vx3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(vx3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    ud0Var.c = Math.max(ud0Var.c, vx3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            fr9[] fr9VarArr2 = (fr9[]) spanned.getSpans(i, i2, fr9.class);
            if (fr9VarArr2.length > 0) {
                fr9VarArr = null;
                for (fr9 fr9Var : fr9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(fr9Var);
                    if (fr9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (fr9VarArr == null) {
                            fr9VarArr = new fr9[i4];
                        }
                        fr9VarArr[spanStart3 - i] = fr9Var;
                    }
                }
            } else {
                fr9VarArr = null;
            }
            if (iArr != null || fr9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    fr9 fr9Var2 = fr9VarArr == null ? null : fr9VarArr[i10];
                    if (fr9Var2 != null) {
                        dr9 dr9Var = fr9Var2.a;
                        fs9 fs9Var = dr9Var.a;
                        fs9 fs9Var2 = dr9Var.a;
                        if (fs9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) fs9Var2.b.getText();
                            ud0 s = s(spanned2, 0, spanned2.length(), fs9Var2.b.getPaint());
                            ud0Var.a += s.a;
                            ud0Var.b = Math.max(1, s.b) + ud0Var.b;
                            ud0Var.c = Math.max(ud0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(fr9Var2));
                        }
                    }
                    int i11 = iArr == null ? 0 : iArr[i10];
                    if (i11 > i9) {
                        ud0Var.a++;
                        ud0Var.b++;
                        i9 = i11;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i9);
                        if (!Character.isWhitespace(codePointAt)) {
                            ud0Var.b++;
                        }
                        i9 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return ud0Var;
    }

    @Override // dub
    public final Layout a() {
        return this.b;
    }

    @Override // jqb
    public final int b() {
        return this.s;
    }

    @Override // dub
    public final Rect c() {
        return null;
    }

    @Override // jqb
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        gs9 gs9Var = this.a;
        boolean D = gs9Var.D();
        TextPaint textPaint = gs9Var.w;
        int w0 = svb.w0(D ? svb.Wc : svb.Vc, gs9Var.D);
        textPaint.setColor(w0);
        textPaint.linkColor = svb.w0(gs9Var.D() ? svb.Yc : svb.Xc, gs9Var.D);
        ta6 ta6Var = this.G;
        if (ta6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(ta6.c());
            }
            U.setColor((gs9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(ta6Var, U);
        }
        View view2 = view != null ? view : this.T;
        ab6 ab6Var = this.J;
        if (ab6Var != null && ab6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        axa.g(view2, false, w0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        lxa.a(canvas, staticLayout2);
        if (!gs9Var.E()) {
            um.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = gs9Var.V;
        if (f > 0.0f) {
            k97 k97Var = gs9Var.b;
            boolean z = gs9Var.O || (k97Var != null && qh7.s1(gs9Var.a).l4.A(k97Var));
            if (this.I == null) {
                lf6 lf6Var = new lf6();
                this.I = lf6Var;
                lf6Var.D = true;
                ta6 ta6Var2 = new ta6(true);
                this.H = ta6Var2;
                ta6Var2.c = true;
                this.I.l(ta6Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                ta6 ta6Var3 = this.H;
                ta6Var3.n = true;
                ta6Var3.a();
                this.I.k();
            }
            lf6 lf6Var2 = this.I;
            if (z) {
                if (lf6Var2.d() || this.I.c()) {
                    lf6 lf6Var3 = this.I;
                    lf6Var3.b = -1L;
                    lf6Var3.c = -1L;
                }
            } else if (!lf6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            int w02 = svb.w0(gs9Var.D() ? svb.Yc : svb.Xc, gs9Var.D);
            this.I.g(svb.r1(0.05f, w02), svb.r1(0.15f, w02), svb.r1(0.1f, w02), svb.r1(0.3f, w02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(fr9 fr9Var, float f, float f2) {
        float M = ul.M(8.0f);
        RectF rectF = fr9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            fr9 fr9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                fr9[] fr9VarArr = (fr9[]) spanned.getSpans(0, spanned.length(), fr9.class);
                if (fr9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(fr9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(fr9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            fr9Var2 = fr9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (fr9Var != fr9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        u79 u79Var = this.K;
        if (u79Var != null) {
            ul.r(u79Var);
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
            gs9 gs9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof cgc) && url != null && url.startsWith("#")) {
                gs9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) gs9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = gs9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = gs9Var.l(f6d.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                qy0 h = to9.h(1, gs9Var.D, context, true);
                                h.t0 = false;
                                h.u0 = false;
                                LinearLayout j = to9.j(context, 1);
                                TextView textView = new TextView(context);
                                textView.setTextSize(1, 16.0f);
                                textView.setTypeface(ul.o());
                                textView.setText(fg6.M0(2131748939, null));
                                textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                                int i = svb.j5;
                                qwb.X(textView, i, gs9Var.D);
                                textView.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
                                j.addView(textView, new LinearLayout.LayoutParams(-1, ul.M(48.0f)));
                                db6 db6Var = new db6(context, gs9Var.D);
                                db6Var.setTextSize(1, fma.R0);
                                qwb.X(db6Var, i, gs9Var.D);
                                qwb.G(db6Var, svb.k5, gs9Var.D);
                                db6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                db6Var.setPadding(ul.M(22.0f), 0, ul.M(22.0f), ul.M(16.0f));
                                db6Var.setText(l);
                                j.addView(db6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(j, n0f.c(-2.0f, -1));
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
                            Integer num = (Integer) gs9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (gs9Var.E != null && intValue >= 0 && intValue < gs9Var.g.size()) {
                                    ViewParent parent = gs9Var.E.getParent();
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
                                        recyclerView.A0(0, (((gs9Var.E.getTop() + gs9Var.E.t0) + gs9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - ul.M(8.0f), null);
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
            CharacterStyle bgcVar = ((characterStyle instanceof ds9) && TLObject.hasFlag(((ds9) characterStyle).b, 256)) ? new bgc(this.b.getText(), this.O, this.P, gs9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            kd2 kd2Var = gs9Var.F;
            qd2 qd2Var = gs9Var.E;
            if (kd2Var != null && qd2Var != null) {
                View view4 = this.T;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                kd2Var.K(qd2Var, bgcVar, z);
                return;
            }
            if (z || (view = this.T) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.T);
        }
    }

    @Override // dub
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // dub
    public final int getRow() {
        return this.e;
    }

    @Override // dub
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // dub
    public final int getX() {
        return this.c;
    }

    @Override // dub
    public final int getY() {
        return this.d;
    }

    @Override // jqb
    public final void h(View view) {
        View view2 = this.T;
        if (view2 != view || view2 == null) {
            return;
        }
        this.T = null;
        um.release((View) null, this.F);
        this.F = null;
        ab6 ab6Var = this.J;
        if (ab6Var != null) {
            ab6Var.c = null;
        }
        fr9[] p = p();
        if (p != null) {
            for (fr9 fr9Var : p) {
                View view3 = this.T;
                fr9Var.h = null;
                fr9Var.a.a.h(view3);
            }
        }
    }

    @Override // jqb
    public final void i(int i) {
        this.e = i;
    }

    @Override // jqb
    public final void j(int i) {
        this.d = i;
    }

    @Override // jqb
    public final void k(View view) {
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.T = view;
            this.F = um.update(0, view, this.a.v && !this.w, this.F, this.b);
            ab6 ab6Var = this.J;
            if (ab6Var != null) {
                ab6Var.c = this.T;
            }
            fr9[] p = p();
            if (p != null) {
                for (fr9 fr9Var : p) {
                    fr9Var.a(this.T);
                }
            }
        }
    }

    @Override // jqb
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        gs9 gs9Var = this.a;
        boolean D = gs9Var.D();
        TextPaint textPaint = gs9Var.w;
        int w0 = svb.w0(D ? svb.Wc : svb.Vc, gs9Var.D);
        textPaint.setColor(w0);
        textPaint.linkColor = svb.w0(gs9Var.D() ? svb.Yc : svb.Xc, gs9Var.D);
        nn7.b(canvas, this.b, i, f, new qf((Object) this, (Object) this.T, w0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, uq9 uq9Var) {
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
        uq9Var.a = staticLayout;
        uq9Var.b = spanStart;
        uq9Var.c = spanEnd;
        uq9Var.d = staticLayout.getWidth();
        return true;
    }

    public final fr9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (fr9[]) spanned.getSpans(0, spanned.length(), fr9.class);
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
        ds9 ds9Var;
        ds9 ds9Var2;
        int spanEnd;
        ds9 ds9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        gs9 gs9Var = this.a;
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
                axa axaVar = (axa) obj;
                if (axaVar.getBounds().contains(n, y)) {
                    this.M = axaVar;
                    return true;
                }
            }
            fr9[] p = p();
            if (p != null) {
                for (fr9 fr9Var : p) {
                    if (e(fr9Var, n, y)) {
                        dr9 dr9Var = fr9Var.a;
                        if (dr9Var.b) {
                            return true;
                        }
                        this.R = fr9Var;
                        this.L = false;
                        dr9Var.m(true);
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
                        eb6 eb6Var = new eb6(this.N, gs9Var.D, f, y, 0);
                        ta6 b = eb6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        ab6 ab6Var = this.J;
                        if (ab6Var == null) {
                            ab6Var = new ab6(this.T);
                            this.J = ab6Var;
                        }
                        ab6Var.a(eb6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    ds9[] ds9VarArr = (ds9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ds9.class);
                    if (ds9VarArr != null) {
                        int length = ds9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            ds9Var = ds9VarArr[i3];
                            if (TLObject.hasFlag(ds9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    ds9Var = null;
                    if (ds9Var != null) {
                        int spanStart2 = spannable.getSpanStart(ds9Var);
                        int spanEnd2 = spannable.getSpanEnd(ds9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            ds9[] ds9VarArr2 = (ds9[]) spannable.getSpans(i4, i4, ds9.class);
                            int length2 = ds9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    ds9Var3 = null;
                                    break;
                                }
                                ds9Var3 = ds9VarArr2[i5];
                                if (TLObject.hasFlag(ds9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (ds9Var3 == null || (spanStart = spannable.getSpanStart(ds9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            ds9[] ds9VarArr3 = (ds9[]) spannable.getSpans(spanEnd2, spanEnd2, ds9.class);
                            int length3 = ds9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    ds9Var2 = null;
                                    break;
                                }
                                ds9Var2 = ds9VarArr3[i6];
                                if (TLObject.hasFlag(ds9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (ds9Var2 == null || (spanEnd = spannable.getSpanEnd(ds9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = ds9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        eb6 eb6Var2 = new eb6(ds9Var, gs9Var.D, f, y, 0);
                        ta6 b2 = eb6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        ab6 ab6Var2 = this.J;
                        if (ab6Var2 == null) {
                            ab6Var2 = new ab6(this.T);
                            this.J = ab6Var2;
                        }
                        ab6Var2.a(eb6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    um[] umVarArr = (um[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, um.class);
                    if (umVarArr != null && umVarArr.length > 0) {
                        this.Q = umVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        }
        if (actionMasked == 2) {
            fr9 fr9Var2 = this.R;
            if (fr9Var2 != null) {
                if (e(fr9Var2, n, y)) {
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
                    fr9 fr9Var3 = this.R;
                    this.R = null;
                    fr9Var3.a.m(false);
                    if (this.L) {
                        z = false;
                    } else {
                        View view4 = this.T;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        qd2 qd2Var = gs9Var.E;
                        kd2 kd2Var = gs9Var.F;
                        if (qd2Var != null && kd2Var != null) {
                            kd2Var.H0(qd2Var, fr9Var3.b);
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
                    this.M.q = new es9(this, view5, gs9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((axa) obj2).j(n, y, sqrt, false);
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
                    ab6 ab6Var3 = this.J;
                    if (ab6Var3 != null) {
                        ab6Var3.e(true);
                    }
                    this.N = null;
                    this.L = false;
                    return true;
                }
                um umVar = this.Q;
                if (umVar == null) {
                    return false;
                }
                this.Q = null;
                qd2 qd2Var2 = gs9Var.E;
                kd2 kd2Var2 = gs9Var.F;
                if (qd2Var2 == null || kd2Var2 == null) {
                    return true;
                }
                View view6 = this.T;
                if (view6 != null) {
                    view6.playSoundEffect(0);
                }
                kd2Var2.C1(umVar);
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
                    ab6 ab6Var4 = this.J;
                    if (ab6Var4 != null) {
                        ab6Var4.e(true);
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
        u79 u79Var = new u79(this, (byte) 22);
        this.K = u79Var;
        ul.f3(u79Var, ViewConfiguration.getLongPressTimeout());
    }

    public fs9(gs9 gs9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(gs9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public fs9(gs9 gs9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(gs9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
