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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class irb implements t77 {
    public final float A;
    public final bw1 B;
    public final LinearGradient C;
    public final float D;
    public final bo E;
    public final q87 F;
    public final NinePatchDrawable G;
    public final ns1 H;
    public final km I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final stb O;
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
    public final t87 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final ld2 s;
    public final mc9 t;
    public final u77 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public irb(ld2 ld2Var, bw1 bw1Var, mc9 mc9Var, u77 u77Var, stb stbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        s77 O1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new bo((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = stbVar;
        if (ld2Var.getMessageObject().B2 == null || ld2Var.getMessageObject().B2.size() > 1 || ld2Var.getMessageObject().B2.isEmpty() || ((q87) ld2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = ld2Var;
        this.t = mc9Var;
        this.u = u77Var;
        this.B = bw1Var;
        ns1 ns1Var = bw1Var.a0;
        this.H = ns1Var;
        if (ns1Var == null || ns1Var.getEditField() == null || ns1Var.getEditField().getLayout() == null) {
            return;
        }
        ns1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = ld2Var.getMessageObject();
        if (!ld2Var.getTransitionParams().w0) {
            ld2Var.draw(new Canvas());
        }
        ld2Var.setEnterTransitionInProgress(true);
        Editable editText = ns1Var.getEditText();
        CharSequence charSequence = ld2Var.getMessageObject().v;
        this.n = false;
        this.o = ns1Var.F6 != 0 && SystemClock.uptimeMillis() - ns1Var.F6 < 1500;
        ns1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = xtb.o2;
        Typeface typeface = ol.a;
        if (ld2Var.getMessageObject().P1 != 0) {
            boolean z = ld2Var.getMessageObject().P1 == ld2Var.getMessageObject().Q1;
            switch (Math.max(ld2Var.getMessageObject().P1, ld2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = xtb.y2[0];
                        break;
                    } else {
                        textPaint = xtb.y2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = xtb.y2[1];
                        break;
                    } else {
                        textPaint = xtb.y2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = xtb.y2[2];
                        break;
                    } else {
                        textPaint = xtb.y2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = xtb.y2[3];
                        break;
                    } else {
                        textPaint = xtb.y2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = xtb.y2[4];
                        break;
                    } else {
                        textPaint = xtb.y2[5];
                        break;
                    }
                default:
                    textPaint = xtb.y2[5];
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
            CharSequence K3 = ol.K3(editText, iArr);
            if (iArr[0] > 0) {
                i = ns1Var.getEditField().getLayout().getLineTop(ns1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ns1Var.getEditField().getLayout().getLineBottom(ns1Var.getEditField().getLayout().getLineForOffset(K3.length() + iArr[0]));
            } else {
                i = 0;
            }
            om.cloneSpans(charSequence);
            charSequence = sx3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = ns1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = ns1Var.getEditField().getLayout().getLineCount();
        int width = (int) (ns1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = om.update(2, (View) null, this.I, staticLayout);
        zoc.b(ns1Var.getEditField(), bw1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((ol.M(10.0f) + f) - ns1Var.getEditField().getScrollY()) + i;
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
        float M = ol.M(4.0f) + f;
        this.j = M;
        if (this.H.a1()) {
            this.j = M - ol.M(12.0f);
        }
        this.y = f + ns1Var.getEditField().getMeasuredHeight();
        q87 q87Var = (q87) ld2Var.getMessageObject().B2.get(0);
        this.F = q87Var;
        StaticLayout staticLayout3 = q87Var.e;
        int i5 = xtb.Wc;
        double h = lo2.h(xtb.v0(i5, this.O));
        int i6 = xtb.Le;
        if (Math.abs(h - lo2.h(xtb.v0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = xtb.v0(i6, this.O);
        this.N = xtb.v0(i5, this.O);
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
                    spannableString2.setSpan(new c03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new c03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((q87) ld2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (ld2Var.getMessageObject().N1() == 0 || ld2Var.T7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            ura uraVar = ((we2[]) bw1Var.c0.b)[0].c;
            zoc.b(uraVar, bw1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) uraVar.getParent()).getWidth();
            ura uraVar2 = ((we2[]) bw1Var.c0.b)[0].d;
            zoc.b(uraVar2, bw1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = uraVar.getTextColor();
            this.i = uraVar2.getTextColor();
            this.j -= ol.M(46.0f);
        }
        this.U = mc9Var.getPaddingBottom() - (bw1Var.sd - ns1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, ol.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = ld2Var.getMessageObject().m1;
        ns1Var.getEditField().setAlpha(0.0f);
        ns1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = ld2Var.T7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && ld2Var.T7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = ld2Var.T7.getWidth() - ld2Var.T7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new uk(this, ns1Var, u77Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        u77Var.a.add(this);
        u77Var.a();
        u77Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new ge5(this, u77Var, ld2Var, ns1Var, bw1Var));
        if (mka.o() != 2 || (O1 = ld2Var.O1(true)) == null) {
            return;
        }
        int v0 = xtb.v0(xtb.Je, this.O);
        Rect rect = O1.o;
        if (O1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(O1.b(50.0f), O1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(O1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            O1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            O1.c(canvas, paint3);
            O1.F = new NinePatchDrawable(createBitmap, i1f.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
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
    
        if ((t87.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x044c, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0464, code lost:
    
        if ((t87.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0246  */
    @Override // t77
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
        sd2 sd2Var;
        float f10;
        float f11;
        float f12;
        u77 u77Var;
        float f13;
        t87 t87Var;
        bw1 bw1Var;
        float f14;
        ld2 ld2Var;
        int i2;
        float f15;
        float f16;
        float f17;
        float f18;
        irb irbVar;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        bw1 bw1Var2;
        float f26;
        float f27;
        int i3;
        sd2 sd2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f28;
        ld2 ld2Var2;
        float f29;
        float f30;
        float f31;
        float f32;
        q87 q87Var;
        float f33;
        float f34;
        int i5;
        int i6;
        float f35;
        float f36;
        float f37;
        int v0;
        t87 t87Var2;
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
        mc9 mc9Var = this.t;
        float y = mc9Var.getY();
        u77 u77Var2 = this.u;
        float y2 = (y - u77Var2.getY()) + mc9Var.getMeasuredHeight();
        float x = this.z - u77Var2.getX();
        float y3 = this.A - u77Var2.getY();
        ld2 ld2Var3 = this.s;
        int textX = ld2Var3.getTextX();
        sd2 sd2Var3 = ld2Var3.yb;
        ImageReceiver imageReceiver2 = ld2Var3.W7;
        ArrayList arrayList2 = ld2Var3.jc;
        this.J = textX;
        this.K = ld2Var3.getTextY();
        if (ld2Var3.getMessageObject().m1 == this.x) {
            float x2 = (mc9Var.getX() + ld2Var3.getX()) - u77Var2.getX();
            float top = ((mc9Var.getTop() + (ld2Var3.getPaddingTop() + ld2Var3.getTop())) - u77Var2.getY()) - (this.U - mc9Var.getPaddingBottom());
            float interpolation = pc2.V.getInterpolation(this.a);
            float f44 = this.a;
            float f45 = f44 > 0.4f ? 1.0f : f44 / 0.4f;
            float f46 = 1.0f - f45;
            float f47 = f45;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f44 / 0.14f);
                float max = Math.max(0.0f, Math.min(1.0f, (this.a - 0.08f) / 0.16f));
                f = min;
                f2 = utb.B(max, 2.0f, 3.0f, max * max);
            } else {
                f = f46;
                f2 = f47;
            }
            float interpolation2 = j63.g.getInterpolation(j63.h.getInterpolation(this.a));
            float f48 = this.J + x2;
            float f49 = this.K + top;
            float f50 = 1.0f - interpolation2;
            int measuredHeight = (int) ((y2 * interpolation2) + (u77Var2.getMeasuredHeight() * f50));
            boolean z3 = ld2Var3.getBottom() - ol.M(4.0f) > mc9Var.getMeasuredHeight() && (((float) ld2Var3.getMeasuredHeight()) + top) - ((float) ol.M(8.0f)) > ((float) measuredHeight) && u77Var2.getMeasuredHeight() > 0;
            if (z3) {
                float max2 = Math.max(0.0f, top);
                float measuredWidth = u77Var2.getMeasuredWidth();
                float measuredHeight2 = u77Var2.getMeasuredHeight();
                arrayList = arrayList2;
                f11 = interpolation2;
                f5 = x2;
                i = measuredHeight;
                f3 = x;
                f4 = f48;
                f7 = 3.0f;
                f9 = interpolation;
                sd2Var = sd2Var3;
                f10 = f47;
                u77Var = u77Var2;
                f13 = top;
                canvas2 = canvas;
                f6 = f50;
                imageReceiver = imageReceiver2;
                f12 = f49;
                f8 = 2.0f;
                canvas2.saveLayerAlpha(0.0f, max2, measuredWidth, measuredHeight2, es7.d4, 31);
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
                sd2Var = sd2Var3;
                f10 = f47;
                f11 = interpolation2;
                f12 = f49;
                u77Var = u77Var2;
                f13 = top;
            }
            canvas2.save();
            float y4 = mc9Var.getY();
            bw1 bw1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + bw1Var3.R9) - u77Var.getY()) - ol.M(f7), u77Var.getMeasuredWidth(), u77Var.getMeasuredHeight());
            canvas2.save();
            float f51 = this.l;
            float backgroundDrawableLeft = f5 + ld2Var3.getBackgroundDrawableLeft() + ((f3 - (f4 - f51)) * f6);
            float backgroundDrawableTop = ld2Var3.getBackgroundDrawableTop() + f13;
            float f52 = 1.0f - f9;
            float y5 = (backgroundDrawableTop * f9) + ((this.j - u77Var.getY()) * f52);
            float v = dn9.v(backgroundDrawableTop, ld2Var3.getBackgroundDrawableBottom() - ld2Var3.getBackgroundDrawableTop(), f9, (this.y - u77Var.getY()) * f52);
            int M = (int) ((ol.M(4.0f) * f6) + f5 + ld2Var3.getBackgroundDrawableRight());
            t87 t87Var3 = this.k;
            float f53 = f11;
            s77 O1 = !t87Var3.I2() ? ld2Var3.O1(true) : null;
            if (O1 != null) {
                f14 = f9;
                ld2Var3.setBackgroundTopY(u77Var.getTop() - mc9Var.getTop());
                Drawable k = O1.k();
                if (f10 != 1.0f) {
                    t87Var = t87Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    bw1Var = bw1Var3;
                    if (ninePatchDrawable != null) {
                        ld2Var = ld2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f53 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                            k.draw(canvas2);
                            k.setAlpha(es7.d4);
                        }
                        O1.setAlpha((int) (f10 * 255.0f));
                        O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        O1.I = true;
                        O1.draw(canvas2);
                        O1.I = false;
                        O1.setAlpha(es7.d4);
                    }
                } else {
                    t87Var = t87Var3;
                    bw1Var = bw1Var3;
                }
                ld2Var = ld2Var3;
                if (k != null) {
                }
                O1.setAlpha((int) (f10 * 255.0f));
                O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                O1.I = true;
                O1.draw(canvas2);
                O1.I = false;
                O1.setAlpha(es7.d4);
            } else {
                t87Var = t87Var3;
                bw1Var = bw1Var3;
                f14 = f9;
                ld2Var = ld2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (O1 != null) {
                if (t87Var.O3()) {
                    canvas2.clipRect(ol.M(4.0f) + backgroundDrawableLeft, ol.M(4.0f) + y5, M - ol.M(10.0f), v - ol.M(4.0f));
                } else {
                    canvas2.clipRect(ol.M(4.0f) + backgroundDrawableLeft, ol.M(4.0f) + y5, M - ol.M(4.0f), v - ol.M(4.0f));
                }
            }
            float x3 = (mc9Var.getX() + ld2Var.getLeft()) - u77Var.getX();
            float A = jg4.A(y3, f12, f52, f13);
            canvas2.translate(x3, A);
            ld2 ld2Var4 = ld2Var;
            ld2Var4.A1(f10, canvas2, false);
            ld2Var4.h1(canvas2, f10);
            ld2Var4.U0(canvas2, f10);
            ld2Var4.Q0(f10, canvas2, false);
            ld2Var4.q1(canvas2, f10, null);
            ld2Var4.V0(canvas2, f10);
            ld2Var4.e1(canvas2, f10);
            canvas2.restore();
            if (this.c) {
                bw1 bw1Var4 = bw1Var;
                ((we2[]) bw1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((we2[]) bw1Var4.c0.b)[0].d.setAlpha(0.0f);
                int M2 = ol.M(10.0f);
                float x4 = this.e - u77Var.getX();
                float y6 = this.g - u77Var.getY();
                i2 = M;
                float f54 = f5 + ld2Var4.X7;
                f15 = backgroundDrawableLeft;
                float f55 = ld2Var4.Y7 + f13;
                kg9 kg9Var = ld2Var4.s8;
                if (kg9Var == null) {
                    kg9Var = new kg9(ld2Var4);
                    ld2Var4.s8 = kg9Var;
                }
                kg9Var.a(ld2Var4.getMessageObject(), ld2Var4.getCurrentUser(), ld2Var4.getCurrentChat(), this.O, 0);
                boolean P5 = t87Var.P5();
                f18 = f12;
                stb stbVar = this.O;
                if (P5) {
                    v0 = xtb.v0(xtb.Od, stbVar);
                    f37 = x4;
                    b(xtb.Md);
                } else {
                    f37 = x4;
                    kg9 kg9Var2 = ld2Var4.s8;
                    if (kg9Var2 != null) {
                        v0 = kg9Var2.I.c;
                    } else if (t87Var.O3()) {
                        v0 = xtb.v0(xtb.Tb, stbVar);
                        b(xtb.Rb);
                    } else {
                        v0 = xtb.v0(xtb.Nd, stbVar);
                        b(xtb.Ld);
                    }
                }
                if (t87Var.P5()) {
                    f17 = f52;
                    f19 = v;
                    t87Var2 = t87Var;
                    f16 = y5;
                    kg9 kg9Var3 = ld2Var4.s8;
                    if (kg9Var3 != null) {
                        v02 = kg9Var3.I.c;
                    } else {
                        if (t87Var2.B2()) {
                            t87 t87Var4 = t87Var2.C;
                            if (t87Var4.D == 0 || !TextUtils.isEmpty(t87Var4.z)) {
                                TLRPC.MessageMedia messageMedia = t87Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    v02 = xtb.v0(xtb.Ub, stbVar);
                                }
                            }
                        }
                        v02 = xtb.v0(xtb.Vb, stbVar);
                    }
                } else if (!t87Var.O3()) {
                    f17 = f52;
                    f19 = v;
                    t87Var2 = t87Var;
                    f16 = y5;
                    if (!t87Var2.e4()) {
                        int v03 = xtb.v0(xtb.Pd, stbVar);
                        if (!t87Var2.l2) {
                            if (t87Var2.B2()) {
                                t87 t87Var5 = t87Var2.C;
                                if (t87Var5.D != 0) {
                                }
                                if (!(t87.n1(t87Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!ld2Var4.Q7) {
                                v03 = xtb.v0(xtb.Qd, stbVar);
                                f42 = 0.6f;
                                v02 = lo2.f(f42, v03, xtb.b(v03, v0));
                            }
                        }
                        f42 = 0.0f;
                        v02 = lo2.f(f42, v03, xtb.b(v03, v0));
                    }
                    v02 = v0;
                } else if (t87Var.e4()) {
                    f17 = f52;
                    f19 = v;
                    t87Var2 = t87Var;
                    f16 = y5;
                    v02 = v0;
                } else {
                    int v04 = xtb.v0(xtb.Ub, stbVar);
                    t87Var2 = t87Var;
                    f16 = y5;
                    if (t87Var2.l2) {
                        f17 = f52;
                    } else {
                        if (t87Var2.B2()) {
                            t87 t87Var6 = t87Var2.C;
                            f17 = f52;
                            if (t87Var6.D != 0) {
                            }
                            if (!(t87.n1(t87Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f17 = f52;
                        }
                        if (!ld2Var4.Q7) {
                            i8 = xtb.v0(xtb.Vb, stbVar);
                            f43 = 0.6f;
                            f19 = v;
                            v02 = lo2.f(f43, i8, xtb.b(i8, v0));
                        }
                    }
                    i8 = v04;
                    f43 = 0.0f;
                    f19 = v;
                    v02 = lo2.f(f43, i8, xtb.b(i8, v0));
                }
                f21 = y3;
                f26 = f14;
                xtb.Z2.setColor(lo2.f(f26, this.i, v02));
                xtb.Y2.setColor(lo2.f(f26, this.h, v0));
                float M3 = ld2Var4.g8 ? f37 - ol.M(44.0f) : f37;
                f25 = f53;
                float S1 = ol.S1(M3, f54, f25);
                float S12 = ol.S1((ol.M(12.0f) * f26) + y6, f55, f26);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f38 = f54;
                    float M4 = ol.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f38 = f54;
                }
                RectF rectF2 = ol.P;
                rectF2.set(M3, y6, this.f + M3, ol.M(35.0f) + y6);
                rectF2.offset(0.0f, ol.M(12.0f) * f26);
                RectF rectF3 = ld2Var4.cb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f5, A);
                RectF rectF5 = this.Q;
                ol.W1(f25, rectF2, rectF4, rectF5);
                f20 = A;
                f24 = f51;
                t87 t87Var7 = t87Var2;
                float f56 = f10;
                ld2Var4.s8.e(canvas, rectF5, f56, ld2Var4.Q7, ld2Var4.getMessageObject().P5());
                canvas2 = canvas;
                ld2Var4.s8.f(canvas2, rectF5, f56);
                if (ld2Var4.g8) {
                    canvas2.save();
                    float S13 = ol.S1(ol.M(35.0f), Math.min(rectF5.height() - ol.M(10.0f), xtb.Z2.getTextSize() + xtb.Y2.getTextSize() + ol.M(ld2Var4.Q7 ? f7 : 7.0f)), f25);
                    float S14 = ol.S1(S1, rectF5.left + ol.M(8.0f), f25);
                    float f57 = rectF5.top;
                    if (!ld2Var4.Q7 || (staticLayout = ld2Var4.U7) == null) {
                        f39 = f56;
                    } else {
                        f39 = f56;
                        if (staticLayout.getLineCount() <= 1) {
                            i7 = 2;
                            float S15 = ol.S1(S12, f57 + ol.M(i7 + 5), f25);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(S14, S15, S13, S13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f40 = S13;
                        }
                    }
                    i7 = 0;
                    float S152 = ol.S1(S12, f57 + ol.M(i7 + 5), f25);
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
                float f59 = -(t87Var7.P5() ? ol.M(6.0f) : ol.M(1.0f));
                float M5 = t87Var7.P5() ? ol.M(1.0f) : ol.M(f7);
                float f60 = (f38 - ld2Var4.e8) + f59;
                float S16 = ol.S1(M3, (f38 - this.L) + f59, f25) + (ld2Var4.g8 ? ol.M(f7) + f40 : 0.0f);
                if (ld2Var4.T7 != null) {
                    canvas2.save();
                    canvas2.translate(S16, (M5 * f25) + S12);
                    int alpha = xtb.Y2.getAlpha();
                    xtb.Y2.setAlpha((int) (alpha * f25));
                    ld2Var4.T7.draw(canvas2);
                    xtb.Y2.setAlpha(alpha);
                    ura uraVar = ((we2[]) bw1Var4.c0.b)[0].c;
                    f22 = f39;
                    bw1Var2 = bw1Var4;
                    rectF = rectF5;
                    f41 = f58;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, uraVar.getWidth(), uraVar.getHeight(), (int) (f6 * 255.0f), 31);
                    uraVar.setAlpha(1.0f);
                    uraVar.draw(canvas2);
                    uraVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    bw1Var2 = bw1Var4;
                    f22 = f39;
                    f41 = f58;
                }
                if (ld2Var4.Q7 && ld2Var4.M7 != null) {
                    if (ld2Var4.s8.h() != ld2Var4.J7) {
                        Drawable drawable = ld2Var4.M7;
                        int h = ld2Var4.s8.h();
                        ld2Var4.J7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    ld2Var4.M7.setBounds((int) (((rectF.right - f41) - ol.M((!ld2Var4.J ? 1 : 0) + 2)) - ld2Var4.M7.getIntrinsicWidth()), (int) (rectF.top + ol.M((!ld2Var4.J ? 1 : 0) + 2)), (int) ((rectF.right - f41) - ol.M((!ld2Var4.J ? 1 : 0) + 2)), (int) (rectF.top + ol.M((!ld2Var4.J ? 1 : 0) + 2) + ld2Var4.M7.getIntrinsicHeight()));
                    ld2Var4.M7.setAlpha((int) (f25 * 255.0f));
                    ld2Var4.M7.draw(canvas2);
                }
                if (ld2Var4.U7 != null) {
                    canvas2.save();
                    float S17 = ol.S1(ol.M(19.0f), xtb.Y2.getTextSize() + ol.M(4.0f) + M5, f25) + S12;
                    if (ld2Var4.Q7 && ld2Var4.g8) {
                        f60 -= ol.M(f8);
                    }
                    if (ld2Var4.g8 && (!ld2Var4.Q7 || ld2Var4.f8)) {
                        f60 = f40 + ol.M(f7) + f60;
                    }
                    float f61 = f60;
                    if (ld2Var4.R7 && ld2Var4.S7 != null) {
                        float S18 = ol.S1(M3 - ld2Var4.e8, f61, f25);
                        ld2Var4.S7.e((int) S18, ol.M(f8) + ((int) S17), ol.M(12.0f), ol.M(12.0f));
                        xtb.X1.setColor(xtb.v0(t87Var7.O3() ? xtb.Kb : xtb.rd, stbVar));
                        canvas2.drawCircle(S18 + ol.M(6.0f), ol.M(8.0f) + S17, ol.M(5.0f), xtb.X1);
                        ld2Var4.S7.h(-1, t87Var7.O3() ? xtb.qc : xtb.oe, xtb.k7);
                        CheckBoxBase checkBoxBase = ld2Var4.S7;
                        if (checkBoxBase.h != f26) {
                            checkBoxBase.h = f26;
                            checkBoxBase.b();
                        }
                        ld2Var4.S7.a(canvas2);
                    }
                    if (ld2Var4.R7) {
                        f61 += ol.M(16.0f);
                    }
                    if (ld2Var4.f8 && ld2Var4.e8 > 0) {
                        f61 = ((rectF.right - ol.M(8.0f)) - ld2Var4.U7.getWidth()) - f41;
                    }
                    canvas2.translate(ol.S1(M3 - ld2Var4.e8, f61, f25), S17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    fva.d(canvas2, arrayList3);
                    irbVar = this;
                    f23 = f4;
                    om.drawAnimatedEmojis(canvas2, ld2Var4.U7, ld2Var4.Ra, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    ld2Var4.U7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        fva fvaVar = (fva) obj;
                        boolean z4 = fvaVar.p;
                        fvaVar.p = false;
                        if (z4) {
                            fvaVar.i(ld2Var4.U7.getPaint().getColor());
                        }
                        fvaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    irbVar = this;
                    f23 = f4;
                }
                canvas2.restore();
            } else {
                i2 = M;
                f15 = backgroundDrawableLeft;
                f16 = y5;
                f17 = f52;
                f18 = f12;
                irbVar = this;
                f19 = v;
                f20 = A;
                f21 = y3;
                f22 = f10;
                f23 = f4;
                f24 = f51;
                f25 = f53;
                bw1Var2 = bw1Var;
                f26 = f14;
            }
            canvas2.save();
            if (ld2Var4.getMessageObject() == null || ld2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f15 + ol.M(4.0f), f16 + ol.M(4.0f), i2 - ol.M(4.0f), f19 - ol.M(4.0f));
            }
            float f62 = (irbVar.D * f6) + f25;
            canvas2.save();
            float f63 = f3 * f6;
            float A2 = jg4.A(f23, f24, f25, f63);
            float f64 = f21 * f17;
            ArrayList arrayList4 = ld2Var4.getMessageObject().B2;
            q87 q87Var2 = irbVar.F;
            sd2 sd2Var4 = sd2Var;
            canvas2.translate(A2, ((q87Var2.r(arrayList4, sd2Var4) + f18) * f26) + f64);
            float f65 = f62 * 1.0f;
            canvas2.scale(f62, f65, 0.0f, 0.0f);
            int i10 = irbVar.M;
            boolean z5 = irbVar.p;
            int i11 = irbVar.N;
            boolean z6 = irbVar.n;
            StaticLayout staticLayout2 = irbVar.q;
            if (!z6) {
                f27 = f65;
                i3 = i10;
                sd2Var2 = sd2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                ld2Var2 = ld2Var4;
                f29 = f;
                f30 = f22;
                f31 = f63;
                f32 = f62;
                q87Var = q87Var2;
                staticLayout2.draw(canvas2);
                om.drawAnimatedEmojis(canvas2, irbVar.q, irbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z5) {
                int color = staticLayout2.getPaint().getColor();
                float f66 = f22;
                staticLayout2.getPaint().setColor(lo2.f(f66, i10, i11));
                z2 = z6;
                z = z5;
                sd2Var2 = sd2Var4;
                i4 = i11;
                f27 = f65;
                i3 = i10;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f * 255.0f), 31);
                staticLayout2.draw(canvas);
                q87Var = q87Var2;
                float f67 = f;
                f32 = f62;
                f28 = f26;
                ld2Var2 = ld2Var4;
                f31 = f63;
                f30 = f66;
                om.drawAnimatedEmojis(canvas, irbVar.q, irbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f67);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f29 = f67;
            } else {
                q87Var = q87Var2;
                float f68 = f;
                f32 = f62;
                f27 = f65;
                i3 = i10;
                sd2Var2 = sd2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                ld2Var2 = ld2Var4;
                f30 = f22;
                f31 = f63;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f68 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                om.drawAnimatedEmojis(canvas2, irbVar.q, irbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                f29 = f68;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = irbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(jg4.A(f23, irbVar.m, f25, f31), ((q87Var.r(ld2Var2.getMessageObject().B2, sd2Var2) + f18) * f28) + f64);
                f33 = f32;
                f34 = f27;
                canvas2.scale(f33, f34, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(lo2.o(lo2.f(f30, i3, i5), (int) (Color.alpha(color2) * f29)));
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
                canvas2.translate(jg4.A(f3, f23, f6, (mc9Var.getX() + ld2Var2.getLeft()) - u77Var.getX()), f20);
                canvas2.scale(f33, f34, ld2Var2.getTextX(), ld2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = xtb.o2.getColor();
                xtb.o2.setColor(i5);
                ArrayList arrayList5 = ld2Var2.getMessageObject().B2;
                ld2 ld2Var5 = ld2Var2;
                float f69 = ld2Var5.u0;
                sd2 sd2Var5 = ld2Var5.yb;
                if (sd2Var5.m2) {
                    float f70 = sd2Var5.o2;
                    float f71 = sd2Var5.L1;
                    f36 = 1.0f;
                    f69 = (f69 * f71) + ((1.0f - f71) * f70);
                } else {
                    f36 = 1.0f;
                }
                float f72 = f69;
                float f73 = ld2Var5.o0;
                t87 t87Var8 = ld2Var5.T5;
                f35 = 0.0f;
                float f74 = f2;
                Canvas canvas3 = canvas2;
                i6 = i;
                ld2Var5.f1(f73, f72, canvas3, arrayList5, t87Var8 == null ? 0.0f : t87Var8.x2, true, f74, false, true, false, false);
                canvas2 = canvas3;
                ld2Var5.J0(canvas2, f74);
                if (xtb.o2.getColor() != color3) {
                    xtb.o2.setColor(color3);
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
                Matrix matrix = irbVar.v;
                matrix.setTranslate(f35, f75);
                irbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f75, u77Var.getMeasuredWidth(), u77Var.getMeasuredHeight(), irbVar.w);
                canvas2.restore();
            }
            float f76 = irbVar.a;
            float f77 = f76 > 0.4f ? f36 : f76 / 0.4f;
            ns1 ns1Var = irbVar.H;
            if (f77 == f36) {
                ns1Var.setTextTransitionIsRunning(false);
            }
            if (ns1Var.getSendButton().getVisibility() != 0 || f77 >= f36) {
                return;
            }
            View sendButton = ns1Var.getSendButton();
            pu1 pu1Var = bw1Var2.m1;
            PointF pointF = irbVar.P;
            zoc.b(sendButton, pu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - u77Var.getX(), pointF.y - u77Var.getY());
            View sendButton2 = ns1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f36 - f77) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return xtb.v0(i, this.O);
    }
}
