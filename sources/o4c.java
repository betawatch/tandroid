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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class o4c implements rg7 {
    public final float A;
    public final wx1 B;
    public final LinearGradient C;
    public final float D;
    public final rp E;
    public final nh7 F;
    public final NinePatchDrawable G;
    public final ju1 H;
    public final yn I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final z6c O;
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
    public final qh7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final dg2 s;
    public final un9 t;
    public final sg7 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public o4c(dg2 dg2Var, wx1 wx1Var, un9 un9Var, sg7 sg7Var, z6c z6cVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        qg7 R1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new rp((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = z6cVar;
        if (dg2Var.getMessageObject().C2 == null || dg2Var.getMessageObject().C2.size() > 1 || dg2Var.getMessageObject().C2.isEmpty() || ((nh7) dg2Var.getMessageObject().C2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = dg2Var;
        this.t = un9Var;
        this.u = sg7Var;
        this.B = wx1Var;
        ju1 ju1Var = wx1Var.e0;
        this.H = ju1Var;
        if (ju1Var == null || ju1Var.getEditField() == null || ju1Var.getEditField().getLayout() == null) {
            return;
        }
        ju1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = dg2Var.getMessageObject();
        if (!dg2Var.getTransitionParams().w0) {
            dg2Var.draw(new Canvas());
        }
        dg2Var.setEnterTransitionInProgress(true);
        Editable editText = ju1Var.getEditText();
        CharSequence charSequence = dg2Var.getMessageObject().v;
        this.n = false;
        this.o = ju1Var.G6 != 0 && SystemClock.uptimeMillis() - ju1Var.G6 < 1500;
        ju1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = d7c.i2;
        Typeface typeface = cn.a;
        if (dg2Var.getMessageObject().P1 != 0) {
            boolean z = dg2Var.getMessageObject().P1 == dg2Var.getMessageObject().Q1;
            switch (Math.max(dg2Var.getMessageObject().P1, dg2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = d7c.s2[0];
                        break;
                    } else {
                        textPaint = d7c.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = d7c.s2[1];
                        break;
                    } else {
                        textPaint = d7c.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = d7c.s2[2];
                        break;
                    } else {
                        textPaint = d7c.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = d7c.s2[3];
                        break;
                    } else {
                        textPaint = d7c.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = d7c.s2[4];
                        break;
                    } else {
                        textPaint = d7c.s2[5];
                        break;
                    }
                default:
                    textPaint = d7c.s2[5];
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
                i = ju1Var.getEditField().getLayout().getLineTop(ju1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ju1Var.getEditField().getLayout().getLineBottom(ju1Var.getEditField().getLayout().getLineForOffset(N3.length() + iArr[0]));
            } else {
                i = 0;
            }
            co.cloneSpans(charSequence);
            charSequence = s24.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = ju1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = ju1Var.getEditField().getLayout().getLineCount();
        int width = (int) (ju1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = co.update(2, (View) null, this.I, staticLayout);
        r4d.b(ju1Var.getEditField(), wx1Var.q1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((cn.M(10.0f) + f) - ju1Var.getEditField().getScrollY()) + i;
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
        this.y = f + ju1Var.getEditField().getMeasuredHeight();
        nh7 nh7Var = (nh7) dg2Var.getMessageObject().C2.get(0);
        this.F = nh7Var;
        StaticLayout staticLayout3 = nh7Var.e;
        int i5 = d7c.Qc;
        double h = mr2.h(d7c.u0(i5, this.O));
        int i6 = d7c.Fe;
        if (Math.abs(h - mr2.h(d7c.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = d7c.u0(i6, this.O);
        this.N = d7c.u0(i5, this.O);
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
                    spannableString2.setSpan(new b33((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new b33((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((nh7) dg2Var.getMessageObject().C2.get(0)).e.getWidth();
        boolean z3 = (dg2Var.getMessageObject().R1() == 0 || dg2Var.Y7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            q4b q4bVar = ((rh2[]) wx1Var.g0.b)[0].c;
            r4d.b(q4bVar, wx1Var.q1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) q4bVar.getParent()).getWidth();
            q4b q4bVar2 = ((rh2[]) wx1Var.g0.b)[0].d;
            r4d.b(q4bVar2, wx1Var.q1, this.P);
            float f4 = this.P.y;
            this.h = q4bVar.getTextColor();
            this.i = q4bVar2.getTextColor();
            this.j -= cn.M(46.0f);
        }
        this.U = un9Var.getPaddingBottom() - (wx1Var.Id - ju1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, cn.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = dg2Var.getMessageObject().m1;
        ju1Var.getEditField().setAlpha(0.0f);
        ju1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = dg2Var.Y7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && dg2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = dg2Var.Y7.getWidth() - dg2Var.Y7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new im(this, ju1Var, sg7Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        sg7Var.a.add(this);
        sg7Var.a();
        sg7Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new vm5(this, sg7Var, dg2Var, ju1Var, wx1Var));
        if (xwa.o() != 2 || (R1 = dg2Var.R1(true)) == null) {
            return;
        }
        int u0 = d7c.u0(d7c.De, this.O);
        Rect rect = R1.o;
        if (R1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(R1.b(50.0f), R1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(R1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            R1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            R1.c(canvas, paint3);
            R1.F = new NinePatchDrawable(createBitmap, xhf.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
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
    
        if ((qh7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((qh7.r1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // rg7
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
        kg2 kg2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        sg7 sg7Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        qh7 qh7Var;
        wx1 wx1Var;
        float f15;
        dg2 dg2Var;
        float f16;
        float f17;
        float f18;
        float f19;
        o4c o4cVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        wx1 wx1Var2;
        float f27;
        int i2;
        float f28;
        int i3;
        kg2 kg2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        dg2 dg2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        nh7 nh7Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int u0;
        qh7 qh7Var2;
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
        un9 un9Var = this.t;
        float y = un9Var.getY();
        sg7 sg7Var2 = this.u;
        float y2 = (y - sg7Var2.getY()) + un9Var.getMeasuredHeight();
        float x = this.z - sg7Var2.getX();
        float y3 = this.A - sg7Var2.getY();
        dg2 dg2Var3 = this.s;
        int textX = dg2Var3.getTextX();
        kg2 kg2Var3 = dg2Var3.Hb;
        ImageReceiver imageReceiver2 = dg2Var3.b8;
        ArrayList arrayList2 = dg2Var3.sc;
        this.J = textX;
        this.K = dg2Var3.getTextY();
        if (dg2Var3.getMessageObject().m1 == this.x) {
            float x2 = (un9Var.getX() + dg2Var3.getX()) - sg7Var2.getX();
            float top = ((un9Var.getTop() + (dg2Var3.getPaddingTop() + dg2Var3.getTop())) - sg7Var2.getY()) - (this.U - un9Var.getPaddingBottom());
            float interpolation = ff2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float j = yw2.j(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = bxb.B(j, 2.0f, 3.0f, j * j);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = k93.g.getInterpolation(k93.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (sg7Var2.getMeasuredHeight() * f51));
            boolean z4 = dg2Var3.getBottom() - cn.M(4.0f) > un9Var.getMeasuredHeight() && (((float) dg2Var3.getMeasuredHeight()) + top) - ((float) cn.M(8.0f)) > ((float) measuredHeight) && sg7Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = sg7Var2.getMeasuredWidth();
                float measuredHeight2 = sg7Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                kg2Var = kg2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                sg7Var = sg7Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, v28.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                kg2Var = kg2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                sg7Var = sg7Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = un9Var.getY();
            wx1 wx1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + wx1Var3.X9) - sg7Var.getY()) - cn.M(f8), sg7Var.getMeasuredWidth(), sg7Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + dg2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = dg2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - sg7Var.getY()) * f53);
            float f54 = bxb.f(backgroundDrawableTop, dg2Var3.getBackgroundDrawableBottom() - dg2Var3.getBackgroundDrawableTop(), f14, (this.y - sg7Var.getY()) * f53);
            int M = (int) ((cn.M(4.0f) * f7) + f4 + dg2Var3.getBackgroundDrawableRight());
            qh7 qh7Var3 = this.k;
            float f55 = f12;
            qg7 R1 = !qh7Var3.S2() ? dg2Var3.R1(true) : null;
            if (R1 != null) {
                f15 = f14;
                dg2Var3.setBackgroundTopY(sg7Var.getTop() - un9Var.getTop());
                Drawable k = R1.k();
                if (f6 != 1.0f) {
                    qh7Var = qh7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    wx1Var = wx1Var3;
                    if (ninePatchDrawable != null) {
                        dg2Var = dg2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f55 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                            k.draw(canvas2);
                            k.setAlpha(v28.d4);
                        }
                        R1.setAlpha((int) (f6 * 255.0f));
                        R1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                        R1.I = true;
                        R1.draw(canvas2);
                        R1.I = false;
                        R1.setAlpha(v28.d4);
                    }
                } else {
                    qh7Var = qh7Var3;
                    wx1Var = wx1Var3;
                }
                dg2Var = dg2Var3;
                if (k != null) {
                }
                R1.setAlpha((int) (f6 * 255.0f));
                R1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) f54);
                R1.I = true;
                R1.draw(canvas2);
                R1.I = false;
                R1.setAlpha(v28.d4);
            } else {
                qh7Var = qh7Var3;
                wx1Var = wx1Var3;
                f15 = f14;
                dg2Var = dg2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (R1 != null) {
                if (qh7Var.a4()) {
                    canvas2.clipRect(cn.M(4.0f) + backgroundDrawableLeft, cn.M(4.0f) + y5, M - cn.M(10.0f), f54 - cn.M(4.0f));
                } else {
                    canvas2.clipRect(cn.M(4.0f) + backgroundDrawableLeft, cn.M(4.0f) + y5, M - cn.M(4.0f), f54 - cn.M(4.0f));
                }
            }
            float x3 = (un9Var.getX() + dg2Var.getLeft()) - sg7Var.getX();
            float z5 = pl4.z(y3, f10, f53, f11);
            canvas2.translate(x3, z5);
            dg2 dg2Var4 = dg2Var;
            dg2Var4.B1(f6, canvas2, false);
            dg2Var4.i1(canvas2, f6);
            dg2Var4.V0(canvas2, f6);
            dg2Var4.R0(f6, canvas2, false);
            dg2Var4.r1(canvas2, f6, null);
            dg2Var4.W0(canvas2, f6);
            dg2Var4.f1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                wx1 wx1Var4 = wx1Var;
                ((rh2[]) wx1Var4.g0.b)[0].c.setAlpha(0.0f);
                ((rh2[]) wx1Var4.g0.b)[0].d.setAlpha(0.0f);
                int M2 = cn.M(10.0f);
                float x4 = this.e - sg7Var.getX();
                float y6 = this.g - sg7Var.getY();
                i2 = M;
                float f56 = f4 + dg2Var4.c8;
                f16 = backgroundDrawableLeft;
                float f57 = dg2Var4.d8 + f11;
                sr9 sr9Var = dg2Var4.x8;
                if (sr9Var == null) {
                    sr9Var = new sr9(dg2Var4);
                    dg2Var4.x8 = sr9Var;
                }
                sr9Var.a(dg2Var4.getMessageObject(), dg2Var4.getCurrentUser(), dg2Var4.getCurrentChat(), this.O, 0);
                boolean d6 = qh7Var.d6();
                f19 = f10;
                z6c z6cVar = this.O;
                if (d6) {
                    u0 = d7c.u0(d7c.Id, z6cVar);
                    f38 = x4;
                    b(d7c.Gd);
                } else {
                    f38 = x4;
                    sr9 sr9Var2 = dg2Var4.x8;
                    if (sr9Var2 != null) {
                        u0 = sr9Var2.I.c;
                    } else if (qh7Var.a4()) {
                        u0 = d7c.u0(d7c.Nb, z6cVar);
                        b(d7c.Lb);
                    } else {
                        u0 = d7c.u0(d7c.Hd, z6cVar);
                        b(d7c.Fd);
                    }
                }
                if (qh7Var.d6()) {
                    f18 = f53;
                    f20 = f54;
                    qh7Var2 = qh7Var;
                    f17 = y5;
                    sr9 sr9Var3 = dg2Var4.x8;
                    if (sr9Var3 != null) {
                        u02 = sr9Var3.I.c;
                    } else {
                        if (qh7Var2.L2()) {
                            qh7 qh7Var4 = qh7Var2.C;
                            if (qh7Var4.D == 0 || !TextUtils.isEmpty(qh7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = qh7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    u02 = d7c.u0(d7c.Ob, z6cVar);
                                }
                            }
                        }
                        u02 = d7c.u0(d7c.Pb, z6cVar);
                    }
                } else if (!qh7Var.a4()) {
                    f18 = f53;
                    f20 = f54;
                    qh7Var2 = qh7Var;
                    f17 = y5;
                    if (!qh7Var2.q4()) {
                        int u03 = d7c.u0(d7c.Jd, z6cVar);
                        if (!qh7Var2.m2) {
                            if (qh7Var2.L2()) {
                                qh7 qh7Var5 = qh7Var2.C;
                                if (qh7Var5.D != 0) {
                                }
                                if (!(qh7.r1(qh7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!dg2Var4.V7) {
                                u03 = d7c.u0(d7c.Kd, z6cVar);
                                f43 = 0.6f;
                                u02 = mr2.f(f43, u03, d7c.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = mr2.f(f43, u03, d7c.b(u03, u0));
                    }
                    u02 = u0;
                } else if (qh7Var.q4()) {
                    f18 = f53;
                    f20 = f54;
                    qh7Var2 = qh7Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = d7c.u0(d7c.Ob, z6cVar);
                    qh7Var2 = qh7Var;
                    f17 = y5;
                    if (qh7Var2.m2) {
                        f18 = f53;
                    } else {
                        if (qh7Var2.L2()) {
                            qh7 qh7Var6 = qh7Var2.C;
                            f18 = f53;
                            if (qh7Var6.D != 0) {
                            }
                            if (!(qh7.r1(qh7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!dg2Var4.V7) {
                            i7 = d7c.u0(d7c.Pb, z6cVar);
                            f44 = 0.6f;
                            f20 = f54;
                            u02 = mr2.f(f44, i7, d7c.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = f54;
                    u02 = mr2.f(f44, i7, d7c.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                d7c.T2.setColor(mr2.f(f27, this.i, u02));
                d7c.S2.setColor(mr2.f(f27, this.h, u0));
                float M3 = dg2Var4.l8 ? f38 - cn.M(44.0f) : f38;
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
                RectF rectF3 = dg2Var4.lb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, z5);
                RectF rectF5 = this.Q;
                cn.Z1(f26, rectF2, rectF4, rectF5);
                f21 = z5;
                f25 = f52;
                qh7 qh7Var7 = qh7Var2;
                float f58 = f6;
                dg2Var4.x8.e(canvas, rectF5, f58, dg2Var4.V7, dg2Var4.getMessageObject().d6());
                canvas2 = canvas;
                dg2Var4.x8.f(canvas2, rectF5, f58);
                if (dg2Var4.l8) {
                    canvas2.save();
                    float V13 = cn.V1(cn.M(35.0f), Math.min(rectF5.height() - cn.M(10.0f), d7c.T2.getTextSize() + d7c.S2.getTextSize() + cn.M(dg2Var4.V7 ? f8 : 7.0f)), f26);
                    float V14 = cn.V1(V1, rectF5.left + cn.M(8.0f), f26);
                    float f59 = rectF5.top;
                    if (!dg2Var4.V7 || (staticLayout = dg2Var4.Z7) == null) {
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
                float f61 = -(qh7Var7.d6() ? cn.M(6.0f) : cn.M(1.0f));
                float M5 = qh7Var7.d6() ? cn.M(1.0f) : cn.M(f8);
                float f62 = (f39 - dg2Var4.j8) + f61;
                float V16 = cn.V1(M3, (f39 - this.L) + f61, f26) + (dg2Var4.l8 ? cn.M(f8) + f41 : 0.0f);
                if (dg2Var4.Y7 != null) {
                    canvas2.save();
                    canvas2.translate(V16, (M5 * f26) + V12);
                    int alpha = d7c.S2.getAlpha();
                    d7c.S2.setAlpha((int) (alpha * f26));
                    dg2Var4.Y7.draw(canvas2);
                    d7c.S2.setAlpha(alpha);
                    q4b q4bVar = ((rh2[]) wx1Var4.g0.b)[0].c;
                    f23 = f40;
                    wx1Var2 = wx1Var4;
                    rectF = rectF5;
                    f42 = f60;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, q4bVar.getWidth(), q4bVar.getHeight(), (int) (f7 * 255.0f), 31);
                    q4bVar.setAlpha(1.0f);
                    q4bVar.draw(canvas2);
                    q4bVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    wx1Var2 = wx1Var4;
                    f23 = f40;
                    f42 = f60;
                }
                if (dg2Var4.V7 && dg2Var4.R7 != null) {
                    if (dg2Var4.x8.h() != dg2Var4.O7) {
                        Drawable drawable = dg2Var4.R7;
                        int h = dg2Var4.x8.h();
                        dg2Var4.O7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    dg2Var4.R7.setBounds((int) (((rectF.right - f42) - cn.M((!dg2Var4.L ? 1 : 0) + 2)) - dg2Var4.R7.getIntrinsicWidth()), (int) (rectF.top + cn.M((!dg2Var4.L ? 1 : 0) + 2)), (int) ((rectF.right - f42) - cn.M((!dg2Var4.L ? 1 : 0) + 2)), (int) (rectF.top + cn.M((!dg2Var4.L ? 1 : 0) + 2) + dg2Var4.R7.getIntrinsicHeight()));
                    dg2Var4.R7.setAlpha((int) (f26 * 255.0f));
                    dg2Var4.R7.draw(canvas2);
                }
                if (dg2Var4.Z7 != null) {
                    canvas2.save();
                    float V17 = cn.V1(cn.M(19.0f), d7c.S2.getTextSize() + cn.M(4.0f) + M5, f26) + V12;
                    if (dg2Var4.V7 && dg2Var4.l8) {
                        f62 -= cn.M(f9);
                    }
                    if (dg2Var4.l8 && (!dg2Var4.V7 || dg2Var4.k8)) {
                        f62 = f41 + cn.M(f8) + f62;
                    }
                    float f63 = f62;
                    if (dg2Var4.W7 && dg2Var4.X7 != null) {
                        float V18 = cn.V1(M3 - dg2Var4.j8, f63, f26);
                        dg2Var4.X7.e((int) V18, cn.M(f9) + ((int) V17), cn.M(12.0f), cn.M(12.0f));
                        d7c.V1.setColor(d7c.u0(qh7Var7.a4() ? d7c.Eb : d7c.ld, z6cVar));
                        canvas2.drawCircle(V18 + cn.M(6.0f), cn.M(8.0f) + V17, cn.M(5.0f), d7c.V1);
                        dg2Var4.X7.h(-1, qh7Var7.a4() ? d7c.kc : d7c.ie, d7c.e7);
                        CheckBoxBase checkBoxBase = dg2Var4.X7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        dg2Var4.X7.a(canvas2);
                    }
                    if (dg2Var4.W7) {
                        f63 += cn.M(16.0f);
                    }
                    if (dg2Var4.k8 && dg2Var4.j8 > 0) {
                        f63 = ((rectF.right - cn.M(8.0f)) - dg2Var4.Z7.getWidth()) - f42;
                    }
                    canvas2.translate(cn.V1(M3 - dg2Var4.j8, f63, f26), V17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    z7b.d(canvas2, arrayList3);
                    o4cVar = this;
                    f24 = f5;
                    co.drawAnimatedEmojis(canvas2, dg2Var4.Z7, dg2Var4.ab, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    dg2Var4.Z7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        z7b z7bVar = (z7b) obj;
                        boolean z6 = z7bVar.p;
                        z7bVar.p = false;
                        if (z6) {
                            z7bVar.h(dg2Var4.Z7.getPaint().getColor());
                        }
                        z7bVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    o4cVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                o4cVar = this;
                f20 = f54;
                f21 = z5;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f55;
                wx1Var2 = wx1Var;
                f27 = f15;
                i2 = M;
            }
            canvas2.save();
            if (dg2Var4.getMessageObject() == null || dg2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + cn.M(4.0f), f17 + cn.M(4.0f), i2 - cn.M(4.0f), f20 - cn.M(4.0f));
            }
            float f64 = (o4cVar.D * f7) + f26;
            canvas2.save();
            float f65 = f13 * f7;
            float z7 = pl4.z(f24, f25, f26, f65);
            float f66 = f22 * f18;
            ArrayList arrayList4 = dg2Var4.getMessageObject().C2;
            nh7 nh7Var2 = o4cVar.F;
            kg2 kg2Var4 = kg2Var;
            canvas2.translate(z7, ((nh7Var2.r(arrayList4, kg2Var4) + f19) * f27) + f66);
            float f67 = f64 * 1.0f;
            canvas2.scale(f64, f67, 0.0f, 0.0f);
            int i9 = o4cVar.M;
            boolean z8 = o4cVar.p;
            int i10 = o4cVar.N;
            boolean z9 = o4cVar.n;
            StaticLayout staticLayout2 = o4cVar.q;
            if (!z9) {
                f28 = f67;
                i3 = i9;
                kg2Var2 = kg2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                dg2Var2 = dg2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f65;
                f33 = f64;
                nh7Var = nh7Var2;
                staticLayout2.draw(canvas2);
                co.drawAnimatedEmojis(canvas2, o4cVar.q, o4cVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z8) {
                int color = staticLayout2.getPaint().getColor();
                float f68 = f23;
                staticLayout2.getPaint().setColor(mr2.f(f68, i9, i10));
                z2 = z9;
                z = z8;
                kg2Var2 = kg2Var4;
                i4 = i10;
                f28 = f67;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                f31 = f68;
                nh7Var = nh7Var2;
                float f69 = f2;
                f33 = f64;
                f29 = f27;
                dg2Var2 = dg2Var4;
                f32 = f65;
                co.drawAnimatedEmojis(canvas, o4cVar.q, o4cVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f69;
            } else {
                nh7Var = nh7Var2;
                float f70 = f2;
                f33 = f64;
                f28 = f67;
                i3 = i9;
                kg2Var2 = kg2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                dg2Var2 = dg2Var4;
                f31 = f23;
                f32 = f65;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f70 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                co.drawAnimatedEmojis(canvas2, o4cVar.q, o4cVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f70);
                f30 = f70;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = o4cVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(pl4.z(f24, o4cVar.m, f26, f32), ((nh7Var.r(dg2Var2.getMessageObject().C2, kg2Var2) + f19) * f29) + f66);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(mr2.p(mr2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(pl4.z(f13, f24, f7, (un9Var.getX() + dg2Var2.getLeft()) - sg7Var.getX()), f21);
                canvas2.scale(f34, f35, dg2Var2.getTextX(), dg2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = d7c.i2.getColor();
                d7c.i2.setColor(i5);
                ArrayList arrayList5 = dg2Var2.getMessageObject().C2;
                dg2 dg2Var5 = dg2Var2;
                float f71 = dg2Var5.x0;
                kg2 kg2Var5 = dg2Var5.Hb;
                if (kg2Var5.o2) {
                    float f72 = kg2Var5.q2;
                    float f73 = kg2Var5.N1;
                    f37 = 1.0f;
                    f71 = (f71 * f73) + ((1.0f - f73) * f72);
                } else {
                    f37 = 1.0f;
                }
                float f74 = f71;
                float f75 = dg2Var5.r0;
                qh7 qh7Var8 = dg2Var5.W5;
                f36 = 0.0f;
                float f76 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                dg2Var5.g1(f75, f74, canvas3, arrayList5, qh7Var8 == null ? 0.0f : qh7Var8.y2, true, f76, false, true, false, false);
                canvas2 = canvas3;
                dg2Var5.K0(canvas2, f76);
                if (d7c.i2.getColor() != color3) {
                    d7c.i2.setColor(color3);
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
                Matrix matrix = o4cVar.v;
                matrix.setTranslate(f36, f77);
                o4cVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f77, sg7Var.getMeasuredWidth(), sg7Var.getMeasuredHeight(), o4cVar.w);
                canvas2.restore();
            }
            float f78 = o4cVar.a;
            float f79 = f78 > 0.4f ? f37 : f78 / 0.4f;
            ju1 ju1Var = o4cVar.H;
            if (f79 == f37) {
                ju1Var.setTextTransitionIsRunning(z3);
            }
            if (ju1Var.getSendButton().getVisibility() != 0 || f79 >= f37) {
                return;
            }
            View sendButton = ju1Var.getSendButton();
            jw1 jw1Var = wx1Var2.q1;
            PointF pointF = o4cVar.P;
            r4d.b(sendButton, jw1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - sg7Var.getX(), pointF.y - sg7Var.getY());
            View sendButton2 = ju1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f79) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return d7c.u0(i, this.O);
    }
}
