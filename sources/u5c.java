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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u5c implements gh7 {
    public final float A;
    public final yx1 B;
    public final LinearGradient C;
    public final float D;
    public final rp E;
    public final ci7 F;
    public final NinePatchDrawable G;
    public final lu1 H;
    public final yn I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final h8c O;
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
    public final fi7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final eg2 s;
    public final uo9 t;
    public final hh7 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public u5c(eg2 eg2Var, yx1 yx1Var, uo9 uo9Var, hh7 hh7Var, h8c h8cVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        fh7 R1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new rp((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = h8cVar;
        if (eg2Var.getMessageObject().C2 == null || eg2Var.getMessageObject().C2.size() > 1 || eg2Var.getMessageObject().C2.isEmpty() || ((ci7) eg2Var.getMessageObject().C2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = eg2Var;
        this.t = uo9Var;
        this.u = hh7Var;
        this.B = yx1Var;
        lu1 lu1Var = yx1Var.e0;
        this.H = lu1Var;
        if (lu1Var == null || lu1Var.getEditField() == null || lu1Var.getEditField().getLayout() == null) {
            return;
        }
        lu1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = eg2Var.getMessageObject();
        if (!eg2Var.getTransitionParams().w0) {
            eg2Var.draw(new Canvas());
        }
        eg2Var.setEnterTransitionInProgress(true);
        Editable editText = lu1Var.getEditText();
        CharSequence charSequence = eg2Var.getMessageObject().v;
        this.n = false;
        this.o = lu1Var.G6 != 0 && SystemClock.uptimeMillis() - lu1Var.G6 < 1500;
        lu1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = l8c.i2;
        Typeface typeface = cn.a;
        if (eg2Var.getMessageObject().P1 != 0) {
            boolean z = eg2Var.getMessageObject().P1 == eg2Var.getMessageObject().Q1;
            switch (Math.max(eg2Var.getMessageObject().P1, eg2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = l8c.s2[0];
                        break;
                    } else {
                        textPaint = l8c.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = l8c.s2[1];
                        break;
                    } else {
                        textPaint = l8c.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = l8c.s2[2];
                        break;
                    } else {
                        textPaint = l8c.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = l8c.s2[3];
                        break;
                    } else {
                        textPaint = l8c.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = l8c.s2[4];
                        break;
                    } else {
                        textPaint = l8c.s2[5];
                        break;
                    }
                default:
                    textPaint = l8c.s2[5];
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
            CharSequence N3 = cn.N3(editText, iArr);
            if (iArr[0] > 0) {
                i = lu1Var.getEditField().getLayout().getLineTop(lu1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                lu1Var.getEditField().getLayout().getLineBottom(lu1Var.getEditField().getLayout().getLineForOffset(N3.length() + iArr[0]));
            } else {
                i = 0;
            }
            co.cloneSpans(charSequence);
            charSequence = u24.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = lu1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = lu1Var.getEditField().getLayout().getLineCount();
        int width = (int) (lu1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = co.update(2, (View) null, this.I, staticLayout);
        c6d.b(lu1Var.getEditField(), yx1Var.q1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((cn.M(10.0f) + f) - lu1Var.getEditField().getScrollY()) + i;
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
        float M = cn.M(4.0f) + f;
        this.j = M;
        if (this.H.g1()) {
            this.j = M - cn.M(12.0f);
        }
        this.y = f + lu1Var.getEditField().getMeasuredHeight();
        ci7 ci7Var = (ci7) eg2Var.getMessageObject().C2.get(0);
        this.F = ci7Var;
        StaticLayout staticLayout3 = ci7Var.e;
        int i5 = l8c.Qc;
        double h = or2.h(l8c.u0(i5, this.O));
        int i6 = l8c.Fe;
        if (Math.abs(h - or2.h(l8c.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = l8c.u0(i6, this.O);
        this.N = l8c.u0(i5, this.O);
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
                    spannableString2.setSpan(new d33((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new d33((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((ci7) eg2Var.getMessageObject().C2.get(0)).e.getWidth();
        boolean z3 = (eg2Var.getMessageObject().R1() == 0 || eg2Var.Y7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            p5b p5bVar = ((th2[]) yx1Var.g0.b)[0].c;
            c6d.b(p5bVar, yx1Var.q1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) p5bVar.getParent()).getWidth();
            p5b p5bVar2 = ((th2[]) yx1Var.g0.b)[0].d;
            c6d.b(p5bVar2, yx1Var.q1, this.P);
            float f4 = this.P.y;
            this.h = p5bVar.getTextColor();
            this.i = p5bVar2.getTextColor();
            this.j -= cn.M(46.0f);
        }
        this.U = uo9Var.getPaddingBottom() - (yx1Var.Id - lu1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, cn.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = eg2Var.getMessageObject().m1;
        lu1Var.getEditField().setAlpha(0.0f);
        lu1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = eg2Var.Y7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && eg2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = eg2Var.Y7.getWidth() - eg2Var.Y7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new im(this, lu1Var, hh7Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        hh7Var.a.add(this);
        hh7Var.a();
        hh7Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new zm5(this, hh7Var, eg2Var, lu1Var, yx1Var));
        if (yxa.o() != 2 || (R1 = eg2Var.R1(true)) == null) {
            return;
        }
        int u0 = l8c.u0(l8c.De, this.O);
        Rect rect = R1.o;
        if (R1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(R1.b(50.0f), R1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(R1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            R1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            R1.c(canvas, paint3);
            R1.F = new NinePatchDrawable(createBitmap, fjf.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            R1.setBounds(rect);
        }
        if (R1.G != u0) {
            R1.G = u0;
            R1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = R1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((fi7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((fi7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // gh7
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
        lg2 lg2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        hh7 hh7Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        fi7 fi7Var;
        yx1 yx1Var;
        float f15;
        eg2 eg2Var;
        float f16;
        float f17;
        float f18;
        float f19;
        u5c u5cVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        yx1 yx1Var2;
        float f27;
        int i2;
        float f28;
        int i3;
        lg2 lg2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        eg2 eg2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        ci7 ci7Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int u0;
        fi7 fi7Var2;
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
        uo9 uo9Var = this.t;
        float y = uo9Var.getY();
        hh7 hh7Var2 = this.u;
        float y2 = (y - hh7Var2.getY()) + uo9Var.getMeasuredHeight();
        float x = this.z - hh7Var2.getX();
        float y3 = this.A - hh7Var2.getY();
        eg2 eg2Var3 = this.s;
        int textX = eg2Var3.getTextX();
        lg2 lg2Var3 = eg2Var3.Hb;
        ImageReceiver imageReceiver2 = eg2Var3.b8;
        ArrayList arrayList2 = eg2Var3.sc;
        this.J = textX;
        this.K = eg2Var3.getTextY();
        if (eg2Var3.getMessageObject().m1 == this.x) {
            float x2 = (uo9Var.getX() + eg2Var3.getX()) - hh7Var2.getX();
            float top = ((uo9Var.getTop() + (eg2Var3.getPaddingTop() + eg2Var3.getTop())) - hh7Var2.getY()) - (this.U - uo9Var.getPaddingBottom());
            float interpolation = gf2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float j = ax2.j(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = xyb.B(j, 2.0f, 3.0f, j * j);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = m93.g.getInterpolation(m93.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (hh7Var2.getMeasuredHeight() * f51));
            boolean z4 = eg2Var3.getBottom() - cn.M(4.0f) > uo9Var.getMeasuredHeight() && (((float) eg2Var3.getMeasuredHeight()) + top) - ((float) cn.M(8.0f)) > ((float) measuredHeight) && hh7Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = hh7Var2.getMeasuredWidth();
                float measuredHeight2 = hh7Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                lg2Var = lg2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                hh7Var = hh7Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, j38.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                lg2Var = lg2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                hh7Var = hh7Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = uo9Var.getY();
            yx1 yx1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + yx1Var3.X9) - hh7Var.getY()) - cn.M(f8), hh7Var.getMeasuredWidth(), hh7Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + eg2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = eg2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - hh7Var.getY()) * f53);
            float f54 = xyb.f(backgroundDrawableTop, eg2Var3.getBackgroundDrawableBottom() - eg2Var3.getBackgroundDrawableTop(), f14, (this.y - hh7Var.getY()) * f53);
            int M = (int) ((cn.M(4.0f) * f7) + f4 + eg2Var3.getBackgroundDrawableRight());
            fi7 fi7Var3 = this.k;
            float f55 = f12;
            fh7 R1 = !fi7Var3.S2() ? eg2Var3.R1(true) : null;
            if (R1 != null) {
                f15 = f14;
                eg2Var3.setBackgroundTopY(hh7Var.getTop() - uo9Var.getTop());
                Drawable k = R1.k();
                if (f6 != 1.0f) {
                    fi7Var = fi7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    yx1Var = yx1Var3;
                    if (ninePatchDrawable != null) {
                        eg2Var = eg2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f55 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                            k.draw(canvas2);
                            k.setAlpha(j38.d4);
                        }
                        R1.setAlpha((int) (f6 * 255.0f));
                        R1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                        R1.I = true;
                        R1.draw(canvas2);
                        R1.I = false;
                        R1.setAlpha(j38.d4);
                    }
                } else {
                    fi7Var = fi7Var3;
                    yx1Var = yx1Var3;
                }
                eg2Var = eg2Var3;
                if (k != null) {
                }
                R1.setAlpha((int) (f6 * 255.0f));
                R1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                R1.I = true;
                R1.draw(canvas2);
                R1.I = false;
                R1.setAlpha(j38.d4);
            } else {
                fi7Var = fi7Var3;
                yx1Var = yx1Var3;
                f15 = f14;
                eg2Var = eg2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (R1 != null) {
                if (fi7Var.a4()) {
                    canvas2.clipRect(cn.M(4.0f) + backgroundDrawableLeft, cn.M(4.0f) + y5, M - cn.M(10.0f), f54 - cn.M(4.0f));
                } else {
                    canvas2.clipRect(cn.M(4.0f) + backgroundDrawableLeft, cn.M(4.0f) + y5, M - cn.M(4.0f), f54 - cn.M(4.0f));
                }
            }
            float x3 = (uo9Var.getX() + eg2Var.getLeft()) - hh7Var.getX();
            float z5 = rl4.z(y3, f10, f53, f11);
            canvas2.translate(x3, z5);
            eg2 eg2Var4 = eg2Var;
            eg2Var4.B1(f6, canvas2, false);
            eg2Var4.i1(canvas2, f6);
            eg2Var4.V0(canvas2, f6);
            eg2Var4.R0(f6, canvas2, false);
            eg2Var4.r1(canvas2, f6, null);
            eg2Var4.W0(canvas2, f6);
            eg2Var4.f1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                yx1 yx1Var4 = yx1Var;
                ((th2[]) yx1Var4.g0.b)[0].c.setAlpha(0.0f);
                ((th2[]) yx1Var4.g0.b)[0].d.setAlpha(0.0f);
                int M2 = cn.M(10.0f);
                float x4 = this.e - hh7Var.getX();
                float y6 = this.g - hh7Var.getY();
                i2 = M;
                float f56 = f4 + eg2Var4.c8;
                f16 = backgroundDrawableLeft;
                float f57 = eg2Var4.d8 + f11;
                ss9 ss9Var = eg2Var4.x8;
                if (ss9Var == null) {
                    ss9Var = new ss9(eg2Var4);
                    eg2Var4.x8 = ss9Var;
                }
                ss9Var.a(eg2Var4.getMessageObject(), eg2Var4.getCurrentUser(), eg2Var4.getCurrentChat(), this.O, 0);
                boolean d6 = fi7Var.d6();
                f19 = f10;
                h8c h8cVar = this.O;
                if (d6) {
                    u0 = l8c.u0(l8c.Id, h8cVar);
                    f38 = x4;
                    b(l8c.Gd);
                } else {
                    f38 = x4;
                    ss9 ss9Var2 = eg2Var4.x8;
                    if (ss9Var2 != null) {
                        u0 = ss9Var2.I.c;
                    } else if (fi7Var.a4()) {
                        u0 = l8c.u0(l8c.Nb, h8cVar);
                        b(l8c.Lb);
                    } else {
                        u0 = l8c.u0(l8c.Hd, h8cVar);
                        b(l8c.Fd);
                    }
                }
                if (fi7Var.d6()) {
                    f18 = f53;
                    f20 = f54;
                    fi7Var2 = fi7Var;
                    f17 = y5;
                    ss9 ss9Var3 = eg2Var4.x8;
                    if (ss9Var3 != null) {
                        u02 = ss9Var3.I.c;
                    } else {
                        if (fi7Var2.L2()) {
                            fi7 fi7Var4 = fi7Var2.C;
                            if (fi7Var4.D == 0 || !TextUtils.isEmpty(fi7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = fi7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    u02 = l8c.u0(l8c.Ob, h8cVar);
                                }
                            }
                        }
                        u02 = l8c.u0(l8c.Pb, h8cVar);
                    }
                } else if (!fi7Var.a4()) {
                    f18 = f53;
                    f20 = f54;
                    fi7Var2 = fi7Var;
                    f17 = y5;
                    if (!fi7Var2.q4()) {
                        int u03 = l8c.u0(l8c.Jd, h8cVar);
                        if (!fi7Var2.m2) {
                            if (fi7Var2.L2()) {
                                fi7 fi7Var5 = fi7Var2.C;
                                if (fi7Var5.D != 0) {
                                }
                                if (!(fi7.r1(fi7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!eg2Var4.V7) {
                                u03 = l8c.u0(l8c.Kd, h8cVar);
                                f43 = 0.6f;
                                u02 = or2.f(f43, u03, l8c.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = or2.f(f43, u03, l8c.b(u03, u0));
                    }
                    u02 = u0;
                } else if (fi7Var.q4()) {
                    f18 = f53;
                    f20 = f54;
                    fi7Var2 = fi7Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = l8c.u0(l8c.Ob, h8cVar);
                    fi7Var2 = fi7Var;
                    f17 = y5;
                    if (fi7Var2.m2) {
                        f18 = f53;
                    } else {
                        if (fi7Var2.L2()) {
                            fi7 fi7Var6 = fi7Var2.C;
                            f18 = f53;
                            if (fi7Var6.D != 0) {
                            }
                            if (!(fi7.r1(fi7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!eg2Var4.V7) {
                            i7 = l8c.u0(l8c.Pb, h8cVar);
                            f44 = 0.6f;
                            f20 = f54;
                            u02 = or2.f(f44, i7, l8c.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = f54;
                    u02 = or2.f(f44, i7, l8c.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                l8c.T2.setColor(or2.f(f27, this.i, u02));
                l8c.S2.setColor(or2.f(f27, this.h, u0));
                float M3 = eg2Var4.l8 ? f38 - cn.M(44.0f) : f38;
                f26 = f55;
                float V1 = cn.V1(M3, f56, f26);
                float V12 = cn.V1((cn.M(12.0f) * f27) + y6, f57, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f56;
                    float M4 = cn.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f56;
                }
                RectF rectF2 = cn.P;
                rectF2.set(M3, y6, this.f + M3, cn.M(35.0f) + y6);
                rectF2.offset(0.0f, cn.M(12.0f) * f27);
                RectF rectF3 = eg2Var4.lb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, z5);
                RectF rectF5 = this.Q;
                cn.Z1(f26, rectF2, rectF4, rectF5);
                f21 = z5;
                f25 = f52;
                fi7 fi7Var7 = fi7Var2;
                float f58 = f6;
                eg2Var4.x8.e(canvas, rectF5, f58, eg2Var4.V7, eg2Var4.getMessageObject().d6());
                canvas2 = canvas;
                eg2Var4.x8.f(canvas2, rectF5, f58);
                if (eg2Var4.l8) {
                    canvas2.save();
                    float V13 = cn.V1(cn.M(35.0f), Math.min(rectF5.height() - cn.M(10.0f), l8c.T2.getTextSize() + l8c.S2.getTextSize() + cn.M(eg2Var4.V7 ? f8 : 7.0f)), f26);
                    float V14 = cn.V1(V1, rectF5.left + cn.M(8.0f), f26);
                    float f59 = rectF5.top;
                    if (!eg2Var4.V7 || (staticLayout = eg2Var4.Z7) == null) {
                        f40 = f58;
                    } else {
                        f40 = f58;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float V15 = cn.V1(V12, f59 + cn.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.h0(V14, V15, V13, V13);
                            imageReceiver3.g(canvas2);
                            canvas2.restore();
                            f41 = V13;
                        }
                    }
                    i6 = 0;
                    float V152 = cn.V1(V12, f59 + cn.M(i6 + 5), f26);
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
                float f61 = -(fi7Var7.d6() ? cn.M(6.0f) : cn.M(1.0f));
                float M5 = fi7Var7.d6() ? cn.M(1.0f) : cn.M(f8);
                float f62 = (f39 - eg2Var4.j8) + f61;
                float V16 = cn.V1(M3, (f39 - this.L) + f61, f26) + (eg2Var4.l8 ? cn.M(f8) + f41 : 0.0f);
                if (eg2Var4.Y7 != null) {
                    canvas2.save();
                    canvas2.translate(V16, (M5 * f26) + V12);
                    int alpha = l8c.S2.getAlpha();
                    l8c.S2.setAlpha((int) (alpha * f26));
                    eg2Var4.Y7.draw(canvas2);
                    l8c.S2.setAlpha(alpha);
                    p5b p5bVar = ((th2[]) yx1Var4.g0.b)[0].c;
                    f23 = f40;
                    yx1Var2 = yx1Var4;
                    rectF = rectF5;
                    f42 = f60;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, p5bVar.getWidth(), p5bVar.getHeight(), (int) (f7 * 255.0f), 31);
                    p5bVar.setAlpha(1.0f);
                    p5bVar.draw(canvas2);
                    p5bVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    yx1Var2 = yx1Var4;
                    f23 = f40;
                    f42 = f60;
                }
                if (eg2Var4.V7 && eg2Var4.R7 != null) {
                    if (eg2Var4.x8.h() != eg2Var4.O7) {
                        Drawable drawable = eg2Var4.R7;
                        int h = eg2Var4.x8.h();
                        eg2Var4.O7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    eg2Var4.R7.setBounds((int) (((rectF.right - f42) - cn.M((!eg2Var4.L ? 1 : 0) + 2)) - eg2Var4.R7.getIntrinsicWidth()), (int) (rectF.top + cn.M((!eg2Var4.L ? 1 : 0) + 2)), (int) ((rectF.right - f42) - cn.M((!eg2Var4.L ? 1 : 0) + 2)), (int) (rectF.top + cn.M((!eg2Var4.L ? 1 : 0) + 2) + eg2Var4.R7.getIntrinsicHeight()));
                    eg2Var4.R7.setAlpha((int) (f26 * 255.0f));
                    eg2Var4.R7.draw(canvas2);
                }
                if (eg2Var4.Z7 != null) {
                    canvas2.save();
                    float V17 = cn.V1(cn.M(19.0f), l8c.S2.getTextSize() + cn.M(4.0f) + M5, f26) + V12;
                    if (eg2Var4.V7 && eg2Var4.l8) {
                        f62 -= cn.M(f9);
                    }
                    if (eg2Var4.l8 && (!eg2Var4.V7 || eg2Var4.k8)) {
                        f62 = f41 + cn.M(f8) + f62;
                    }
                    float f63 = f62;
                    if (eg2Var4.W7 && eg2Var4.X7 != null) {
                        float V18 = cn.V1(M3 - eg2Var4.j8, f63, f26);
                        eg2Var4.X7.e((int) V18, cn.M(f9) + ((int) V17), cn.M(12.0f), cn.M(12.0f));
                        l8c.V1.setColor(l8c.u0(fi7Var7.a4() ? l8c.Eb : l8c.ld, h8cVar));
                        canvas2.drawCircle(V18 + cn.M(6.0f), cn.M(8.0f) + V17, cn.M(5.0f), l8c.V1);
                        eg2Var4.X7.h(-1, fi7Var7.a4() ? l8c.kc : l8c.ie, l8c.e7);
                        CheckBoxBase checkBoxBase = eg2Var4.X7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        eg2Var4.X7.a(canvas2);
                    }
                    if (eg2Var4.W7) {
                        f63 += cn.M(16.0f);
                    }
                    if (eg2Var4.k8 && eg2Var4.j8 > 0) {
                        f63 = ((rectF.right - cn.M(8.0f)) - eg2Var4.Z7.getWidth()) - f42;
                    }
                    canvas2.translate(cn.V1(M3 - eg2Var4.j8, f63, f26), V17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    y8b.d(canvas2, arrayList3);
                    u5cVar = this;
                    f24 = f5;
                    co.drawAnimatedEmojis(canvas2, eg2Var4.Z7, eg2Var4.ab, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    eg2Var4.Z7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        y8b y8bVar = (y8b) obj;
                        boolean z6 = y8bVar.p;
                        y8bVar.p = false;
                        if (z6) {
                            y8bVar.h(eg2Var4.Z7.getPaint().getColor());
                        }
                        y8bVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    u5cVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                u5cVar = this;
                f20 = f54;
                f21 = z5;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f55;
                yx1Var2 = yx1Var;
                f27 = f15;
                i2 = M;
            }
            canvas2.save();
            if (eg2Var4.getMessageObject() == null || eg2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + cn.M(4.0f), f17 + cn.M(4.0f), i2 - cn.M(4.0f), f20 - cn.M(4.0f));
            }
            float f64 = (u5cVar.D * f7) + f26;
            canvas2.save();
            float f65 = f13 * f7;
            float z7 = rl4.z(f24, f25, f26, f65);
            float f66 = f22 * f18;
            ArrayList arrayList4 = eg2Var4.getMessageObject().C2;
            ci7 ci7Var2 = u5cVar.F;
            lg2 lg2Var4 = lg2Var;
            canvas2.translate(z7, ((ci7Var2.r(arrayList4, lg2Var4) + f19) * f27) + f66);
            float f67 = f64 * 1.0f;
            canvas2.scale(f64, f67, 0.0f, 0.0f);
            int i9 = u5cVar.M;
            boolean z8 = u5cVar.p;
            int i10 = u5cVar.N;
            boolean z9 = u5cVar.n;
            StaticLayout staticLayout2 = u5cVar.q;
            if (!z9) {
                f28 = f67;
                i3 = i9;
                lg2Var2 = lg2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                eg2Var2 = eg2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f65;
                f33 = f64;
                ci7Var = ci7Var2;
                staticLayout2.draw(canvas2);
                co.drawAnimatedEmojis(canvas2, u5cVar.q, u5cVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z8) {
                int color = staticLayout2.getPaint().getColor();
                float f68 = f23;
                staticLayout2.getPaint().setColor(or2.f(f68, i9, i10));
                z2 = z9;
                z = z8;
                lg2Var2 = lg2Var4;
                i4 = i10;
                f28 = f67;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                f31 = f68;
                ci7Var = ci7Var2;
                float f69 = f2;
                f33 = f64;
                f29 = f27;
                eg2Var2 = eg2Var4;
                f32 = f65;
                co.drawAnimatedEmojis(canvas, u5cVar.q, u5cVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f69;
            } else {
                ci7Var = ci7Var2;
                float f70 = f2;
                f33 = f64;
                f28 = f67;
                i3 = i9;
                lg2Var2 = lg2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                eg2Var2 = eg2Var4;
                f31 = f23;
                f32 = f65;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f70 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                co.drawAnimatedEmojis(canvas2, u5cVar.q, u5cVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f70);
                f30 = f70;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = u5cVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(rl4.z(f24, u5cVar.m, f26, f32), ((ci7Var.r(eg2Var2.getMessageObject().C2, lg2Var2) + f19) * f29) + f66);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(or2.p(or2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(rl4.z(f13, f24, f7, (uo9Var.getX() + eg2Var2.getLeft()) - hh7Var.getX()), f21);
                canvas2.scale(f34, f35, eg2Var2.getTextX(), eg2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = l8c.i2.getColor();
                l8c.i2.setColor(i5);
                ArrayList arrayList5 = eg2Var2.getMessageObject().C2;
                eg2 eg2Var5 = eg2Var2;
                float f71 = eg2Var5.x0;
                lg2 lg2Var5 = eg2Var5.Hb;
                if (lg2Var5.o2) {
                    float f72 = lg2Var5.q2;
                    float f73 = lg2Var5.N1;
                    f37 = 1.0f;
                    f71 = (f71 * f73) + ((1.0f - f73) * f72);
                } else {
                    f37 = 1.0f;
                }
                float f74 = f71;
                float f75 = eg2Var5.r0;
                fi7 fi7Var8 = eg2Var5.W5;
                f36 = 0.0f;
                float f76 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                eg2Var5.g1(f75, f74, canvas3, arrayList5, fi7Var8 == null ? 0.0f : fi7Var8.y2, true, f76, false, true, false, false);
                canvas2 = canvas3;
                eg2Var5.K0(canvas2, f76);
                if (l8c.i2.getColor() != color3) {
                    l8c.i2.setColor(color3);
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
                Matrix matrix = u5cVar.v;
                matrix.setTranslate(f36, f77);
                u5cVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f77, hh7Var.getMeasuredWidth(), hh7Var.getMeasuredHeight(), u5cVar.w);
                canvas2.restore();
            }
            float f78 = u5cVar.a;
            float f79 = f78 > 0.4f ? f37 : f78 / 0.4f;
            lu1 lu1Var = u5cVar.H;
            if (f79 == f37) {
                lu1Var.setTextTransitionIsRunning(z3);
            }
            if (lu1Var.getSendButton().getVisibility() != 0 || f79 >= f37) {
                return;
            }
            View sendButton = lu1Var.getSendButton();
            lw1 lw1Var = yx1Var2.q1;
            PointF pointF = u5cVar.P;
            c6d.b(sendButton, lw1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - hh7Var.getX(), pointF.y - hh7Var.getY());
            View sendButton2 = lu1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f79) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return l8c.u0(i, this.O);
    }
}
