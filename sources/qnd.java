// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qnd implements ig7 {
    public final float A;
    public final qx1 B;
    public final LinearGradient C;
    public final float D;
    public final pp E;
    public final eh7 F;
    public final NinePatchDrawable G;
    public final du1 H;
    public final wn I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final bqd O;
    public final PointF P;
    public final RectF Q;
    public final RectF R;
    private Path S;
    public float[] T;
    public final float U;
    public float a;
    public final Paint b;
    public final boolean c;
    public final ValueAnimator d;
    public final float e;
    public final float f;
    public final float g;
    public final int h;
    public final int i;
    public final float j;
    public final hh7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final vf2 s;
    public final pn9 t;
    public final jg7 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public qnd(vf2 vf2Var, qx1 qx1Var, pn9 pn9Var, jg7 jg7Var, bqd bqdVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        hg7 S1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new pp((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = bqdVar;
        if (vf2Var.getMessageObject().C2 == null || vf2Var.getMessageObject().C2.size() > 1 || vf2Var.getMessageObject().C2.isEmpty() || ((eh7) vf2Var.getMessageObject().C2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = vf2Var;
        this.t = pn9Var;
        this.u = jg7Var;
        this.B = qx1Var;
        du1 du1Var = qx1Var.e0;
        this.H = du1Var;
        if (du1Var == null || du1Var.getEditField() == null || du1Var.getEditField().getLayout() == null) {
            return;
        }
        du1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = vf2Var.getMessageObject();
        if (!vf2Var.getTransitionParams().w0) {
            vf2Var.draw(new Canvas());
        }
        vf2Var.setEnterTransitionInProgress(true);
        Editable editText = du1Var.getEditText();
        CharSequence charSequence = vf2Var.getMessageObject().v;
        this.n = false;
        this.o = du1Var.G6 != 0 && SystemClock.uptimeMillis() - du1Var.G6 < 1500;
        du1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = fqd.i2;
        Typeface typeface = an.a;
        if (vf2Var.getMessageObject().P1 != 0) {
            boolean z = vf2Var.getMessageObject().P1 == vf2Var.getMessageObject().Q1;
            switch (Math.max(vf2Var.getMessageObject().P1, vf2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = fqd.s2[0];
                        break;
                    } else {
                        textPaint = fqd.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = fqd.s2[1];
                        break;
                    } else {
                        textPaint = fqd.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = fqd.s2[2];
                        break;
                    } else {
                        textPaint = fqd.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = fqd.s2[3];
                        break;
                    } else {
                        textPaint = fqd.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = fqd.s2[4];
                        break;
                    } else {
                        textPaint = fqd.s2[5];
                        break;
                    }
                default:
                    textPaint = fqd.s2[5];
                    break;
            }
            if (textPaint != null) {
                textPaint.getTextSize();
            }
        }
        boolean z2 = (charSequence instanceof Spannable) && (spans = ((Spannable) charSequence).getSpans(0, charSequence.length(), Object.class)) != null && spans.length > 0;
        if (editText.length() != charSequence.length() || z2) {
            this.n = true;
            int[] iArr = new int[1];
            CharSequence O3 = an.O3(editText, iArr);
            if (iArr[0] > 0) {
                i = du1Var.getEditField().getLayout().getLineTop(du1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                du1Var.getEditField().getLayout().getLineBottom(du1Var.getEditField().getLayout().getLineForOffset(O3.length() + iArr[0]));
            } else {
                i = 0;
            }
            ao.cloneSpans(charSequence);
            charSequence = o24.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = du1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = du1Var.getEditField().getLayout().getLineCount();
        int width = (int) (du1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = ao.update(2, (View) null, this.I, staticLayout);
        tne.b(du1Var.getEditField(), qx1Var.q1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((an.M(10.0f) + f) - du1Var.getEditField().getScrollY()) + i;
        this.l = 0.0f;
        float f2 = Float.MAX_VALUE;
        for (int i4 = 0; i4 < this.q.getLineCount(); i4++) {
            float lineLeft = this.q.getLineLeft(i4);
            if (lineLeft < f2) {
                f2 = lineLeft;
            }
        }
        if (f2 != Float.MAX_VALUE) {
            this.l = f2;
        }
        this.q.getHeight();
        float M = an.M(4.0f) + f;
        this.j = M;
        if (this.H.g1()) {
            this.j = M - an.M(12.0f);
        }
        this.y = f + du1Var.getEditField().getMeasuredHeight();
        eh7 eh7Var = (eh7) vf2Var.getMessageObject().C2.get(0);
        this.F = eh7Var;
        StaticLayout staticLayout3 = eh7Var.e;
        int i5 = fqd.Qc;
        double h = fr2.h(fqd.u0(i5, this.O));
        int i6 = fqd.Fe;
        if (Math.abs(h - fr2.h(fqd.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = fqd.u0(i6, this.O);
        this.N = fqd.u0(i5, this.O);
        if (staticLayout3.getLineCount() == this.q.getLineCount()) {
            lineCount = staticLayout3.getLineCount();
            int i7 = 0;
            int i8 = 0;
            i2 = 0;
            while (true) {
                if (i7 < lineCount) {
                    StaticLayout staticLayout4 = this.q;
                    int i9 = i8;
                    if (staticLayout4.getLineRight(i7) != staticLayout4.getWidth() || staticLayout4.getLineLeft(i7) == 0.0f) {
                        i8 = i9 + 1;
                    } else {
                        i2++;
                        i8 = i9;
                    }
                    if (staticLayout3.getLineEnd(i7) != this.q.getLineEnd(i7)) {
                        this.n = true;
                    } else {
                        i7++;
                    }
                }
            }
            i3 = i8;
        } else {
            this.n = true;
            i2 = 0;
            i3 = 0;
        }
        if (!this.n && i2 > 0 && i3 > 0) {
            SpannableString spannableString = new SpannableString(charSequence);
            SpannableString spannableString2 = new SpannableString(charSequence);
            float f3 = Float.MAX_VALUE;
            for (int i10 = 0; i10 < lineCount; i10++) {
                StaticLayout staticLayout5 = this.q;
                if (staticLayout5.getLineRight(i10) != staticLayout5.getWidth() || staticLayout5.getLineLeft(i10) == 0.0f) {
                    spannableString2.setSpan(new u23((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new u23((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                    float lineLeft2 = this.q.getLineLeft(i10);
                    if (lineLeft2 < f3) {
                        f3 = lineLeft2;
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 24) {
                StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                this.q = hyphenationFrequency.setAlignment(alignment).build();
                this.r = StaticLayout.Builder.obtain(spannableString2, 0, spannableString2.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(alignment).build();
            } else {
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                TextPaint textPaint2 = textPaint;
                this.q = new StaticLayout(spannableString, textPaint2, width, alignment2, 1.0f, 0.0f, false);
                this.r = new StaticLayout(spannableString2, textPaint2, width, alignment2, 1.0f, 0.0f, false);
            }
        }
        this.m = this.q.getWidth() - ((eh7) vf2Var.getMessageObject().C2.get(0)).e.getWidth();
        boolean z3 = (vf2Var.getMessageObject().R1() == 0 || vf2Var.Y7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            j4b j4bVar = ((jh2[]) qx1Var.g0.b)[0].c;
            tne.b(j4bVar, qx1Var.q1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) j4bVar.getParent()).getWidth();
            j4b j4bVar2 = ((jh2[]) qx1Var.g0.b)[0].d;
            tne.b(j4bVar2, qx1Var.q1, this.P);
            float f4 = this.P.y;
            this.h = j4bVar.getTextColor();
            this.i = j4bVar2.getTextColor();
            this.j -= an.M(46.0f);
        }
        this.U = pn9Var.getPaddingBottom() - (qx1Var.Jd - du1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, an.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = vf2Var.getMessageObject().m1;
        du1Var.getEditField().setAlpha(0.0f);
        du1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = vf2Var.Y7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && vf2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = vf2Var.Y7.getWidth() - vf2Var.Y7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new gm(this, du1Var, jg7Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        jg7Var.a.add(this);
        jg7Var.a();
        jg7Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new om5(this, jg7Var, vf2Var, du1Var, qx1Var));
        if (pwa.o() != 2 || (S1 = vf2Var.S1(true)) == null) {
            return;
        }
        int u0 = fqd.u0(fqd.De, this.O);
        Rect rect = S1.o;
        if (S1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(S1.b(50.0f), S1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(S1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            S1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            S1.c(canvas, paint3);
            S1.F = new NinePatchDrawable(createBitmap, b1h.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            S1.setBounds(rect);
        }
        if (S1.G != u0) {
            S1.G = u0;
            S1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = S1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((hh7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((hh7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // ig7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        Canvas canvas2;
        float f4;
        float f5;
        int i;
        cg2 cg2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        jg7 jg7Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        hh7 hh7Var;
        qx1 qx1Var;
        float f15;
        vf2 vf2Var;
        float f16;
        float f17;
        float f18;
        float f19;
        qnd qndVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        qx1 qx1Var2;
        float f27;
        int i2;
        float f28;
        int i3;
        cg2 cg2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        vf2 vf2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        eh7 eh7Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int u0;
        hh7 hh7Var2;
        int u02;
        float f39;
        float f40;
        float f41;
        RectF rectF;
        float f42;
        int i6;
        StaticLayout staticLayout;
        float f43;
        int i7;
        float f44;
        pn9 pn9Var = this.t;
        float y = pn9Var.getY();
        jg7 jg7Var2 = this.u;
        float y2 = (y - jg7Var2.getY()) + pn9Var.getMeasuredHeight();
        float x = this.z - jg7Var2.getX();
        float y3 = this.A - jg7Var2.getY();
        vf2 vf2Var3 = this.s;
        int textX = vf2Var3.getTextX();
        cg2 cg2Var3 = vf2Var3.Hb;
        ImageReceiver imageReceiver2 = vf2Var3.b8;
        ArrayList arrayList2 = vf2Var3.sc;
        this.J = textX;
        this.K = vf2Var3.getTextY();
        if (vf2Var3.getMessageObject().m1 == this.x) {
            float x2 = (pn9Var.getX() + vf2Var3.getX()) - jg7Var2.getX();
            float top = ((pn9Var.getTop() + (vf2Var3.getPaddingTop() + vf2Var3.getTop())) - jg7Var2.getY()) - (this.U - pn9Var.getPaddingBottom());
            float interpolation = xe2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float j = rw2.j(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = uwb.B(j, 2.0f, 3.0f, j * j);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = c93.g.getInterpolation(c93.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (jg7Var2.getMeasuredHeight() * f51));
            boolean z4 = vf2Var3.getBottom() - an.M(4.0f) > pn9Var.getMeasuredHeight() && (((float) vf2Var3.getMeasuredHeight()) + top) - ((float) an.M(8.0f)) > ((float) measuredHeight) && jg7Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = jg7Var2.getMeasuredWidth();
                float measuredHeight2 = jg7Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                cg2Var = cg2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                jg7Var = jg7Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, q28.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                cg2Var = cg2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                jg7Var = jg7Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = pn9Var.getY();
            qx1 qx1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + qx1Var3.Y9) - jg7Var.getY()) - an.M(f8), jg7Var.getMeasuredWidth(), jg7Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + vf2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = vf2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - jg7Var.getY()) * f53);
            float f54 = uwb.f(backgroundDrawableTop, vf2Var3.getBackgroundDrawableBottom() - vf2Var3.getBackgroundDrawableTop(), f14, (this.y - jg7Var.getY()) * f53);
            int M = (int) ((an.M(4.0f) * f7) + f4 + vf2Var3.getBackgroundDrawableRight());
            hh7 hh7Var3 = this.k;
            float f55 = f12;
            hg7 S1 = !hh7Var3.S2() ? vf2Var3.S1(true) : null;
            if (S1 != null) {
                f15 = f14;
                vf2Var3.setBackgroundTopY(jg7Var.getTop() - pn9Var.getTop());
                Drawable k = S1.k();
                if (f6 != 1.0f) {
                    hh7Var = hh7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    qx1Var = qx1Var3;
                    if (ninePatchDrawable != null) {
                        vf2Var = vf2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f55 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                            k.draw(canvas2);
                            k.setAlpha(q28.d4);
                        }
                        S1.setAlpha((int) (f6 * 255.0f));
                        S1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                        S1.I = true;
                        S1.draw(canvas2);
                        S1.I = false;
                        S1.setAlpha(q28.d4);
                    }
                } else {
                    hh7Var = hh7Var3;
                    qx1Var = qx1Var3;
                }
                vf2Var = vf2Var3;
                if (k != null) {
                }
                S1.setAlpha((int) (f6 * 255.0f));
                S1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                S1.I = true;
                S1.draw(canvas2);
                S1.I = false;
                S1.setAlpha(q28.d4);
            } else {
                hh7Var = hh7Var3;
                qx1Var = qx1Var3;
                f15 = f14;
                vf2Var = vf2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (S1 != null) {
                if (hh7Var.a4()) {
                    canvas2.clipRect(an.M(4.0f) + backgroundDrawableLeft, an.M(4.0f) + y5, M - an.M(10.0f), f54 - an.M(4.0f));
                } else {
                    canvas2.clipRect(an.M(4.0f) + backgroundDrawableLeft, an.M(4.0f) + y5, M - an.M(4.0f), f54 - an.M(4.0f));
                }
            }
            float x3 = (pn9Var.getX() + vf2Var.getLeft()) - jg7Var.getX();
            float z5 = jl4.z(y3, f10, f53, f11);
            canvas2.translate(x3, z5);
            vf2 vf2Var4 = vf2Var;
            vf2Var4.C1(f6, canvas2, false);
            vf2Var4.j1(canvas2, f6);
            vf2Var4.V0(canvas2, f6);
            vf2Var4.R0(f6, canvas2, false);
            vf2Var4.s1(canvas2, f6, null);
            vf2Var4.W0(canvas2, f6);
            vf2Var4.g1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                qx1 qx1Var4 = qx1Var;
                ((jh2[]) qx1Var4.g0.b)[0].c.setAlpha(0.0f);
                ((jh2[]) qx1Var4.g0.b)[0].d.setAlpha(0.0f);
                int M2 = an.M(10.0f);
                float x4 = this.e - jg7Var.getX();
                float y6 = this.g - jg7Var.getY();
                i2 = M;
                float f56 = f4 + vf2Var4.c8;
                f16 = backgroundDrawableLeft;
                float f57 = vf2Var4.d8 + f11;
                nr9 nr9Var = vf2Var4.x8;
                if (nr9Var == null) {
                    nr9Var = new nr9(vf2Var4);
                    vf2Var4.x8 = nr9Var;
                }
                nr9Var.a(vf2Var4.getMessageObject(), vf2Var4.getCurrentUser(), vf2Var4.getCurrentChat(), this.O, 0);
                boolean d6 = hh7Var.d6();
                f19 = f10;
                bqd bqdVar = this.O;
                if (d6) {
                    u0 = fqd.u0(fqd.Id, bqdVar);
                    f38 = x4;
                    b(fqd.Gd);
                } else {
                    f38 = x4;
                    nr9 nr9Var2 = vf2Var4.x8;
                    if (nr9Var2 != null) {
                        u0 = nr9Var2.I.c;
                    } else if (hh7Var.a4()) {
                        u0 = fqd.u0(fqd.Nb, bqdVar);
                        b(fqd.Lb);
                    } else {
                        u0 = fqd.u0(fqd.Hd, bqdVar);
                        b(fqd.Fd);
                    }
                }
                if (hh7Var.d6()) {
                    f18 = f53;
                    f20 = f54;
                    hh7Var2 = hh7Var;
                    f17 = y5;
                    nr9 nr9Var3 = vf2Var4.x8;
                    if (nr9Var3 != null) {
                        u02 = nr9Var3.I.c;
                    } else {
                        if (hh7Var2.L2()) {
                            hh7 hh7Var4 = hh7Var2.C;
                            if (hh7Var4.D == 0 || !TextUtils.isEmpty(hh7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = hh7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    u02 = fqd.u0(fqd.Ob, bqdVar);
                                }
                            }
                        }
                        u02 = fqd.u0(fqd.Pb, bqdVar);
                    }
                } else if (!hh7Var.a4()) {
                    f18 = f53;
                    f20 = f54;
                    hh7Var2 = hh7Var;
                    f17 = y5;
                    if (!hh7Var2.q4()) {
                        int u03 = fqd.u0(fqd.Jd, bqdVar);
                        if (!hh7Var2.m2) {
                            if (hh7Var2.L2()) {
                                hh7 hh7Var5 = hh7Var2.C;
                                if (hh7Var5.D != 0) {
                                }
                                if (!(hh7.r1(hh7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!vf2Var4.V7) {
                                u03 = fqd.u0(fqd.Kd, bqdVar);
                                f43 = 0.6f;
                                u02 = fr2.f(f43, u03, fqd.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = fr2.f(f43, u03, fqd.b(u03, u0));
                    }
                    u02 = u0;
                } else if (hh7Var.q4()) {
                    f18 = f53;
                    f20 = f54;
                    hh7Var2 = hh7Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = fqd.u0(fqd.Ob, bqdVar);
                    hh7Var2 = hh7Var;
                    f17 = y5;
                    if (hh7Var2.m2) {
                        f18 = f53;
                    } else {
                        if (hh7Var2.L2()) {
                            hh7 hh7Var6 = hh7Var2.C;
                            f18 = f53;
                            if (hh7Var6.D != 0) {
                            }
                            if (!(hh7.r1(hh7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!vf2Var4.V7) {
                            i7 = fqd.u0(fqd.Pb, bqdVar);
                            f44 = 0.6f;
                            f20 = f54;
                            u02 = fr2.f(f44, i7, fqd.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = f54;
                    u02 = fr2.f(f44, i7, fqd.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                fqd.T2.setColor(fr2.f(f27, this.i, u02));
                fqd.S2.setColor(fr2.f(f27, this.h, u0));
                float M3 = vf2Var4.l8 ? f38 - an.M(44.0f) : f38;
                f26 = f55;
                float V1 = an.V1(M3, f56, f26);
                float V12 = an.V1((an.M(12.0f) * f27) + y6, f57, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f56;
                    float M4 = an.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f56;
                }
                RectF rectF2 = an.P;
                rectF2.set(M3, y6, this.f + M3, an.M(35.0f) + y6);
                rectF2.offset(0.0f, an.M(12.0f) * f27);
                RectF rectF3 = vf2Var4.lb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, z5);
                RectF rectF5 = this.Q;
                an.Z1(f26, rectF2, rectF4, rectF5);
                f21 = z5;
                f25 = f52;
                hh7 hh7Var7 = hh7Var2;
                float f58 = f6;
                vf2Var4.x8.e(canvas, rectF5, f58, vf2Var4.V7, vf2Var4.getMessageObject().d6());
                canvas2 = canvas;
                vf2Var4.x8.f(canvas2, rectF5, f58);
                if (vf2Var4.l8) {
                    canvas2.save();
                    float V13 = an.V1(an.M(35.0f), Math.min(rectF5.height() - an.M(10.0f), fqd.T2.getTextSize() + fqd.S2.getTextSize() + an.M(vf2Var4.V7 ? f8 : 7.0f)), f26);
                    float V14 = an.V1(V1, rectF5.left + an.M(8.0f), f26);
                    float f59 = rectF5.top;
                    if (!vf2Var4.V7 || (staticLayout = vf2Var4.Z7) == null) {
                        f40 = f58;
                    } else {
                        f40 = f58;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float V15 = an.V1(V12, f59 + an.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.h0(V14, V15, V13, V13);
                            imageReceiver3.g(canvas2);
                            canvas2.restore();
                            f41 = V13;
                        }
                    }
                    i6 = 0;
                    float V152 = an.V1(V12, f59 + an.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.h0(V14, V152, V13, V13);
                    imageReceiver32.g(canvas2);
                    canvas2.restore();
                    f41 = V13;
                } else {
                    f40 = f58;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f60 = M2 * f26;
                canvas2.translate(f60, 0.0f);
                float f61 = -(hh7Var7.d6() ? an.M(6.0f) : an.M(1.0f));
                float M5 = hh7Var7.d6() ? an.M(1.0f) : an.M(f8);
                float f62 = (f39 - vf2Var4.j8) + f61;
                float V16 = an.V1(M3, (f39 - this.L) + f61, f26) + (vf2Var4.l8 ? an.M(f8) + f41 : 0.0f);
                if (vf2Var4.Y7 != null) {
                    canvas2.save();
                    canvas2.translate(V16, (M5 * f26) + V12);
                    int alpha = fqd.S2.getAlpha();
                    fqd.S2.setAlpha((int) (alpha * f26));
                    vf2Var4.Y7.draw(canvas2);
                    fqd.S2.setAlpha(alpha);
                    j4b j4bVar = ((jh2[]) qx1Var4.g0.b)[0].c;
                    f23 = f40;
                    qx1Var2 = qx1Var4;
                    rectF = rectF5;
                    f42 = f60;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, j4bVar.getWidth(), j4bVar.getHeight(), (int) (f7 * 255.0f), 31);
                    j4bVar.setAlpha(1.0f);
                    j4bVar.draw(canvas2);
                    j4bVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    qx1Var2 = qx1Var4;
                    f23 = f40;
                    f42 = f60;
                }
                if (vf2Var4.V7 && vf2Var4.R7 != null) {
                    if (vf2Var4.x8.h() != vf2Var4.O7) {
                        Drawable drawable = vf2Var4.R7;
                        int h = vf2Var4.x8.h();
                        vf2Var4.O7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    vf2Var4.R7.setBounds((int) (((rectF.right - f42) - an.M((!vf2Var4.L ? 1 : 0) + 2)) - vf2Var4.R7.getIntrinsicWidth()), (int) (rectF.top + an.M((!vf2Var4.L ? 1 : 0) + 2)), (int) ((rectF.right - f42) - an.M((!vf2Var4.L ? 1 : 0) + 2)), (int) (rectF.top + an.M((!vf2Var4.L ? 1 : 0) + 2) + vf2Var4.R7.getIntrinsicHeight()));
                    vf2Var4.R7.setAlpha((int) (f26 * 255.0f));
                    vf2Var4.R7.draw(canvas2);
                }
                if (vf2Var4.Z7 != null) {
                    canvas2.save();
                    float V17 = an.V1(an.M(19.0f), fqd.S2.getTextSize() + an.M(4.0f) + M5, f26) + V12;
                    if (vf2Var4.V7 && vf2Var4.l8) {
                        f62 -= an.M(f9);
                    }
                    if (vf2Var4.l8 && (!vf2Var4.V7 || vf2Var4.k8)) {
                        f62 = f41 + an.M(f8) + f62;
                    }
                    float f63 = f62;
                    if (vf2Var4.W7 && vf2Var4.X7 != null) {
                        float V18 = an.V1(M3 - vf2Var4.j8, f63, f26);
                        vf2Var4.X7.e((int) V18, an.M(f9) + ((int) V17), an.M(12.0f), an.M(12.0f));
                        fqd.V1.setColor(fqd.u0(hh7Var7.a4() ? fqd.Eb : fqd.ld, bqdVar));
                        canvas2.drawCircle(V18 + an.M(6.0f), an.M(8.0f) + V17, an.M(5.0f), fqd.V1);
                        vf2Var4.X7.h(-1, hh7Var7.a4() ? fqd.kc : fqd.ie, fqd.e7);
                        CheckBoxBase checkBoxBase = vf2Var4.X7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        vf2Var4.X7.a(canvas2);
                    }
                    if (vf2Var4.W7) {
                        f63 += an.M(16.0f);
                    }
                    if (vf2Var4.k8 && vf2Var4.j8 > 0) {
                        f63 = ((rectF.right - an.M(8.0f)) - vf2Var4.Z7.getWidth()) - f42;
                    }
                    canvas2.translate(an.V1(M3 - vf2Var4.j8, f63, f26), V17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    s7b.d(canvas2, arrayList3);
                    qndVar = this;
                    f24 = f5;
                    ao.drawAnimatedEmojis(canvas2, vf2Var4.Z7, vf2Var4.ab, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    vf2Var4.Z7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        s7b s7bVar = (s7b) obj;
                        boolean z6 = s7bVar.p;
                        s7bVar.p = false;
                        if (z6) {
                            s7bVar.h(vf2Var4.Z7.getPaint().getColor());
                        }
                        s7bVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    qndVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                qndVar = this;
                f20 = f54;
                f21 = z5;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f55;
                qx1Var2 = qx1Var;
                f27 = f15;
                i2 = M;
            }
            canvas2.save();
            if (vf2Var4.getMessageObject() == null || vf2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + an.M(4.0f), f17 + an.M(4.0f), i2 - an.M(4.0f), f20 - an.M(4.0f));
            }
            float f64 = (qndVar.D * f7) + f26;
            canvas2.save();
            float f65 = f13 * f7;
            float z7 = jl4.z(f24, f25, f26, f65);
            float f66 = f22 * f18;
            ArrayList arrayList4 = vf2Var4.getMessageObject().C2;
            eh7 eh7Var2 = qndVar.F;
            cg2 cg2Var4 = cg2Var;
            canvas2.translate(z7, ((eh7Var2.r(arrayList4, cg2Var4) + f19) * f27) + f66);
            float f67 = f64 * 1.0f;
            canvas2.scale(f64, f67, 0.0f, 0.0f);
            int i9 = qndVar.M;
            boolean z8 = qndVar.p;
            int i10 = qndVar.N;
            boolean z9 = qndVar.n;
            StaticLayout staticLayout2 = qndVar.q;
            if (!z9) {
                f28 = f67;
                i3 = i9;
                cg2Var2 = cg2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                vf2Var2 = vf2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f65;
                f33 = f64;
                eh7Var = eh7Var2;
                staticLayout2.draw(canvas2);
                ao.drawAnimatedEmojis(canvas2, qndVar.q, qndVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z8) {
                int color = staticLayout2.getPaint().getColor();
                float f68 = f23;
                staticLayout2.getPaint().setColor(fr2.f(f68, i9, i10));
                z2 = z9;
                z = z8;
                cg2Var2 = cg2Var4;
                i4 = i10;
                f28 = f67;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                f31 = f68;
                eh7Var = eh7Var2;
                float f69 = f2;
                f33 = f64;
                f29 = f27;
                vf2Var2 = vf2Var4;
                f32 = f65;
                ao.drawAnimatedEmojis(canvas, qndVar.q, qndVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f69;
            } else {
                eh7Var = eh7Var2;
                float f70 = f2;
                f33 = f64;
                f28 = f67;
                i3 = i9;
                cg2Var2 = cg2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                vf2Var2 = vf2Var4;
                f31 = f23;
                f32 = f65;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f70 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                ao.drawAnimatedEmojis(canvas2, qndVar.q, qndVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f70);
                f30 = f70;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = qndVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(jl4.z(f24, qndVar.m, f26, f32), ((eh7Var.r(vf2Var2.getMessageObject().C2, cg2Var2) + f19) * f29) + f66);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(fr2.p(fr2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
                    staticLayout3.draw(canvas2);
                    staticLayout3.getPaint().setColor(color2);
                } else {
                    i5 = i4;
                    int alpha2 = staticLayout3.getPaint().getAlpha();
                    staticLayout3.getPaint().setAlpha((int) (alpha2 * f30));
                    staticLayout3.draw(canvas2);
                    staticLayout3.getPaint().setAlpha(alpha2);
                }
                canvas2.restore();
            } else {
                f34 = f33;
                f35 = f28;
                i5 = i4;
            }
            if (z2) {
                canvas2.save();
                canvas2.translate(jl4.z(f13, f24, f7, (pn9Var.getX() + vf2Var2.getLeft()) - jg7Var.getX()), f21);
                canvas2.scale(f34, f35, vf2Var2.getTextX(), vf2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = fqd.i2.getColor();
                fqd.i2.setColor(i5);
                ArrayList arrayList5 = vf2Var2.getMessageObject().C2;
                vf2 vf2Var5 = vf2Var2;
                float f71 = vf2Var5.x0;
                cg2 cg2Var5 = vf2Var5.Hb;
                if (cg2Var5.o2) {
                    float f72 = cg2Var5.q2;
                    float f73 = cg2Var5.N1;
                    f37 = 1.0f;
                    f71 = (f71 * f73) + ((1.0f - f73) * f72);
                } else {
                    f37 = 1.0f;
                }
                float f74 = f71;
                float f75 = vf2Var5.r0;
                hh7 hh7Var8 = vf2Var5.W5;
                f36 = 0.0f;
                float f76 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                vf2Var5.h1(f75, f74, canvas3, arrayList5, hh7Var8 == null ? 0.0f : hh7Var8.y2, true, f76, false, true, false, false);
                canvas2 = canvas3;
                vf2Var5.K0(canvas2, f76);
                if (fqd.i2.getColor() != color3) {
                    fqd.i2.setColor(color3);
                }
                canvas2.restore();
            } else {
                z3 = false;
                f36 = 0.0f;
                f37 = 1.0f;
            }
            canvas2.restore();
            if (z4) {
                float f77 = i;
                Matrix matrix = qndVar.v;
                matrix.setTranslate(f36, f77);
                qndVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f77, jg7Var.getMeasuredWidth(), jg7Var.getMeasuredHeight(), qndVar.w);
                canvas2.restore();
            }
            float f78 = qndVar.a;
            float f79 = f78 > 0.4f ? f37 : f78 / 0.4f;
            du1 du1Var = qndVar.H;
            if (f79 == f37) {
                du1Var.setTextTransitionIsRunning(z3);
            }
            if (du1Var.getSendButton().getVisibility() != 0 || f79 >= f37) {
                return;
            }
            View sendButton = du1Var.getSendButton();
            dw1 dw1Var = qx1Var2.q1;
            PointF pointF = qndVar.P;
            tne.b(sendButton, dw1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - jg7Var.getX(), pointF.y - jg7Var.getY());
            View sendButton2 = du1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f79) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return fqd.u0(i, this.O);
    }
}
