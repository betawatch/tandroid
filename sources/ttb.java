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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ttb implements c97 {
    public final float A;
    public final hw1 B;
    public final LinearGradient C;
    public final float D;
    public final po E;
    public final z97 F;
    public final NinePatchDrawable G;
    public final ws1 H;
    public final wm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final ewb O;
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
    public final ca7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final td2 s;
    public final ye9 t;
    public final d97 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public ttb(td2 td2Var, hw1 hw1Var, ye9 ye9Var, d97 d97Var, ewb ewbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        b97 Q1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new po((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = ewbVar;
        if (td2Var.getMessageObject().B2 == null || td2Var.getMessageObject().B2.size() > 1 || td2Var.getMessageObject().B2.isEmpty() || ((z97) td2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = td2Var;
        this.t = ye9Var;
        this.u = d97Var;
        this.B = hw1Var;
        ws1 ws1Var = hw1Var.a0;
        this.H = ws1Var;
        if (ws1Var == null || ws1Var.getEditField() == null || ws1Var.getEditField().getLayout() == null) {
            return;
        }
        ws1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = td2Var.getMessageObject();
        if (!td2Var.getTransitionParams().w0) {
            td2Var.draw(new Canvas());
        }
        td2Var.setEnterTransitionInProgress(true);
        Editable editText = ws1Var.getEditText();
        CharSequence charSequence = td2Var.getMessageObject().v;
        this.n = false;
        this.o = ws1Var.D6 != 0 && SystemClock.uptimeMillis() - ws1Var.D6 < 1500;
        ws1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = jwb.o2;
        Typeface typeface = am.a;
        if (td2Var.getMessageObject().P1 != 0) {
            boolean z = td2Var.getMessageObject().P1 == td2Var.getMessageObject().Q1;
            switch (Math.max(td2Var.getMessageObject().P1, td2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = jwb.y2[0];
                        break;
                    } else {
                        textPaint = jwb.y2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = jwb.y2[1];
                        break;
                    } else {
                        textPaint = jwb.y2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = jwb.y2[2];
                        break;
                    } else {
                        textPaint = jwb.y2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = jwb.y2[3];
                        break;
                    } else {
                        textPaint = jwb.y2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = jwb.y2[4];
                        break;
                    } else {
                        textPaint = jwb.y2[5];
                        break;
                    }
                default:
                    textPaint = jwb.y2[5];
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
            CharSequence M3 = am.M3(editText, iArr);
            if (iArr[0] > 0) {
                i = ws1Var.getEditField().getLayout().getLineTop(ws1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ws1Var.getEditField().getLayout().getLineBottom(ws1Var.getEditField().getLayout().getLineForOffset(M3.length() + iArr[0]));
            } else {
                i = 0;
            }
            an.cloneSpans(charSequence);
            charSequence = ay3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = ws1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = ws1Var.getEditField().getLayout().getLineCount();
        int width = (int) (ws1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = an.update(2, (View) null, this.I, staticLayout);
        frc.b(ws1Var.getEditField(), hw1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((am.M(10.0f) + f) - ws1Var.getEditField().getScrollY()) + i;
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
        float M = am.M(4.0f) + f;
        this.j = M;
        if (this.H.Z0()) {
            this.j = M - am.M(12.0f);
        }
        this.y = f + ws1Var.getEditField().getMeasuredHeight();
        z97 z97Var = (z97) td2Var.getMessageObject().B2.get(0);
        this.F = z97Var;
        StaticLayout staticLayout3 = z97Var.e;
        int i5 = jwb.Wc;
        double h = vo2.h(jwb.w0(i5, this.O));
        int i6 = jwb.Le;
        if (Math.abs(h - vo2.h(jwb.w0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = jwb.w0(i6, this.O);
        this.N = jwb.w0(i5, this.O);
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
                    spannableString2.setSpan(new j03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new j03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((z97) td2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (td2Var.getMessageObject().O1() == 0 || td2Var.S7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            kua kuaVar = ((ef2[]) hw1Var.c0.b)[0].c;
            frc.b(kuaVar, hw1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) kuaVar.getParent()).getWidth();
            kua kuaVar2 = ((ef2[]) hw1Var.c0.b)[0].d;
            frc.b(kuaVar2, hw1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = kuaVar.getTextColor();
            this.i = kuaVar2.getTextColor();
            this.j -= am.M(46.0f);
        }
        this.U = ye9Var.getPaddingBottom() - (hw1Var.Bd - ws1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, am.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = td2Var.getMessageObject().m1;
        ws1Var.getEditField().setAlpha(0.0f);
        ws1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = td2Var.S7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && td2Var.S7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = td2Var.S7.getWidth() - td2Var.S7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new gl(this, ws1Var, d97Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        d97Var.a.add(this);
        d97Var.a();
        d97Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new zf5(this, d97Var, td2Var, ws1Var, hw1Var));
        if (uma.o() != 2 || (Q1 = td2Var.Q1(true)) == null) {
            return;
        }
        int w0 = jwb.w0(jwb.Je, this.O);
        Rect rect = Q1.o;
        if (Q1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(Q1.b(50.0f), Q1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(Q1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            Q1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            Q1.c(canvas, paint3);
            Q1.F = new NinePatchDrawable(createBitmap, r3f.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            Q1.setBounds(rect);
        }
        if (Q1.G != w0) {
            Q1.G = w0;
            Q1.F.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = Q1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((ca7.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((ca7.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // c97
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
        ae2 ae2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        d97 d97Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        ca7 ca7Var;
        hw1 hw1Var;
        float f15;
        td2 td2Var;
        int i2;
        float f16;
        float f17;
        float f18;
        float f19;
        ttb ttbVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        hw1 hw1Var2;
        float f27;
        float f28;
        int i3;
        ae2 ae2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        td2 td2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        z97 z97Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int w0;
        ca7 ca7Var2;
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
        ye9 ye9Var = this.t;
        float y = ye9Var.getY();
        d97 d97Var2 = this.u;
        float y2 = (y - d97Var2.getY()) + ye9Var.getMeasuredHeight();
        float x = this.z - d97Var2.getX();
        float y3 = this.A - d97Var2.getY();
        td2 td2Var3 = this.s;
        int textX = td2Var3.getTextX();
        ae2 ae2Var3 = td2Var3.xb;
        ImageReceiver imageReceiver2 = td2Var3.V7;
        ArrayList arrayList2 = td2Var3.ic;
        this.J = textX;
        this.K = td2Var3.getTextY();
        if (td2Var3.getMessageObject().m1 == this.x) {
            float x2 = (ye9Var.getX() + td2Var3.getX()) - d97Var2.getX();
            float top = ((ye9Var.getTop() + (td2Var3.getPaddingTop() + td2Var3.getTop())) - d97Var2.getY()) - (this.U - ye9Var.getPaddingBottom());
            float interpolation = xc2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float h = ku2.h(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = gwb.B(h, 2.0f, 3.0f, h * h);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = r63.g.getInterpolation(r63.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (d97Var2.getMeasuredHeight() * f51));
            boolean z4 = td2Var3.getBottom() - am.M(4.0f) > ye9Var.getMeasuredHeight() && (((float) td2Var3.getMeasuredHeight()) + top) - ((float) am.M(8.0f)) > ((float) measuredHeight) && d97Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = d97Var2.getMeasuredWidth();
                float measuredHeight2 = d97Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                ae2Var = ae2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                d97Var = d97Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, ru7.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                ae2Var = ae2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                d97Var = d97Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = ye9Var.getY();
            hw1 hw1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + hw1Var3.R9) - d97Var.getY()) - am.M(f8), d97Var.getMeasuredWidth(), d97Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + td2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = td2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - d97Var.getY()) * f53);
            float v = gp9.v(backgroundDrawableTop, td2Var3.getBackgroundDrawableBottom() - td2Var3.getBackgroundDrawableTop(), f14, (this.y - d97Var.getY()) * f53);
            int M = (int) ((am.M(4.0f) * f7) + f4 + td2Var3.getBackgroundDrawableRight());
            ca7 ca7Var3 = this.k;
            float f54 = f12;
            b97 Q1 = !ca7Var3.J2() ? td2Var3.Q1(true) : null;
            if (Q1 != null) {
                f15 = f14;
                td2Var3.setBackgroundTopY(d97Var.getTop() - ye9Var.getTop());
                Drawable k = Q1.k();
                if (f6 != 1.0f) {
                    ca7Var = ca7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    hw1Var = hw1Var3;
                    if (ninePatchDrawable != null) {
                        td2Var = td2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f54 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                            k.draw(canvas2);
                            k.setAlpha(ru7.d4);
                        }
                        Q1.setAlpha((int) (f6 * 255.0f));
                        Q1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        Q1.I = true;
                        Q1.draw(canvas2);
                        Q1.I = false;
                        Q1.setAlpha(ru7.d4);
                    }
                } else {
                    ca7Var = ca7Var3;
                    hw1Var = hw1Var3;
                }
                td2Var = td2Var3;
                if (k != null) {
                }
                Q1.setAlpha((int) (f6 * 255.0f));
                Q1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                Q1.I = true;
                Q1.draw(canvas2);
                Q1.I = false;
                Q1.setAlpha(ru7.d4);
            } else {
                ca7Var = ca7Var3;
                hw1Var = hw1Var3;
                f15 = f14;
                td2Var = td2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (Q1 != null) {
                if (ca7Var.P3()) {
                    canvas2.clipRect(am.M(4.0f) + backgroundDrawableLeft, am.M(4.0f) + y5, M - am.M(10.0f), v - am.M(4.0f));
                } else {
                    canvas2.clipRect(am.M(4.0f) + backgroundDrawableLeft, am.M(4.0f) + y5, M - am.M(4.0f), v - am.M(4.0f));
                }
            }
            float x3 = (ye9Var.getX() + td2Var.getLeft()) - d97Var.getX();
            float A = ah4.A(y3, f10, f53, f11);
            canvas2.translate(x3, A);
            td2 td2Var4 = td2Var;
            td2Var4.B1(f6, canvas2, false);
            td2Var4.i1(canvas2, f6);
            td2Var4.V0(canvas2, f6);
            td2Var4.R0(f6, canvas2, false);
            td2Var4.r1(canvas2, f6, null);
            td2Var4.W0(canvas2, f6);
            td2Var4.f1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                hw1 hw1Var4 = hw1Var;
                ((ef2[]) hw1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((ef2[]) hw1Var4.c0.b)[0].d.setAlpha(0.0f);
                int M2 = am.M(10.0f);
                float x4 = this.e - d97Var.getX();
                float y6 = this.g - d97Var.getY();
                i2 = M;
                float f55 = f4 + td2Var4.W7;
                f16 = backgroundDrawableLeft;
                float f56 = td2Var4.X7 + f11;
                ui9 ui9Var = td2Var4.r8;
                if (ui9Var == null) {
                    ui9Var = new ui9(td2Var4);
                    td2Var4.r8 = ui9Var;
                }
                ui9Var.a(td2Var4.getMessageObject(), td2Var4.getCurrentUser(), td2Var4.getCurrentChat(), this.O, 0);
                boolean R5 = ca7Var.R5();
                f19 = f10;
                ewb ewbVar = this.O;
                if (R5) {
                    w0 = jwb.w0(jwb.Od, ewbVar);
                    f38 = x4;
                    b(jwb.Md);
                } else {
                    f38 = x4;
                    ui9 ui9Var2 = td2Var4.r8;
                    if (ui9Var2 != null) {
                        w0 = ui9Var2.I.c;
                    } else if (ca7Var.P3()) {
                        w0 = jwb.w0(jwb.Tb, ewbVar);
                        b(jwb.Rb);
                    } else {
                        w0 = jwb.w0(jwb.Nd, ewbVar);
                        b(jwb.Ld);
                    }
                }
                if (ca7Var.R5()) {
                    f18 = f53;
                    f20 = v;
                    ca7Var2 = ca7Var;
                    f17 = y5;
                    ui9 ui9Var3 = td2Var4.r8;
                    if (ui9Var3 != null) {
                        w02 = ui9Var3.I.c;
                    } else {
                        if (ca7Var2.C2()) {
                            ca7 ca7Var4 = ca7Var2.C;
                            if (ca7Var4.D == 0 || !TextUtils.isEmpty(ca7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = ca7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    w02 = jwb.w0(jwb.Ub, ewbVar);
                                }
                            }
                        }
                        w02 = jwb.w0(jwb.Vb, ewbVar);
                    }
                } else if (!ca7Var.P3()) {
                    f18 = f53;
                    f20 = v;
                    ca7Var2 = ca7Var;
                    f17 = y5;
                    if (!ca7Var2.f4()) {
                        int w03 = jwb.w0(jwb.Pd, ewbVar);
                        if (!ca7Var2.l2) {
                            if (ca7Var2.C2()) {
                                ca7 ca7Var5 = ca7Var2.C;
                                if (ca7Var5.D != 0) {
                                }
                                if (!(ca7.o1(ca7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!td2Var4.P7) {
                                w03 = jwb.w0(jwb.Qd, ewbVar);
                                f43 = 0.6f;
                                w02 = vo2.f(f43, w03, jwb.b(w03, w0));
                            }
                        }
                        f43 = 0.0f;
                        w02 = vo2.f(f43, w03, jwb.b(w03, w0));
                    }
                    w02 = w0;
                } else if (ca7Var.f4()) {
                    f18 = f53;
                    f20 = v;
                    ca7Var2 = ca7Var;
                    f17 = y5;
                    w02 = w0;
                } else {
                    int w04 = jwb.w0(jwb.Ub, ewbVar);
                    ca7Var2 = ca7Var;
                    f17 = y5;
                    if (ca7Var2.l2) {
                        f18 = f53;
                    } else {
                        if (ca7Var2.C2()) {
                            ca7 ca7Var6 = ca7Var2.C;
                            f18 = f53;
                            if (ca7Var6.D != 0) {
                            }
                            if (!(ca7.o1(ca7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!td2Var4.P7) {
                            i7 = jwb.w0(jwb.Vb, ewbVar);
                            f44 = 0.6f;
                            f20 = v;
                            w02 = vo2.f(f44, i7, jwb.b(i7, w0));
                        }
                    }
                    i7 = w04;
                    f44 = 0.0f;
                    f20 = v;
                    w02 = vo2.f(f44, i7, jwb.b(i7, w0));
                }
                f22 = y3;
                f27 = f15;
                jwb.Z2.setColor(vo2.f(f27, this.i, w02));
                jwb.Y2.setColor(vo2.f(f27, this.h, w0));
                float M3 = td2Var4.f8 ? f38 - am.M(44.0f) : f38;
                f26 = f54;
                float U1 = am.U1(M3, f55, f26);
                float U12 = am.U1((am.M(12.0f) * f27) + y6, f56, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f55;
                    float M4 = am.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f55;
                }
                RectF rectF2 = am.P;
                rectF2.set(M3, y6, this.f + M3, am.M(35.0f) + y6);
                rectF2.offset(0.0f, am.M(12.0f) * f27);
                RectF rectF3 = td2Var4.bb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, A);
                RectF rectF5 = this.Q;
                am.Y1(f26, rectF2, rectF4, rectF5);
                f21 = A;
                f25 = f52;
                ca7 ca7Var7 = ca7Var2;
                float f57 = f6;
                td2Var4.r8.e(canvas, rectF5, f57, td2Var4.P7, td2Var4.getMessageObject().R5());
                canvas2 = canvas;
                td2Var4.r8.f(canvas2, rectF5, f57);
                if (td2Var4.f8) {
                    canvas2.save();
                    float U13 = am.U1(am.M(35.0f), Math.min(rectF5.height() - am.M(10.0f), jwb.Z2.getTextSize() + jwb.Y2.getTextSize() + am.M(td2Var4.P7 ? f8 : 7.0f)), f26);
                    float U14 = am.U1(U1, rectF5.left + am.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!td2Var4.P7 || (staticLayout = td2Var4.T7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float U15 = am.U1(U12, f58 + am.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(U14, U15, U13, U13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f41 = U13;
                        }
                    }
                    i6 = 0;
                    float U152 = am.U1(U12, f58 + am.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.i0(U14, U152, U13, U13);
                    imageReceiver32.h(canvas2, null);
                    canvas2.restore();
                    f41 = U13;
                } else {
                    f40 = f57;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f59 = M2 * f26;
                canvas2.translate(f59, 0.0f);
                float f60 = -(ca7Var7.R5() ? am.M(6.0f) : am.M(1.0f));
                float M5 = ca7Var7.R5() ? am.M(1.0f) : am.M(f8);
                float f61 = (f39 - td2Var4.d8) + f60;
                float U16 = am.U1(M3, (f39 - this.L) + f60, f26) + (td2Var4.f8 ? am.M(f8) + f41 : 0.0f);
                if (td2Var4.S7 != null) {
                    canvas2.save();
                    canvas2.translate(U16, (M5 * f26) + U12);
                    int alpha = jwb.Y2.getAlpha();
                    jwb.Y2.setAlpha((int) (alpha * f26));
                    td2Var4.S7.draw(canvas2);
                    jwb.Y2.setAlpha(alpha);
                    kua kuaVar = ((ef2[]) hw1Var4.c0.b)[0].c;
                    f23 = f40;
                    hw1Var2 = hw1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, kuaVar.getWidth(), kuaVar.getHeight(), (int) (f7 * 255.0f), 31);
                    kuaVar.setAlpha(1.0f);
                    kuaVar.draw(canvas2);
                    kuaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    hw1Var2 = hw1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (td2Var4.P7 && td2Var4.L7 != null) {
                    if (td2Var4.r8.h() != td2Var4.I7) {
                        Drawable drawable = td2Var4.L7;
                        int h2 = td2Var4.r8.h();
                        td2Var4.I7 = h2;
                        drawable.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    }
                    td2Var4.L7.setBounds((int) (((rectF.right - f42) - am.M((!td2Var4.I ? 1 : 0) + 2)) - td2Var4.L7.getIntrinsicWidth()), (int) (rectF.top + am.M((!td2Var4.I ? 1 : 0) + 2)), (int) ((rectF.right - f42) - am.M((!td2Var4.I ? 1 : 0) + 2)), (int) (rectF.top + am.M((!td2Var4.I ? 1 : 0) + 2) + td2Var4.L7.getIntrinsicHeight()));
                    td2Var4.L7.setAlpha((int) (f26 * 255.0f));
                    td2Var4.L7.draw(canvas2);
                }
                if (td2Var4.T7 != null) {
                    canvas2.save();
                    float U17 = am.U1(am.M(19.0f), jwb.Y2.getTextSize() + am.M(4.0f) + M5, f26) + U12;
                    if (td2Var4.P7 && td2Var4.f8) {
                        f61 -= am.M(f9);
                    }
                    if (td2Var4.f8 && (!td2Var4.P7 || td2Var4.e8)) {
                        f61 = f41 + am.M(f8) + f61;
                    }
                    float f62 = f61;
                    if (td2Var4.Q7 && td2Var4.R7 != null) {
                        float U18 = am.U1(M3 - td2Var4.d8, f62, f26);
                        td2Var4.R7.e((int) U18, am.M(f9) + ((int) U17), am.M(12.0f), am.M(12.0f));
                        jwb.X1.setColor(jwb.w0(ca7Var7.P3() ? jwb.Kb : jwb.rd, ewbVar));
                        canvas2.drawCircle(U18 + am.M(6.0f), am.M(8.0f) + U17, am.M(5.0f), jwb.X1);
                        td2Var4.R7.h(-1, ca7Var7.P3() ? jwb.qc : jwb.oe, jwb.k7);
                        CheckBoxBase checkBoxBase = td2Var4.R7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        td2Var4.R7.a(canvas2);
                    }
                    if (td2Var4.Q7) {
                        f62 += am.M(16.0f);
                    }
                    if (td2Var4.e8 && td2Var4.d8 > 0) {
                        f62 = ((rectF.right - am.M(8.0f)) - td2Var4.T7.getWidth()) - f42;
                    }
                    canvas2.translate(am.U1(M3 - td2Var4.d8, f62, f26), U17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    qxa.d(canvas2, arrayList3);
                    ttbVar = this;
                    f24 = f5;
                    an.drawAnimatedEmojis(canvas2, td2Var4.T7, td2Var4.Qa, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    td2Var4.T7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        qxa qxaVar = (qxa) obj;
                        boolean z5 = qxaVar.p;
                        qxaVar.p = false;
                        if (z5) {
                            qxaVar.h(td2Var4.T7.getPaint().getColor());
                        }
                        qxaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    ttbVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                i2 = M;
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                ttbVar = this;
                f20 = v;
                f21 = A;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                hw1Var2 = hw1Var;
                f27 = f15;
            }
            canvas2.save();
            if (td2Var4.getMessageObject() == null || td2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + am.M(4.0f), f17 + am.M(4.0f), i2 - am.M(4.0f), f20 - am.M(4.0f));
            }
            float f63 = (ttbVar.D * f7) + f26;
            canvas2.save();
            float f64 = f13 * f7;
            float A2 = ah4.A(f24, f25, f26, f64);
            float f65 = f22 * f18;
            ArrayList arrayList4 = td2Var4.getMessageObject().B2;
            z97 z97Var2 = ttbVar.F;
            ae2 ae2Var4 = ae2Var;
            canvas2.translate(A2, ((z97Var2.r(arrayList4, ae2Var4) + f19) * f27) + f65);
            float f66 = f63 * 1.0f;
            canvas2.scale(f63, f66, 0.0f, 0.0f);
            int i9 = ttbVar.M;
            boolean z6 = ttbVar.p;
            int i10 = ttbVar.N;
            boolean z7 = ttbVar.n;
            StaticLayout staticLayout2 = ttbVar.q;
            if (!z7) {
                f28 = f66;
                i3 = i9;
                ae2Var2 = ae2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                td2Var2 = td2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f64;
                f33 = f63;
                z97Var = z97Var2;
                staticLayout2.draw(canvas2);
                an.drawAnimatedEmojis(canvas2, ttbVar.q, ttbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z6) {
                int color = staticLayout2.getPaint().getColor();
                float f67 = f23;
                staticLayout2.getPaint().setColor(vo2.f(f67, i9, i10));
                z2 = z7;
                z = z6;
                ae2Var2 = ae2Var4;
                i4 = i10;
                f28 = f66;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                z97Var = z97Var2;
                float f68 = f2;
                f33 = f63;
                f29 = f27;
                td2Var2 = td2Var4;
                f32 = f64;
                f31 = f67;
                an.drawAnimatedEmojis(canvas, ttbVar.q, ttbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f68;
            } else {
                z97Var = z97Var2;
                float f69 = f2;
                f33 = f63;
                f28 = f66;
                i3 = i9;
                ae2Var2 = ae2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                td2Var2 = td2Var4;
                f31 = f23;
                f32 = f64;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f69 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                an.drawAnimatedEmojis(canvas2, ttbVar.q, ttbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                f30 = f69;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = ttbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(ah4.A(f24, ttbVar.m, f26, f32), ((z97Var.r(td2Var2.getMessageObject().B2, ae2Var2) + f19) * f29) + f65);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(vo2.o(vo2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(ah4.A(f13, f24, f7, (ye9Var.getX() + td2Var2.getLeft()) - d97Var.getX()), f21);
                canvas2.scale(f34, f35, td2Var2.getTextX(), td2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = jwb.o2.getColor();
                jwb.o2.setColor(i5);
                ArrayList arrayList5 = td2Var2.getMessageObject().B2;
                td2 td2Var5 = td2Var2;
                float f70 = td2Var5.t0;
                ae2 ae2Var5 = td2Var5.xb;
                if (ae2Var5.m2) {
                    float f71 = ae2Var5.o2;
                    float f72 = ae2Var5.L1;
                    f37 = 1.0f;
                    f70 = (f70 * f72) + ((1.0f - f72) * f71);
                } else {
                    f37 = 1.0f;
                }
                float f73 = f70;
                float f74 = td2Var5.n0;
                ca7 ca7Var8 = td2Var5.S5;
                f36 = 0.0f;
                float f75 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                td2Var5.g1(f74, f73, canvas3, arrayList5, ca7Var8 == null ? 0.0f : ca7Var8.x2, true, f75, false, true, false, false);
                canvas2 = canvas3;
                td2Var5.K0(canvas2, f75);
                if (jwb.o2.getColor() != color3) {
                    jwb.o2.setColor(color3);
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
                Matrix matrix = ttbVar.v;
                matrix.setTranslate(f36, f76);
                ttbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f76, d97Var.getMeasuredWidth(), d97Var.getMeasuredHeight(), ttbVar.w);
                canvas2.restore();
            }
            float f77 = ttbVar.a;
            float f78 = f77 > 0.4f ? f37 : f77 / 0.4f;
            ws1 ws1Var = ttbVar.H;
            if (f78 == f37) {
                ws1Var.setTextTransitionIsRunning(z3);
            }
            if (ws1Var.getSendButton().getVisibility() != 0 || f78 >= f37) {
                return;
            }
            View sendButton = ws1Var.getSendButton();
            vu1 vu1Var = hw1Var2.m1;
            PointF pointF = ttbVar.P;
            frc.b(sendButton, vu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - d97Var.getX(), pointF.y - d97Var.getY());
            View sendButton2 = ws1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f78) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return jwb.w0(i, this.O);
    }
}
