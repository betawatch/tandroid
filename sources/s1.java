// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class s1 extends FrameLayout implements c6c {
    public static final PorterDuffXfermode l0 = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    public static final int m0 = cm.M(76.0f);
    public static final int n0 = -2146483649;
    public StaticLayout H;
    public final ji6 I;
    public p1 J;
    public um6 K;
    public final e L;
    public final e79 M;
    public final FrameLayout N;
    public final w2a O;
    public StaticLayout P;
    public StaticLayout[] Q;
    public int R;
    public Point[] S;
    public boolean T;
    public boolean U;
    public int V;
    public final Paint W;
    public StaticLayout a;
    public final Paint a0;
    public String b;
    public LinearGradient b0;
    public int c;
    public LinearGradient c0;
    public int d;
    public int d0;
    public SpannableStringBuilder e;
    public int e0;
    public SpannableStringBuilder f;
    public final float f0;
    public final o1 g0;
    public final TextView h;
    public float h0;
    public ValueAnimator i0;
    public int j0;
    public boolean k0;
    public final l1 n;
    public final FrameLayout r;
    public final FrameLayout s;
    public final Drawable w;
    public ni6 x;
    public float y;

    public s1(Context context, e eVar, e79 e79Var) {
        super(context);
        new ci6(true);
        this.Q = null;
        this.R = -1;
        byte b = 0;
        this.T = false;
        Paint paint = new Paint();
        this.W = paint;
        this.a0 = new Paint();
        this.f0 = cm.M(3.0f);
        this.g0 = new o1(this, b);
        this.h0 = 0.0f;
        this.j0 = 0;
        this.k0 = false;
        this.M = e79Var;
        this.L = eVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        frameLayout.setImportantForAccessibility(2);
        this.I = new ji6(frameLayout);
        this.O = j6c.V(j6c.u0(j6c.c6, e79Var), 0, 0);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setVisibility(8);
        m7c.X(textView, j6c.t6, e79Var);
        wz8.x(textView, 1, 13.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity(on6.a0 ? 5 : 3);
        textView.setImportantForAccessibility(2);
        textView.setFocusable(false);
        frameLayout.addView(textView, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 80, 18.0f, 0.0f, 18.0f, 10.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        Drawable e = y40.e(context, R.drawable.gradient_bottom);
        int i = j6c.X5;
        m7c.x(this, e, i, e79Var, PorterDuff.Mode.SRC_ATOP);
        frameLayout2.setBackground(e);
        addView(frameLayout2, zdf.d(-1, 12.0f, 87, 16.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, zdf.e(-1, -1, 55));
        l1 l1Var = new l1(context);
        l1Var.a = false;
        this.n = l1Var;
        m7c.X(l1Var, j6c.h6, e79Var);
        l1Var.setTextSize(1, 16.0f);
        l1Var.setLines(1);
        l1Var.setMaxLines(1);
        l1Var.setSingleLine(true);
        l1Var.setText(on6.M0(2131751420, null));
        l1Var.setOnClickListener(new j1(this, b));
        l1Var.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r = frameLayout3;
        Drawable e2 = y40.e(context, R.drawable.gradient_left);
        this.w = e2;
        m7c.x(this, e2, i, e79Var, PorterDuff.Mode.MULTIPLY);
        frameLayout3.setBackground(e2);
        frameLayout3.setPadding(cm.M(4.0f) + frameLayout3.getPaddingLeft(), cm.M(1.0f), 0, cm.M(3.0f));
        frameLayout3.addView(l1Var, zdf.c(-2.0f, -2));
        addView(frameLayout3, zdf.d(-2, -2.0f, 85, 18.0f - (frameLayout3.getPaddingLeft() / cm.p), 0.0f, 18.0f - (frameLayout3.getPaddingRight() / cm.p), 6.0f));
        paint.setColor(j6c.u0(i, e79Var));
        setWillNotDraw(false);
    }

    public static StaticLayout c(int i, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT < 24) {
            return new StaticLayout(charSequence, j6c.N1, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), j6c.N1, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0);
        if (on6.a0) {
            alignment = gib.a();
        } else {
            Layout.Alignment[] alignmentArr = gib.a;
            alignment = alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL;
        }
        return hyphenationFrequency.setAlignment(alignment).build();
    }

    private void setHeight(int i) {
        on9 on9Var = (on9) getLayoutParams();
        if (on9Var == null) {
            if (getMinimumHeight() == 0) {
                getHeight();
            } else {
                getMinimumHeight();
            }
            on9Var = new on9(-1, i);
        } else {
            r1 = ((ViewGroup.MarginLayoutParams) on9Var).height != i;
            ((ViewGroup.MarginLayoutParams) on9Var).height = i;
        }
        if (r1) {
            setLayoutParams(on9Var);
        }
    }

    private void setShowMoreMarginBottom(int i) {
        FrameLayout frameLayout = this.r;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams.bottomMargin != i) {
            layoutParams.bottomMargin = i;
            frameLayout.setLayoutParams(layoutParams);
        }
    }

    public final void a(int i, boolean z) {
        if (this.U) {
            this.k0 = false;
        }
        SpannableStringBuilder spannableStringBuilder = this.e;
        FrameLayout frameLayout = this.N;
        l1 l1Var = this.n;
        if (spannableStringBuilder != null && (i != this.j0 || z)) {
            StaticLayout c = c(i, spannableStringBuilder);
            this.a = c;
            this.k0 = c.getLineCount() >= 4;
            int lineCount = this.a.getLineCount();
            FrameLayout frameLayout2 = this.r;
            if (lineCount >= 3 && this.k0) {
                int max = Math.max(this.a.getLineStart(2), this.a.getLineEnd(2));
                if (this.e.charAt(max - 1) == '\n') {
                    max--;
                }
                int i2 = max - 1;
                this.T = (this.e.charAt(i2) == ' ' || this.e.charAt(i2) == '\n') ? false : true;
                this.P = c(i, this.e.subSequence(0, max));
                this.Q = new StaticLayout[this.a.getLineCount() - 3];
                this.S = new Point[this.a.getLineCount() - 3];
                float lineRight = this.P.getLineRight(this.P.getLineCount() - 1);
                boolean z2 = this.T;
                float f = this.f0;
                float f2 = lineRight + (z2 ? f : 0.0f);
                this.R = -1;
                if (frameLayout2.getMeasuredWidth() <= 0) {
                    int i3 = n0;
                    frameLayout2.measure(i3, i3);
                }
                for (int i4 = 3; i4 < this.a.getLineCount(); i4++) {
                    int lineStart = this.a.getLineStart(i4);
                    int lineEnd = this.a.getLineEnd(i4);
                    StaticLayout c2 = c(i, this.e.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd)));
                    int i5 = i4 - 3;
                    this.Q[i5] = c2;
                    this.S[i5] = new Point();
                    if (this.R == -1) {
                        if (f2 > frameLayout2.getPaddingLeft() + (i - frameLayout2.getMeasuredWidth())) {
                            this.R = i5;
                        }
                    }
                    f2 += c2.getLineRight(0) + f;
                }
                if (f2 < frameLayout2.getPaddingLeft() + (i - frameLayout2.getMeasuredWidth())) {
                    this.k0 = false;
                }
            }
            if (!this.k0) {
                this.P = null;
                this.Q = null;
            }
            this.j0 = i;
            frameLayout.setMinimumHeight(g());
            if (this.k0 && this.P != null) {
                int min = Math.min(m0 + (this.h.getVisibility() == 0 ? cm.M(20.0f) : 0), g()) - cm.M(8.0f);
                StaticLayout staticLayout = this.P;
                setShowMoreMarginBottom((((min - staticLayout.getLineBottom(staticLayout.getLineCount() - 1)) - frameLayout2.getPaddingBottom()) - l1Var.getPaddingBottom()) - (l1Var.getLayout() == null ? 0 : l1Var.getLayout().getHeight() - l1Var.getLayout().getLineBottom(l1Var.getLineCount() - 1)));
            }
        }
        l1Var.setVisibility(this.k0 ? 0 : 8);
        if (!this.k0 && frameLayout.getBackground() == null) {
            frameLayout.setBackground(this.O);
        }
        if (!this.k0 || this.h0 >= 1.0f || frameLayout.getBackground() == null) {
            return;
        }
        frameLayout.setBackground(null);
    }

    public final ni6 b(StaticLayout staticLayout, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        try {
            int lineForVertical = staticLayout.getLineForVertical(i6);
            float f = i5;
            int offsetForHorizontal = staticLayout.getOffsetForHorizontal(lineForVertical, f);
            float lineLeft = staticLayout.getLineLeft(lineForVertical);
            if (lineLeft > f || lineLeft + staticLayout.getLineWidth(lineForVertical) < f || i6 < 0 || i6 > staticLayout.getHeight()) {
                return null;
            }
            Spannable spannable = (Spannable) staticLayout.getText();
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length == 0 || cm.D1()) {
                return null;
            }
            ni6 ni6Var = new ni6(clickableSpanArr[0], this.M, i3, i4, 0);
            int u0 = j6c.u0(j6c.we, this.M);
            RectF rectF = ProfileActivity.v7;
            ni6Var.d(u0);
            int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
            int spanEnd = spannable.getSpanEnd(clickableSpanArr[0]);
            ci6 b = ni6Var.b();
            float f2 = i2;
            this.y = f2;
            b.d(staticLayout, spanStart, f2);
            staticLayout.getSelectionPath(spanStart, spanEnd, b);
            return ni6Var;
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }

    public final void d(ClickableSpan clickableSpan, Layout layout, float f) {
        p1 p1Var = this.J;
        p1 p1Var2 = null;
        if (p1Var != null) {
            p1Var.a(false);
            this.J = null;
        }
        if (layout != null && clickableSpan != null) {
            p1Var2 = new p1(this, layout, clickableSpan, f);
        }
        this.J = p1Var2;
        if (!(clickableSpan instanceof drc)) {
            if (!(clickableSpan instanceof URLSpan)) {
                clickableSpan.onClick(this);
                return;
            }
            String url = ((URLSpan) clickableSpan).getURL();
            if (!cm.G3(url)) {
                l21.s(getContext(), Uri.parse(url), true, true, this.J);
                return;
            } else {
                ek.o0(this.L, url, true, true, true, false, this.J, null, null);
                return;
            }
        }
        String url2 = ((drc) clickableSpan).getURL();
        if (url2.startsWith("@") || url2.startsWith("#") || url2.startsWith("$") || url2.startsWith("/")) {
            p1 p1Var3 = this.J;
            ProfileActivity profileActivity = ((m79) this).o0.f;
            RectF rectF = ProfileActivity.v7;
            profileActivity.x3(url2, p1Var3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0302  */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, s1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.graphics.Paint, android.text.TextPaint] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        int saveLayer;
        Canvas canvas2;
        View view;
        float f;
        int i;
        int i2;
        float f2;
        float pow;
        float f3;
        float f4;
        int i3;
        int i4;
        int i5;
        float f5;
        boolean z;
        StaticLayout staticLayout;
        int i6;
        int i7;
        ?? r1 = this;
        super.draw(canvas);
        float pow2 = ((View) r1.getParent()) == null ? 1.0f : (float) Math.pow(r0.getAlpha(), 2.0d);
        boolean z2 = r1.k0;
        l1 l1Var = r1.n;
        s1 s1Var = null;
        ?? r12 = r1.r;
        ?? alpha = (z2 && l1Var.getVisibility() == 0) ? r12.getAlpha() * pow2 : 0;
        boolean z3 = r1.k0;
        FrameLayout frameLayout = r1.s;
        float alpha2 = z3 ? frameLayout.getAlpha() : 0.0f;
        float f6 = alpha == true ? 1.0f : 0.0f;
        if (f6 > 0.0f || alpha2 > 0.0f) {
            Canvas canvas3 = canvas;
            saveLayer = canvas3.saveLayer(0.0f, 0.0f, r1.getWidth(), r1.getHeight(), null);
            canvas2 = canvas3;
        } else {
            canvas2 = canvas;
            saveLayer = -1;
        }
        e79 e79Var = r1.M;
        canvas2.save();
        canvas2.clipRect(cm.M(10.0f), cm.M(8.0f), r1.getWidth() - cm.M(18.0f), r1.getHeight());
        int M = cm.M(18.0f);
        r1.c = M;
        canvas2.translate(M, 0.0f);
        ji6 ji6Var = r1.I;
        if (ji6Var != null && ji6Var.g(canvas2)) {
            r1.invalidate();
        }
        int M2 = cm.M(8.0f);
        r1.d = M2;
        canvas2.translate(0.0f, M2);
        int color = j6c.N1.getColor();
        try {
            try {
                try {
                    TextPaint textPaint = j6c.N1;
                    int u0 = j6c.u0(j6c.Rc, e79Var);
                    RectF rectF = ProfileActivity.v7;
                    textPaint.linkColor = u0;
                    j6c.N1.setColor(j6c.u0(j6c.A6, e79Var));
                    StaticLayout staticLayout2 = r1.P;
                    try {
                        if (staticLayout2 == null || !r1.k0) {
                            s1Var = r1;
                            int i8 = color;
                            view = r12;
                            f = alpha == true ? 1 : 0;
                            int i9 = saveLayer;
                            StaticLayout staticLayout3 = s1Var.a;
                            i2 = i8;
                            i = i9;
                            if (staticLayout3 != null) {
                                staticLayout3.draw(canvas2);
                                i2 = i8;
                                i = i9;
                            }
                        } else {
                            staticLayout2.draw(canvas2);
                            int lineCount = r1.P.getLineCount() - 1;
                            float lineTop = r1.P.getLineTop(lineCount) + r1.P.getTopPadding();
                            float lineRight = r1.P.getLineRight(lineCount);
                            try {
                                boolean z4 = r1.T;
                                float f7 = r1.f0;
                                float f8 = lineRight + (z4 ? f7 : 0.0f);
                                float lineBottom = (r1.P.getLineBottom(lineCount) - r1.P.getLineTop(lineCount)) - r1.P.getBottomPadding();
                                view = r12;
                                try {
                                    float pow3 = 1.0f - ((float) Math.pow(r1.h0, 0.25d));
                                    if (pow3 < 0.5d) {
                                        pow = cyb.C(pow3, 4.0f, pow3, pow3);
                                        f2 = lineTop;
                                    } else {
                                        double d = (pow3 * (-2.0f)) + 2.0f;
                                        f2 = lineTop;
                                        pow = 1.0f - (((float) Math.pow(d, 3.0d)) / 2.0f);
                                    }
                                    s1Var = this;
                                } catch (Exception e) {
                                    e = e;
                                    s1Var = this;
                                }
                                try {
                                    if (s1Var.Q != null) {
                                        float f9 = lineBottom;
                                        float f10 = f8;
                                        int i10 = 0;
                                        alpha = alpha;
                                        while (true) {
                                            StaticLayout[] staticLayoutArr = s1Var.Q;
                                            if (i10 >= staticLayoutArr.length) {
                                                break;
                                            }
                                            StaticLayout staticLayout4 = staticLayoutArr[i10];
                                            if (staticLayout4 != null) {
                                                int save = canvas2.save();
                                                Point point = s1Var.S[i10];
                                                if (point != null) {
                                                    f3 = f2;
                                                    point.set((int) ((f10 * pow) + s1Var.c), (int) (((1.0f - pow) * f9) + s1Var.d + f3));
                                                } else {
                                                    f3 = f2;
                                                }
                                                int i11 = s1Var.R;
                                                if (i11 == -1 || i11 > i10) {
                                                    f4 = pow;
                                                    i3 = saveLayer;
                                                    i4 = i10;
                                                    i5 = color;
                                                    staticLayout = staticLayout4;
                                                    f5 = f7;
                                                    z = alpha == true ? 1 : 0;
                                                    i6 = 1;
                                                    i7 = save;
                                                    canvas2.translate(f10 * f4, ((1.0f - f4) * f9) + f3);
                                                } else {
                                                    canvas2.translate(0.0f, f3 + f9);
                                                    float width = staticLayout4.getWidth();
                                                    float height = staticLayout4.getHeight();
                                                    int i12 = (int) (s1Var.h0 * 255.0f);
                                                    i4 = i10;
                                                    f4 = pow;
                                                    i5 = color;
                                                    staticLayout = staticLayout4;
                                                    f5 = f7;
                                                    i7 = save;
                                                    i3 = saveLayer;
                                                    z = alpha == true ? 1 : 0;
                                                    i6 = 1;
                                                    canvas2.saveLayerAlpha(0.0f, 0.0f, width, height, i12, 31);
                                                }
                                                staticLayout.draw(canvas2);
                                                canvas2.restoreToCount(i7);
                                                f9 += (staticLayout.getLineBottom(0) + staticLayout.getTopPadding()) - i6;
                                                f10 = staticLayout.getLineRight(0) + f5 + f10;
                                            } else {
                                                f3 = f2;
                                                f4 = pow;
                                                i3 = saveLayer;
                                                i4 = i10;
                                                i5 = color;
                                                f5 = f7;
                                                z = alpha == true ? 1 : 0;
                                            }
                                            i10 = i4 + 1;
                                            color = i5;
                                            saveLayer = i3;
                                            pow = f4;
                                            f2 = f3;
                                            f7 = f5;
                                            alpha = z;
                                        }
                                    }
                                    i = saveLayer;
                                    i2 = color;
                                    f = alpha;
                                } catch (Exception e2) {
                                    e = e2;
                                    r12 = saveLayer;
                                    r1 = color;
                                    f = alpha;
                                    alpha = 1;
                                    pj4.g(e, alpha);
                                    i2 = r1;
                                    i = r12;
                                    j6c.N1.setColor(i2);
                                    canvas2.restore();
                                    PorterDuffXfermode porterDuffXfermode = l0;
                                    Paint paint = s1Var.a0;
                                    if (f6 > 0.0f) {
                                    }
                                    if (alpha2 > 0.0f) {
                                    }
                                    if (i >= 0) {
                                    }
                                    if (f6 > 0.0f) {
                                    }
                                    s1Var.N.draw(canvas2);
                                }
                            } catch (Exception e3) {
                                e = e3;
                                s1Var = r1;
                                r1 = color;
                                view = r12;
                                f = alpha == true ? 1 : 0;
                                alpha = 1;
                                r12 = saveLayer;
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Throwable th) {
                    th = th;
                    j6c.N1.setColor(r1);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                s1Var = r1;
                r1 = color;
                view = r12;
                f = alpha == true ? 1 : 0;
                r12 = saveLayer;
                alpha = 1;
            }
            j6c.N1.setColor(i2);
            canvas2.restore();
            PorterDuffXfermode porterDuffXfermode2 = l0;
            Paint paint2 = s1Var.a0;
            if (f6 > 0.0f) {
                int left = view.getLeft();
                int paddingLeft = view.getPaddingLeft();
                if (s1Var.c0 == null || s1Var.e0 != paddingLeft) {
                    s1Var.c0 = new LinearGradient(0.0f, 0.0f, paddingLeft, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
                    s1Var.e0 = paddingLeft;
                }
                canvas2.save();
                canvas2.translate(left, 0.0f);
                paint2.setShader(s1Var.c0);
                paint2.setXfermode(porterDuffXfermode2);
                paint2.setAlpha((int) (f * 255.0f));
                canvas2.drawRect(0.0f, view.getTop(), view.getWidth(), view.getBottom(), paint2);
                canvas2.restore();
            }
            if (alpha2 > 0.0f) {
                int height2 = frameLayout.getHeight();
                if (s1Var.b0 == null || s1Var.d0 != height2) {
                    s1Var.b0 = new LinearGradient(0.0f, 0.0f, 0.0f, height2, 0, -16777216, Shader.TileMode.CLAMP);
                    s1Var.d0 = height2;
                }
                canvas2.save();
                canvas2.translate(0.0f, frameLayout.getTop());
                paint2.setShader(s1Var.b0);
                paint2.setXfermode(porterDuffXfermode2);
                paint2.setAlpha((int) (alpha2 * 255.0f));
                canvas2.drawRect(frameLayout.getLeft(), 0.0f, frameLayout.getRight(), height2, paint2);
                canvas2.restore();
            }
            if (i >= 0) {
                canvas2.restoreToCount(i);
            }
            if (f6 > 0.0f) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, s1Var.getWidth(), s1Var.getHeight(), (int) (f * 255.0f), 31);
                canvas2.translate(l1Var.getLeft() + view.getLeft(), l1Var.getTop() + view.getTop());
                l1Var.draw(canvas2);
                canvas2.restore();
            }
            s1Var.N.draw(canvas2);
        } catch (Throwable th2) {
            th = th2;
            r1 = color;
            j6c.N1.setColor(r1);
            throw th;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.I.e(true);
        this.x = null;
        cm.r(this.g0);
        invalidate();
    }

    public final void f(String str, String str2, boolean z) {
        String str3;
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.b)) {
            return;
        }
        try {
            str3 = cm.U.matcher(str).replaceAll("\u200c");
        } catch (Throwable unused) {
            str3 = str;
        }
        try {
            this.b = str3;
        } catch (Throwable unused2) {
            this.b = str;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b);
        this.e = spannableStringBuilder;
        this.f = null;
        ug7.e(false, spannableStringBuilder, false, false, !z);
        m14.l(this.e, j6c.N1.getFontMetricsInt(), false);
        int i = this.j0;
        if (i <= 0) {
            i = cm.q.x - cm.M(36.0f);
            this.j0 = i;
        }
        a(i, true);
        i();
        TextView textView = this.h;
        int visibility = textView.getVisibility();
        if (TextUtils.isEmpty(str2)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str2);
            textView.setVisibility(0);
        }
        if (visibility != textView.getVisibility()) {
            a(this.j0, true);
        }
        requestLayout();
    }

    public final int g() {
        StaticLayout staticLayout = this.a;
        int M = cm.M(16.0f) + (staticLayout != null ? staticLayout.getHeight() : cm.M(20.0f));
        return this.h.getVisibility() == 0 ? cm.M(23.0f) + M : M;
    }

    public final void h() {
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.i0 = null;
        }
        float f = this.h0;
        g();
        Typeface typeface = cm.a;
        this.i0 = ValueAnimator.ofFloat(0.0f, 1.0f);
        float abs = Math.abs(f - 1.0f) * 1250.0f * 2.0f;
        r1 r1Var = new r1();
        r1Var.a = 0.0f;
        r1Var.b = 0.0f;
        this.i0.addUpdateListener(new k1(this, new AtomicReference(Float.valueOf(f)), f, 1.0f, r1Var));
        this.i0.addListener(new g0(this, (byte) 1));
        this.i0.setDuration((long) abs);
        this.i0.start();
    }

    public final int i() {
        int g = g();
        float min = Math.min(m0 + (this.h.getVisibility() == 0 ? cm.M(20.0f) : 0), g());
        if (this.k0) {
            g = (int) cm.U1(min, g, this.h0);
        }
        setHeight(g);
        return g;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.a != null) {
            SpannableStringBuilder spannableStringBuilder = this.f;
            byte b = 0;
            if (spannableStringBuilder == null) {
                SpannableStringBuilder spannableStringBuilder2 = this.e;
                if (spannableStringBuilder2 == null) {
                    spannableStringBuilder = null;
                } else {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ClickableSpan.class);
                    if (clickableSpanArr == null || clickableSpanArr.length == 0) {
                        spannableStringBuilder = this.e;
                        this.f = spannableStringBuilder;
                    } else {
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(this.e);
                        for (ClickableSpan clickableSpan : clickableSpanArr) {
                            int spanStart = spannableStringBuilder3.getSpanStart(clickableSpan);
                            int spanEnd = spannableStringBuilder3.getSpanEnd(clickableSpan);
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                spannableStringBuilder3.removeSpan(clickableSpan);
                                spannableStringBuilder3.setSpan(new q1(this, clickableSpan, b), spanStart, spanEnd, 33);
                            }
                        }
                        this.f = spannableStringBuilder3;
                        spannableStringBuilder = spannableStringBuilder3;
                    }
                }
            }
            CharSequence text = this.h.getText();
            accessibilityNodeInfo.setClassName("android.widget.TextView");
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(spannableStringBuilder);
            } else {
                accessibilityNodeInfo.setText(TextUtils.concat(text, ": ", spannableStringBuilder));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a(View.MeasureSpec.getSize(i) - cm.M(36.0f), false);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i(), TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if (r6 <= r1.getBottom()) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d0, code lost:
    
        if (r10 != null) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x010a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s1 s1Var;
        ni6 b;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        l1 l1Var = this.n;
        if (l1Var.getVisibility() == 0) {
            FrameLayout frameLayout = this.r;
            if (x >= frameLayout.getLeft()) {
                if (x <= frameLayout.getRight()) {
                    if (y >= frameLayout.getTop()) {
                    }
                }
            }
        }
        if (this.a != null || this.Q != null) {
            if (motionEvent.getAction() == 0 || (this.x != null && motionEvent.getAction() == 1)) {
                if (motionEvent.getAction() == 0) {
                    e();
                    if ((x < l1Var.getLeft() || x > l1Var.getRight() || y < l1Var.getTop() || y > l1Var.getBottom()) && (getMeasuredWidth() <= 0 || x <= getMeasuredWidth() - cm.M(18.0f))) {
                        StaticLayout staticLayout = this.P;
                        if (staticLayout == null || this.h0 >= 1.0f || !this.k0) {
                            s1Var = this;
                        } else {
                            s1Var = this;
                            b = s1Var.b(staticLayout, this.c, this.d, x, y);
                            if (b == null) {
                                if (s1Var.Q != null) {
                                    int i = 0;
                                    while (true) {
                                        StaticLayout[] staticLayoutArr = s1Var.Q;
                                        if (i >= staticLayoutArr.length) {
                                            break;
                                        }
                                        StaticLayout staticLayout2 = staticLayoutArr[i];
                                        Point point = s1Var.S[i];
                                        ni6 b2 = s1Var.b(staticLayout2, point.x, point.y, x, y);
                                        if (b2 != null) {
                                            b = b2;
                                            break;
                                        }
                                        i++;
                                    }
                                }
                            }
                            if (b != null) {
                                s1Var.H = s1Var.a;
                                s1Var.x = b;
                                s1Var.I.a(b, null);
                                cm.g3(s1Var.g0, ViewConfiguration.getLongPressTimeout());
                                return true;
                            }
                            if (!super.onTouchEvent(motionEvent)) {
                                return true;
                            }
                        }
                        b = s1Var.b(s1Var.a, s1Var.c, s1Var.d, x, y);
                    } else {
                        s1Var = this;
                    }
                    b = null;
                    if (b != null) {
                    }
                    if (!super.onTouchEvent(motionEvent)) {
                    }
                } else {
                    s1Var = this;
                    ni6 ni6Var = s1Var.x;
                    if (ni6Var != null) {
                        try {
                            s1Var.d((ClickableSpan) ni6Var.i, s1Var.a, s1Var.y);
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        s1Var.e();
                        return true;
                    }
                    if (!super.onTouchEvent(motionEvent)) {
                    }
                }
                return false;
            }
            if (motionEvent.getAction() == 3) {
                e();
            }
        }
        s1Var = this;
        if (!super.onTouchEvent(motionEvent)) {
            return false;
        }
    }

    public void setMoreButtonDisabled(boolean z) {
        this.U = z;
    }

    @Override // c6c
    public final void updateColors() {
        TextPaint textPaint = j6c.N1;
        int i = j6c.Rc;
        e79 e79Var = this.M;
        int u0 = j6c.u0(i, e79Var);
        RectF rectF = ProfileActivity.v7;
        textPaint.linkColor = u0;
        try {
            int u02 = j6c.u0(j6c.c6, e79Var);
            w2a w2aVar = this.O;
            if (w2aVar != null && u02 != this.V) {
                this.V = u02;
                j6c.F1(w2aVar, u02, true);
            }
            this.W.setColor(j6c.u0(j6c.X5, e79Var));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
