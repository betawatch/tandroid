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
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jse implements d77 {
    public final float A;
    public final wu1 B;
    public final LinearGradient C;
    public final float D;
    public final ep E;
    public final w77 F;
    public final NinePatchDrawable G;
    public final xr1 H;
    public final ln I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final wue O;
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
    public final z77 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final hc2 s;
    public final rb9 t;
    public final e77 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public jse(hc2 hc2Var, wu1 wu1Var, rb9 rb9Var, e77 e77Var, wue wueVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        c77 U1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new ep((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = wueVar;
        if (hc2Var.getMessageObject().C2 == null || hc2Var.getMessageObject().C2.size() > 1 || hc2Var.getMessageObject().C2.isEmpty() || ((w77) hc2Var.getMessageObject().C2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = hc2Var;
        this.t = rb9Var;
        this.u = e77Var;
        this.B = wu1Var;
        xr1 xr1Var = wu1Var.e0;
        this.H = xr1Var;
        if (xr1Var == null || xr1Var.getEditField() == null || xr1Var.getEditField().getLayout() == null) {
            return;
        }
        xr1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = hc2Var.getMessageObject();
        if (!hc2Var.getTransitionParams().w0) {
            hc2Var.draw(new Canvas());
        }
        hc2Var.setEnterTransitionInProgress(true);
        Editable editText = xr1Var.getEditText();
        CharSequence charSequence = hc2Var.getMessageObject().v;
        this.n = false;
        this.o = xr1Var.G6 != 0 && SystemClock.uptimeMillis() - xr1Var.G6 < 1500;
        xr1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = ave.i2;
        Typeface typeface = pm.a;
        if (hc2Var.getMessageObject().P1 != 0) {
            boolean z = hc2Var.getMessageObject().P1 == hc2Var.getMessageObject().Q1;
            switch (Math.max(hc2Var.getMessageObject().P1, hc2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = ave.s2[0];
                        break;
                    } else {
                        textPaint = ave.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = ave.s2[1];
                        break;
                    } else {
                        textPaint = ave.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = ave.s2[2];
                        break;
                    } else {
                        textPaint = ave.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = ave.s2[3];
                        break;
                    } else {
                        textPaint = ave.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = ave.s2[4];
                        break;
                    } else {
                        textPaint = ave.s2[5];
                        break;
                    }
                default:
                    textPaint = ave.s2[5];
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
            CharSequence O3 = pm.O3(editText, iArr);
            if (iArr[0] > 0) {
                i = xr1Var.getEditField().getLayout().getLineTop(xr1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                xr1Var.getEditField().getLayout().getLineBottom(xr1Var.getEditField().getLayout().getLineForOffset(O3.length() + iArr[0]));
            } else {
                i = 0;
            }
            pn.cloneSpans(charSequence);
            charSequence = wx3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = xr1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = xr1Var.getEditField().getLayout().getLineCount();
        int width = (int) (xr1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = pn.update(2, (View) null, this.I, staticLayout);
        xrf.b(xr1Var.getEditField(), wu1Var.q1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((pm.M(10.0f) + f) - xr1Var.getEditField().getScrollY()) + i;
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
        float M = pm.M(4.0f) + f;
        this.j = M;
        if (this.H.h1()) {
            this.j = M - pm.M(12.0f);
        }
        this.y = f + xr1Var.getEditField().getMeasuredHeight();
        w77 w77Var = (w77) hc2Var.getMessageObject().C2.get(0);
        this.F = w77Var;
        StaticLayout staticLayout3 = w77Var.e;
        int i5 = ave.Qc;
        double h = en2.h(ave.u0(i5, this.O));
        int i6 = ave.Fe;
        if (Math.abs(h - en2.h(ave.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = ave.u0(i6, this.O);
        this.N = ave.u0(i5, this.O);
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
                    spannableString2.setSpan(new ny2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new ny2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((w77) hc2Var.getMessageObject().C2.get(0)).e.getWidth();
        boolean z3 = (hc2Var.getMessageObject().S1() == 0 || hc2Var.Y7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            kpa kpaVar = ((sd2[]) wu1Var.g0.b)[0].c;
            xrf.b(kpaVar, wu1Var.q1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) kpaVar.getParent()).getWidth();
            kpa kpaVar2 = ((sd2[]) wu1Var.g0.b)[0].d;
            xrf.b(kpaVar2, wu1Var.q1, this.P);
            float f4 = this.P.y;
            this.h = kpaVar.getTextColor();
            this.i = kpaVar2.getTextColor();
            this.j -= pm.M(46.0f);
        }
        this.U = rb9Var.getPaddingBottom() - (wu1Var.Jd - xr1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, pm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = hc2Var.getMessageObject().m1;
        xr1Var.getEditField().setAlpha(0.0f);
        xr1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = hc2Var.Y7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && hc2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = hc2Var.Y7.getWidth() - hc2Var.Y7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new vl(this, xr1Var, e77Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        ((ArrayList) e77Var.b).add(this);
        e77Var.a();
        ((ViewGroup) e77Var.d).invalidate();
        this.E.d();
        ofFloat.addListener(new re5(this, e77Var, hc2Var, xr1Var, wu1Var));
        if (oia.o() != 2 || (U1 = hc2Var.U1(true)) == null) {
            return;
        }
        int u0 = ave.u0(ave.De, this.O);
        Rect rect = U1.o;
        if (U1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(U1.b(50.0f), U1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(U1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            U1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            U1.c(canvas, paint3);
            U1.F = new NinePatchDrawable(createBitmap, c5i.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            U1.setBounds(rect);
        }
        if (U1.G != u0) {
            U1.G = u0;
            U1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = U1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((z77.s1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((z77.s1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // d77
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
        nc2 nc2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        e77 e77Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        z77 z77Var;
        wu1 wu1Var;
        float f15;
        hc2 hc2Var;
        float f16;
        float f17;
        float f18;
        float f19;
        jse jseVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        wu1 wu1Var2;
        float f27;
        int i2;
        float f28;
        int i3;
        nc2 nc2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        hc2 hc2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        w77 w77Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int u0;
        z77 z77Var2;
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
        rb9 rb9Var = this.t;
        float y = rb9Var.getY();
        e77 e77Var2 = this.u;
        float y2 = (y - e77Var2.getY()) + rb9Var.getMeasuredHeight();
        float x = this.z - e77Var2.getX();
        float y3 = this.A - e77Var2.getY();
        hc2 hc2Var3 = this.s;
        int textX = hc2Var3.getTextX();
        nc2 nc2Var3 = hc2Var3.Vb;
        ImageReceiver imageReceiver2 = hc2Var3.b8;
        ArrayList arrayList2 = hc2Var3.Gc;
        this.J = textX;
        this.K = hc2Var3.getTextY();
        if (hc2Var3.getMessageObject().m1 == this.x) {
            float x2 = (rb9Var.getX() + hc2Var3.getX()) - e77Var2.getX();
            float top = ((rb9Var.getTop() + (hc2Var3.getPaddingTop() + hc2Var3.getTop())) - e77Var2.getY()) - (this.U - rb9Var.getPaddingBottom());
            float interpolation = jb2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float j = os2.j(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = loa.B(j, 2.0f, 3.0f, j * j);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = t43.g.getInterpolation(t43.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (e77Var2.getMeasuredHeight() * f51));
            boolean z4 = hc2Var3.getBottom() - pm.M(4.0f) > rb9Var.getMeasuredHeight() && (((float) hc2Var3.getMeasuredHeight()) + top) - ((float) pm.M(8.0f)) > ((float) measuredHeight) && e77Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = e77Var2.getMeasuredWidth();
                float measuredHeight2 = e77Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                nc2Var = nc2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                e77Var = e77Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, ws7.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                nc2Var = nc2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                e77Var = e77Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = rb9Var.getY();
            wu1 wu1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + wu1Var3.Y9) - e77Var.getY()) - pm.M(f8), e77Var.getMeasuredWidth(), e77Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + hc2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = hc2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - e77Var.getY()) * f53);
            float w = loa.w(backgroundDrawableTop, hc2Var3.getBackgroundDrawableBottom() - hc2Var3.getBackgroundDrawableTop(), f14, (this.y - e77Var.getY()) * f53);
            int M = (int) ((pm.M(4.0f) * f7) + f4 + hc2Var3.getBackgroundDrawableRight());
            z77 z77Var3 = this.k;
            float f54 = f12;
            c77 U1 = !z77Var3.U2() ? hc2Var3.U1(true) : null;
            if (U1 != null) {
                f15 = f14;
                hc2Var3.setBackgroundTopY(e77Var.getTop() - rb9Var.getTop());
                Drawable k = U1.k();
                if (f6 != 1.0f) {
                    z77Var = z77Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    wu1Var = wu1Var3;
                    if (ninePatchDrawable != null) {
                        hc2Var = hc2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) w);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f54 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) w);
                            k.draw(canvas2);
                            k.setAlpha(ws7.d4);
                        }
                        U1.setAlpha((int) (f6 * 255.0f));
                        U1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) w);
                        U1.I = true;
                        U1.draw(canvas2);
                        U1.I = false;
                        U1.setAlpha(ws7.d4);
                    }
                } else {
                    z77Var = z77Var3;
                    wu1Var = wu1Var3;
                }
                hc2Var = hc2Var3;
                if (k != null) {
                }
                U1.setAlpha((int) (f6 * 255.0f));
                U1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) w);
                U1.I = true;
                U1.draw(canvas2);
                U1.I = false;
                U1.setAlpha(ws7.d4);
            } else {
                z77Var = z77Var3;
                wu1Var = wu1Var3;
                f15 = f14;
                hc2Var = hc2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (U1 != null) {
                if (z77Var.c4()) {
                    canvas2.clipRect(pm.M(4.0f) + backgroundDrawableLeft, pm.M(4.0f) + y5, M - pm.M(10.0f), w - pm.M(4.0f));
                } else {
                    canvas2.clipRect(pm.M(4.0f) + backgroundDrawableLeft, pm.M(4.0f) + y5, M - pm.M(4.0f), w - pm.M(4.0f));
                }
            }
            float x3 = (rb9Var.getX() + hc2Var.getLeft()) - e77Var.getX();
            float A = of4.A(y3, f10, f53, f11);
            canvas2.translate(x3, A);
            hc2 hc2Var4 = hc2Var;
            hc2Var4.D1(f6, canvas2, false);
            hc2Var4.j1(canvas2, f6);
            hc2Var4.V0(canvas2, f6);
            hc2Var4.R0(f6, canvas2, false);
            hc2Var4.s1(canvas2, f6, null);
            hc2Var4.W0(canvas2, f6);
            hc2Var4.g1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                wu1 wu1Var4 = wu1Var;
                ((sd2[]) wu1Var4.g0.b)[0].c.setAlpha(0.0f);
                ((sd2[]) wu1Var4.g0.b)[0].d.setAlpha(0.0f);
                int M2 = pm.M(10.0f);
                float x4 = this.e - e77Var.getX();
                float y6 = this.g - e77Var.getY();
                i2 = M;
                float f55 = f4 + hc2Var4.c8;
                f16 = backgroundDrawableLeft;
                float f56 = hc2Var4.d8 + f11;
                pf9 pf9Var = hc2Var4.x8;
                if (pf9Var == null) {
                    pf9Var = new pf9(hc2Var4);
                    hc2Var4.x8 = pf9Var;
                }
                pf9Var.a(hc2Var4.getMessageObject(), hc2Var4.getCurrentUser(), hc2Var4.getCurrentChat(), this.O, 0);
                boolean f62 = z77Var.f6();
                f19 = f10;
                wue wueVar = this.O;
                if (f62) {
                    u0 = ave.u0(ave.Id, wueVar);
                    f38 = x4;
                    b(ave.Gd);
                } else {
                    f38 = x4;
                    pf9 pf9Var2 = hc2Var4.x8;
                    if (pf9Var2 != null) {
                        u0 = pf9Var2.I.c;
                    } else if (z77Var.c4()) {
                        u0 = ave.u0(ave.Nb, wueVar);
                        b(ave.Lb);
                    } else {
                        u0 = ave.u0(ave.Hd, wueVar);
                        b(ave.Fd);
                    }
                }
                if (z77Var.f6()) {
                    f18 = f53;
                    f20 = w;
                    z77Var2 = z77Var;
                    f17 = y5;
                    pf9 pf9Var3 = hc2Var4.x8;
                    if (pf9Var3 != null) {
                        u02 = pf9Var3.I.c;
                    } else {
                        if (z77Var2.N2()) {
                            z77 z77Var4 = z77Var2.C;
                            if (z77Var4.D == 0 || !TextUtils.isEmpty(z77Var4.z)) {
                                mfc mfcVar = z77Var2.C.k.media;
                                if (!(mfcVar instanceof wfc) && !(mfcVar instanceof TLRPC.TL_messageMediaInvoice)) {
                                    u02 = ave.u0(ave.Ob, wueVar);
                                }
                            }
                        }
                        u02 = ave.u0(ave.Pb, wueVar);
                    }
                } else if (!z77Var.c4()) {
                    f18 = f53;
                    f20 = w;
                    z77Var2 = z77Var;
                    f17 = y5;
                    if (!z77Var2.s4()) {
                        int u03 = ave.u0(ave.Jd, wueVar);
                        if (!z77Var2.m2) {
                            if (z77Var2.N2()) {
                                z77 z77Var5 = z77Var2.C;
                                if (z77Var5.D != 0) {
                                }
                                if (!(z77.s1(z77Var2.C.k) instanceof wfc)) {
                                }
                            }
                            if (!hc2Var4.V7) {
                                u03 = ave.u0(ave.Kd, wueVar);
                                f43 = 0.6f;
                                u02 = en2.f(f43, u03, ave.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = en2.f(f43, u03, ave.b(u03, u0));
                    }
                    u02 = u0;
                } else if (z77Var.s4()) {
                    f18 = f53;
                    f20 = w;
                    z77Var2 = z77Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = ave.u0(ave.Ob, wueVar);
                    z77Var2 = z77Var;
                    f17 = y5;
                    if (z77Var2.m2) {
                        f18 = f53;
                    } else {
                        if (z77Var2.N2()) {
                            z77 z77Var6 = z77Var2.C;
                            f18 = f53;
                            if (z77Var6.D != 0) {
                            }
                            if (!(z77.s1(z77Var2.C.k) instanceof wfc)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!hc2Var4.V7) {
                            i7 = ave.u0(ave.Pb, wueVar);
                            f44 = 0.6f;
                            f20 = w;
                            u02 = en2.f(f44, i7, ave.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = w;
                    u02 = en2.f(f44, i7, ave.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                ave.T2.setColor(en2.f(f27, this.i, u02));
                ave.S2.setColor(en2.f(f27, this.h, u0));
                float M3 = hc2Var4.l8 ? f38 - pm.M(44.0f) : f38;
                f26 = f54;
                float V1 = pm.V1(M3, f55, f26);
                float V12 = pm.V1((pm.M(12.0f) * f27) + y6, f56, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f55;
                    float M4 = pm.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f55;
                }
                RectF rectF2 = pm.P;
                rectF2.set(M3, y6, this.f + M3, pm.M(35.0f) + y6);
                rectF2.offset(0.0f, pm.M(12.0f) * f27);
                RectF rectF3 = hc2Var4.yb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, A);
                RectF rectF5 = this.Q;
                pm.Z1(f26, rectF2, rectF4, rectF5);
                f21 = A;
                f25 = f52;
                z77 z77Var7 = z77Var2;
                float f57 = f6;
                hc2Var4.x8.e(canvas, rectF5, f57, hc2Var4.V7, hc2Var4.getMessageObject().f6());
                canvas2 = canvas;
                hc2Var4.x8.f(canvas2, rectF5, f57);
                if (hc2Var4.l8) {
                    canvas2.save();
                    float V13 = pm.V1(pm.M(35.0f), Math.min(rectF5.height() - pm.M(10.0f), ave.T2.getTextSize() + ave.S2.getTextSize() + pm.M(hc2Var4.V7 ? f8 : 7.0f)), f26);
                    float V14 = pm.V1(V1, rectF5.left + pm.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!hc2Var4.V7 || (staticLayout = hc2Var4.Z7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float V15 = pm.V1(V12, f58 + pm.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.g0(V14, V15, V13, V13);
                            imageReceiver3.g(canvas2);
                            canvas2.restore();
                            f41 = V13;
                        }
                    }
                    i6 = 0;
                    float V152 = pm.V1(V12, f58 + pm.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.g0(V14, V152, V13, V13);
                    imageReceiver32.g(canvas2);
                    canvas2.restore();
                    f41 = V13;
                } else {
                    f40 = f57;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f59 = M2 * f26;
                canvas2.translate(f59, 0.0f);
                float f60 = -(z77Var7.f6() ? pm.M(6.0f) : pm.M(1.0f));
                float M5 = z77Var7.f6() ? pm.M(1.0f) : pm.M(f8);
                float f61 = (f39 - hc2Var4.j8) + f60;
                float V16 = pm.V1(M3, (f39 - this.L) + f60, f26) + (hc2Var4.l8 ? pm.M(f8) + f41 : 0.0f);
                if (hc2Var4.Y7 != null) {
                    canvas2.save();
                    canvas2.translate(V16, (M5 * f26) + V12);
                    int alpha = ave.S2.getAlpha();
                    ave.S2.setAlpha((int) (alpha * f26));
                    hc2Var4.Y7.draw(canvas2);
                    ave.S2.setAlpha(alpha);
                    kpa kpaVar = ((sd2[]) wu1Var4.g0.b)[0].c;
                    f23 = f40;
                    wu1Var2 = wu1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, kpaVar.getWidth(), kpaVar.getHeight(), (int) (f7 * 255.0f), 31);
                    kpaVar.setAlpha(1.0f);
                    kpaVar.draw(canvas2);
                    kpaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    wu1Var2 = wu1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (hc2Var4.V7 && hc2Var4.R7 != null) {
                    if (hc2Var4.x8.h() != hc2Var4.O7) {
                        Drawable drawable = hc2Var4.R7;
                        int h = hc2Var4.x8.h();
                        hc2Var4.O7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    hc2Var4.R7.setBounds((int) (((rectF.right - f42) - pm.M((!hc2Var4.L ? 1 : 0) + 2)) - hc2Var4.R7.getIntrinsicWidth()), (int) (rectF.top + pm.M((!hc2Var4.L ? 1 : 0) + 2)), (int) ((rectF.right - f42) - pm.M((!hc2Var4.L ? 1 : 0) + 2)), (int) (rectF.top + pm.M((!hc2Var4.L ? 1 : 0) + 2) + hc2Var4.R7.getIntrinsicHeight()));
                    hc2Var4.R7.setAlpha((int) (f26 * 255.0f));
                    hc2Var4.R7.draw(canvas2);
                }
                if (hc2Var4.Z7 != null) {
                    canvas2.save();
                    float V17 = pm.V1(pm.M(19.0f), ave.S2.getTextSize() + pm.M(4.0f) + M5, f26) + V12;
                    if (hc2Var4.V7 && hc2Var4.l8) {
                        f61 -= pm.M(f9);
                    }
                    if (hc2Var4.l8 && (!hc2Var4.V7 || hc2Var4.k8)) {
                        f61 = f41 + pm.M(f8) + f61;
                    }
                    float f63 = f61;
                    if (hc2Var4.W7 && hc2Var4.X7 != null) {
                        float V18 = pm.V1(M3 - hc2Var4.j8, f63, f26);
                        hc2Var4.X7.e((int) V18, pm.M(f9) + ((int) V17), pm.M(12.0f), pm.M(12.0f));
                        ave.V1.setColor(ave.u0(z77Var7.c4() ? ave.Eb : ave.ld, wueVar));
                        canvas2.drawCircle(V18 + pm.M(6.0f), pm.M(8.0f) + V17, pm.M(5.0f), ave.V1);
                        hc2Var4.X7.h(-1, z77Var7.c4() ? ave.kc : ave.ie, ave.e7);
                        CheckBoxBase checkBoxBase = hc2Var4.X7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        hc2Var4.X7.a(canvas2);
                    }
                    if (hc2Var4.W7) {
                        f63 += pm.M(16.0f);
                    }
                    if (hc2Var4.k8 && hc2Var4.j8 > 0) {
                        f63 = ((rectF.right - pm.M(8.0f)) - hc2Var4.Z7.getWidth()) - f42;
                    }
                    canvas2.translate(pm.V1(M3 - hc2Var4.j8, f63, f26), V17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    ssa.d(canvas2, arrayList3);
                    jseVar = this;
                    f24 = f5;
                    pn.drawAnimatedEmojis(canvas2, hc2Var4.Z7, hc2Var4.nb, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    hc2Var4.Z7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        ssa ssaVar = (ssa) obj;
                        boolean z5 = ssaVar.p;
                        ssaVar.p = false;
                        if (z5) {
                            ssaVar.h(hc2Var4.Z7.getPaint().getColor());
                        }
                        ssaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    jseVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                jseVar = this;
                f20 = w;
                f21 = A;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                wu1Var2 = wu1Var;
                f27 = f15;
                i2 = M;
            }
            canvas2.save();
            if (hc2Var4.getMessageObject() == null || hc2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + pm.M(4.0f), f17 + pm.M(4.0f), i2 - pm.M(4.0f), f20 - pm.M(4.0f));
            }
            float f64 = (jseVar.D * f7) + f26;
            canvas2.save();
            float f65 = f13 * f7;
            float A2 = of4.A(f24, f25, f26, f65);
            float f66 = f22 * f18;
            ArrayList arrayList4 = hc2Var4.getMessageObject().C2;
            w77 w77Var2 = jseVar.F;
            nc2 nc2Var4 = nc2Var;
            canvas2.translate(A2, ((w77Var2.t(arrayList4, nc2Var4) + f19) * f27) + f66);
            float f67 = f64 * 1.0f;
            canvas2.scale(f64, f67, 0.0f, 0.0f);
            int i9 = jseVar.M;
            boolean z6 = jseVar.p;
            int i10 = jseVar.N;
            boolean z7 = jseVar.n;
            StaticLayout staticLayout2 = jseVar.q;
            if (!z7) {
                f28 = f67;
                i3 = i9;
                nc2Var2 = nc2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                hc2Var2 = hc2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f65;
                f33 = f64;
                w77Var = w77Var2;
                staticLayout2.draw(canvas2);
                pn.drawAnimatedEmojis(canvas2, jseVar.q, jseVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z6) {
                int color = staticLayout2.getPaint().getColor();
                float f68 = f23;
                staticLayout2.getPaint().setColor(en2.f(f68, i9, i10));
                z2 = z7;
                z = z6;
                nc2Var2 = nc2Var4;
                i4 = i10;
                f28 = f67;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                f31 = f68;
                w77Var = w77Var2;
                float f69 = f2;
                f33 = f64;
                f29 = f27;
                hc2Var2 = hc2Var4;
                f32 = f65;
                pn.drawAnimatedEmojis(canvas, jseVar.q, jseVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f69;
            } else {
                w77Var = w77Var2;
                float f70 = f2;
                f33 = f64;
                f28 = f67;
                i3 = i9;
                nc2Var2 = nc2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                hc2Var2 = hc2Var4;
                f31 = f23;
                f32 = f65;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f70 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                pn.drawAnimatedEmojis(canvas2, jseVar.q, jseVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f70);
                f30 = f70;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = jseVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(of4.A(f24, jseVar.m, f26, f32), ((w77Var.t(hc2Var2.getMessageObject().C2, nc2Var2) + f19) * f29) + f66);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(en2.p(en2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(of4.A(f13, f24, f7, (rb9Var.getX() + hc2Var2.getLeft()) - e77Var.getX()), f21);
                canvas2.scale(f34, f35, hc2Var2.getTextX(), hc2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = ave.i2.getColor();
                ave.i2.setColor(i5);
                ArrayList arrayList5 = hc2Var2.getMessageObject().C2;
                hc2 hc2Var5 = hc2Var2;
                float f71 = hc2Var5.x0;
                nc2 nc2Var5 = hc2Var5.Vb;
                if (nc2Var5.o2) {
                    float f72 = nc2Var5.q2;
                    float f73 = nc2Var5.N1;
                    f37 = 1.0f;
                    f71 = (f71 * f73) + ((1.0f - f73) * f72);
                } else {
                    f37 = 1.0f;
                }
                float f74 = f71;
                float f75 = hc2Var5.r0;
                z77 z77Var8 = hc2Var5.W5;
                f36 = 0.0f;
                float f76 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                hc2Var5.h1(f75, f74, canvas3, arrayList5, z77Var8 == null ? 0.0f : z77Var8.y2, true, f76, false, true, false, false);
                canvas2 = canvas3;
                hc2Var5.K0(canvas2, f76);
                if (ave.i2.getColor() != color3) {
                    ave.i2.setColor(color3);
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
                Matrix matrix = jseVar.v;
                matrix.setTranslate(f36, f77);
                jseVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f77, e77Var.getMeasuredWidth(), e77Var.getMeasuredHeight(), jseVar.w);
                canvas2.restore();
            }
            float f78 = jseVar.a;
            float f79 = f78 > 0.4f ? f37 : f78 / 0.4f;
            xr1 xr1Var = jseVar.H;
            if (f79 == f37) {
                xr1Var.setTextTransitionIsRunning(z3);
            }
            if (xr1Var.getSendButton().getVisibility() != 0 || f79 >= f37) {
                return;
            }
            View sendButton = xr1Var.getSendButton();
            st1 st1Var = wu1Var2.q1;
            PointF pointF = jseVar.P;
            xrf.b(sendButton, st1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - e77Var.getX(), pointF.y - e77Var.getY());
            View sendButton2 = xr1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f79) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return ave.u0(i, this.O);
    }
}
