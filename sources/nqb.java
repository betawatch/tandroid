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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nqb implements a77 {
    public final float A;
    public final ov1 B;
    public final LinearGradient C;
    public final float D;
    public final on E;
    public final x77 F;
    public final NinePatchDrawable G;
    public final as1 H;
    public final cm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final ysb O;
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
    public final a87 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final yc2 s;
    public final tb9 t;
    public final b77 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public nqb(yc2 yc2Var, ov1 ov1Var, tb9 tb9Var, b77 b77Var, ysb ysbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        z67 O1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new on((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = ysbVar;
        if (yc2Var.getMessageObject().B2 == null || yc2Var.getMessageObject().B2.size() > 1 || yc2Var.getMessageObject().B2.isEmpty() || ((x77) yc2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = yc2Var;
        this.t = tb9Var;
        this.u = b77Var;
        this.B = ov1Var;
        as1 as1Var = ov1Var.a0;
        this.H = as1Var;
        if (as1Var == null || as1Var.getEditField() == null || as1Var.getEditField().getLayout() == null) {
            return;
        }
        as1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = yc2Var.getMessageObject();
        if (!yc2Var.getTransitionParams().w0) {
            yc2Var.draw(new Canvas());
        }
        yc2Var.setEnterTransitionInProgress(true);
        Editable editText = as1Var.getEditText();
        CharSequence charSequence = yc2Var.getMessageObject().v;
        this.n = false;
        this.o = as1Var.E6 != 0 && SystemClock.uptimeMillis() - as1Var.E6 < 1500;
        as1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = ctb.o2;
        Typeface typeface = gl.a;
        if (yc2Var.getMessageObject().P1 != 0) {
            boolean z = yc2Var.getMessageObject().P1 == yc2Var.getMessageObject().Q1;
            switch (Math.max(yc2Var.getMessageObject().P1, yc2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = ctb.y2[0];
                        break;
                    } else {
                        textPaint = ctb.y2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = ctb.y2[1];
                        break;
                    } else {
                        textPaint = ctb.y2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = ctb.y2[2];
                        break;
                    } else {
                        textPaint = ctb.y2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = ctb.y2[3];
                        break;
                    } else {
                        textPaint = ctb.y2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = ctb.y2[4];
                        break;
                    } else {
                        textPaint = ctb.y2[5];
                        break;
                    }
                default:
                    textPaint = ctb.y2[5];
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
            CharSequence K3 = gl.K3(editText, iArr);
            if (iArr[0] > 0) {
                i = as1Var.getEditField().getLayout().getLineTop(as1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                as1Var.getEditField().getLayout().getLineBottom(as1Var.getEditField().getLayout().getLineForOffset(K3.length() + iArr[0]));
            } else {
                i = 0;
            }
            gm.cloneSpans(charSequence);
            charSequence = zw3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = as1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = as1Var.getEditField().getLayout().getLineCount();
        int width = (int) (as1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = gm.update(2, (View) null, this.I, staticLayout);
        aoc.b(as1Var.getEditField(), ov1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((gl.M(10.0f) + f) - as1Var.getEditField().getScrollY()) + i;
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
        float M = gl.M(4.0f) + f;
        this.j = M;
        if (this.H.a1()) {
            this.j = M - gl.M(12.0f);
        }
        this.y = f + as1Var.getEditField().getMeasuredHeight();
        x77 x77Var = (x77) yc2Var.getMessageObject().B2.get(0);
        this.F = x77Var;
        StaticLayout staticLayout3 = x77Var.e;
        int i5 = ctb.Wc;
        double h = yn2.h(ctb.v0(i5, this.O));
        int i6 = ctb.Le;
        if (Math.abs(h - yn2.h(ctb.v0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = ctb.v0(i6, this.O);
        this.N = ctb.v0(i5, this.O);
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
                    spannableString2.setSpan(new jz2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new jz2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((x77) yc2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (yc2Var.getMessageObject().N1() == 0 || yc2Var.Q7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            dra draVar = ((je2[]) ov1Var.c0.b)[0].c;
            aoc.b(draVar, ov1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) draVar.getParent()).getWidth();
            dra draVar2 = ((je2[]) ov1Var.c0.b)[0].d;
            aoc.b(draVar2, ov1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = draVar.getTextColor();
            this.i = draVar2.getTextColor();
            this.j -= gl.M(46.0f);
        }
        this.U = tb9Var.getPaddingBottom() - (ov1Var.sd - as1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, gl.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = yc2Var.getMessageObject().m1;
        as1Var.getEditField().setAlpha(0.0f);
        as1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = yc2Var.Q7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && yc2Var.Q7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = yc2Var.Q7.getWidth() - yc2Var.Q7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new mk(this, as1Var, b77Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        b77Var.a.add(this);
        b77Var.a();
        b77Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new md5(this, b77Var, yc2Var, as1Var, ov1Var));
        if (vja.o() != 2 || (O1 = yc2Var.O1(true)) == null) {
            return;
        }
        int v0 = ctb.v0(ctb.Je, this.O);
        Rect rect = O1.o;
        if (O1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(O1.b(50.0f), O1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(O1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            O1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            O1.c(canvas, paint3);
            O1.F = new NinePatchDrawable(createBitmap, j0f.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            O1.setBounds(rect);
        }
        if (O1.G != v0) {
            O1.G = v0;
            O1.F.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = O1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e3, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03fb, code lost:
    
        if ((a87.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x044c, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0464, code lost:
    
        if ((a87.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0246  */
    @Override // a77
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas) {
        float f;
        float f2;
        Canvas canvas2;
        int i;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        ArrayList arrayList;
        fd2 fd2Var;
        float f10;
        float f11;
        float f12;
        b77 b77Var;
        float f13;
        a87 a87Var;
        ov1 ov1Var;
        float f14;
        yc2 yc2Var;
        int i2;
        float f15;
        float f16;
        float f17;
        float f18;
        nqb nqbVar;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        ov1 ov1Var2;
        float f26;
        float f27;
        int i3;
        fd2 fd2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f28;
        yc2 yc2Var2;
        float f29;
        float f30;
        float f31;
        float f32;
        x77 x77Var;
        float f33;
        float f34;
        int i5;
        int i6;
        float f35;
        float f36;
        float f37;
        int v0;
        a87 a87Var2;
        int v02;
        float f38;
        float f39;
        float f40;
        RectF rectF;
        float f41;
        int i7;
        StaticLayout staticLayout;
        float f42;
        int i8;
        float f43;
        tb9 tb9Var = this.t;
        float y = tb9Var.getY();
        b77 b77Var2 = this.u;
        float y2 = (y - b77Var2.getY()) + tb9Var.getMeasuredHeight();
        float x = this.z - b77Var2.getX();
        float y3 = this.A - b77Var2.getY();
        yc2 yc2Var3 = this.s;
        int textX = yc2Var3.getTextX();
        fd2 fd2Var3 = yc2Var3.vb;
        ImageReceiver imageReceiver2 = yc2Var3.T7;
        ArrayList arrayList2 = yc2Var3.gc;
        this.J = textX;
        this.K = yc2Var3.getTextY();
        if (yc2Var3.getMessageObject().m1 == this.x) {
            float x2 = (tb9Var.getX() + yc2Var3.getX()) - b77Var2.getX();
            float top = ((tb9Var.getTop() + (yc2Var3.getPaddingTop() + yc2Var3.getTop())) - b77Var2.getY()) - (this.U - tb9Var.getPaddingBottom());
            float interpolation = cc2.V.getInterpolation(this.a);
            float f44 = this.a;
            float f45 = f44 > 0.4f ? 1.0f : f44 / 0.4f;
            float f46 = 1.0f - f45;
            float f47 = f45;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f44 / 0.14f);
                float max = Math.max(0.0f, Math.min(1.0f, (this.a - 0.08f) / 0.16f));
                f = min;
                f2 = nsb.B(max, 2.0f, 3.0f, max * max);
            } else {
                f = f46;
                f2 = f47;
            }
            float interpolation2 = q53.g.getInterpolation(q53.h.getInterpolation(this.a));
            float f48 = this.J + x2;
            float f49 = this.K + top;
            float f50 = 1.0f - interpolation2;
            int measuredHeight = (int) ((y2 * interpolation2) + (b77Var2.getMeasuredHeight() * f50));
            boolean z3 = yc2Var3.getBottom() - gl.M(4.0f) > tb9Var.getMeasuredHeight() && (((float) yc2Var3.getMeasuredHeight()) + top) - ((float) gl.M(8.0f)) > ((float) measuredHeight) && b77Var2.getMeasuredHeight() > 0;
            if (z3) {
                float max2 = Math.max(0.0f, top);
                float measuredWidth = b77Var2.getMeasuredWidth();
                float measuredHeight2 = b77Var2.getMeasuredHeight();
                arrayList = arrayList2;
                f11 = interpolation2;
                f5 = x2;
                i = measuredHeight;
                f3 = x;
                f4 = f48;
                f7 = 3.0f;
                f9 = interpolation;
                fd2Var = fd2Var3;
                f10 = f47;
                b77Var = b77Var2;
                f13 = top;
                canvas2 = canvas;
                f6 = f50;
                imageReceiver = imageReceiver2;
                f12 = f49;
                f8 = 2.0f;
                canvas2.saveLayerAlpha(0.0f, max2, measuredWidth, measuredHeight2, nr7.d4, 31);
            } else {
                canvas2 = canvas;
                i = measuredHeight;
                f3 = x;
                f4 = f48;
                f5 = x2;
                f6 = f50;
                f7 = 3.0f;
                f8 = 2.0f;
                f9 = interpolation;
                imageReceiver = imageReceiver2;
                arrayList = arrayList2;
                fd2Var = fd2Var3;
                f10 = f47;
                f11 = interpolation2;
                f12 = f49;
                b77Var = b77Var2;
                f13 = top;
            }
            canvas2.save();
            float y4 = tb9Var.getY();
            ov1 ov1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + ov1Var3.R9) - b77Var.getY()) - gl.M(f7), b77Var.getMeasuredWidth(), b77Var.getMeasuredHeight());
            canvas2.save();
            float f51 = this.l;
            float backgroundDrawableLeft = f5 + yc2Var3.getBackgroundDrawableLeft() + ((f3 - (f4 - f51)) * f6);
            float backgroundDrawableTop = yc2Var3.getBackgroundDrawableTop() + f13;
            float f52 = 1.0f - f9;
            float y5 = (backgroundDrawableTop * f9) + ((this.j - b77Var.getY()) * f52);
            float u = mm9.u(backgroundDrawableTop, yc2Var3.getBackgroundDrawableBottom() - yc2Var3.getBackgroundDrawableTop(), f9, (this.y - b77Var.getY()) * f52);
            int M = (int) ((gl.M(4.0f) * f6) + f5 + yc2Var3.getBackgroundDrawableRight());
            a87 a87Var3 = this.k;
            float f53 = f11;
            z67 O1 = !a87Var3.I2() ? yc2Var3.O1(true) : null;
            if (O1 != null) {
                f14 = f9;
                yc2Var3.setBackgroundTopY(b77Var.getTop() - tb9Var.getTop());
                Drawable k = O1.k();
                if (f10 != 1.0f) {
                    a87Var = a87Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    ov1Var = ov1Var3;
                    if (ninePatchDrawable != null) {
                        yc2Var = yc2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f53 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                            k.draw(canvas2);
                            k.setAlpha(nr7.d4);
                        }
                        O1.setAlpha((int) (f10 * 255.0f));
                        O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                        O1.I = true;
                        O1.draw(canvas2);
                        O1.I = false;
                        O1.setAlpha(nr7.d4);
                    }
                } else {
                    a87Var = a87Var3;
                    ov1Var = ov1Var3;
                }
                yc2Var = yc2Var3;
                if (k != null) {
                }
                O1.setAlpha((int) (f10 * 255.0f));
                O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                O1.I = true;
                O1.draw(canvas2);
                O1.I = false;
                O1.setAlpha(nr7.d4);
            } else {
                a87Var = a87Var3;
                ov1Var = ov1Var3;
                f14 = f9;
                yc2Var = yc2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (O1 != null) {
                if (a87Var.O3()) {
                    canvas2.clipRect(gl.M(4.0f) + backgroundDrawableLeft, gl.M(4.0f) + y5, M - gl.M(10.0f), u - gl.M(4.0f));
                } else {
                    canvas2.clipRect(gl.M(4.0f) + backgroundDrawableLeft, gl.M(4.0f) + y5, M - gl.M(4.0f), u - gl.M(4.0f));
                }
            }
            float x3 = (tb9Var.getX() + yc2Var.getLeft()) - b77Var.getX();
            float A = of4.A(y3, f12, f52, f13);
            canvas2.translate(x3, A);
            yc2 yc2Var4 = yc2Var;
            yc2Var4.A1(f10, canvas2, false);
            yc2Var4.h1(canvas2, f10);
            yc2Var4.U0(canvas2, f10);
            yc2Var4.Q0(f10, canvas2, false);
            yc2Var4.q1(canvas2, f10, null);
            yc2Var4.V0(canvas2, f10);
            yc2Var4.e1(canvas2, f10);
            canvas2.restore();
            if (this.c) {
                ov1 ov1Var4 = ov1Var;
                ((je2[]) ov1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((je2[]) ov1Var4.c0.b)[0].d.setAlpha(0.0f);
                int M2 = gl.M(10.0f);
                float x4 = this.e - b77Var.getX();
                float y6 = this.g - b77Var.getY();
                i2 = M;
                float f54 = f5 + yc2Var4.U7;
                f15 = backgroundDrawableLeft;
                float f55 = yc2Var4.V7 + f13;
                tf9 tf9Var = yc2Var4.p8;
                if (tf9Var == null) {
                    tf9Var = new tf9(yc2Var4);
                    yc2Var4.p8 = tf9Var;
                }
                tf9Var.a(yc2Var4.getMessageObject(), yc2Var4.getCurrentUser(), yc2Var4.getCurrentChat(), this.O, 0);
                boolean O5 = a87Var.O5();
                f18 = f12;
                ysb ysbVar = this.O;
                if (O5) {
                    v0 = ctb.v0(ctb.Od, ysbVar);
                    f37 = x4;
                    b(ctb.Md);
                } else {
                    f37 = x4;
                    tf9 tf9Var2 = yc2Var4.p8;
                    if (tf9Var2 != null) {
                        v0 = tf9Var2.I.c;
                    } else if (a87Var.O3()) {
                        v0 = ctb.v0(ctb.Tb, ysbVar);
                        b(ctb.Rb);
                    } else {
                        v0 = ctb.v0(ctb.Nd, ysbVar);
                        b(ctb.Ld);
                    }
                }
                if (a87Var.O5()) {
                    f17 = f52;
                    f19 = u;
                    a87Var2 = a87Var;
                    f16 = y5;
                    tf9 tf9Var3 = yc2Var4.p8;
                    if (tf9Var3 != null) {
                        v02 = tf9Var3.I.c;
                    } else {
                        if (a87Var2.B2()) {
                            a87 a87Var4 = a87Var2.C;
                            if (a87Var4.D == 0 || !TextUtils.isEmpty(a87Var4.z)) {
                                TLRPC.MessageMedia messageMedia = a87Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    v02 = ctb.v0(ctb.Ub, ysbVar);
                                }
                            }
                        }
                        v02 = ctb.v0(ctb.Vb, ysbVar);
                    }
                } else if (!a87Var.O3()) {
                    f17 = f52;
                    f19 = u;
                    a87Var2 = a87Var;
                    f16 = y5;
                    if (!a87Var2.e4()) {
                        int v03 = ctb.v0(ctb.Pd, ysbVar);
                        if (!a87Var2.l2) {
                            if (a87Var2.B2()) {
                                a87 a87Var5 = a87Var2.C;
                                if (a87Var5.D != 0) {
                                }
                                if (!(a87.n1(a87Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!yc2Var4.N7) {
                                v03 = ctb.v0(ctb.Qd, ysbVar);
                                f42 = 0.6f;
                                v02 = yn2.f(f42, v03, ctb.b(v03, v0));
                            }
                        }
                        f42 = 0.0f;
                        v02 = yn2.f(f42, v03, ctb.b(v03, v0));
                    }
                    v02 = v0;
                } else if (a87Var.e4()) {
                    f17 = f52;
                    f19 = u;
                    a87Var2 = a87Var;
                    f16 = y5;
                    v02 = v0;
                } else {
                    int v04 = ctb.v0(ctb.Ub, ysbVar);
                    a87Var2 = a87Var;
                    f16 = y5;
                    if (a87Var2.l2) {
                        f17 = f52;
                    } else {
                        if (a87Var2.B2()) {
                            a87 a87Var6 = a87Var2.C;
                            f17 = f52;
                            if (a87Var6.D != 0) {
                            }
                            if (!(a87.n1(a87Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f17 = f52;
                        }
                        if (!yc2Var4.N7) {
                            i8 = ctb.v0(ctb.Vb, ysbVar);
                            f43 = 0.6f;
                            f19 = u;
                            v02 = yn2.f(f43, i8, ctb.b(i8, v0));
                        }
                    }
                    i8 = v04;
                    f43 = 0.0f;
                    f19 = u;
                    v02 = yn2.f(f43, i8, ctb.b(i8, v0));
                }
                f21 = y3;
                f26 = f14;
                ctb.Z2.setColor(yn2.f(f26, this.i, v02));
                ctb.Y2.setColor(yn2.f(f26, this.h, v0));
                float M3 = yc2Var4.d8 ? f37 - gl.M(44.0f) : f37;
                f25 = f53;
                float S1 = gl.S1(M3, f54, f25);
                float S12 = gl.S1((gl.M(12.0f) * f26) + y6, f55, f26);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f38 = f54;
                    float M4 = gl.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f38 = f54;
                }
                RectF rectF2 = gl.P;
                rectF2.set(M3, y6, this.f + M3, gl.M(35.0f) + y6);
                rectF2.offset(0.0f, gl.M(12.0f) * f26);
                RectF rectF3 = yc2Var4.Za;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f5, A);
                RectF rectF5 = this.Q;
                gl.W1(f25, rectF2, rectF4, rectF5);
                f20 = A;
                f24 = f51;
                a87 a87Var7 = a87Var2;
                float f56 = f10;
                yc2Var4.p8.e(canvas, rectF5, f56, yc2Var4.N7, yc2Var4.getMessageObject().O5());
                canvas2 = canvas;
                yc2Var4.p8.f(canvas2, rectF5, f56);
                if (yc2Var4.d8) {
                    canvas2.save();
                    float S13 = gl.S1(gl.M(35.0f), Math.min(rectF5.height() - gl.M(10.0f), ctb.Z2.getTextSize() + ctb.Y2.getTextSize() + gl.M(yc2Var4.N7 ? f7 : 7.0f)), f25);
                    float S14 = gl.S1(S1, rectF5.left + gl.M(8.0f), f25);
                    float f57 = rectF5.top;
                    if (!yc2Var4.N7 || (staticLayout = yc2Var4.R7) == null) {
                        f39 = f56;
                    } else {
                        f39 = f56;
                        if (staticLayout.getLineCount() <= 1) {
                            i7 = 2;
                            float S15 = gl.S1(S12, f57 + gl.M(i7 + 5), f25);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(S14, S15, S13, S13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f40 = S13;
                        }
                    }
                    i7 = 0;
                    float S152 = gl.S1(S12, f57 + gl.M(i7 + 5), f25);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.i0(S14, S152, S13, S13);
                    imageReceiver32.h(canvas2, null);
                    canvas2.restore();
                    f40 = S13;
                } else {
                    f39 = f56;
                    f40 = 0.0f;
                }
                canvas2.save();
                float f58 = M2 * f25;
                canvas2.translate(f58, 0.0f);
                float f59 = -(a87Var7.O5() ? gl.M(6.0f) : gl.M(1.0f));
                float M5 = a87Var7.O5() ? gl.M(1.0f) : gl.M(f7);
                float f60 = (f38 - yc2Var4.b8) + f59;
                float S16 = gl.S1(M3, (f38 - this.L) + f59, f25) + (yc2Var4.d8 ? gl.M(f7) + f40 : 0.0f);
                if (yc2Var4.Q7 != null) {
                    canvas2.save();
                    canvas2.translate(S16, (M5 * f25) + S12);
                    int alpha = ctb.Y2.getAlpha();
                    ctb.Y2.setAlpha((int) (alpha * f25));
                    yc2Var4.Q7.draw(canvas2);
                    ctb.Y2.setAlpha(alpha);
                    dra draVar = ((je2[]) ov1Var4.c0.b)[0].c;
                    f22 = f39;
                    ov1Var2 = ov1Var4;
                    rectF = rectF5;
                    f41 = f58;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, draVar.getWidth(), draVar.getHeight(), (int) (f6 * 255.0f), 31);
                    draVar.setAlpha(1.0f);
                    draVar.draw(canvas2);
                    draVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    ov1Var2 = ov1Var4;
                    f22 = f39;
                    f41 = f58;
                }
                if (yc2Var4.N7 && yc2Var4.J7 != null) {
                    if (yc2Var4.p8.h() != yc2Var4.G7) {
                        Drawable drawable = yc2Var4.J7;
                        int h = yc2Var4.p8.h();
                        yc2Var4.G7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    yc2Var4.J7.setBounds((int) (((rectF.right - f41) - gl.M((!yc2Var4.J ? 1 : 0) + 2)) - yc2Var4.J7.getIntrinsicWidth()), (int) (rectF.top + gl.M((!yc2Var4.J ? 1 : 0) + 2)), (int) ((rectF.right - f41) - gl.M((!yc2Var4.J ? 1 : 0) + 2)), (int) (rectF.top + gl.M((!yc2Var4.J ? 1 : 0) + 2) + yc2Var4.J7.getIntrinsicHeight()));
                    yc2Var4.J7.setAlpha((int) (f25 * 255.0f));
                    yc2Var4.J7.draw(canvas2);
                }
                if (yc2Var4.R7 != null) {
                    canvas2.save();
                    float S17 = gl.S1(gl.M(19.0f), ctb.Y2.getTextSize() + gl.M(4.0f) + M5, f25) + S12;
                    if (yc2Var4.N7 && yc2Var4.d8) {
                        f60 -= gl.M(f8);
                    }
                    if (yc2Var4.d8 && (!yc2Var4.N7 || yc2Var4.c8)) {
                        f60 = f40 + gl.M(f7) + f60;
                    }
                    float f61 = f60;
                    if (yc2Var4.O7 && yc2Var4.P7 != null) {
                        float S18 = gl.S1(M3 - yc2Var4.b8, f61, f25);
                        yc2Var4.P7.e((int) S18, gl.M(f8) + ((int) S17), gl.M(12.0f), gl.M(12.0f));
                        ctb.X1.setColor(ctb.v0(a87Var7.O3() ? ctb.Kb : ctb.rd, ysbVar));
                        canvas2.drawCircle(S18 + gl.M(6.0f), gl.M(8.0f) + S17, gl.M(5.0f), ctb.X1);
                        yc2Var4.P7.h(-1, a87Var7.O3() ? ctb.qc : ctb.oe, ctb.k7);
                        CheckBoxBase checkBoxBase = yc2Var4.P7;
                        if (checkBoxBase.h != f26) {
                            checkBoxBase.h = f26;
                            checkBoxBase.b();
                        }
                        yc2Var4.P7.a(canvas2);
                    }
                    if (yc2Var4.O7) {
                        f61 += gl.M(16.0f);
                    }
                    if (yc2Var4.c8 && yc2Var4.b8 > 0) {
                        f61 = ((rectF.right - gl.M(8.0f)) - yc2Var4.R7.getWidth()) - f41;
                    }
                    canvas2.translate(gl.S1(M3 - yc2Var4.b8, f61, f25), S17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    lua.d(canvas2, arrayList3);
                    nqbVar = this;
                    f23 = f4;
                    gm.drawAnimatedEmojis(canvas2, yc2Var4.R7, yc2Var4.Oa, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    yc2Var4.R7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        lua luaVar = (lua) obj;
                        boolean z4 = luaVar.p;
                        luaVar.p = false;
                        if (z4) {
                            luaVar.i(yc2Var4.R7.getPaint().getColor());
                        }
                        luaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    nqbVar = this;
                    f23 = f4;
                }
                canvas2.restore();
            } else {
                i2 = M;
                f15 = backgroundDrawableLeft;
                f16 = y5;
                f17 = f52;
                f18 = f12;
                nqbVar = this;
                f19 = u;
                f20 = A;
                f21 = y3;
                f22 = f10;
                f23 = f4;
                f24 = f51;
                f25 = f53;
                ov1Var2 = ov1Var;
                f26 = f14;
            }
            canvas2.save();
            if (yc2Var4.getMessageObject() == null || yc2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f15 + gl.M(4.0f), f16 + gl.M(4.0f), i2 - gl.M(4.0f), f19 - gl.M(4.0f));
            }
            float f62 = (nqbVar.D * f6) + f25;
            canvas2.save();
            float f63 = f3 * f6;
            float A2 = of4.A(f23, f24, f25, f63);
            float f64 = f21 * f17;
            ArrayList arrayList4 = yc2Var4.getMessageObject().B2;
            x77 x77Var2 = nqbVar.F;
            fd2 fd2Var4 = fd2Var;
            canvas2.translate(A2, ((x77Var2.r(arrayList4, fd2Var4) + f18) * f26) + f64);
            float f65 = f62 * 1.0f;
            canvas2.scale(f62, f65, 0.0f, 0.0f);
            int i10 = nqbVar.M;
            boolean z5 = nqbVar.p;
            int i11 = nqbVar.N;
            boolean z6 = nqbVar.n;
            StaticLayout staticLayout2 = nqbVar.q;
            if (!z6) {
                f27 = f65;
                i3 = i10;
                fd2Var2 = fd2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                yc2Var2 = yc2Var4;
                f29 = f;
                f30 = f22;
                f31 = f63;
                f32 = f62;
                x77Var = x77Var2;
                staticLayout2.draw(canvas2);
                gm.drawAnimatedEmojis(canvas2, nqbVar.q, nqbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z5) {
                int color = staticLayout2.getPaint().getColor();
                float f66 = f22;
                staticLayout2.getPaint().setColor(yn2.f(f66, i10, i11));
                z2 = z6;
                z = z5;
                fd2Var2 = fd2Var4;
                i4 = i11;
                f27 = f65;
                i3 = i10;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f * 255.0f), 31);
                staticLayout2.draw(canvas);
                x77Var = x77Var2;
                float f67 = f;
                f32 = f62;
                f28 = f26;
                yc2Var2 = yc2Var4;
                f31 = f63;
                f30 = f66;
                gm.drawAnimatedEmojis(canvas, nqbVar.q, nqbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f67);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f29 = f67;
            } else {
                x77Var = x77Var2;
                float f68 = f;
                f32 = f62;
                f27 = f65;
                i3 = i10;
                fd2Var2 = fd2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                yc2Var2 = yc2Var4;
                f30 = f22;
                f31 = f63;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f68 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                gm.drawAnimatedEmojis(canvas2, nqbVar.q, nqbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                f29 = f68;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = nqbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(of4.A(f23, nqbVar.m, f25, f31), ((x77Var.r(yc2Var2.getMessageObject().B2, fd2Var2) + f18) * f28) + f64);
                f33 = f32;
                f34 = f27;
                canvas2.scale(f33, f34, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(yn2.o(yn2.f(f30, i3, i5), (int) (Color.alpha(color2) * f29)));
                    staticLayout3.draw(canvas2);
                    staticLayout3.getPaint().setColor(color2);
                } else {
                    i5 = i4;
                    int alpha2 = staticLayout3.getPaint().getAlpha();
                    staticLayout3.getPaint().setAlpha((int) (alpha2 * f29));
                    staticLayout3.draw(canvas2);
                    staticLayout3.getPaint().setAlpha(alpha2);
                }
                canvas2.restore();
            } else {
                f33 = f32;
                f34 = f27;
                i5 = i4;
            }
            if (z2) {
                canvas2.save();
                canvas2.translate(of4.A(f3, f23, f6, (tb9Var.getX() + yc2Var2.getLeft()) - b77Var.getX()), f20);
                canvas2.scale(f33, f34, yc2Var2.getTextX(), yc2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = ctb.o2.getColor();
                ctb.o2.setColor(i5);
                ArrayList arrayList5 = yc2Var2.getMessageObject().B2;
                yc2 yc2Var5 = yc2Var2;
                float f69 = yc2Var5.u0;
                fd2 fd2Var5 = yc2Var5.vb;
                if (fd2Var5.m2) {
                    float f70 = fd2Var5.o2;
                    float f71 = fd2Var5.L1;
                    f36 = 1.0f;
                    f69 = (f69 * f71) + ((1.0f - f71) * f70);
                } else {
                    f36 = 1.0f;
                }
                float f72 = f69;
                float f73 = yc2Var5.o0;
                a87 a87Var8 = yc2Var5.Q5;
                f35 = 0.0f;
                float f74 = f2;
                Canvas canvas3 = canvas2;
                i6 = i;
                yc2Var5.f1(f73, f72, canvas3, arrayList5, a87Var8 == null ? 0.0f : a87Var8.x2, true, f74, false, true, false, false);
                canvas2 = canvas3;
                yc2Var5.J0(canvas2, f74);
                if (ctb.o2.getColor() != color3) {
                    ctb.o2.setColor(color3);
                }
                canvas2.restore();
            } else {
                i6 = i;
                f35 = 0.0f;
                f36 = 1.0f;
            }
            canvas2.restore();
            if (z3) {
                float f75 = i6;
                Matrix matrix = nqbVar.v;
                matrix.setTranslate(f35, f75);
                nqbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f75, b77Var.getMeasuredWidth(), b77Var.getMeasuredHeight(), nqbVar.w);
                canvas2.restore();
            }
            float f76 = nqbVar.a;
            float f77 = f76 > 0.4f ? f36 : f76 / 0.4f;
            as1 as1Var = nqbVar.H;
            if (f77 == f36) {
                as1Var.setTextTransitionIsRunning(false);
            }
            if (as1Var.getSendButton().getVisibility() != 0 || f77 >= f36) {
                return;
            }
            View sendButton = as1Var.getSendButton();
            cu1 cu1Var = ov1Var2.m1;
            PointF pointF = nqbVar.P;
            aoc.b(sendButton, cu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - b77Var.getX(), pointF.y - b77Var.getY());
            View sendButton2 = as1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f36 - f77) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return ctb.v0(i, this.O);
    }
}
