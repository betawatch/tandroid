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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hpb implements b67 {
    public final float A;
    public final cv1 B;
    public final LinearGradient C;
    public final float D;
    public final pn E;
    public final x67 F;
    public final NinePatchDrawable G;
    public final pr1 H;
    public final dm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final trb O;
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
    public final a77 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final fc2 s;
    public final ra9 t;
    public final r12 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public hpb(fc2 fc2Var, cv1 cv1Var, ra9 ra9Var, r12 r12Var, trb trbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        a67 O1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new pn((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = trbVar;
        if (fc2Var.getMessageObject().B2 == null || fc2Var.getMessageObject().B2.size() > 1 || fc2Var.getMessageObject().B2.isEmpty() || ((x67) fc2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = fc2Var;
        this.t = ra9Var;
        this.u = r12Var;
        this.B = cv1Var;
        pr1 pr1Var = cv1Var.a0;
        this.H = pr1Var;
        if (pr1Var == null || pr1Var.getEditField() == null || pr1Var.getEditField().getLayout() == null) {
            return;
        }
        pr1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = fc2Var.getMessageObject();
        if (!fc2Var.getTransitionParams().w0) {
            fc2Var.draw(new Canvas());
        }
        fc2Var.setEnterTransitionInProgress(true);
        Editable editText = pr1Var.getEditText();
        CharSequence charSequence = fc2Var.getMessageObject().v;
        this.n = false;
        this.o = pr1Var.E6 != 0 && SystemClock.uptimeMillis() - pr1Var.E6 < 1500;
        pr1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = xrb.o2;
        Typeface typeface = hl.a;
        if (fc2Var.getMessageObject().P1 != 0) {
            boolean z = fc2Var.getMessageObject().P1 == fc2Var.getMessageObject().Q1;
            switch (Math.max(fc2Var.getMessageObject().P1, fc2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = xrb.y2[0];
                        break;
                    } else {
                        textPaint = xrb.y2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = xrb.y2[1];
                        break;
                    } else {
                        textPaint = xrb.y2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = xrb.y2[2];
                        break;
                    } else {
                        textPaint = xrb.y2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = xrb.y2[3];
                        break;
                    } else {
                        textPaint = xrb.y2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = xrb.y2[4];
                        break;
                    } else {
                        textPaint = xrb.y2[5];
                        break;
                    }
                default:
                    textPaint = xrb.y2[5];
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
            CharSequence K3 = hl.K3(editText, iArr);
            if (iArr[0] > 0) {
                i = pr1Var.getEditField().getLayout().getLineTop(pr1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                pr1Var.getEditField().getLayout().getLineBottom(pr1Var.getEditField().getLayout().getLineForOffset(K3.length() + iArr[0]));
            } else {
                i = 0;
            }
            hm.cloneSpans(charSequence);
            charSequence = bw3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = pr1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = pr1Var.getEditField().getLayout().getLineCount();
        int width = (int) (pr1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = hm.update(2, (View) null, this.I, staticLayout);
        xmc.b(pr1Var.getEditField(), cv1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((hl.M(10.0f) + f) - pr1Var.getEditField().getScrollY()) + i;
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
        float M = hl.M(4.0f) + f;
        this.j = M;
        if (this.H.a1()) {
            this.j = M - hl.M(12.0f);
        }
        this.y = f + pr1Var.getEditField().getMeasuredHeight();
        x67 x67Var = (x67) fc2Var.getMessageObject().B2.get(0);
        this.F = x67Var;
        StaticLayout staticLayout3 = x67Var.e;
        int i5 = xrb.Wc;
        double h = fn2.h(xrb.v0(i5, this.O));
        int i6 = xrb.Le;
        if (Math.abs(h - fn2.h(xrb.v0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = xrb.v0(i6, this.O);
        this.N = xrb.v0(i5, this.O);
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
                    spannableString2.setSpan(new qy2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new qy2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((x67) fc2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (fc2Var.getMessageObject().N1() == 0 || fc2Var.Q7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            xpa xpaVar = ((pd2[]) cv1Var.c0.b)[0].c;
            xmc.b(xpaVar, cv1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) xpaVar.getParent()).getWidth();
            xpa xpaVar2 = ((pd2[]) cv1Var.c0.b)[0].d;
            xmc.b(xpaVar2, cv1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = xpaVar.getTextColor();
            this.i = xpaVar2.getTextColor();
            this.j -= hl.M(46.0f);
        }
        this.U = ra9Var.getPaddingBottom() - (cv1Var.sd - pr1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, hl.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = fc2Var.getMessageObject().m1;
        pr1Var.getEditField().setAlpha(0.0f);
        pr1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = fc2Var.Q7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && fc2Var.Q7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = fc2Var.Q7.getWidth() - fc2Var.Q7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new nk(this, pr1Var, r12Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        ((ArrayList) r12Var.c).add(this);
        r12Var.a();
        ((ViewGroup) r12Var.d).invalidate();
        this.E.d();
        ofFloat.addListener(new nc5(this, r12Var, fc2Var, pr1Var, cv1Var));
        if (qia.o() != 2 || (O1 = fc2Var.O1(true)) == null) {
            return;
        }
        int v0 = xrb.v0(xrb.Je, this.O);
        Rect rect = O1.o;
        if (O1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(O1.b(50.0f), O1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(O1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            O1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            O1.c(canvas, paint3);
            O1.F = new NinePatchDrawable(createBitmap, eze.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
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
    
        if ((a77.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x044c, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0464, code lost:
    
        if ((a77.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0246  */
    @Override // b67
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
        mc2 mc2Var;
        float f10;
        float f11;
        float f12;
        r12 r12Var;
        float f13;
        a77 a77Var;
        cv1 cv1Var;
        float f14;
        fc2 fc2Var;
        int i2;
        float f15;
        float f16;
        float f17;
        float f18;
        hpb hpbVar;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        cv1 cv1Var2;
        float f26;
        float f27;
        int i3;
        mc2 mc2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f28;
        fc2 fc2Var2;
        float f29;
        float f30;
        float f31;
        float f32;
        x67 x67Var;
        float f33;
        float f34;
        int i5;
        int i6;
        float f35;
        float f36;
        float f37;
        int v0;
        a77 a77Var2;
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
        ra9 ra9Var = this.t;
        float y = ra9Var.getY();
        r12 r12Var2 = this.u;
        float y2 = (y - r12Var2.getY()) + ra9Var.getMeasuredHeight();
        float x = this.z - r12Var2.getX();
        float y3 = this.A - r12Var2.getY();
        fc2 fc2Var3 = this.s;
        int textX = fc2Var3.getTextX();
        mc2 mc2Var3 = fc2Var3.vb;
        ImageReceiver imageReceiver2 = fc2Var3.T7;
        ArrayList arrayList2 = fc2Var3.gc;
        this.J = textX;
        this.K = fc2Var3.getTextY();
        if (fc2Var3.getMessageObject().m1 == this.x) {
            float x2 = (ra9Var.getX() + fc2Var3.getX()) - r12Var2.getX();
            float top = ((ra9Var.getTop() + (fc2Var3.getPaddingTop() + fc2Var3.getTop())) - r12Var2.getY()) - (this.U - ra9Var.getPaddingBottom());
            float interpolation = jb2.V.getInterpolation(this.a);
            float f44 = this.a;
            float f45 = f44 > 0.4f ? 1.0f : f44 / 0.4f;
            float f46 = 1.0f - f45;
            float f47 = f45;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f44 / 0.14f);
                float max = Math.max(0.0f, Math.min(1.0f, (this.a - 0.08f) / 0.16f));
                f = min;
                f2 = irb.B(max, 2.0f, 3.0f, max * max);
            } else {
                f = f46;
                f2 = f47;
            }
            float interpolation2 = v43.g.getInterpolation(v43.h.getInterpolation(this.a));
            float f48 = this.J + x2;
            float f49 = this.K + top;
            float f50 = 1.0f - interpolation2;
            int measuredHeight = (int) ((y2 * interpolation2) + (r12Var2.getMeasuredHeight() * f50));
            boolean z3 = fc2Var3.getBottom() - hl.M(4.0f) > ra9Var.getMeasuredHeight() && (((float) fc2Var3.getMeasuredHeight()) + top) - ((float) hl.M(8.0f)) > ((float) measuredHeight) && r12Var2.getMeasuredHeight() > 0;
            if (z3) {
                float max2 = Math.max(0.0f, top);
                float measuredWidth = r12Var2.getMeasuredWidth();
                float measuredHeight2 = r12Var2.getMeasuredHeight();
                arrayList = arrayList2;
                f11 = interpolation2;
                f5 = x2;
                i = measuredHeight;
                f3 = x;
                f4 = f48;
                f7 = 3.0f;
                f9 = interpolation;
                mc2Var = mc2Var3;
                f10 = f47;
                r12Var = r12Var2;
                f13 = top;
                canvas2 = canvas;
                f6 = f50;
                imageReceiver = imageReceiver2;
                f12 = f49;
                f8 = 2.0f;
                canvas2.saveLayerAlpha(0.0f, max2, measuredWidth, measuredHeight2, lq7.d4, 31);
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
                mc2Var = mc2Var3;
                f10 = f47;
                f11 = interpolation2;
                f12 = f49;
                r12Var = r12Var2;
                f13 = top;
            }
            canvas2.save();
            float y4 = ra9Var.getY();
            cv1 cv1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + cv1Var3.R9) - r12Var.getY()) - hl.M(f7), r12Var.getMeasuredWidth(), r12Var.getMeasuredHeight());
            canvas2.save();
            float f51 = this.l;
            float backgroundDrawableLeft = f5 + fc2Var3.getBackgroundDrawableLeft() + ((f3 - (f4 - f51)) * f6);
            float backgroundDrawableTop = fc2Var3.getBackgroundDrawableTop() + f13;
            float f52 = 1.0f - f9;
            float y5 = (backgroundDrawableTop * f9) + ((this.j - r12Var.getY()) * f52);
            float u = jl9.u(backgroundDrawableTop, fc2Var3.getBackgroundDrawableBottom() - fc2Var3.getBackgroundDrawableTop(), f9, (this.y - r12Var.getY()) * f52);
            int M = (int) ((hl.M(4.0f) * f6) + f5 + fc2Var3.getBackgroundDrawableRight());
            a77 a77Var3 = this.k;
            float f53 = f11;
            a67 O1 = !a77Var3.I2() ? fc2Var3.O1(true) : null;
            if (O1 != null) {
                f14 = f9;
                fc2Var3.setBackgroundTopY(r12Var.getTop() - ra9Var.getTop());
                Drawable k = O1.k();
                if (f10 != 1.0f) {
                    a77Var = a77Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    cv1Var = cv1Var3;
                    if (ninePatchDrawable != null) {
                        fc2Var = fc2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f53 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                            k.draw(canvas2);
                            k.setAlpha(lq7.d4);
                        }
                        O1.setAlpha((int) (f10 * 255.0f));
                        O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                        O1.I = true;
                        O1.draw(canvas2);
                        O1.I = false;
                        O1.setAlpha(lq7.d4);
                    }
                } else {
                    a77Var = a77Var3;
                    cv1Var = cv1Var3;
                }
                fc2Var = fc2Var3;
                if (k != null) {
                }
                O1.setAlpha((int) (f10 * 255.0f));
                O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                O1.I = true;
                O1.draw(canvas2);
                O1.I = false;
                O1.setAlpha(lq7.d4);
            } else {
                a77Var = a77Var3;
                cv1Var = cv1Var3;
                f14 = f9;
                fc2Var = fc2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (O1 != null) {
                if (a77Var.O3()) {
                    canvas2.clipRect(hl.M(4.0f) + backgroundDrawableLeft, hl.M(4.0f) + y5, M - hl.M(10.0f), u - hl.M(4.0f));
                } else {
                    canvas2.clipRect(hl.M(4.0f) + backgroundDrawableLeft, hl.M(4.0f) + y5, M - hl.M(4.0f), u - hl.M(4.0f));
                }
            }
            float x3 = (ra9Var.getX() + fc2Var.getLeft()) - r12Var.getX();
            float A = se4.A(y3, f12, f52, f13);
            canvas2.translate(x3, A);
            fc2 fc2Var4 = fc2Var;
            fc2Var4.A1(f10, canvas2, false);
            fc2Var4.h1(canvas2, f10);
            fc2Var4.U0(canvas2, f10);
            fc2Var4.Q0(f10, canvas2, false);
            fc2Var4.q1(canvas2, f10, null);
            fc2Var4.V0(canvas2, f10);
            fc2Var4.e1(canvas2, f10);
            canvas2.restore();
            if (this.c) {
                cv1 cv1Var4 = cv1Var;
                ((pd2[]) cv1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((pd2[]) cv1Var4.c0.b)[0].d.setAlpha(0.0f);
                int M2 = hl.M(10.0f);
                float x4 = this.e - r12Var.getX();
                float y6 = this.g - r12Var.getY();
                i2 = M;
                float f54 = f5 + fc2Var4.U7;
                f15 = backgroundDrawableLeft;
                float f55 = fc2Var4.V7 + f13;
                qe9 qe9Var = fc2Var4.p8;
                if (qe9Var == null) {
                    qe9Var = new qe9(fc2Var4);
                    fc2Var4.p8 = qe9Var;
                }
                qe9Var.a(fc2Var4.getMessageObject(), fc2Var4.getCurrentUser(), fc2Var4.getCurrentChat(), this.O, 0);
                boolean O5 = a77Var.O5();
                f18 = f12;
                trb trbVar = this.O;
                if (O5) {
                    v0 = xrb.v0(xrb.Od, trbVar);
                    f37 = x4;
                    b(xrb.Md);
                } else {
                    f37 = x4;
                    qe9 qe9Var2 = fc2Var4.p8;
                    if (qe9Var2 != null) {
                        v0 = qe9Var2.I.c;
                    } else if (a77Var.O3()) {
                        v0 = xrb.v0(xrb.Tb, trbVar);
                        b(xrb.Rb);
                    } else {
                        v0 = xrb.v0(xrb.Nd, trbVar);
                        b(xrb.Ld);
                    }
                }
                if (a77Var.O5()) {
                    f17 = f52;
                    f19 = u;
                    a77Var2 = a77Var;
                    f16 = y5;
                    qe9 qe9Var3 = fc2Var4.p8;
                    if (qe9Var3 != null) {
                        v02 = qe9Var3.I.c;
                    } else {
                        if (a77Var2.B2()) {
                            a77 a77Var4 = a77Var2.C;
                            if (a77Var4.D == 0 || !TextUtils.isEmpty(a77Var4.z)) {
                                TLRPC.MessageMedia messageMedia = a77Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    v02 = xrb.v0(xrb.Ub, trbVar);
                                }
                            }
                        }
                        v02 = xrb.v0(xrb.Vb, trbVar);
                    }
                } else if (!a77Var.O3()) {
                    f17 = f52;
                    f19 = u;
                    a77Var2 = a77Var;
                    f16 = y5;
                    if (!a77Var2.e4()) {
                        int v03 = xrb.v0(xrb.Pd, trbVar);
                        if (!a77Var2.l2) {
                            if (a77Var2.B2()) {
                                a77 a77Var5 = a77Var2.C;
                                if (a77Var5.D != 0) {
                                }
                                if (!(a77.n1(a77Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!fc2Var4.N7) {
                                v03 = xrb.v0(xrb.Qd, trbVar);
                                f42 = 0.6f;
                                v02 = fn2.f(f42, v03, xrb.b(v03, v0));
                            }
                        }
                        f42 = 0.0f;
                        v02 = fn2.f(f42, v03, xrb.b(v03, v0));
                    }
                    v02 = v0;
                } else if (a77Var.e4()) {
                    f17 = f52;
                    f19 = u;
                    a77Var2 = a77Var;
                    f16 = y5;
                    v02 = v0;
                } else {
                    int v04 = xrb.v0(xrb.Ub, trbVar);
                    a77Var2 = a77Var;
                    f16 = y5;
                    if (a77Var2.l2) {
                        f17 = f52;
                    } else {
                        if (a77Var2.B2()) {
                            a77 a77Var6 = a77Var2.C;
                            f17 = f52;
                            if (a77Var6.D != 0) {
                            }
                            if (!(a77.n1(a77Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f17 = f52;
                        }
                        if (!fc2Var4.N7) {
                            i8 = xrb.v0(xrb.Vb, trbVar);
                            f43 = 0.6f;
                            f19 = u;
                            v02 = fn2.f(f43, i8, xrb.b(i8, v0));
                        }
                    }
                    i8 = v04;
                    f43 = 0.0f;
                    f19 = u;
                    v02 = fn2.f(f43, i8, xrb.b(i8, v0));
                }
                f21 = y3;
                f26 = f14;
                xrb.Z2.setColor(fn2.f(f26, this.i, v02));
                xrb.Y2.setColor(fn2.f(f26, this.h, v0));
                float M3 = fc2Var4.d8 ? f37 - hl.M(44.0f) : f37;
                f25 = f53;
                float S1 = hl.S1(M3, f54, f25);
                float S12 = hl.S1((hl.M(12.0f) * f26) + y6, f55, f26);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f38 = f54;
                    float M4 = hl.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f38 = f54;
                }
                RectF rectF2 = hl.P;
                rectF2.set(M3, y6, this.f + M3, hl.M(35.0f) + y6);
                rectF2.offset(0.0f, hl.M(12.0f) * f26);
                RectF rectF3 = fc2Var4.Za;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f5, A);
                RectF rectF5 = this.Q;
                hl.W1(f25, rectF2, rectF4, rectF5);
                f20 = A;
                f24 = f51;
                a77 a77Var7 = a77Var2;
                float f56 = f10;
                fc2Var4.p8.e(canvas, rectF5, f56, fc2Var4.N7, fc2Var4.getMessageObject().O5());
                canvas2 = canvas;
                fc2Var4.p8.f(canvas2, rectF5, f56);
                if (fc2Var4.d8) {
                    canvas2.save();
                    float S13 = hl.S1(hl.M(35.0f), Math.min(rectF5.height() - hl.M(10.0f), xrb.Z2.getTextSize() + xrb.Y2.getTextSize() + hl.M(fc2Var4.N7 ? f7 : 7.0f)), f25);
                    float S14 = hl.S1(S1, rectF5.left + hl.M(8.0f), f25);
                    float f57 = rectF5.top;
                    if (!fc2Var4.N7 || (staticLayout = fc2Var4.R7) == null) {
                        f39 = f56;
                    } else {
                        f39 = f56;
                        if (staticLayout.getLineCount() <= 1) {
                            i7 = 2;
                            float S15 = hl.S1(S12, f57 + hl.M(i7 + 5), f25);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(S14, S15, S13, S13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f40 = S13;
                        }
                    }
                    i7 = 0;
                    float S152 = hl.S1(S12, f57 + hl.M(i7 + 5), f25);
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
                float f59 = -(a77Var7.O5() ? hl.M(6.0f) : hl.M(1.0f));
                float M5 = a77Var7.O5() ? hl.M(1.0f) : hl.M(f7);
                float f60 = (f38 - fc2Var4.b8) + f59;
                float S16 = hl.S1(M3, (f38 - this.L) + f59, f25) + (fc2Var4.d8 ? hl.M(f7) + f40 : 0.0f);
                if (fc2Var4.Q7 != null) {
                    canvas2.save();
                    canvas2.translate(S16, (M5 * f25) + S12);
                    int alpha = xrb.Y2.getAlpha();
                    xrb.Y2.setAlpha((int) (alpha * f25));
                    fc2Var4.Q7.draw(canvas2);
                    xrb.Y2.setAlpha(alpha);
                    xpa xpaVar = ((pd2[]) cv1Var4.c0.b)[0].c;
                    f22 = f39;
                    cv1Var2 = cv1Var4;
                    rectF = rectF5;
                    f41 = f58;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, xpaVar.getWidth(), xpaVar.getHeight(), (int) (f6 * 255.0f), 31);
                    xpaVar.setAlpha(1.0f);
                    xpaVar.draw(canvas2);
                    xpaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    cv1Var2 = cv1Var4;
                    f22 = f39;
                    f41 = f58;
                }
                if (fc2Var4.N7 && fc2Var4.J7 != null) {
                    if (fc2Var4.p8.h() != fc2Var4.G7) {
                        Drawable drawable = fc2Var4.J7;
                        int h = fc2Var4.p8.h();
                        fc2Var4.G7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    fc2Var4.J7.setBounds((int) (((rectF.right - f41) - hl.M((!fc2Var4.J ? 1 : 0) + 2)) - fc2Var4.J7.getIntrinsicWidth()), (int) (rectF.top + hl.M((!fc2Var4.J ? 1 : 0) + 2)), (int) ((rectF.right - f41) - hl.M((!fc2Var4.J ? 1 : 0) + 2)), (int) (rectF.top + hl.M((!fc2Var4.J ? 1 : 0) + 2) + fc2Var4.J7.getIntrinsicHeight()));
                    fc2Var4.J7.setAlpha((int) (f25 * 255.0f));
                    fc2Var4.J7.draw(canvas2);
                }
                if (fc2Var4.R7 != null) {
                    canvas2.save();
                    float S17 = hl.S1(hl.M(19.0f), xrb.Y2.getTextSize() + hl.M(4.0f) + M5, f25) + S12;
                    if (fc2Var4.N7 && fc2Var4.d8) {
                        f60 -= hl.M(f8);
                    }
                    if (fc2Var4.d8 && (!fc2Var4.N7 || fc2Var4.c8)) {
                        f60 = f40 + hl.M(f7) + f60;
                    }
                    float f61 = f60;
                    if (fc2Var4.O7 && fc2Var4.P7 != null) {
                        float S18 = hl.S1(M3 - fc2Var4.b8, f61, f25);
                        fc2Var4.P7.e((int) S18, hl.M(f8) + ((int) S17), hl.M(12.0f), hl.M(12.0f));
                        xrb.X1.setColor(xrb.v0(a77Var7.O3() ? xrb.Kb : xrb.rd, trbVar));
                        canvas2.drawCircle(S18 + hl.M(6.0f), hl.M(8.0f) + S17, hl.M(5.0f), xrb.X1);
                        fc2Var4.P7.h(-1, a77Var7.O3() ? xrb.qc : xrb.oe, xrb.k7);
                        CheckBoxBase checkBoxBase = fc2Var4.P7;
                        if (checkBoxBase.h != f26) {
                            checkBoxBase.h = f26;
                            checkBoxBase.b();
                        }
                        fc2Var4.P7.a(canvas2);
                    }
                    if (fc2Var4.O7) {
                        f61 += hl.M(16.0f);
                    }
                    if (fc2Var4.c8 && fc2Var4.b8 > 0) {
                        f61 = ((rectF.right - hl.M(8.0f)) - fc2Var4.R7.getWidth()) - f41;
                    }
                    canvas2.translate(hl.S1(M3 - fc2Var4.b8, f61, f25), S17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    hta.d(canvas2, arrayList3);
                    hpbVar = this;
                    f23 = f4;
                    hm.drawAnimatedEmojis(canvas2, fc2Var4.R7, fc2Var4.Oa, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    fc2Var4.R7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        hta htaVar = (hta) obj;
                        boolean z4 = htaVar.p;
                        htaVar.p = false;
                        if (z4) {
                            htaVar.i(fc2Var4.R7.getPaint().getColor());
                        }
                        htaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    hpbVar = this;
                    f23 = f4;
                }
                canvas2.restore();
            } else {
                i2 = M;
                f15 = backgroundDrawableLeft;
                f16 = y5;
                f17 = f52;
                f18 = f12;
                hpbVar = this;
                f19 = u;
                f20 = A;
                f21 = y3;
                f22 = f10;
                f23 = f4;
                f24 = f51;
                f25 = f53;
                cv1Var2 = cv1Var;
                f26 = f14;
            }
            canvas2.save();
            if (fc2Var4.getMessageObject() == null || fc2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f15 + hl.M(4.0f), f16 + hl.M(4.0f), i2 - hl.M(4.0f), f19 - hl.M(4.0f));
            }
            float f62 = (hpbVar.D * f6) + f25;
            canvas2.save();
            float f63 = f3 * f6;
            float A2 = se4.A(f23, f24, f25, f63);
            float f64 = f21 * f17;
            ArrayList arrayList4 = fc2Var4.getMessageObject().B2;
            x67 x67Var2 = hpbVar.F;
            mc2 mc2Var4 = mc2Var;
            canvas2.translate(A2, ((x67Var2.r(arrayList4, mc2Var4) + f18) * f26) + f64);
            float f65 = f62 * 1.0f;
            canvas2.scale(f62, f65, 0.0f, 0.0f);
            int i10 = hpbVar.M;
            boolean z5 = hpbVar.p;
            int i11 = hpbVar.N;
            boolean z6 = hpbVar.n;
            StaticLayout staticLayout2 = hpbVar.q;
            if (!z6) {
                f27 = f65;
                i3 = i10;
                mc2Var2 = mc2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                fc2Var2 = fc2Var4;
                f29 = f;
                f30 = f22;
                f31 = f63;
                f32 = f62;
                x67Var = x67Var2;
                staticLayout2.draw(canvas2);
                hm.drawAnimatedEmojis(canvas2, hpbVar.q, hpbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z5) {
                int color = staticLayout2.getPaint().getColor();
                float f66 = f22;
                staticLayout2.getPaint().setColor(fn2.f(f66, i10, i11));
                z2 = z6;
                z = z5;
                mc2Var2 = mc2Var4;
                i4 = i11;
                f27 = f65;
                i3 = i10;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f * 255.0f), 31);
                staticLayout2.draw(canvas);
                x67Var = x67Var2;
                float f67 = f;
                f32 = f62;
                f28 = f26;
                fc2Var2 = fc2Var4;
                f31 = f63;
                f30 = f66;
                hm.drawAnimatedEmojis(canvas, hpbVar.q, hpbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f67);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f29 = f67;
            } else {
                x67Var = x67Var2;
                float f68 = f;
                f32 = f62;
                f27 = f65;
                i3 = i10;
                mc2Var2 = mc2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                fc2Var2 = fc2Var4;
                f30 = f22;
                f31 = f63;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f68 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                hm.drawAnimatedEmojis(canvas2, hpbVar.q, hpbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                f29 = f68;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = hpbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(se4.A(f23, hpbVar.m, f25, f31), ((x67Var.r(fc2Var2.getMessageObject().B2, mc2Var2) + f18) * f28) + f64);
                f33 = f32;
                f34 = f27;
                canvas2.scale(f33, f34, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(fn2.o(fn2.f(f30, i3, i5), (int) (Color.alpha(color2) * f29)));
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
                canvas2.translate(se4.A(f3, f23, f6, (ra9Var.getX() + fc2Var2.getLeft()) - r12Var.getX()), f20);
                canvas2.scale(f33, f34, fc2Var2.getTextX(), fc2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = xrb.o2.getColor();
                xrb.o2.setColor(i5);
                ArrayList arrayList5 = fc2Var2.getMessageObject().B2;
                fc2 fc2Var5 = fc2Var2;
                float f69 = fc2Var5.u0;
                mc2 mc2Var5 = fc2Var5.vb;
                if (mc2Var5.m2) {
                    float f70 = mc2Var5.o2;
                    float f71 = mc2Var5.L1;
                    f36 = 1.0f;
                    f69 = (f69 * f71) + ((1.0f - f71) * f70);
                } else {
                    f36 = 1.0f;
                }
                float f72 = f69;
                float f73 = fc2Var5.o0;
                a77 a77Var8 = fc2Var5.Q5;
                f35 = 0.0f;
                float f74 = f2;
                Canvas canvas3 = canvas2;
                i6 = i;
                fc2Var5.f1(f73, f72, canvas3, arrayList5, a77Var8 == null ? 0.0f : a77Var8.x2, true, f74, false, true, false, false);
                canvas2 = canvas3;
                fc2Var5.J0(canvas2, f74);
                if (xrb.o2.getColor() != color3) {
                    xrb.o2.setColor(color3);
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
                Matrix matrix = hpbVar.v;
                matrix.setTranslate(f35, f75);
                hpbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f75, r12Var.getMeasuredWidth(), r12Var.getMeasuredHeight(), hpbVar.w);
                canvas2.restore();
            }
            float f76 = hpbVar.a;
            float f77 = f76 > 0.4f ? f36 : f76 / 0.4f;
            pr1 pr1Var = hpbVar.H;
            if (f77 == f36) {
                pr1Var.setTextTransitionIsRunning(false);
            }
            if (pr1Var.getSendButton().getVisibility() != 0 || f77 >= f36) {
                return;
            }
            View sendButton = pr1Var.getSendButton();
            qt1 qt1Var = cv1Var2.m1;
            PointF pointF = hpbVar.P;
            xmc.b(sendButton, qt1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - r12Var.getX(), pointF.y - r12Var.getY());
            View sendButton2 = pr1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f36 - f77) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return xrb.v0(i, this.O);
    }
}
