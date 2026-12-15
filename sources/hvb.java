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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hvb implements x97 {
    public final float A;
    public final gw1 B;
    public final LinearGradient C;
    public final float D;
    public final qo E;
    public final ua7 F;
    public final NinePatchDrawable G;
    public final ws1 H;
    public final xm I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final rxb O;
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
    public final xa7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final yd2 s;
    public final ag9 t;
    public final y97 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public hvb(yd2 yd2Var, gw1 gw1Var, ag9 ag9Var, y97 y97Var, rxb rxbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        w97 N1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new qo((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = rxbVar;
        if (yd2Var.getMessageObject().B2 == null || yd2Var.getMessageObject().B2.size() > 1 || yd2Var.getMessageObject().B2.isEmpty() || ((ua7) yd2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = yd2Var;
        this.t = ag9Var;
        this.u = y97Var;
        this.B = gw1Var;
        ws1 ws1Var = gw1Var.a0;
        this.H = ws1Var;
        if (ws1Var == null || ws1Var.getEditField() == null || ws1Var.getEditField().getLayout() == null) {
            return;
        }
        ws1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = yd2Var.getMessageObject();
        if (!yd2Var.getTransitionParams().w0) {
            yd2Var.draw(new Canvas());
        }
        yd2Var.setEnterTransitionInProgress(true);
        Editable editText = ws1Var.getEditText();
        CharSequence charSequence = yd2Var.getMessageObject().v;
        this.n = false;
        this.o = ws1Var.D6 != 0 && SystemClock.uptimeMillis() - ws1Var.D6 < 1500;
        ws1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = vxb.i2;
        Typeface typeface = bm.a;
        if (yd2Var.getMessageObject().P1 != 0) {
            boolean z = yd2Var.getMessageObject().P1 == yd2Var.getMessageObject().Q1;
            switch (Math.max(yd2Var.getMessageObject().P1, yd2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = vxb.s2[0];
                        break;
                    } else {
                        textPaint = vxb.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = vxb.s2[1];
                        break;
                    } else {
                        textPaint = vxb.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = vxb.s2[2];
                        break;
                    } else {
                        textPaint = vxb.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = vxb.s2[3];
                        break;
                    } else {
                        textPaint = vxb.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = vxb.s2[4];
                        break;
                    } else {
                        textPaint = vxb.s2[5];
                        break;
                    }
                default:
                    textPaint = vxb.s2[5];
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
            CharSequence M3 = bm.M3(editText, iArr);
            if (iArr[0] > 0) {
                i = ws1Var.getEditField().getLayout().getLineTop(ws1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ws1Var.getEditField().getLayout().getLineBottom(ws1Var.getEditField().getLayout().getLineForOffset(M3.length() + iArr[0]));
            } else {
                i = 0;
            }
            bn.cloneSpans(charSequence);
            charSequence = oy3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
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
        this.I = bn.update(2, (View) null, this.I, staticLayout);
        ysc.b(ws1Var.getEditField(), gw1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((bm.M(10.0f) + f) - ws1Var.getEditField().getScrollY()) + i;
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
        float M = bm.M(4.0f) + f;
        this.j = M;
        if (this.H.Z0()) {
            this.j = M - bm.M(12.0f);
        }
        this.y = f + ws1Var.getEditField().getMeasuredHeight();
        ua7 ua7Var = (ua7) yd2Var.getMessageObject().B2.get(0);
        this.F = ua7Var;
        StaticLayout staticLayout3 = ua7Var.e;
        int i5 = vxb.Qc;
        double h = hp2.h(vxb.u0(i5, this.O));
        int i6 = vxb.Fe;
        if (Math.abs(h - hp2.h(vxb.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = vxb.u0(i6, this.O);
        this.N = vxb.u0(i5, this.O);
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
                    spannableString2.setSpan(new w03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new w03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((ua7) yd2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (yd2Var.getMessageObject().O1() == 0 || yd2Var.V7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            sva svaVar = ((nf2[]) gw1Var.c0.b)[0].c;
            ysc.b(svaVar, gw1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) svaVar.getParent()).getWidth();
            sva svaVar2 = ((nf2[]) gw1Var.c0.b)[0].d;
            ysc.b(svaVar2, gw1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = svaVar.getTextColor();
            this.i = svaVar2.getTextColor();
            this.j -= bm.M(46.0f);
        }
        this.U = ag9Var.getPaddingBottom() - (gw1Var.Ad - ws1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, bm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = yd2Var.getMessageObject().m1;
        ws1Var.getEditField().setAlpha(0.0f);
        ws1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = yd2Var.V7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && yd2Var.V7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = yd2Var.V7.getWidth() - yd2Var.V7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new hl(this, ws1Var, y97Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        y97Var.a.add(this);
        y97Var.a();
        y97Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new ug5(this, y97Var, yd2Var, ws1Var, gw1Var));
        if (doa.o() != 2 || (N1 = yd2Var.N1(true)) == null) {
            return;
        }
        int u0 = vxb.u0(vxb.De, this.O);
        Rect rect = N1.o;
        if (N1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(N1.b(50.0f), N1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(N1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            N1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            N1.c(canvas, paint3);
            N1.F = new NinePatchDrawable(createBitmap, l5f.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            N1.setBounds(rect);
        }
        if (N1.G != u0) {
            N1.G = u0;
            N1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = N1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((xa7.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((xa7.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // x97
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
        fe2 fe2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        y97 y97Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        xa7 xa7Var;
        gw1 gw1Var;
        float f15;
        yd2 yd2Var;
        int i2;
        float f16;
        float f17;
        float f18;
        float f19;
        hvb hvbVar;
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
        fe2 fe2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        yd2 yd2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        ua7 ua7Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int u0;
        xa7 xa7Var2;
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
        ag9 ag9Var = this.t;
        float y = ag9Var.getY();
        y97 y97Var2 = this.u;
        float y2 = (y - y97Var2.getY()) + ag9Var.getMeasuredHeight();
        float x = this.z - y97Var2.getX();
        float y3 = this.A - y97Var2.getY();
        yd2 yd2Var3 = this.s;
        int textX = yd2Var3.getTextX();
        fe2 fe2Var3 = yd2Var3.Ab;
        ImageReceiver imageReceiver2 = yd2Var3.Y7;
        ArrayList arrayList2 = yd2Var3.lc;
        this.J = textX;
        this.K = yd2Var3.getTextY();
        if (yd2Var3.getMessageObject().m1 == this.x) {
            float x2 = (ag9Var.getX() + yd2Var3.getX()) - y97Var2.getX();
            float top = ((ag9Var.getTop() + (yd2Var3.getPaddingTop() + yd2Var3.getTop())) - y97Var2.getY()) - (this.U - ag9Var.getPaddingBottom());
            float interpolation = cd2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float g = zu2.g(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = c4c.z(g, 2.0f, 3.0f, g * g);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = f73.g.getInterpolation(f73.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (y97Var2.getMeasuredHeight() * f51));
            boolean z4 = yd2Var3.getBottom() - bm.M(4.0f) > ag9Var.getMeasuredHeight() && (((float) yd2Var3.getMeasuredHeight()) + top) - ((float) bm.M(8.0f)) > ((float) measuredHeight) && y97Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = y97Var2.getMeasuredWidth();
                float measuredHeight2 = y97Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                fe2Var = fe2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                y97Var = y97Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, ov7.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                fe2Var = fe2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                y97Var = y97Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = ag9Var.getY();
            gw1 gw1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + gw1Var3.R9) - y97Var.getY()) - bm.M(f8), y97Var.getMeasuredWidth(), y97Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + yd2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = yd2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - y97Var.getY()) * f53);
            float u = ms9.u(backgroundDrawableTop, yd2Var3.getBackgroundDrawableBottom() - yd2Var3.getBackgroundDrawableTop(), f14, (this.y - y97Var.getY()) * f53);
            int M = (int) ((bm.M(4.0f) * f7) + f4 + yd2Var3.getBackgroundDrawableRight());
            xa7 xa7Var3 = this.k;
            float f54 = f12;
            w97 N1 = !xa7Var3.K2() ? yd2Var3.N1(true) : null;
            if (N1 != null) {
                f15 = f14;
                yd2Var3.setBackgroundTopY(y97Var.getTop() - ag9Var.getTop());
                Drawable l = N1.l();
                if (f6 != 1.0f) {
                    xa7Var = xa7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    gw1Var = gw1Var3;
                    if (ninePatchDrawable != null) {
                        yd2Var = yd2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                        ninePatchDrawable.draw(canvas2);
                        if (l != null) {
                            l.setAlpha((int) (f54 * 255.0f));
                            l.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                            l.draw(canvas2);
                            l.setAlpha(ov7.d4);
                        }
                        N1.setAlpha((int) (f6 * 255.0f));
                        N1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                        N1.I = true;
                        N1.draw(canvas2);
                        N1.I = false;
                        N1.setAlpha(ov7.d4);
                    }
                } else {
                    xa7Var = xa7Var3;
                    gw1Var = gw1Var3;
                }
                yd2Var = yd2Var3;
                if (l != null) {
                }
                N1.setAlpha((int) (f6 * 255.0f));
                N1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) u);
                N1.I = true;
                N1.draw(canvas2);
                N1.I = false;
                N1.setAlpha(ov7.d4);
            } else {
                xa7Var = xa7Var3;
                gw1Var = gw1Var3;
                f15 = f14;
                yd2Var = yd2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (N1 != null) {
                if (xa7Var.Q3()) {
                    canvas2.clipRect(bm.M(4.0f) + backgroundDrawableLeft, bm.M(4.0f) + y5, M - bm.M(10.0f), u - bm.M(4.0f));
                } else {
                    canvas2.clipRect(bm.M(4.0f) + backgroundDrawableLeft, bm.M(4.0f) + y5, M - bm.M(4.0f), u - bm.M(4.0f));
                }
            }
            float x3 = (ag9Var.getX() + yd2Var.getLeft()) - y97Var.getX();
            float z5 = go4.z(y3, f10, f53, f11);
            canvas2.translate(x3, z5);
            yd2 yd2Var4 = yd2Var;
            yd2Var4.y1(f6, canvas2, false);
            yd2Var4.g1(canvas2, f6);
            yd2Var4.T0(canvas2, f6);
            yd2Var4.P0(f6, canvas2, false);
            yd2Var4.p1(canvas2, f6, null);
            yd2Var4.U0(canvas2, f6);
            yd2Var4.d1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                gw1 gw1Var4 = gw1Var;
                ((nf2[]) gw1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((nf2[]) gw1Var4.c0.b)[0].d.setAlpha(0.0f);
                int M2 = bm.M(10.0f);
                float x4 = this.e - y97Var.getX();
                float y6 = this.g - y97Var.getY();
                i2 = M;
                float f55 = f4 + yd2Var4.Z7;
                f16 = backgroundDrawableLeft;
                float f56 = yd2Var4.a8 + f11;
                wj9 wj9Var = yd2Var4.u8;
                if (wj9Var == null) {
                    wj9Var = new wj9(yd2Var4);
                    yd2Var4.u8 = wj9Var;
                }
                wj9Var.a(yd2Var4.getMessageObject(), yd2Var4.getCurrentUser(), yd2Var4.getCurrentChat(), this.O, 0);
                boolean T5 = xa7Var.T5();
                f19 = f10;
                rxb rxbVar = this.O;
                if (T5) {
                    u0 = vxb.u0(vxb.Id, rxbVar);
                    f38 = x4;
                    b(vxb.Gd);
                } else {
                    f38 = x4;
                    wj9 wj9Var2 = yd2Var4.u8;
                    if (wj9Var2 != null) {
                        u0 = wj9Var2.I.c;
                    } else if (xa7Var.Q3()) {
                        u0 = vxb.u0(vxb.Nb, rxbVar);
                        b(vxb.Lb);
                    } else {
                        u0 = vxb.u0(vxb.Hd, rxbVar);
                        b(vxb.Fd);
                    }
                }
                if (xa7Var.T5()) {
                    f18 = f53;
                    f20 = u;
                    xa7Var2 = xa7Var;
                    f17 = y5;
                    wj9 wj9Var3 = yd2Var4.u8;
                    if (wj9Var3 != null) {
                        u02 = wj9Var3.I.c;
                    } else {
                        if (xa7Var2.D2()) {
                            xa7 xa7Var4 = xa7Var2.C;
                            if (xa7Var4.D == 0 || !TextUtils.isEmpty(xa7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = xa7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    u02 = vxb.u0(vxb.Ob, rxbVar);
                                }
                            }
                        }
                        u02 = vxb.u0(vxb.Pb, rxbVar);
                    }
                } else if (!xa7Var.Q3()) {
                    f18 = f53;
                    f20 = u;
                    xa7Var2 = xa7Var;
                    f17 = y5;
                    if (!xa7Var2.g4()) {
                        int u03 = vxb.u0(vxb.Jd, rxbVar);
                        if (!xa7Var2.l2) {
                            if (xa7Var2.D2()) {
                                xa7 xa7Var5 = xa7Var2.C;
                                if (xa7Var5.D != 0) {
                                }
                                if (!(xa7.o1(xa7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!yd2Var4.S7) {
                                u03 = vxb.u0(vxb.Kd, rxbVar);
                                f43 = 0.6f;
                                u02 = hp2.f(f43, u03, vxb.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = hp2.f(f43, u03, vxb.b(u03, u0));
                    }
                    u02 = u0;
                } else if (xa7Var.g4()) {
                    f18 = f53;
                    f20 = u;
                    xa7Var2 = xa7Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = vxb.u0(vxb.Ob, rxbVar);
                    xa7Var2 = xa7Var;
                    f17 = y5;
                    if (xa7Var2.l2) {
                        f18 = f53;
                    } else {
                        if (xa7Var2.D2()) {
                            xa7 xa7Var6 = xa7Var2.C;
                            f18 = f53;
                            if (xa7Var6.D != 0) {
                            }
                            if (!(xa7.o1(xa7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!yd2Var4.S7) {
                            i7 = vxb.u0(vxb.Pb, rxbVar);
                            f44 = 0.6f;
                            f20 = u;
                            u02 = hp2.f(f44, i7, vxb.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = u;
                    u02 = hp2.f(f44, i7, vxb.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                vxb.T2.setColor(hp2.f(f27, this.i, u02));
                vxb.S2.setColor(hp2.f(f27, this.h, u0));
                float M3 = yd2Var4.i8 ? f38 - bm.M(44.0f) : f38;
                f26 = f54;
                float U1 = bm.U1(M3, f55, f26);
                float U12 = bm.U1((bm.M(12.0f) * f27) + y6, f56, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f55;
                    float M4 = bm.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f55;
                }
                RectF rectF2 = bm.P;
                rectF2.set(M3, y6, this.f + M3, bm.M(35.0f) + y6);
                rectF2.offset(0.0f, bm.M(12.0f) * f27);
                RectF rectF3 = yd2Var4.eb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, z5);
                RectF rectF5 = this.Q;
                bm.Y1(f26, rectF2, rectF4, rectF5);
                f21 = z5;
                f25 = f52;
                xa7 xa7Var7 = xa7Var2;
                float f57 = f6;
                yd2Var4.u8.e(canvas, rectF5, f57, yd2Var4.S7, yd2Var4.getMessageObject().T5());
                canvas2 = canvas;
                yd2Var4.u8.f(canvas2, rectF5, f57);
                if (yd2Var4.i8) {
                    canvas2.save();
                    float U13 = bm.U1(bm.M(35.0f), Math.min(rectF5.height() - bm.M(10.0f), vxb.T2.getTextSize() + vxb.S2.getTextSize() + bm.M(yd2Var4.S7 ? f8 : 7.0f)), f26);
                    float U14 = bm.U1(U1, rectF5.left + bm.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!yd2Var4.S7 || (staticLayout = yd2Var4.W7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float U15 = bm.U1(U12, f58 + bm.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(U14, U15, U13, U13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f41 = U13;
                        }
                    }
                    i6 = 0;
                    float U152 = bm.U1(U12, f58 + bm.M(i6 + 5), f26);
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
                float f60 = -(xa7Var7.T5() ? bm.M(6.0f) : bm.M(1.0f));
                float M5 = xa7Var7.T5() ? bm.M(1.0f) : bm.M(f8);
                float f61 = (f39 - yd2Var4.g8) + f60;
                float U16 = bm.U1(M3, (f39 - this.L) + f60, f26) + (yd2Var4.i8 ? bm.M(f8) + f41 : 0.0f);
                if (yd2Var4.V7 != null) {
                    canvas2.save();
                    canvas2.translate(U16, (M5 * f26) + U12);
                    int alpha = vxb.S2.getAlpha();
                    vxb.S2.setAlpha((int) (alpha * f26));
                    yd2Var4.V7.draw(canvas2);
                    vxb.S2.setAlpha(alpha);
                    sva svaVar = ((nf2[]) gw1Var4.c0.b)[0].c;
                    f23 = f40;
                    gw1Var2 = gw1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, svaVar.getWidth(), svaVar.getHeight(), (int) (f7 * 255.0f), 31);
                    svaVar.setAlpha(1.0f);
                    svaVar.draw(canvas2);
                    svaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    gw1Var2 = gw1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (yd2Var4.S7 && yd2Var4.O7 != null) {
                    if (yd2Var4.u8.h() != yd2Var4.L7) {
                        Drawable drawable = yd2Var4.O7;
                        int h = yd2Var4.u8.h();
                        yd2Var4.L7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    yd2Var4.O7.setBounds((int) (((rectF.right - f42) - bm.M((!yd2Var4.I ? 1 : 0) + 2)) - yd2Var4.O7.getIntrinsicWidth()), (int) (rectF.top + bm.M((!yd2Var4.I ? 1 : 0) + 2)), (int) ((rectF.right - f42) - bm.M((!yd2Var4.I ? 1 : 0) + 2)), (int) (rectF.top + bm.M((!yd2Var4.I ? 1 : 0) + 2) + yd2Var4.O7.getIntrinsicHeight()));
                    yd2Var4.O7.setAlpha((int) (f26 * 255.0f));
                    yd2Var4.O7.draw(canvas2);
                }
                if (yd2Var4.W7 != null) {
                    canvas2.save();
                    float U17 = bm.U1(bm.M(19.0f), vxb.S2.getTextSize() + bm.M(4.0f) + M5, f26) + U12;
                    if (yd2Var4.S7 && yd2Var4.i8) {
                        f61 -= bm.M(f9);
                    }
                    if (yd2Var4.i8 && (!yd2Var4.S7 || yd2Var4.h8)) {
                        f61 = f41 + bm.M(f8) + f61;
                    }
                    float f62 = f61;
                    if (yd2Var4.T7 && yd2Var4.U7 != null) {
                        float U18 = bm.U1(M3 - yd2Var4.g8, f62, f26);
                        yd2Var4.U7.e((int) U18, bm.M(f9) + ((int) U17), bm.M(12.0f), bm.M(12.0f));
                        vxb.V1.setColor(vxb.u0(xa7Var7.Q3() ? vxb.Eb : vxb.ld, rxbVar));
                        canvas2.drawCircle(U18 + bm.M(6.0f), bm.M(8.0f) + U17, bm.M(5.0f), vxb.V1);
                        yd2Var4.U7.h(-1, xa7Var7.Q3() ? vxb.kc : vxb.ie, vxb.e7);
                        CheckBoxBase checkBoxBase = yd2Var4.U7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        yd2Var4.U7.a(canvas2);
                    }
                    if (yd2Var4.T7) {
                        f62 += bm.M(16.0f);
                    }
                    if (yd2Var4.h8 && yd2Var4.g8 > 0) {
                        f62 = ((rectF.right - bm.M(8.0f)) - yd2Var4.W7.getWidth()) - f42;
                    }
                    canvas2.translate(bm.U1(M3 - yd2Var4.g8, f62, f26), U17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    zya.d(canvas2, arrayList3);
                    hvbVar = this;
                    f24 = f5;
                    bn.drawAnimatedEmojis(canvas2, yd2Var4.W7, yd2Var4.Ta, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    yd2Var4.W7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        zya zyaVar = (zya) obj;
                        boolean z6 = zyaVar.p;
                        zyaVar.p = false;
                        if (z6) {
                            zyaVar.h(yd2Var4.W7.getPaint().getColor());
                        }
                        zyaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    hvbVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                i2 = M;
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                hvbVar = this;
                f20 = u;
                f21 = z5;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                gw1Var2 = gw1Var;
                f27 = f15;
            }
            canvas2.save();
            if (yd2Var4.getMessageObject() == null || yd2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + bm.M(4.0f), f17 + bm.M(4.0f), i2 - bm.M(4.0f), f20 - bm.M(4.0f));
            }
            float f63 = (hvbVar.D * f7) + f26;
            canvas2.save();
            float f64 = f13 * f7;
            float z7 = go4.z(f24, f25, f26, f64);
            float f65 = f22 * f18;
            ArrayList arrayList4 = yd2Var4.getMessageObject().B2;
            ua7 ua7Var2 = hvbVar.F;
            fe2 fe2Var4 = fe2Var;
            canvas2.translate(z7, ((ua7Var2.r(arrayList4, fe2Var4) + f19) * f27) + f65);
            float f66 = f63 * 1.0f;
            canvas2.scale(f63, f66, 0.0f, 0.0f);
            int i9 = hvbVar.M;
            boolean z8 = hvbVar.p;
            int i10 = hvbVar.N;
            boolean z9 = hvbVar.n;
            StaticLayout staticLayout2 = hvbVar.q;
            if (!z9) {
                f28 = f66;
                i3 = i9;
                fe2Var2 = fe2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                yd2Var2 = yd2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f64;
                f33 = f63;
                ua7Var = ua7Var2;
                staticLayout2.draw(canvas2);
                bn.drawAnimatedEmojis(canvas2, hvbVar.q, hvbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z8) {
                int color = staticLayout2.getPaint().getColor();
                float f67 = f23;
                staticLayout2.getPaint().setColor(hp2.f(f67, i9, i10));
                z2 = z9;
                z = z8;
                fe2Var2 = fe2Var4;
                i4 = i10;
                f28 = f66;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                ua7Var = ua7Var2;
                float f68 = f2;
                f33 = f63;
                f29 = f27;
                yd2Var2 = yd2Var4;
                f32 = f64;
                f31 = f67;
                bn.drawAnimatedEmojis(canvas, hvbVar.q, hvbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f68;
            } else {
                ua7Var = ua7Var2;
                float f69 = f2;
                f33 = f63;
                f28 = f66;
                i3 = i9;
                fe2Var2 = fe2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                yd2Var2 = yd2Var4;
                f31 = f23;
                f32 = f64;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f69 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                bn.drawAnimatedEmojis(canvas2, hvbVar.q, hvbVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                f30 = f69;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = hvbVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(go4.z(f24, hvbVar.m, f26, f32), ((ua7Var.r(yd2Var2.getMessageObject().B2, fe2Var2) + f19) * f29) + f65);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(hp2.o(hp2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(go4.z(f13, f24, f7, (ag9Var.getX() + yd2Var2.getLeft()) - y97Var.getX()), f21);
                canvas2.scale(f34, f35, yd2Var2.getTextX(), yd2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = vxb.i2.getColor();
                vxb.i2.setColor(i5);
                ArrayList arrayList5 = yd2Var2.getMessageObject().B2;
                yd2 yd2Var5 = yd2Var2;
                float f70 = yd2Var5.u0;
                fe2 fe2Var5 = yd2Var5.Ab;
                if (fe2Var5.m2) {
                    float f71 = fe2Var5.o2;
                    float f72 = fe2Var5.L1;
                    f37 = 1.0f;
                    f70 = (f70 * f72) + ((1.0f - f72) * f71);
                } else {
                    f37 = 1.0f;
                }
                float f73 = f70;
                float f74 = yd2Var5.o0;
                xa7 xa7Var8 = yd2Var5.T5;
                f36 = 0.0f;
                float f75 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                yd2Var5.e1(f74, f73, canvas3, arrayList5, xa7Var8 == null ? 0.0f : xa7Var8.x2, true, f75, false, true, false, false);
                canvas2 = canvas3;
                yd2Var5.I0(canvas2, f75);
                if (vxb.i2.getColor() != color3) {
                    vxb.i2.setColor(color3);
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
                Matrix matrix = hvbVar.v;
                matrix.setTranslate(f36, f76);
                hvbVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f76, y97Var.getMeasuredWidth(), y97Var.getMeasuredHeight(), hvbVar.w);
                canvas2.restore();
            }
            float f77 = hvbVar.a;
            float f78 = f77 > 0.4f ? f37 : f77 / 0.4f;
            ws1 ws1Var = hvbVar.H;
            if (f78 == f37) {
                ws1Var.setTextTransitionIsRunning(z3);
            }
            if (ws1Var.getSendButton().getVisibility() != 0 || f78 >= f37) {
                return;
            }
            View sendButton = ws1Var.getSendButton();
            uu1 uu1Var = gw1Var2.m1;
            PointF pointF = hvbVar.P;
            ysc.b(sendButton, uu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - y97Var.getX(), pointF.y - y97Var.getY());
            View sendButton2 = ws1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f78) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return vxb.u0(i, this.O);
    }
}
