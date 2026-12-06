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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ctb implements k87 {
    public final float A;
    public final gw1 B;
    public final LinearGradient C;
    public final float D;
    public final io E;
    public final h97 F;
    public final NinePatchDrawable G;
    public final ts1 H;
    public final qm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final nvb O;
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
    public final k97 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final qd2 s;
    public final ce9 t;
    public final l87 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public ctb(qd2 qd2Var, gw1 gw1Var, ce9 ce9Var, l87 l87Var, nvb nvbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        j87 N1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new io((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = nvbVar;
        if (qd2Var.getMessageObject().B2 == null || qd2Var.getMessageObject().B2.size() > 1 || qd2Var.getMessageObject().B2.isEmpty() || ((h97) qd2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = qd2Var;
        this.t = ce9Var;
        this.u = l87Var;
        this.B = gw1Var;
        ts1 ts1Var = gw1Var.a0;
        this.H = ts1Var;
        if (ts1Var == null || ts1Var.getEditField() == null || ts1Var.getEditField().getLayout() == null) {
            return;
        }
        ts1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = qd2Var.getMessageObject();
        if (!qd2Var.getTransitionParams().w0) {
            qd2Var.draw(new Canvas());
        }
        qd2Var.setEnterTransitionInProgress(true);
        Editable editText = ts1Var.getEditText();
        CharSequence charSequence = qd2Var.getMessageObject().v;
        this.n = false;
        this.o = ts1Var.D6 != 0 && SystemClock.uptimeMillis() - ts1Var.D6 < 1500;
        ts1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = svb.o2;
        Typeface typeface = ul.a;
        if (qd2Var.getMessageObject().P1 != 0) {
            boolean z = qd2Var.getMessageObject().P1 == qd2Var.getMessageObject().Q1;
            switch (Math.max(qd2Var.getMessageObject().P1, qd2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = svb.y2[0];
                        break;
                    } else {
                        textPaint = svb.y2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = svb.y2[1];
                        break;
                    } else {
                        textPaint = svb.y2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = svb.y2[2];
                        break;
                    } else {
                        textPaint = svb.y2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = svb.y2[3];
                        break;
                    } else {
                        textPaint = svb.y2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = svb.y2[4];
                        break;
                    } else {
                        textPaint = svb.y2[5];
                        break;
                    }
                default:
                    textPaint = svb.y2[5];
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
            CharSequence L3 = ul.L3(editText, iArr);
            if (iArr[0] > 0) {
                i = ts1Var.getEditField().getLayout().getLineTop(ts1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ts1Var.getEditField().getLayout().getLineBottom(ts1Var.getEditField().getLayout().getLineForOffset(L3.length() + iArr[0]));
            } else {
                i = 0;
            }
            um.cloneSpans(charSequence);
            charSequence = yx3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = ts1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = ts1Var.getEditField().getLayout().getLineCount();
        int width = (int) (ts1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = um.update(2, (View) null, this.I, staticLayout);
        wqc.b(ts1Var.getEditField(), gw1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((ul.M(10.0f) + f) - ts1Var.getEditField().getScrollY()) + i;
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
        float M = ul.M(4.0f) + f;
        this.j = M;
        if (this.H.Z0()) {
            this.j = M - ul.M(12.0f);
        }
        this.y = f + ts1Var.getEditField().getMeasuredHeight();
        h97 h97Var = (h97) qd2Var.getMessageObject().B2.get(0);
        this.F = h97Var;
        StaticLayout staticLayout3 = h97Var.e;
        int i5 = svb.Wc;
        double h = qo2.h(svb.w0(i5, this.O));
        int i6 = svb.Le;
        if (Math.abs(h - qo2.h(svb.w0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = svb.w0(i6, this.O);
        this.N = svb.w0(i5, this.O);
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
                    spannableString2.setSpan(new h03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new h03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((h97) qd2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (qd2Var.getMessageObject().O1() == 0 || qd2Var.S7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            tta ttaVar = ((bf2[]) gw1Var.c0.b)[0].c;
            wqc.b(ttaVar, gw1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) ttaVar.getParent()).getWidth();
            tta ttaVar2 = ((bf2[]) gw1Var.c0.b)[0].d;
            wqc.b(ttaVar2, gw1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = ttaVar.getTextColor();
            this.i = ttaVar2.getTextColor();
            this.j -= ul.M(46.0f);
        }
        this.U = ce9Var.getPaddingBottom() - (gw1Var.xd - ts1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, ul.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = qd2Var.getMessageObject().m1;
        ts1Var.getEditField().setAlpha(0.0f);
        ts1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = qd2Var.S7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && qd2Var.S7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = qd2Var.S7.getWidth() - qd2Var.S7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new id(this, ts1Var, l87Var, (byte) 7));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        l87Var.a.add(this);
        l87Var.a();
        l87Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new ue5(this, l87Var, qd2Var, ts1Var, gw1Var));
        if (fma.o() != 2 || (N1 = qd2Var.N1(true)) == null) {
            return;
        }
        int w0 = svb.w0(svb.Je, this.O);
        Rect rect = N1.o;
        if (N1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(N1.b(50.0f), N1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(N1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            N1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            N1.c(canvas, paint3);
            N1.F = new NinePatchDrawable(createBitmap, e3f.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            N1.setBounds(rect);
        }
        if (N1.G != w0) {
            N1.G = w0;
            N1.F.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = N1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((k97.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((k97.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // k87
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
        xd2 xd2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        l87 l87Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        k97 k97Var;
        gw1 gw1Var;
        float f15;
        qd2 qd2Var;
        int i2;
        float f16;
        float f17;
        float f18;
        float f19;
        ctb ctbVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        gw1 gw1Var2;
        float f27;
        float f28;
        int i3;
        xd2 xd2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        qd2 qd2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        h97 h97Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int w0;
        k97 k97Var2;
        int w02;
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
        ce9 ce9Var = this.t;
        float y = ce9Var.getY();
        l87 l87Var2 = this.u;
        float y2 = (y - l87Var2.getY()) + ce9Var.getMeasuredHeight();
        float x = this.z - l87Var2.getX();
        float y3 = this.A - l87Var2.getY();
        qd2 qd2Var3 = this.s;
        int textX = qd2Var3.getTextX();
        xd2 xd2Var3 = qd2Var3.xb;
        ImageReceiver imageReceiver2 = qd2Var3.V7;
        ArrayList arrayList2 = qd2Var3.ic;
        this.J = textX;
        this.K = qd2Var3.getTextY();
        if (qd2Var3.getMessageObject().m1 == this.x) {
            float x2 = (ce9Var.getX() + qd2Var3.getX()) - l87Var2.getX();
            float top = ((ce9Var.getTop() + (qd2Var3.getPaddingTop() + qd2Var3.getTop())) - l87Var2.getY()) - (this.U - ce9Var.getPaddingBottom());
            float interpolation = uc2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float h = gu2.h(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = pvb.B(h, 2.0f, 3.0f, h * h);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = n63.g.getInterpolation(n63.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (l87Var2.getMeasuredHeight() * f51));
            boolean z4 = qd2Var3.getBottom() - ul.M(4.0f) > ce9Var.getMeasuredHeight() && (((float) qd2Var3.getMeasuredHeight()) + top) - ((float) ul.M(8.0f)) > ((float) measuredHeight) && l87Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = l87Var2.getMeasuredWidth();
                float measuredHeight2 = l87Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                xd2Var = xd2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                l87Var = l87Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, yt7.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                xd2Var = xd2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                l87Var = l87Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = ce9Var.getY();
            gw1 gw1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + gw1Var3.R9) - l87Var.getY()) - ul.M(f8), l87Var.getMeasuredWidth(), l87Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + qd2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = qd2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - l87Var.getY()) * f53);
            float v = to9.v(backgroundDrawableTop, qd2Var3.getBackgroundDrawableBottom() - qd2Var3.getBackgroundDrawableTop(), f14, (this.y - l87Var.getY()) * f53);
            int M = (int) ((ul.M(4.0f) * f7) + f4 + qd2Var3.getBackgroundDrawableRight());
            k97 k97Var3 = this.k;
            float f54 = f12;
            j87 N1 = !k97Var3.J2() ? qd2Var3.N1(true) : null;
            if (N1 != null) {
                f15 = f14;
                qd2Var3.setBackgroundTopY(l87Var.getTop() - ce9Var.getTop());
                Drawable k = N1.k();
                if (f6 != 1.0f) {
                    k97Var = k97Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    gw1Var = gw1Var3;
                    if (ninePatchDrawable != null) {
                        qd2Var = qd2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f54 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                            k.draw(canvas2);
                            k.setAlpha(yt7.d4);
                        }
                        N1.setAlpha((int) (f6 * 255.0f));
                        N1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        N1.I = true;
                        N1.draw(canvas2);
                        N1.I = false;
                        N1.setAlpha(yt7.d4);
                    }
                } else {
                    k97Var = k97Var3;
                    gw1Var = gw1Var3;
                }
                qd2Var = qd2Var3;
                if (k != null) {
                }
                N1.setAlpha((int) (f6 * 255.0f));
                N1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                N1.I = true;
                N1.draw(canvas2);
                N1.I = false;
                N1.setAlpha(yt7.d4);
            } else {
                k97Var = k97Var3;
                gw1Var = gw1Var3;
                f15 = f14;
                qd2Var = qd2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (N1 != null) {
                if (k97Var.P3()) {
                    canvas2.clipRect(ul.M(4.0f) + backgroundDrawableLeft, ul.M(4.0f) + y5, M - ul.M(10.0f), v - ul.M(4.0f));
                } else {
                    canvas2.clipRect(ul.M(4.0f) + backgroundDrawableLeft, ul.M(4.0f) + y5, M - ul.M(4.0f), v - ul.M(4.0f));
                }
            }
            float x3 = (ce9Var.getX() + qd2Var.getLeft()) - l87Var.getX();
            float A = xg4.A(y3, f10, f53, f11);
            canvas2.translate(x3, A);
            qd2 qd2Var4 = qd2Var;
            qd2Var4.z1(f6, canvas2, false);
            qd2Var4.g1(canvas2, f6);
            qd2Var4.T0(canvas2, f6);
            qd2Var4.P0(f6, canvas2, false);
            qd2Var4.p1(canvas2, f6, null);
            qd2Var4.U0(canvas2, f6);
            qd2Var4.d1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                gw1 gw1Var4 = gw1Var;
                ((bf2[]) gw1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((bf2[]) gw1Var4.c0.b)[0].d.setAlpha(0.0f);
                int M2 = ul.M(10.0f);
                float x4 = this.e - l87Var.getX();
                float y6 = this.g - l87Var.getY();
                i2 = M;
                float f55 = f4 + qd2Var4.W7;
                f16 = backgroundDrawableLeft;
                float f56 = qd2Var4.X7 + f11;
                ai9 ai9Var = qd2Var4.r8;
                if (ai9Var == null) {
                    ai9Var = new ai9(qd2Var4);
                    qd2Var4.r8 = ai9Var;
                }
                ai9Var.a(qd2Var4.getMessageObject(), qd2Var4.getCurrentUser(), qd2Var4.getCurrentChat(), this.O, 0);
                boolean Q5 = k97Var.Q5();
                f19 = f10;
                nvb nvbVar = this.O;
                if (Q5) {
                    w0 = svb.w0(svb.Od, nvbVar);
                    f38 = x4;
                    b(svb.Md);
                } else {
                    f38 = x4;
                    ai9 ai9Var2 = qd2Var4.r8;
                    if (ai9Var2 != null) {
                        w0 = ai9Var2.I.c;
                    } else if (k97Var.P3()) {
                        w0 = svb.w0(svb.Tb, nvbVar);
                        b(svb.Rb);
                    } else {
                        w0 = svb.w0(svb.Nd, nvbVar);
                        b(svb.Ld);
                    }
                }
                if (k97Var.Q5()) {
                    f18 = f53;
                    f20 = v;
                    k97Var2 = k97Var;
                    f17 = y5;
                    ai9 ai9Var3 = qd2Var4.r8;
                    if (ai9Var3 != null) {
                        w02 = ai9Var3.I.c;
                    } else {
                        if (k97Var2.C2()) {
                            k97 k97Var4 = k97Var2.C;
                            if (k97Var4.D == 0 || !TextUtils.isEmpty(k97Var4.z)) {
                                TLRPC.MessageMedia messageMedia = k97Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    w02 = svb.w0(svb.Ub, nvbVar);
                                }
                            }
                        }
                        w02 = svb.w0(svb.Vb, nvbVar);
                    }
                } else if (!k97Var.P3()) {
                    f18 = f53;
                    f20 = v;
                    k97Var2 = k97Var;
                    f17 = y5;
                    if (!k97Var2.f4()) {
                        int w03 = svb.w0(svb.Pd, nvbVar);
                        if (!k97Var2.l2) {
                            if (k97Var2.C2()) {
                                k97 k97Var5 = k97Var2.C;
                                if (k97Var5.D != 0) {
                                }
                                if (!(k97.o1(k97Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!qd2Var4.P7) {
                                w03 = svb.w0(svb.Qd, nvbVar);
                                f43 = 0.6f;
                                w02 = qo2.f(f43, w03, svb.b(w03, w0));
                            }
                        }
                        f43 = 0.0f;
                        w02 = qo2.f(f43, w03, svb.b(w03, w0));
                    }
                    w02 = w0;
                } else if (k97Var.f4()) {
                    f18 = f53;
                    f20 = v;
                    k97Var2 = k97Var;
                    f17 = y5;
                    w02 = w0;
                } else {
                    int w04 = svb.w0(svb.Ub, nvbVar);
                    k97Var2 = k97Var;
                    f17 = y5;
                    if (k97Var2.l2) {
                        f18 = f53;
                    } else {
                        if (k97Var2.C2()) {
                            k97 k97Var6 = k97Var2.C;
                            f18 = f53;
                            if (k97Var6.D != 0) {
                            }
                            if (!(k97.o1(k97Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!qd2Var4.P7) {
                            i7 = svb.w0(svb.Vb, nvbVar);
                            f44 = 0.6f;
                            f20 = v;
                            w02 = qo2.f(f44, i7, svb.b(i7, w0));
                        }
                    }
                    i7 = w04;
                    f44 = 0.0f;
                    f20 = v;
                    w02 = qo2.f(f44, i7, svb.b(i7, w0));
                }
                f22 = y3;
                f27 = f15;
                svb.Z2.setColor(qo2.f(f27, this.i, w02));
                svb.Y2.setColor(qo2.f(f27, this.h, w0));
                float M3 = qd2Var4.f8 ? f38 - ul.M(44.0f) : f38;
                f26 = f54;
                float T1 = ul.T1(M3, f55, f26);
                float T12 = ul.T1((ul.M(12.0f) * f27) + y6, f56, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f55;
                    float M4 = ul.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f55;
                }
                RectF rectF2 = ul.P;
                rectF2.set(M3, y6, this.f + M3, ul.M(35.0f) + y6);
                rectF2.offset(0.0f, ul.M(12.0f) * f27);
                RectF rectF3 = qd2Var4.bb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, A);
                RectF rectF5 = this.Q;
                ul.X1(f26, rectF2, rectF4, rectF5);
                f21 = A;
                f25 = f52;
                k97 k97Var7 = k97Var2;
                float f57 = f6;
                qd2Var4.r8.e(canvas, rectF5, f57, qd2Var4.P7, qd2Var4.getMessageObject().Q5());
                canvas2 = canvas;
                qd2Var4.r8.f(canvas2, rectF5, f57);
                if (qd2Var4.f8) {
                    canvas2.save();
                    float T13 = ul.T1(ul.M(35.0f), Math.min(rectF5.height() - ul.M(10.0f), svb.Z2.getTextSize() + svb.Y2.getTextSize() + ul.M(qd2Var4.P7 ? f8 : 7.0f)), f26);
                    float T14 = ul.T1(T1, rectF5.left + ul.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!qd2Var4.P7 || (staticLayout = qd2Var4.T7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float T15 = ul.T1(T12, f58 + ul.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(T14, T15, T13, T13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f41 = T13;
                        }
                    }
                    i6 = 0;
                    float T152 = ul.T1(T12, f58 + ul.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.i0(T14, T152, T13, T13);
                    imageReceiver32.h(canvas2, null);
                    canvas2.restore();
                    f41 = T13;
                } else {
                    f40 = f57;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f59 = M2 * f26;
                canvas2.translate(f59, 0.0f);
                float f60 = -(k97Var7.Q5() ? ul.M(6.0f) : ul.M(1.0f));
                float M5 = k97Var7.Q5() ? ul.M(1.0f) : ul.M(f8);
                float f61 = (f39 - qd2Var4.d8) + f60;
                float T16 = ul.T1(M3, (f39 - this.L) + f60, f26) + (qd2Var4.f8 ? ul.M(f8) + f41 : 0.0f);
                if (qd2Var4.S7 != null) {
                    canvas2.save();
                    canvas2.translate(T16, (M5 * f26) + T12);
                    int alpha = svb.Y2.getAlpha();
                    svb.Y2.setAlpha((int) (alpha * f26));
                    qd2Var4.S7.draw(canvas2);
                    svb.Y2.setAlpha(alpha);
                    tta ttaVar = ((bf2[]) gw1Var4.c0.b)[0].c;
                    f23 = f40;
                    gw1Var2 = gw1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, ttaVar.getWidth(), ttaVar.getHeight(), (int) (f7 * 255.0f), 31);
                    ttaVar.setAlpha(1.0f);
                    ttaVar.draw(canvas2);
                    ttaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    gw1Var2 = gw1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (qd2Var4.P7 && qd2Var4.L7 != null) {
                    if (qd2Var4.r8.h() != qd2Var4.I7) {
                        Drawable drawable = qd2Var4.L7;
                        int h2 = qd2Var4.r8.h();
                        qd2Var4.I7 = h2;
                        drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    }
                    qd2Var4.L7.setBounds((int) (((rectF.right - f42) - ul.M((!qd2Var4.I ? 1 : 0) + 2)) - qd2Var4.L7.getIntrinsicWidth()), (int) (rectF.top + ul.M((!qd2Var4.I ? 1 : 0) + 2)), (int) ((rectF.right - f42) - ul.M((!qd2Var4.I ? 1 : 0) + 2)), (int) (rectF.top + ul.M((!qd2Var4.I ? 1 : 0) + 2) + qd2Var4.L7.getIntrinsicHeight()));
                    qd2Var4.L7.setAlpha((int) (f26 * 255.0f));
                    qd2Var4.L7.draw(canvas2);
                }
                if (qd2Var4.T7 != null) {
                    canvas2.save();
                    float T17 = ul.T1(ul.M(19.0f), svb.Y2.getTextSize() + ul.M(4.0f) + M5, f26) + T12;
                    if (qd2Var4.P7 && qd2Var4.f8) {
                        f61 -= ul.M(f9);
                    }
                    if (qd2Var4.f8 && (!qd2Var4.P7 || qd2Var4.e8)) {
                        f61 = f41 + ul.M(f8) + f61;
                    }
                    float f62 = f61;
                    if (qd2Var4.Q7 && qd2Var4.R7 != null) {
                        float T18 = ul.T1(M3 - qd2Var4.d8, f62, f26);
                        qd2Var4.R7.e((int) T18, ul.M(f9) + ((int) T17), ul.M(12.0f), ul.M(12.0f));
                        svb.X1.setColor(svb.w0(k97Var7.P3() ? svb.Kb : svb.rd, nvbVar));
                        canvas2.drawCircle(T18 + ul.M(6.0f), ul.M(8.0f) + T17, ul.M(5.0f), svb.X1);
                        qd2Var4.R7.h(-1, k97Var7.P3() ? svb.qc : svb.oe, svb.k7);
                        CheckBoxBase checkBoxBase = qd2Var4.R7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        qd2Var4.R7.a(canvas2);
                    }
                    if (qd2Var4.Q7) {
                        f62 += ul.M(16.0f);
                    }
                    if (qd2Var4.e8 && qd2Var4.d8 > 0) {
                        f62 = ((rectF.right - ul.M(8.0f)) - qd2Var4.T7.getWidth()) - f42;
                    }
                    canvas2.translate(ul.T1(M3 - qd2Var4.d8, f62, f26), T17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    axa.d(canvas2, arrayList3);
                    ctbVar = this;
                    f24 = f5;
                    um.drawAnimatedEmojis(canvas2, qd2Var4.T7, qd2Var4.Qa, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    qd2Var4.T7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        axa axaVar = (axa) obj;
                        boolean z5 = axaVar.p;
                        axaVar.p = false;
                        if (z5) {
                            axaVar.h(qd2Var4.T7.getPaint().getColor());
                        }
                        axaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    ctbVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                i2 = M;
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                ctbVar = this;
                f20 = v;
                f21 = A;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                gw1Var2 = gw1Var;
                f27 = f15;
            }
            canvas2.save();
            if (qd2Var4.getMessageObject() == null || qd2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + ul.M(4.0f), f17 + ul.M(4.0f), i2 - ul.M(4.0f), f20 - ul.M(4.0f));
            }
            float f63 = (ctbVar.D * f7) + f26;
            canvas2.save();
            float f64 = f13 * f7;
            float A2 = xg4.A(f24, f25, f26, f64);
            float f65 = f22 * f18;
            ArrayList arrayList4 = qd2Var4.getMessageObject().B2;
            h97 h97Var2 = ctbVar.F;
            xd2 xd2Var4 = xd2Var;
            canvas2.translate(A2, ((h97Var2.r(arrayList4, xd2Var4) + f19) * f27) + f65);
            float f66 = f63 * 1.0f;
            canvas2.scale(f63, f66, 0.0f, 0.0f);
            int i9 = ctbVar.M;
            boolean z6 = ctbVar.p;
            int i10 = ctbVar.N;
            boolean z7 = ctbVar.n;
            StaticLayout staticLayout2 = ctbVar.q;
            if (!z7) {
                f28 = f66;
                i3 = i9;
                xd2Var2 = xd2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                qd2Var2 = qd2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f64;
                f33 = f63;
                h97Var = h97Var2;
                staticLayout2.draw(canvas2);
                um.drawAnimatedEmojis(canvas2, ctbVar.q, ctbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z6) {
                int color = staticLayout2.getPaint().getColor();
                float f67 = f23;
                staticLayout2.getPaint().setColor(qo2.f(f67, i9, i10));
                z2 = z7;
                z = z6;
                xd2Var2 = xd2Var4;
                i4 = i10;
                f28 = f66;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                h97Var = h97Var2;
                float f68 = f2;
                f33 = f63;
                f29 = f27;
                qd2Var2 = qd2Var4;
                f32 = f64;
                f31 = f67;
                um.drawAnimatedEmojis(canvas, ctbVar.q, ctbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f68;
            } else {
                h97Var = h97Var2;
                float f69 = f2;
                f33 = f63;
                f28 = f66;
                i3 = i9;
                xd2Var2 = xd2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                qd2Var2 = qd2Var4;
                f31 = f23;
                f32 = f64;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f69 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                um.drawAnimatedEmojis(canvas2, ctbVar.q, ctbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                f30 = f69;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = ctbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(xg4.A(f24, ctbVar.m, f26, f32), ((h97Var.r(qd2Var2.getMessageObject().B2, xd2Var2) + f19) * f29) + f65);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(qo2.o(qo2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(xg4.A(f13, f24, f7, (ce9Var.getX() + qd2Var2.getLeft()) - l87Var.getX()), f21);
                canvas2.scale(f34, f35, qd2Var2.getTextX(), qd2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = svb.o2.getColor();
                svb.o2.setColor(i5);
                ArrayList arrayList5 = qd2Var2.getMessageObject().B2;
                qd2 qd2Var5 = qd2Var2;
                float f70 = qd2Var5.t0;
                xd2 xd2Var5 = qd2Var5.xb;
                if (xd2Var5.m2) {
                    float f71 = xd2Var5.o2;
                    float f72 = xd2Var5.L1;
                    f37 = 1.0f;
                    f70 = (f70 * f72) + ((1.0f - f72) * f71);
                } else {
                    f37 = 1.0f;
                }
                float f73 = f70;
                float f74 = qd2Var5.n0;
                k97 k97Var8 = qd2Var5.S5;
                f36 = 0.0f;
                float f75 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                qd2Var5.e1(f74, f73, canvas3, arrayList5, k97Var8 == null ? 0.0f : k97Var8.x2, true, f75, false, true, false, false);
                canvas2 = canvas3;
                qd2Var5.I0(canvas2, f75);
                if (svb.o2.getColor() != color3) {
                    svb.o2.setColor(color3);
                }
                canvas2.restore();
            } else {
                z3 = false;
                f36 = 0.0f;
                f37 = 1.0f;
            }
            canvas2.restore();
            if (z4) {
                float f76 = i;
                Matrix matrix = ctbVar.v;
                matrix.setTranslate(f36, f76);
                ctbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f76, l87Var.getMeasuredWidth(), l87Var.getMeasuredHeight(), ctbVar.w);
                canvas2.restore();
            }
            float f77 = ctbVar.a;
            float f78 = f77 > 0.4f ? f37 : f77 / 0.4f;
            ts1 ts1Var = ctbVar.H;
            if (f78 == f37) {
                ts1Var.setTextTransitionIsRunning(z3);
            }
            if (ts1Var.getSendButton().getVisibility() != 0 || f78 >= f37) {
                return;
            }
            View sendButton = ts1Var.getSendButton();
            uu1 uu1Var = gw1Var2.m1;
            PointF pointF = ctbVar.P;
            wqc.b(sendButton, uu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - l87Var.getX(), pointF.y - l87Var.getY());
            View sendButton2 = ts1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f78) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return svb.w0(i, this.O);
    }
}
