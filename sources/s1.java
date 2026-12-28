// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class s1 extends FrameLayout implements tie {
    public static final int g0 = nm.M(76.0f);
    public static final int h0 = -2146483649;
    public StaticLayout H;
    public final hd6 I;
    public p1 J;
    public qh6 K;
    public final e L;
    public final wie M;
    public final FrameLayout N;
    public final wu9 O;
    public StaticLayout P;
    public StaticLayout[] Q;
    public int R;
    public Point[] S;
    public boolean T;
    public boolean U;
    public int V;
    public final Paint W;
    public StaticLayout a;
    public final float a0;
    public String b;
    public final o1 b0;
    public int c;
    public float c0;
    public int d;
    public ValueAnimator d0;
    public SpannableStringBuilder e;
    public int e0;
    public SpannableStringBuilder f;
    public boolean f0;
    public final TextView h;
    public final l1 n;
    public final FrameLayout r;
    public final FrameLayout s;
    public final Drawable w;
    public ld6 x;
    public float y;

    public s1(Context context, e eVar, wie wieVar) {
        super(context);
        new ad6(true);
        this.Q = null;
        this.R = -1;
        byte b = 0;
        this.T = false;
        Paint paint = new Paint();
        this.W = paint;
        this.a0 = nm.M(3.0f);
        this.b0 = new o1(this, b);
        this.c0 = 0.0f;
        this.e0 = 0;
        this.f0 = false;
        this.M = wieVar;
        this.L = eVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        frameLayout.setImportantForAccessibility(2);
        this.I = new hd6(frameLayout);
        this.O = aje.W(aje.u0(aje.c6, wieVar), 0, 0);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setVisibility(8);
        cke.X(textView, aje.t6, wieVar);
        vs8.x(textView, 1, 13.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity(ki6.a0 ? 5 : 3);
        textView.setImportantForAccessibility(2);
        textView.setFocusable(false);
        frameLayout.addView(textView, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 80, 18.0f, 0.0f, 18.0f, 10.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        Drawable e = h50.e(context, R.drawable.gradient_bottom);
        int i = aje.X5;
        cke.x(this, e, i, wieVar, PorterDuff.Mode.SRC_ATOP);
        frameLayout2.setBackground(e);
        addView(frameLayout2, nqh.d(-1, 12.0f, 87, 16.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, nqh.e(-1, -1, 55));
        l1 l1Var = new l1(context);
        l1Var.a = false;
        this.n = l1Var;
        cke.X(l1Var, aje.h6, wieVar);
        l1Var.setTextSize(1, 16.0f);
        l1Var.setLines(1);
        l1Var.setMaxLines(1);
        l1Var.setSingleLine(true);
        l1Var.setText(ki6.M0(2131751384, null));
        l1Var.setOnClickListener(new j1(this, b));
        l1Var.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r = frameLayout3;
        Drawable e2 = h50.e(context, R.drawable.gradient_left);
        this.w = e2;
        cke.x(this, e2, i, wieVar, PorterDuff.Mode.MULTIPLY);
        frameLayout3.setBackground(e2);
        frameLayout3.setPadding(nm.M(4.0f) + frameLayout3.getPaddingLeft(), nm.M(1.0f), 0, nm.M(3.0f));
        frameLayout3.addView(l1Var, nqh.c(-2.0f, -2));
        addView(frameLayout3, nqh.d(-2, -2.0f, 85, 18.0f - (frameLayout3.getPaddingLeft() / nm.p), 0.0f, 18.0f - (frameLayout3.getPaddingRight() / nm.p), 6.0f));
        paint.setColor(aje.u0(i, wieVar));
        setWillNotDraw(false);
    }

    public static StaticLayout c(int i, CharSequence charSequence) {
        Layout.Alignment alignment;
        if (Build.VERSION.SDK_INT < 24) {
            return new StaticLayout(charSequence, aje.N1, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), aje.N1, Math.max(1, i)).setBreakStrategy(0).setHyphenationFrequency(0);
        if (ki6.a0) {
            alignment = t8b.a();
        } else {
            Layout.Alignment[] alignmentArr = t8b.a;
            alignment = alignmentArr.length >= 5 ? alignmentArr[3] : Layout.Alignment.ALIGN_NORMAL;
        }
        return hyphenationFrequency.setAlignment(alignment).build();
    }

    private void setHeight(int i) {
        wf9 wf9Var = (wf9) getLayoutParams();
        if (wf9Var == null) {
            if (getMinimumHeight() == 0) {
                getHeight();
            } else {
                getMinimumHeight();
            }
            wf9Var = new wf9(-1, i);
        } else {
            r1 = ((ViewGroup.MarginLayoutParams) wf9Var).height != i;
            ((ViewGroup.MarginLayoutParams) wf9Var).height = i;
        }
        if (r1) {
            setLayoutParams(wf9Var);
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
            this.f0 = false;
        }
        SpannableStringBuilder spannableStringBuilder = this.e;
        FrameLayout frameLayout = this.N;
        l1 l1Var = this.n;
        if (spannableStringBuilder != null && (i != this.e0 || z)) {
            StaticLayout c = c(i, spannableStringBuilder);
            this.a = c;
            this.f0 = c.getLineCount() >= 4;
            int lineCount = this.a.getLineCount();
            FrameLayout frameLayout2 = this.r;
            if (lineCount >= 3 && this.f0) {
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
                float f = this.a0;
                float f2 = lineRight + (z2 ? f : 0.0f);
                this.R = -1;
                if (frameLayout2.getMeasuredWidth() <= 0) {
                    int i3 = h0;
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
                    this.f0 = false;
                }
            }
            if (!this.f0) {
                this.P = null;
                this.Q = null;
            }
            this.e0 = i;
            frameLayout.setMinimumHeight(g());
            if (this.f0 && this.P != null) {
                int min = Math.min(g0 + (this.h.getVisibility() == 0 ? nm.M(20.0f) : 0), g()) - nm.M(8.0f);
                StaticLayout staticLayout = this.P;
                setShowMoreMarginBottom((((min - staticLayout.getLineBottom(staticLayout.getLineCount() - 1)) - frameLayout2.getPaddingBottom()) - l1Var.getPaddingBottom()) - (l1Var.getLayout() == null ? 0 : l1Var.getLayout().getHeight() - l1Var.getLayout().getLineBottom(l1Var.getLineCount() - 1)));
            }
        }
        l1Var.setVisibility(this.f0 ? 0 : 8);
        if (!this.f0 && frameLayout.getBackground() == null) {
            frameLayout.setBackground(this.O);
        }
        if (!this.f0 || this.c0 >= 1.0f || frameLayout.getBackground() == null) {
            return;
        }
        frameLayout.setBackground(null);
    }

    public final ld6 b(StaticLayout staticLayout, int i, int i2, int i3, int i4) {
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
            if (clickableSpanArr.length == 0 || nm.E1()) {
                return null;
            }
            ld6 ld6Var = new ld6(clickableSpanArr[0], this.M, i3, i4, 0);
            int u0 = aje.u0(aje.we, this.M);
            RectF rectF = ProfileActivity.o7;
            ld6Var.d(u0);
            int spanStart = spannable.getSpanStart(clickableSpanArr[0]);
            int spanEnd = spannable.getSpanEnd(clickableSpanArr[0]);
            ad6 b = ld6Var.b();
            float f2 = i2;
            this.y = f2;
            b.d(staticLayout, spanStart, f2);
            staticLayout.getSelectionPath(spanStart, spanEnd, b);
            return ld6Var;
        } catch (Exception e) {
            tg4.g(e, true);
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
        if (!(clickableSpan instanceof h3f)) {
            if (!(clickableSpan instanceof URLSpan)) {
                clickableSpan.onClick(this);
                return;
            }
            String url = ((URLSpan) clickableSpan).getURL();
            if (!nm.I3(url)) {
                e21.s(getContext(), Uri.parse(url), true, true, this.J);
                return;
            } else {
                qk.o0(this.L, url, true, true, true, false, this.J, null, null);
                return;
            }
        }
        String url2 = ((h3f) clickableSpan).getURL();
        if (url2.startsWith("@") || url2.startsWith("#") || url2.startsWith("$") || url2.startsWith("/")) {
            p1 p1Var3 = this.J;
            ProfileActivity profileActivity = ((c09) this).i0.e;
            RectF rectF = ProfileActivity.o7;
            profileActivity.C3(url2, p1Var3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float alpha;
        float alpha2;
        StaticLayout staticLayout;
        float f4;
        float pow;
        int i;
        float f5;
        float f6;
        StaticLayout staticLayout2;
        int i2;
        super.draw(canvas);
        float pow2 = ((View) getParent()) == null ? 1.0f : (float) Math.pow(r0.getAlpha(), 2.0d);
        canvas.save();
        canvas.clipRect(nm.M(10.0f), nm.M(8.0f), getWidth() - nm.M(18.0f), getHeight());
        int M = nm.M(18.0f);
        this.c = M;
        float f7 = 0.0f;
        canvas.translate(M, 0.0f);
        hd6 hd6Var = this.I;
        if (hd6Var != null && hd6Var.g(canvas)) {
            invalidate();
        }
        int M2 = nm.M(8.0f);
        this.d = M2;
        canvas.translate(0.0f, M2);
        float f8 = 255.0f;
        try {
            TextPaint textPaint = aje.N1;
            int u0 = aje.u0(aje.Rc, this.M);
            RectF rectF = ProfileActivity.o7;
            textPaint.linkColor = u0;
            staticLayout = this.P;
        } catch (Exception e) {
            e = e;
            f = pow2;
        }
        try {
            if (staticLayout == null || !this.f0) {
                f = pow2;
                f3 = 0.0f;
                f2 = 255.0f;
                StaticLayout staticLayout3 = this.a;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            } else {
                staticLayout.draw(canvas);
                int lineCount = this.P.getLineCount() - 1;
                float lineTop = this.P.getLineTop(lineCount) + this.P.getTopPadding();
                float lineRight = this.P.getLineRight(lineCount);
                boolean z = this.T;
                float f9 = this.a0;
                float f10 = lineRight + (z ? f9 : 0.0f);
                float lineBottom = (this.P.getLineBottom(lineCount) - this.P.getLineTop(lineCount)) - this.P.getBottomPadding();
                float pow3 = 1.0f - ((float) Math.pow(this.c0, 0.25d));
                if (pow3 < 0.5d) {
                    pow = emb.C(pow3, 4.0f, pow3, pow3);
                    f4 = 1.0f;
                    f = pow2;
                } else {
                    f4 = 1.0f;
                    f = pow2;
                    try {
                        pow = 1.0f - (((float) Math.pow((pow3 * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
                    } catch (Exception e2) {
                        e = e2;
                        f3 = f7;
                        f2 = f8;
                        tg4.g(e, true);
                        canvas.restore();
                        FrameLayout frameLayout = this.r;
                        alpha = frameLayout.getAlpha();
                        if (alpha > f3) {
                        }
                        FrameLayout frameLayout2 = this.s;
                        alpha2 = frameLayout2.getAlpha();
                        if (alpha2 > f3) {
                        }
                        this.N.draw(canvas);
                    }
                }
                float f11 = pow;
                if (this.Q != null) {
                    float f12 = f10;
                    int i3 = 0;
                    while (true) {
                        StaticLayout[] staticLayoutArr = this.Q;
                        if (i3 >= staticLayoutArr.length) {
                            break;
                        }
                        StaticLayout staticLayout4 = staticLayoutArr[i3];
                        if (staticLayout4 != null) {
                            int save = canvas.save();
                            Point point = this.S[i3];
                            if (point != null) {
                                point.set((int) ((f12 * f11) + this.c), (int) (((f4 - f11) * lineBottom) + this.d + lineTop));
                            }
                            int i4 = this.R;
                            if (i4 == -1 || i4 > i3) {
                                i = i3;
                                f5 = f7;
                                f6 = f8;
                                staticLayout2 = staticLayout4;
                                i2 = save;
                                canvas.translate(f12 * f11, ((f4 - f11) * lineBottom) + lineTop);
                            } else {
                                canvas.translate(f7, lineTop + lineBottom);
                                float width = staticLayout4.getWidth();
                                float height = staticLayout4.getHeight();
                                int i5 = (int) (this.c0 * f8);
                                i = i3;
                                f5 = f7;
                                staticLayout2 = staticLayout4;
                                f6 = f8;
                                i2 = save;
                                canvas.saveLayerAlpha(0.0f, 0.0f, width, height, i5, 31);
                            }
                            staticLayout2.draw(canvas);
                            canvas.restoreToCount(i2);
                            lineBottom += (staticLayout2.getLineBottom(0) + staticLayout2.getTopPadding()) - 1;
                            f12 = staticLayout2.getLineRight(0) + f9 + f12;
                        } else {
                            i = i3;
                            f5 = f7;
                            f6 = f8;
                        }
                        i3 = i + 1;
                        f7 = f5;
                        f8 = f6;
                    }
                }
                f3 = f7;
                f2 = f8;
            }
        } catch (Exception e3) {
            e = e3;
            tg4.g(e, true);
            canvas.restore();
            FrameLayout frameLayout3 = this.r;
            alpha = frameLayout3.getAlpha();
            if (alpha > f3) {
            }
            FrameLayout frameLayout22 = this.s;
            alpha2 = frameLayout22.getAlpha();
            if (alpha2 > f3) {
            }
            this.N.draw(canvas);
        }
        canvas.restore();
        FrameLayout frameLayout32 = this.r;
        alpha = frameLayout32.getAlpha();
        if (alpha > f3) {
            canvas.save();
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * f2), 31);
            this.w.setAlpha((int) (f * f2));
            canvas.translate(frameLayout32.getLeft(), frameLayout32.getTop());
            frameLayout32.draw(canvas);
            canvas.restore();
        }
        FrameLayout frameLayout222 = this.s;
        alpha2 = frameLayout222.getAlpha();
        if (alpha2 > f3) {
            canvas.save();
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha2 * f2), 31);
            canvas.translate(frameLayout222.getLeft(), frameLayout222.getTop());
            frameLayout222.draw(canvas);
            canvas.restore();
        }
        this.N.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.I.e(true);
        this.x = null;
        nm.r(this.b0);
        invalidate();
    }

    public final void f(String str, String str2, boolean z) {
        String str3;
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.b)) {
            return;
        }
        try {
            str3 = nm.U.matcher(str).replaceAll("\u200c");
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
        xa7.e(false, spannableStringBuilder, false, false, !z);
        nz3.l(this.e, aje.N1.getFontMetricsInt(), false);
        int i = this.e0;
        if (i <= 0) {
            i = nm.q.x - nm.M(36.0f);
            this.e0 = i;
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
            a(this.e0, true);
        }
        requestLayout();
    }

    public final int g() {
        StaticLayout staticLayout = this.a;
        int M = nm.M(16.0f) + (staticLayout != null ? staticLayout.getHeight() : nm.M(20.0f));
        return this.h.getVisibility() == 0 ? nm.M(23.0f) + M : M;
    }

    public final void h() {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d0 = null;
        }
        float f = this.c0;
        g();
        Typeface typeface = nm.a;
        this.d0 = ValueAnimator.ofFloat(0.0f, 1.0f);
        float abs = Math.abs(f - 1.0f) * 1250.0f * 2.0f;
        r1 r1Var = new r1();
        r1Var.a = 0.0f;
        r1Var.b = 0.0f;
        this.d0.addUpdateListener(new k1(this, new AtomicReference(Float.valueOf(f)), f, 1.0f, r1Var));
        this.d0.addListener(new g0(this, (byte) 1));
        this.d0.setDuration((long) abs);
        this.d0.start();
    }

    public final int i() {
        int g = g();
        float min = Math.min(g0 + (this.h.getVisibility() == 0 ? nm.M(20.0f) : 0), g());
        if (this.f0) {
            g = (int) nm.V1(min, g, this.c0);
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
        a(View.MeasureSpec.getSize(i) - nm.M(36.0f), false);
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
        ld6 b;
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
                    if ((x < l1Var.getLeft() || x > l1Var.getRight() || y < l1Var.getTop() || y > l1Var.getBottom()) && (getMeasuredWidth() <= 0 || x <= getMeasuredWidth() - nm.M(18.0f))) {
                        StaticLayout staticLayout = this.P;
                        if (staticLayout == null || this.c0 >= 1.0f || !this.f0) {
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
                                        ld6 b2 = s1Var.b(staticLayout2, point.x, point.y, x, y);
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
                                nm.i3(s1Var.b0, ViewConfiguration.getLongPressTimeout());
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
                    ld6 ld6Var = s1Var.x;
                    if (ld6Var != null) {
                        try {
                            s1Var.d((ClickableSpan) ld6Var.i, s1Var.a, s1Var.y);
                        } catch (Exception e) {
                            tg4.g(e, true);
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

    @Override // tie
    public final void updateColors() {
        TextPaint textPaint = aje.N1;
        int i = aje.Rc;
        wie wieVar = this.M;
        int u0 = aje.u0(i, wieVar);
        RectF rectF = ProfileActivity.o7;
        textPaint.linkColor = u0;
        try {
            int u02 = aje.u0(aje.c6, wieVar);
            wu9 wu9Var = this.O;
            if (wu9Var != null && u02 != this.V) {
                this.V = u02;
                aje.G1(wu9Var, u02, true);
            }
            this.W.setColor(aje.u0(aje.X5, wieVar));
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
