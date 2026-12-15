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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bu9 implements pwb, usb {
    public static Paint U;
    public final AtomicReference E;
    public xm F;
    public final vc6 G;
    public vc6 H;
    public nh6 I;
    public cd6 J;
    public i49 K;
    public boolean L;
    public cza M;
    public CharacterStyle N;
    public int O;
    public int P;
    public bn Q;
    public bt9 R;
    public final RectF S;
    public View T;
    public final cu9 a;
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

    public bu9(cu9 cu9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        int i2;
        TextPaint textPaint;
        int i3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = cu9Var;
        TextPaint textPaint2 = cu9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z2 = true;
        boolean z3 = false;
        if (ct8.B(charSequence)) {
            for (zt9 zt9Var : (zt9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), zt9.class)) {
                int i4 = zt9Var.b & 15;
                if (i4 >= 1 && i4 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    zt9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        CharSequence n = qy3.n(charSequence, fontMetricsInt, false, null, 0, z ? 0.85f : 1.0f, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((bn[]) spanned.getSpans(0, spanned.length(), bn.class)).length != 0 || ((ny3[]) spanned.getSpans(0, spanned.length(), ny3.class)).length != 0 || ((bt9[]) spanned.getSpans(0, spanned.length(), bt9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    bnVar.setPreserveFontMetrics(true);
                }
                for (ny3 ny3Var : (ny3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ny3.class)) {
                    ny3Var.e = true;
                }
                for (bt9 bt9Var : (bt9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bt9.class)) {
                    if (bt9Var.a.a.s > 0) {
                        bt9Var.e = true;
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
                        for (ny3 ny3Var2 : (ny3[]) spannableStringBuilder.getSpans(i5, indexOf, ny3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(ny3Var2);
                            if (spanStart2 >= i5 && spanStart2 < indexOf) {
                                ny3Var2.f = i3;
                            }
                        }
                        bt9[] bt9VarArr = (bt9[]) spannableStringBuilder.getSpans(i5, indexOf, bt9.class);
                        int length2 = bt9VarArr.length;
                        int i8 = 0;
                        while (i8 < length2) {
                            bt9 bt9Var2 = bt9VarArr[i8];
                            int spanStart3 = spannableStringBuilder.getSpanStart(bt9Var2);
                            bt9[] bt9VarArr2 = bt9VarArr;
                            if (bt9Var2.a.a.s > 0 && spanStart3 >= i5 && spanStart3 < indexOf) {
                                bt9Var2.f = i3;
                            }
                            i8++;
                            bt9VarArr = bt9VarArr2;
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
        int d = hv9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            bt9[] bt9VarArr3 = (bt9[]) spanned2.getSpans(0, n.length(), bt9.class);
            if (bt9VarArr3.length > 0) {
                Arrays.sort(bt9VarArr3, new kn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = bt9VarArr3.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length3) {
                        this.s = hv9.d(spannableStringBuilder2);
                        break;
                    }
                    bt9 bt9Var3 = bt9VarArr3[i9];
                    int spanStart4 = spanned2.getSpanStart(bt9Var3);
                    int spanEnd = spanned2.getSpanEnd(bt9Var3);
                    if (spanStart4 < 0 || spanEnd <= spanStart4) {
                        break;
                    }
                    bu9 bu9Var = bt9Var3.a.a;
                    if (bu9Var.s == 0) {
                        break;
                    }
                    spannableStringBuilder2.replace(spanStart4, spanEnd, bu9Var.b.getText());
                    i9++;
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (zt9 zt9Var2 : (zt9[]) ((Spanned) n).getSpans(0, n.length(), zt9.class)) {
                if ((zt9Var2.b & 15) == 14) {
                    zt9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            zt9[] zt9VarArr = (zt9[]) ((Spanned) n).getSpans(0, n.length(), zt9.class);
            int length4 = zt9VarArr.length;
            for (int i10 = 0; i10 < length4 && (zt9VarArr[i10].b & 15) == 0; i10++) {
            }
        }
        this.b = ab7.j5(n, cu9Var.w, i, f, 0.0f, false, alignment, false);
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
        vc6 vc6Var = null;
        cza.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (zt9 zt9Var3 : (zt9[]) spanned3.getSpans(0, spanned3.length(), zt9.class)) {
                int i12 = zt9Var3.b;
                if (TLObject.hasFlag(i12, TLObject.FLAG_13)) {
                    int spanStart5 = spanned3.getSpanStart(zt9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(zt9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (vc6Var == null) {
                            vc6Var = new vc6(true);
                            i2 = 0;
                            vc6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        vc6Var.d(this.b, spanStart5, 0.0f);
                        int M = TLObject.hasFlag(i12, TLObject.FLAG_12) ? -bm.M(6.0f) : TLObject.hasFlag(i12, 2048) ? bm.M(2.0f) : i2;
                        vc6Var.o = M != 0 ? M + bm.M(M > 0 ? 5.0f : -2.0f) : i2;
                        this.b.getSelectionPath(spanStart5, spanEnd2, vc6Var);
                    }
                }
            }
            if (vc6Var != null) {
                vc6Var.n = true;
                this.G = vc6Var;
            }
        }
    }

    public static ae0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        bt9[] bt9VarArr;
        int i3;
        ae0 ae0Var = new ae0();
        int i4 = i2 - i;
        if (i4 > 0) {
            bn[] bnVarArr = (bn[]) spanned.getSpans(i, i2, bn.class);
            ny3[] ny3VarArr = (ny3[]) spanned.getSpans(i, i2, ny3.class);
            int[] iArr = (bnVarArr.length == 0 && ny3VarArr.length == 0) ? null : new int[i4];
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
            for (ny3 ny3Var : ny3VarArr) {
                int spanStart2 = spanned.getSpanStart(ny3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(ny3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i8 = spanStart2 - i;
                    iArr[i8] = Math.max(iArr[i8], min2);
                    ae0Var.c = Math.max(ae0Var.c, ny3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            bt9[] bt9VarArr2 = (bt9[]) spanned.getSpans(i, i2, bt9.class);
            if (bt9VarArr2.length > 0) {
                bt9VarArr = null;
                for (bt9 bt9Var : bt9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(bt9Var);
                    if (bt9Var.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (bt9VarArr == null) {
                            bt9VarArr = new bt9[i4];
                        }
                        bt9VarArr[spanStart3 - i] = bt9Var;
                    }
                }
            } else {
                bt9VarArr = null;
            }
            if (iArr != null || bt9VarArr != null) {
                int i9 = i;
                while (i9 < i2) {
                    int i10 = i9 - i;
                    bt9 bt9Var2 = bt9VarArr == null ? null : bt9VarArr[i10];
                    if (bt9Var2 != null) {
                        zs9 zs9Var = bt9Var2.a;
                        bu9 bu9Var = zs9Var.a;
                        bu9 bu9Var2 = zs9Var.a;
                        if (bu9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) bu9Var2.b.getText();
                            ae0 s = s(spanned2, 0, spanned2.length(), bu9Var2.b.getPaint());
                            ae0Var.a += s.a;
                            ae0Var.b = Math.max(1, s.b) + ae0Var.b;
                            ae0Var.c = Math.max(ae0Var.c, s.c);
                            i9 = Math.min(i2, spanned.getSpanEnd(bt9Var2));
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

    @Override // pwb
    public final Layout a() {
        return this.b;
    }

    @Override // usb
    public final int b() {
        return this.s;
    }

    @Override // pwb
    public final Rect c() {
        return null;
    }

    @Override // usb
    public final void d(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        cu9 cu9Var = this.a;
        boolean D = cu9Var.D();
        TextPaint textPaint = cu9Var.w;
        int u0 = cyb.u0(D ? cyb.Qc : cyb.Pc, cu9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = cyb.u0(cu9Var.D() ? cyb.Sc : cyb.Rc, cu9Var.D);
        vc6 vc6Var = this.G;
        if (vc6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(vc6.c());
            }
            U.setColor((cu9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(vc6Var, U);
        }
        View view2 = view != null ? view : this.T;
        cd6 cd6Var = this.J;
        if (cd6Var != null && cd6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        cza.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        oza.a(canvas, staticLayout2);
        if (!cu9Var.E()) {
            bn.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = cu9Var.V;
        if (f > 0.0f) {
            ab7 ab7Var = cu9Var.b;
            boolean z = cu9Var.O || (ab7Var != null && lj7.s1(cu9Var.a).l4.A(ab7Var));
            if (this.I == null) {
                nh6 nh6Var = new nh6();
                this.I = nh6Var;
                nh6Var.D = true;
                vc6 vc6Var2 = new vc6(true);
                this.H = vc6Var2;
                vc6Var2.c = true;
                this.I.m(vc6Var2);
                this.I.k(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                vc6 vc6Var3 = this.H;
                vc6Var3.n = true;
                vc6Var3.a();
                this.I.l();
            }
            nh6 nh6Var2 = this.I;
            if (z) {
                if (nh6Var2.d() || this.I.c()) {
                    nh6 nh6Var3 = this.I;
                    nh6Var3.b = -1L;
                    nh6Var3.c = -1L;
                }
            } else if (!nh6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            int u02 = cyb.u0(cu9Var.D() ? cyb.Sc : cyb.Rc, cu9Var.D);
            this.I.h(cyb.p1(0.05f, u02), cyb.p1(0.15f, u02), cyb.p1(0.1f, u02), cyb.p1(0.3f, u02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(bt9 bt9Var, float f, float f2) {
        float M = bm.M(8.0f);
        RectF rectF = bt9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            bt9 bt9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                bt9[] bt9VarArr = (bt9[]) spanned.getSpans(0, spanned.length(), bt9.class);
                if (bt9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(bt9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(bt9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i >= spanned.length()) {
                            bt9Var2 = bt9VarArr[0];
                            break;
                        }
                        if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (bt9Var != bt9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        i49 i49Var = this.K;
        if (i49Var != null) {
            bm.r(i49Var);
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
            cu9 cu9Var = this.a;
            if (!z && (characterStyle instanceof URLSpan) && !(characterStyle instanceof kic) && url != null && url.startsWith("#")) {
                cu9Var.getClass();
                if (url.startsWith("#")) {
                    try {
                        substring = URLDecoder.decode(url.substring(1), "UTF-8");
                    } catch (Exception unused) {
                        substring = url.substring(1);
                    }
                    if (!TextUtils.isEmpty(substring)) {
                        String lowerCase = substring.toLowerCase();
                        TL_iv.textAnchor textanchor = (TL_iv.textAnchor) cu9Var.k.get(lowerCase);
                        if (textanchor != null) {
                            View view3 = cu9Var.Q;
                            if (view3 != null && (context = view3.getContext()) != null && (richText = textanchor.text) != null && !(richText instanceof TL_iv.textEmpty)) {
                                String str = textanchor.name;
                                SpannableStringBuilder l = cu9Var.l(u8d.d(textanchor.text, "", str == null ? "" : str.toLowerCase()), 0);
                                vy0 g = ps9.g(1, cu9Var.D, context, true);
                                g.t0 = false;
                                g.u0 = false;
                                LinearLayout i = ps9.i(context, 1);
                                TextView textView = new TextView(context);
                                textView.setTextSize(1, 16.0f);
                                textView.setTypeface(bm.o());
                                textView.setText(hi6.M0(2131748913, null));
                                textView.setGravity((hi6.a0 ? 5 : 3) | 16);
                                int i2 = cyb.d5;
                                ezb.X(textView, i2, cu9Var.D);
                                textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                                i.addView(textView, new LinearLayout.LayoutParams(-1, bm.M(48.0f)));
                                fd6 fd6Var = new fd6(context, cu9Var.D);
                                fd6Var.setTextSize(1, goa.S0);
                                ezb.X(fd6Var, i2, cu9Var.D);
                                ezb.G(fd6Var, cyb.e5, cu9Var.D);
                                fd6Var.setMovementMethod(LinkMovementMethod.getInstance());
                                fd6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), bm.M(16.0f));
                                fd6Var.setText(l);
                                i.addView(fd6Var, new LinearLayout.LayoutParams(-1, -2));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(i, h3f.c(-2.0f, -1));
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
                            Integer num = (Integer) cu9Var.j.get(lowerCase);
                            if (num != null) {
                                int intValue = num.intValue();
                                if (cu9Var.E != null && intValue >= 0 && intValue < cu9Var.g.size()) {
                                    ViewParent parent = cu9Var.E.getParent();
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
                                        recyclerView.B0(0, (((cu9Var.E.getTop() + cu9Var.E.u0) + cu9Var.r(intValue, null)) - recyclerView.getPaddingTop()) - bm.M(8.0f), null);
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
            CharacterStyle jicVar = ((characterStyle instanceof zt9) && TLObject.hasFlag(((zt9) characterStyle).b, 256)) ? new jic(this.b.getText(), this.O, this.P, cu9Var.D() ? (byte) 1 : (byte) 0, null) : characterStyle;
            sd2 sd2Var = cu9Var.F;
            yd2 yd2Var = cu9Var.E;
            if (sd2Var != null && yd2Var != null) {
                View view4 = this.T;
                if (view4 != null && !z) {
                    view4.playSoundEffect(0);
                }
                sd2Var.Q(yd2Var, jicVar, z);
                return;
            }
            if (z || (view = this.T) == null || !(characterStyle instanceof ClickableSpan)) {
                return;
            }
            view.playSoundEffect(0);
            ((ClickableSpan) characterStyle).onClick(this.T);
        }
    }

    @Override // pwb
    public final CharSequence getPrefix() {
        return null;
    }

    @Override // pwb
    public final int getRow() {
        return this.e;
    }

    @Override // pwb
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override // pwb
    public final int getX() {
        return this.c;
    }

    @Override // pwb
    public final int getY() {
        return this.d;
    }

    @Override // usb
    public final void h(View view) {
        View view2 = this.T;
        if (view2 != view || view2 == null) {
            return;
        }
        this.T = null;
        bn.release((View) null, this.F);
        this.F = null;
        cd6 cd6Var = this.J;
        if (cd6Var != null) {
            cd6Var.c = null;
        }
        bt9[] p = p();
        if (p != null) {
            for (bt9 bt9Var : p) {
                View view3 = this.T;
                bt9Var.h = null;
                bt9Var.a.a.h(view3);
            }
        }
    }

    @Override // usb
    public final void i(int i) {
        this.e = i;
    }

    @Override // usb
    public final void j(int i) {
        this.d = i;
    }

    @Override // usb
    public final void k(View view) {
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.T = view;
            this.F = bn.update(0, view, this.a.v && !this.w, this.F, this.b);
            cd6 cd6Var = this.J;
            if (cd6Var != null) {
                cd6Var.c = this.T;
            }
            bt9[] p = p();
            if (p != null) {
                for (bt9 bt9Var : p) {
                    View view3 = this.T;
                    bt9Var.h = view3;
                    bt9Var.a.a(view3);
                }
            }
        }
    }

    @Override // usb
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(-n(), 0.0f);
        cu9 cu9Var = this.a;
        boolean D = cu9Var.D();
        TextPaint textPaint = cu9Var.w;
        int u0 = cyb.u0(D ? cyb.Qc : cyb.Pc, cu9Var.D);
        textPaint.setColor(u0);
        textPaint.linkColor = cyb.u0(cu9Var.D() ? cyb.Sc : cyb.Rc, cu9Var.D);
        gp7.b(canvas, this.b, i, f, new wf((Object) this, (Object) this.T, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, qs9 qs9Var) {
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
        qs9Var.a = staticLayout;
        qs9Var.b = spanStart;
        qs9Var.c = spanEnd;
        qs9Var.d = staticLayout.getWidth();
        return true;
    }

    public final bt9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (bt9[]) spanned.getSpans(0, spanned.length(), bt9.class);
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
        zt9 zt9Var;
        zt9 zt9Var2;
        int spanEnd;
        zt9 zt9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        cu9 cu9Var = this.a;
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
                cza czaVar = (cza) obj;
                if (czaVar.getBounds().contains(n, y)) {
                    this.M = czaVar;
                    return true;
                }
            }
            bt9[] p = p();
            if (p != null) {
                for (bt9 bt9Var : p) {
                    if (e(bt9Var, n, y)) {
                        zs9 zs9Var = bt9Var.a;
                        if (zs9Var.b) {
                            return true;
                        }
                        this.R = bt9Var;
                        this.L = false;
                        zs9Var.n(true);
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
                        gd6 gd6Var = new gd6(this.N, cu9Var.D, f, y, 0);
                        vc6 b = gd6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        cd6 cd6Var = this.J;
                        if (cd6Var == null) {
                            cd6Var = new cd6(this.T);
                            this.J = cd6Var;
                        }
                        cd6Var.a(gd6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    zt9[] zt9VarArr = (zt9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, zt9.class);
                    if (zt9VarArr != null) {
                        int length = zt9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            zt9Var = zt9VarArr[i3];
                            if (TLObject.hasFlag(zt9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    zt9Var = null;
                    if (zt9Var != null) {
                        int spanStart2 = spannable.getSpanStart(zt9Var);
                        int spanEnd2 = spannable.getSpanEnd(zt9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            zt9[] zt9VarArr2 = (zt9[]) spannable.getSpans(i4, i4, zt9.class);
                            int length2 = zt9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 >= length2) {
                                    zt9Var3 = null;
                                    break;
                                }
                                zt9Var3 = zt9VarArr2[i5];
                                if (TLObject.hasFlag(zt9Var3.b, 256)) {
                                    break;
                                }
                                i5++;
                            }
                            if (zt9Var3 == null || (spanStart = spannable.getSpanStart(zt9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            zt9[] zt9VarArr3 = (zt9[]) spannable.getSpans(spanEnd2, spanEnd2, zt9.class);
                            int length3 = zt9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    zt9Var2 = null;
                                    break;
                                }
                                zt9Var2 = zt9VarArr3[i6];
                                if (TLObject.hasFlag(zt9Var2.b, 256)) {
                                    break;
                                }
                                i6++;
                            }
                            if (zt9Var2 == null || (spanEnd = spannable.getSpanEnd(zt9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = zt9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        gd6 gd6Var2 = new gd6(zt9Var, cu9Var.D, f, y, 0);
                        vc6 b2 = gd6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        cd6 cd6Var2 = this.J;
                        if (cd6Var2 == null) {
                            cd6Var2 = new cd6(this.T);
                            this.J = cd6Var2;
                        }
                        cd6Var2.a(gd6Var2, null);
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
            bt9 bt9Var2 = this.R;
            if (bt9Var2 != null) {
                if (e(bt9Var2, n, y)) {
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
                    bt9 bt9Var3 = this.R;
                    this.R = null;
                    bt9Var3.a.n(false);
                    if (this.L) {
                        z = false;
                    } else {
                        View view4 = this.T;
                        if (view4 != null) {
                            view4.playSoundEffect(0);
                        }
                        yd2 yd2Var = cu9Var.E;
                        sd2 sd2Var = cu9Var.F;
                        if (yd2Var != null && sd2Var != null) {
                            sd2Var.Z0(yd2Var, bt9Var3.b);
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
                    this.M.q = new au9(this, view5, cu9Var);
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((cza) obj2).j(n, y, sqrt, false);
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
                    cd6 cd6Var3 = this.J;
                    if (cd6Var3 != null) {
                        cd6Var3.e(true);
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
                yd2 yd2Var2 = cu9Var.E;
                sd2 sd2Var2 = cu9Var.F;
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
                    cd6 cd6Var4 = this.J;
                    if (cd6Var4 != null) {
                        cd6Var4.e(true);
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
        i49 i49Var = new i49(this, (byte) 29);
        this.K = i49Var;
        bm.g3(i49Var, ViewConfiguration.getLongPressTimeout());
    }

    public bu9(cu9 cu9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(cu9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public bu9(cu9 cu9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(cu9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}
