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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class t1 extends FrameLayout implements vxb {
    public static final PorterDuffXfermode i0 = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    public static final int j0 = bm.M(76.0f);
    public static final int k0 = -2146483649;
    public StaticLayout E;
    public final cd6 F;
    public q1 G;
    public nh6 H;
    public final e I;
    public final k09 J;
    public final FrameLayout K;
    public final wv9 L;
    public StaticLayout M;
    public StaticLayout[] N;
    public int O;
    public Point[] P;
    public boolean Q;
    public boolean R;
    public int S;
    public final Paint T;
    public final Paint U;
    public LinearGradient V;
    public LinearGradient W;
    public StaticLayout a;
    public int a0;
    public String b;
    public int b0;
    public int c;
    public final float c0;
    public int d;
    public final p1 d0;
    public SpannableStringBuilder e;
    public float e0;
    public SpannableStringBuilder f;
    public ValueAnimator f0;
    public int g0;
    public final TextView h;
    public boolean h0;
    public final m1 n;
    public final FrameLayout r;
    public final FrameLayout s;
    public final Drawable w;
    public gd6 x;
    public float y;

    public t1(Context context, e eVar, k09 k09Var) {
        super(context);
        new vc6(true);
        this.N = null;
        this.O = -1;
        byte b = 0;
        this.Q = false;
        Paint paint = new Paint();
        this.T = paint;
        this.U = new Paint();
        this.c0 = bm.M(3.0f);
        this.d0 = new p1(this, b);
        this.e0 = 0.0f;
        this.g0 = 0;
        this.h0 = false;
        this.J = k09Var;
        this.I = eVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        frameLayout.setImportantForAccessibility(2);
        this.F = new cd6(frameLayout);
        this.L = cyb.V(cyb.u0(cyb.c6, k09Var), 0, 0);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setVisibility(8);
        ezb.X(textView, cyb.t6, k09Var);
        ct8.x(textView, 1, 13.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity(hi6.a0 ? 5 : 3);
        textView.setImportantForAccessibility(2);
        textView.setFocusable(false);
        frameLayout.addView(textView, h3f.d(-2, -2.0f, (hi6.a0 ? 5 : 3) | 80, 18.0f, 0.0f, 18.0f, 10.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        Drawable e = o40.e(context, R.drawable.gradient_bottom);
        int i = cyb.X5;
        ezb.x(this, e, i, k09Var, PorterDuff.Mode.SRC_ATOP);
        frameLayout2.setBackground(e);
        addView(frameLayout2, h3f.d(-1, 12.0f, 87, 16.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, h3f.e(-1, -1, 55));
        m1 m1Var = new m1(context);
        m1Var.a = false;
        this.n = m1Var;
        ezb.X(m1Var, cyb.h6, k09Var);
        m1Var.setTextSize(1, 16.0f);
        m1Var.setLines(1);
        m1Var.setMaxLines(1);
        m1Var.setSingleLine(true);
        m1Var.setText(hi6.M0(2131751420, null));
        m1Var.setOnClickListener(new k1(this, b));
        m1Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r = frameLayout3;
        Drawable e2 = o40.e(context, R.drawable.gradient_left);
        this.w = e2;
        ezb.x(this, e2, i, k09Var, PorterDuff.Mode.MULTIPLY);
        frameLayout3.setBackground(e2);
        frameLayout3.setPadding(bm.M(4.0f) + frameLayout3.getPaddingLeft(), bm.M(1.0f), 0, bm.M(3.0f));
        frameLayout3.addView(m1Var, h3f.c(-2.0f, -2));
        addView(frameLayout3, h3f.d(-2, -2.0f, 85, 18.0f - (frameLayout3.getPaddingLeft() / bm.p), 0.0f, 18.0f - (frameLayout3.getPaddingRight() / bm.p), 6.0f));
        paint.setColor(cyb.u0(i, k09Var));
        setWillNotDraw(false);
    }

    public static StaticLayout c(int i, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT < 24) {
            return new StaticLayout(charSequence, cyb.N1, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), cyb.N1, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0);
        if (hi6.a0) {
            alignment = kab.a();
        } else {
            Layout.Alignment[] alignmentArr = kab.a;
            alignment = alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL;
        }
        return hyphenationFrequency.setAlignment(alignment).build();
    }

    private void setHeight(int i) {
        qg9 qg9Var = (qg9) getLayoutParams();
        if (qg9Var == null) {
            if (getMinimumHeight() == 0) {
                getHeight();
            } else {
                getMinimumHeight();
            }
            qg9Var = new qg9(-1, i);
        } else {
            r1 = ((ViewGroup.MarginLayoutParams) qg9Var).height != i;
            ((ViewGroup.MarginLayoutParams) qg9Var).height = i;
        }
        if (r1) {
            setLayoutParams(qg9Var);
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
        if (this.R) {
            this.h0 = false;
        }
        SpannableStringBuilder spannableStringBuilder = this.e;
        FrameLayout frameLayout = this.K;
        m1 m1Var = this.n;
        if (spannableStringBuilder != null && (i != this.g0 || z)) {
            StaticLayout c = c(i, spannableStringBuilder);
            this.a = c;
            this.h0 = c.getLineCount() >= 4;
            int lineCount = this.a.getLineCount();
            FrameLayout frameLayout2 = this.r;
            if (lineCount >= 3 && this.h0) {
                int max = Math.max(this.a.getLineStart(2), this.a.getLineEnd(2));
                if (this.e.charAt(max - 1) == '\n') {
                    max--;
                }
                int i2 = max - 1;
                this.Q = (this.e.charAt(i2) == ' ' || this.e.charAt(i2) == '\n') ? false : true;
                this.M = c(i, this.e.subSequence(0, max));
                this.N = new StaticLayout[this.a.getLineCount() - 3];
                this.P = new Point[this.a.getLineCount() - 3];
                float lineRight = this.M.getLineRight(this.M.getLineCount() - 1);
                boolean z2 = this.Q;
                float f = this.c0;
                float f2 = lineRight + (z2 ? f : 0.0f);
                this.O = -1;
                if (frameLayout2.getMeasuredWidth() <= 0) {
                    int i3 = k0;
                    frameLayout2.measure(i3, i3);
                }
                for (int i4 = 3; i4 < this.a.getLineCount(); i4++) {
                    int lineStart = this.a.getLineStart(i4);
                    int lineEnd = this.a.getLineEnd(i4);
                    StaticLayout c2 = c(i, this.e.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd)));
                    int i5 = i4 - 3;
                    this.N[i5] = c2;
                    this.P[i5] = new Point();
                    if (this.O == -1) {
                        if (f2 > frameLayout2.getPaddingLeft() + (i - frameLayout2.getMeasuredWidth())) {
                            this.O = i5;
                        }
                    }
                    f2 += c2.getLineRight(0) + f;
                }
                if (f2 < frameLayout2.getPaddingLeft() + (i - frameLayout2.getMeasuredWidth())) {
                    this.h0 = false;
                }
            }
            if (!this.h0) {
                this.M = null;
                this.N = null;
            }
            this.g0 = i;
            frameLayout.setMinimumHeight(g());
            if (this.h0 && this.M != null) {
                int min = Math.min(j0 + (this.h.getVisibility() == 0 ? bm.M(20.0f) : 0), g()) - bm.M(8.0f);
                StaticLayout staticLayout = this.M;
                setShowMoreMarginBottom((((min - staticLayout.getLineBottom(staticLayout.getLineCount() - 1)) - frameLayout2.getPaddingBottom()) - m1Var.getPaddingBottom()) - (m1Var.getLayout() == null ? 0 : m1Var.getLayout().getHeight() - m1Var.getLayout().getLineBottom(m1Var.getLineCount() - 1)));
            }
        }
        m1Var.setVisibility(this.h0 ? 0 : 8);
        if (!this.h0 && frameLayout.getBackground() == null) {
            frameLayout.setBackground(this.L);
        }
        if (!this.h0 || this.e0 >= 1.0f || frameLayout.getBackground() == null) {
            return;
        }
        frameLayout.setBackground(null);
    }

    public final gd6 b(StaticLayout staticLayout, int i, int i2, int i3, int i4) {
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
            if (clickableSpanArr.length == 0 || bm.D1()) {
                return null;
            }
            gd6 gd6Var = new gd6(clickableSpanArr[0], this.J, i3, i4, 0);
            int u0 = cyb.u0(cyb.we, this.J);
            RectF rectF = ProfileActivity.s7;
            gd6Var.d(u0);
            int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
            int spanEnd = spannable.getSpanEnd(clickableSpanArr[0]);
            vc6 b = gd6Var.b();
            float f2 = i2;
            this.y = f2;
            b.d(staticLayout, spanStart, f2);
            staticLayout.getSelectionPath(spanStart, spanEnd, b);
            return gd6Var;
        } catch (Exception e) {
            bg4.g(e, true);
            return null;
        }
    }

    public final void d(ClickableSpan clickableSpan, Layout layout, float f) {
        q1 q1Var = this.G;
        q1 q1Var2 = null;
        if (q1Var != null) {
            q1Var.a(false);
            this.G = null;
        }
        if (layout != null && clickableSpan != null) {
            q1Var2 = new q1(this, layout, clickableSpan, f);
        }
        this.G = q1Var2;
        if (!(clickableSpan instanceof kic)) {
            if (!(clickableSpan instanceof URLSpan)) {
                clickableSpan.onClick(this);
                return;
            }
            String url = ((URLSpan) clickableSpan).getURL();
            if (!bm.G3(url)) {
                v11.s(getContext(), Uri.parse(url), true, true, this.G);
                return;
            } else {
                dk.o0(this.I, url, true, true, true, false, this.G, null, null);
                return;
            }
        }
        String url2 = ((kic) clickableSpan).getURL();
        if (url2.startsWith("@") || url2.startsWith("#") || url2.startsWith("$") || url2.startsWith("/")) {
            q1 q1Var3 = this.G;
            ProfileActivity profileActivity = ((s09) this).l0.f;
            RectF rectF = ProfileActivity.s7;
            profileActivity.q3(url2, q1Var3);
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
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, t1] */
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
        boolean z2 = r1.h0;
        m1 m1Var = r1.n;
        t1 t1Var = null;
        ?? r12 = r1.r;
        ?? alpha = (z2 && m1Var.getVisibility() == 0) ? r12.getAlpha() * pow2 : 0;
        boolean z3 = r1.h0;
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
        k09 k09Var = r1.J;
        canvas2.save();
        canvas2.clipRect(bm.M(10.0f), bm.M(8.0f), r1.getWidth() - bm.M(18.0f), r1.getHeight());
        int M = bm.M(18.0f);
        r1.c = M;
        canvas2.translate(M, 0.0f);
        cd6 cd6Var = r1.F;
        if (cd6Var != null && cd6Var.g(canvas2)) {
            r1.invalidate();
        }
        int M2 = bm.M(8.0f);
        r1.d = M2;
        canvas2.translate(0.0f, M2);
        int color = cyb.N1.getColor();
        try {
            try {
                try {
                    TextPaint textPaint = cyb.N1;
                    int u0 = cyb.u0(cyb.Rc, k09Var);
                    RectF rectF = ProfileActivity.s7;
                    textPaint.linkColor = u0;
                    cyb.N1.setColor(cyb.u0(cyb.A6, k09Var));
                    StaticLayout staticLayout2 = r1.M;
                    try {
                        if (staticLayout2 == null || !r1.h0) {
                            t1Var = r1;
                            int i8 = color;
                            view = r12;
                            f = alpha == true ? 1 : 0;
                            int i9 = saveLayer;
                            StaticLayout staticLayout3 = t1Var.a;
                            i2 = i8;
                            i = i9;
                            if (staticLayout3 != null) {
                                staticLayout3.draw(canvas2);
                                i2 = i8;
                                i = i9;
                            }
                        } else {
                            staticLayout2.draw(canvas2);
                            int lineCount = r1.M.getLineCount() - 1;
                            float lineTop = r1.M.getLineTop(lineCount) + r1.M.getTopPadding();
                            float lineRight = r1.M.getLineRight(lineCount);
                            try {
                                boolean z4 = r1.Q;
                                float f7 = r1.c0;
                                float f8 = lineRight + (z4 ? f7 : 0.0f);
                                float lineBottom = (r1.M.getLineBottom(lineCount) - r1.M.getLineTop(lineCount)) - r1.M.getBottomPadding();
                                view = r12;
                                try {
                                    float pow3 = 1.0f - ((float) Math.pow(r1.e0, 0.25d));
                                    if (pow3 < 0.5d) {
                                        pow = j4c.B(pow3, 4.0f, pow3, pow3);
                                        f2 = lineTop;
                                    } else {
                                        double d = (pow3 * (-2.0f)) + 2.0f;
                                        f2 = lineTop;
                                        pow = 1.0f - (((float) Math.pow(d, 3.0d)) / 2.0f);
                                    }
                                    t1Var = this;
                                } catch (Exception e) {
                                    e = e;
                                    t1Var = this;
                                }
                                try {
                                    if (t1Var.N != null) {
                                        float f9 = lineBottom;
                                        float f10 = f8;
                                        int i10 = 0;
                                        alpha = alpha;
                                        while (true) {
                                            StaticLayout[] staticLayoutArr = t1Var.N;
                                            if (i10 >= staticLayoutArr.length) {
                                                break;
                                            }
                                            StaticLayout staticLayout4 = staticLayoutArr[i10];
                                            if (staticLayout4 != null) {
                                                int save = canvas2.save();
                                                Point point = t1Var.P[i10];
                                                if (point != null) {
                                                    f3 = f2;
                                                    point.set((int) ((f10 * pow) + t1Var.c), (int) (((1.0f - pow) * f9) + t1Var.d + f3));
                                                } else {
                                                    f3 = f2;
                                                }
                                                int i11 = t1Var.O;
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
                                                    int i12 = (int) (t1Var.e0 * 255.0f);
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
                                    bg4.g(e, alpha);
                                    i2 = r1;
                                    i = r12;
                                    cyb.N1.setColor(i2);
                                    canvas2.restore();
                                    PorterDuffXfermode porterDuffXfermode = i0;
                                    Paint paint = t1Var.U;
                                    if (f6 > 0.0f) {
                                    }
                                    if (alpha2 > 0.0f) {
                                    }
                                    if (i >= 0) {
                                    }
                                    if (f6 > 0.0f) {
                                    }
                                    t1Var.K.draw(canvas2);
                                }
                            } catch (Exception e3) {
                                e = e3;
                                t1Var = r1;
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
                    cyb.N1.setColor(r1);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                t1Var = r1;
                r1 = color;
                view = r12;
                f = alpha == true ? 1 : 0;
                r12 = saveLayer;
                alpha = 1;
            }
            cyb.N1.setColor(i2);
            canvas2.restore();
            PorterDuffXfermode porterDuffXfermode2 = i0;
            Paint paint2 = t1Var.U;
            if (f6 > 0.0f) {
                int left = view.getLeft();
                int paddingLeft = view.getPaddingLeft();
                if (t1Var.W == null || t1Var.b0 != paddingLeft) {
                    t1Var.W = new LinearGradient(0.0f, 0.0f, paddingLeft, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
                    t1Var.b0 = paddingLeft;
                }
                canvas2.save();
                canvas2.translate(left, 0.0f);
                paint2.setShader(t1Var.W);
                paint2.setXfermode(porterDuffXfermode2);
                paint2.setAlpha((int) (f * 255.0f));
                canvas2.drawRect(0.0f, view.getTop(), view.getWidth(), view.getBottom(), paint2);
                canvas2.restore();
            }
            if (alpha2 > 0.0f) {
                int height2 = frameLayout.getHeight();
                if (t1Var.V == null || t1Var.a0 != height2) {
                    t1Var.V = new LinearGradient(0.0f, 0.0f, 0.0f, height2, 0, -16777216, Shader.TileMode.CLAMP);
                    t1Var.a0 = height2;
                }
                canvas2.save();
                canvas2.translate(0.0f, frameLayout.getTop());
                paint2.setShader(t1Var.V);
                paint2.setXfermode(porterDuffXfermode2);
                paint2.setAlpha((int) (alpha2 * 255.0f));
                canvas2.drawRect(frameLayout.getLeft(), 0.0f, frameLayout.getRight(), height2, paint2);
                canvas2.restore();
            }
            if (i >= 0) {
                canvas2.restoreToCount(i);
            }
            if (f6 > 0.0f) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, t1Var.getWidth(), t1Var.getHeight(), (int) (f * 255.0f), 31);
                canvas2.translate(m1Var.getLeft() + view.getLeft(), m1Var.getTop() + view.getTop());
                m1Var.draw(canvas2);
                canvas2.restore();
            }
            t1Var.K.draw(canvas2);
        } catch (Throwable th2) {
            th = th2;
            r1 = color;
            cyb.N1.setColor(r1);
            throw th;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.F.e(true);
        this.x = null;
        bm.r(this.d0);
        invalidate();
    }

    public final void f(String str, String str2, boolean z) {
        String str3;
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.b)) {
            return;
        }
        try {
            str3 = bm.U.matcher(str).replaceAll("\u200c");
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
        ab7.e(false, spannableStringBuilder, false, false, !z);
        qy3.l(this.e, cyb.N1.getFontMetricsInt(), false);
        int i = this.g0;
        if (i <= 0) {
            i = bm.q.x - bm.M(36.0f);
            this.g0 = i;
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
            a(this.g0, true);
        }
        requestLayout();
    }

    public final int g() {
        StaticLayout staticLayout = this.a;
        int M = bm.M(16.0f) + (staticLayout != null ? staticLayout.getHeight() : bm.M(20.0f));
        return this.h.getVisibility() == 0 ? bm.M(23.0f) + M : M;
    }

    public final void h() {
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f0 = null;
        }
        float f = this.e0;
        g();
        Typeface typeface = bm.a;
        this.f0 = ValueAnimator.ofFloat(0.0f, 1.0f);
        float abs = Math.abs(f - 1.0f) * 1250.0f * 2.0f;
        s1 s1Var = new s1();
        s1Var.a = 0.0f;
        s1Var.b = 0.0f;
        this.f0.addUpdateListener(new l1(this, new AtomicReference(Float.valueOf(f)), f, 1.0f, s1Var));
        this.f0.addListener(new h0(this, (byte) 1));
        this.f0.setDuration((long) abs);
        this.f0.start();
    }

    public final int i() {
        int g = g();
        float min = Math.min(j0 + (this.h.getVisibility() == 0 ? bm.M(20.0f) : 0), g());
        if (this.h0) {
            g = (int) bm.U1(min, g, this.e0);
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
                                spannableStringBuilder3.setSpan(new r1(this, clickableSpan, b), spanStart, spanEnd, 33);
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
        a(View.MeasureSpec.getSize(i) - bm.M(36.0f), false);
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
        t1 t1Var;
        gd6 b;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        m1 m1Var = this.n;
        if (m1Var.getVisibility() == 0) {
            FrameLayout frameLayout = this.r;
            if (x >= frameLayout.getLeft()) {
                if (x <= frameLayout.getRight()) {
                    if (y >= frameLayout.getTop()) {
                    }
                }
            }
        }
        if (this.a != null || this.N != null) {
            if (motionEvent.getAction() == 0 || (this.x != null && motionEvent.getAction() == 1)) {
                if (motionEvent.getAction() == 0) {
                    e();
                    if ((x < m1Var.getLeft() || x > m1Var.getRight() || y < m1Var.getTop() || y > m1Var.getBottom()) && (getMeasuredWidth() <= 0 || x <= getMeasuredWidth() - bm.M(18.0f))) {
                        StaticLayout staticLayout = this.M;
                        if (staticLayout == null || this.e0 >= 1.0f || !this.h0) {
                            t1Var = this;
                        } else {
                            t1Var = this;
                            b = t1Var.b(staticLayout, this.c, this.d, x, y);
                            if (b == null) {
                                if (t1Var.N != null) {
                                    int i = 0;
                                    while (true) {
                                        StaticLayout[] staticLayoutArr = t1Var.N;
                                        if (i >= staticLayoutArr.length) {
                                            break;
                                        }
                                        StaticLayout staticLayout2 = staticLayoutArr[i];
                                        Point point = t1Var.P[i];
                                        gd6 b2 = t1Var.b(staticLayout2, point.x, point.y, x, y);
                                        if (b2 != null) {
                                            b = b2;
                                            break;
                                        }
                                        i++;
                                    }
                                }
                            }
                            if (b != null) {
                                t1Var.E = t1Var.a;
                                t1Var.x = b;
                                t1Var.F.a(b, null);
                                bm.g3(t1Var.d0, ViewConfiguration.getLongPressTimeout());
                                return true;
                            }
                            if (!super.onTouchEvent(motionEvent)) {
                                return true;
                            }
                        }
                        b = t1Var.b(t1Var.a, t1Var.c, t1Var.d, x, y);
                    } else {
                        t1Var = this;
                    }
                    b = null;
                    if (b != null) {
                    }
                    if (!super.onTouchEvent(motionEvent)) {
                    }
                } else {
                    t1Var = this;
                    gd6 gd6Var = t1Var.x;
                    if (gd6Var != null) {
                        try {
                            t1Var.d((ClickableSpan) gd6Var.i, t1Var.a, t1Var.y);
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        t1Var.e();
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
        t1Var = this;
        if (!super.onTouchEvent(motionEvent)) {
            return false;
        }
    }

    public void setMoreButtonDisabled(boolean z) {
        this.R = z;
    }

    @Override // vxb
    public final void updateColors() {
        TextPaint textPaint = cyb.N1;
        int i = cyb.Rc;
        k09 k09Var = this.J;
        int u0 = cyb.u0(i, k09Var);
        RectF rectF = ProfileActivity.s7;
        textPaint.linkColor = u0;
        try {
            int u02 = cyb.u0(cyb.c6, k09Var);
            wv9 wv9Var = this.L;
            if (wv9Var != null && u02 != this.S) {
                this.S = u02;
                cyb.F1(wv9Var, u02, true);
            }
            this.T.setColor(cyb.u0(cyb.X5, k09Var));
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
