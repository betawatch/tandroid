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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t3c implements tf7 {
    public final float A;
    public final zw1 B;
    public final LinearGradient C;
    public final float D;
    public final ro E;
    public final rg7 F;
    public final NinePatchDrawable G;
    public final ot1 H;
    public final ym I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final f6c O;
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
    public final ug7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final bf2 s;
    public final bn9 t;
    public final uf7 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public t3c(bf2 bf2Var, zw1 zw1Var, bn9 bn9Var, uf7 uf7Var, f6c f6cVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        sf7 O1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new ro((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = f6cVar;
        if (bf2Var.getMessageObject().B2 == null || bf2Var.getMessageObject().B2.size() > 1 || bf2Var.getMessageObject().B2.isEmpty() || ((rg7) bf2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = bf2Var;
        this.t = bn9Var;
        this.u = uf7Var;
        this.B = zw1Var;
        ot1 ot1Var = zw1Var.d0;
        this.H = ot1Var;
        if (ot1Var == null || ot1Var.getEditField() == null || ot1Var.getEditField().getLayout() == null) {
            return;
        }
        ot1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = bf2Var.getMessageObject();
        if (!bf2Var.getTransitionParams().w0) {
            bf2Var.draw(new Canvas());
        }
        bf2Var.setEnterTransitionInProgress(true);
        Editable editText = ot1Var.getEditText();
        CharSequence charSequence = bf2Var.getMessageObject().v;
        this.n = false;
        this.o = ot1Var.G6 != 0 && SystemClock.uptimeMillis() - ot1Var.G6 < 1500;
        ot1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = j6c.i2;
        Typeface typeface = cm.a;
        if (bf2Var.getMessageObject().P1 != 0) {
            boolean z = bf2Var.getMessageObject().P1 == bf2Var.getMessageObject().Q1;
            switch (Math.max(bf2Var.getMessageObject().P1, bf2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = j6c.s2[0];
                        break;
                    } else {
                        textPaint = j6c.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = j6c.s2[1];
                        break;
                    } else {
                        textPaint = j6c.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = j6c.s2[2];
                        break;
                    } else {
                        textPaint = j6c.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = j6c.s2[3];
                        break;
                    } else {
                        textPaint = j6c.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = j6c.s2[4];
                        break;
                    } else {
                        textPaint = j6c.s2[5];
                        break;
                    }
                default:
                    textPaint = j6c.s2[5];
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
            CharSequence M3 = cm.M3(editText, iArr);
            if (iArr[0] > 0) {
                i = ot1Var.getEditField().getLayout().getLineTop(ot1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ot1Var.getEditField().getLayout().getLineBottom(ot1Var.getEditField().getLayout().getLineForOffset(M3.length() + iArr[0]));
            } else {
                i = 0;
            }
            cn.cloneSpans(charSequence);
            charSequence = m14.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = ot1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = ot1Var.getEditField().getLayout().getLineCount();
        int width = (int) (ot1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = cn.update(2, (View) null, this.I, staticLayout);
        s3d.b(ot1Var.getEditField(), zw1Var.p1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((cm.M(10.0f) + f) - ot1Var.getEditField().getScrollY()) + i;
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
        float M = cm.M(4.0f) + f;
        this.j = M;
        if (this.H.c1()) {
            this.j = M - cm.M(12.0f);
        }
        this.y = f + ot1Var.getEditField().getMeasuredHeight();
        rg7 rg7Var = (rg7) bf2Var.getMessageObject().B2.get(0);
        this.F = rg7Var;
        StaticLayout staticLayout3 = rg7Var.e;
        int i5 = j6c.Qc;
        double h = lq2.h(j6c.u0(i5, this.O));
        int i6 = j6c.Fe;
        if (Math.abs(h - lq2.h(j6c.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = j6c.u0(i6, this.O);
        this.N = j6c.u0(i5, this.O);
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
                    spannableString2.setSpan(new b23((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new b23((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((rg7) bf2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (bf2Var.getMessageObject().O1() == 0 || bf2Var.Y7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            t3b t3bVar = ((qg2[]) zw1Var.f0.b)[0].c;
            s3d.b(t3bVar, zw1Var.p1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) t3bVar.getParent()).getWidth();
            t3b t3bVar2 = ((qg2[]) zw1Var.f0.b)[0].d;
            s3d.b(t3bVar2, zw1Var.p1, this.P);
            float f4 = this.P.y;
            this.h = t3bVar.getTextColor();
            this.i = t3bVar2.getTextColor();
            this.j -= cm.M(46.0f);
        }
        this.U = bn9Var.getPaddingBottom() - (zw1Var.Ed - ot1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, cm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = bf2Var.getMessageObject().m1;
        ot1Var.getEditField().setAlpha(0.0f);
        ot1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = bf2Var.Y7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && bf2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = bf2Var.Y7.getWidth() - bf2Var.Y7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new il(this, ot1Var, uf7Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        uf7Var.a.add(this);
        uf7Var.a();
        uf7Var.c.invalidate();
        this.E.d();
        ofFloat.addListener(new sl5(this, uf7Var, bf2Var, ot1Var, zw1Var));
        if (hwa.o() != 2 || (O1 = bf2Var.O1(true)) == null) {
            return;
        }
        int u0 = j6c.u0(j6c.De, this.O);
        Rect rect = O1.o;
        if (O1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(O1.b(50.0f), O1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(O1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            O1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            O1.c(canvas, paint3);
            O1.F = new NinePatchDrawable(createBitmap, sgf.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            O1.setBounds(rect);
        }
        if (O1.G != u0) {
            O1.G = u0;
            O1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = O1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((ug7.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((ug7.o1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // tf7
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
        if2 if2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        uf7 uf7Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        ug7 ug7Var;
        zw1 zw1Var;
        float f15;
        bf2 bf2Var;
        float f16;
        float f17;
        float f18;
        float f19;
        t3c t3cVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        zw1 zw1Var2;
        float f27;
        int i2;
        float f28;
        int i3;
        if2 if2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        bf2 bf2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        rg7 rg7Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int u0;
        ug7 ug7Var2;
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
        bn9 bn9Var = this.t;
        float y = bn9Var.getY();
        uf7 uf7Var2 = this.u;
        float y2 = (y - uf7Var2.getY()) + bn9Var.getMeasuredHeight();
        float x = this.z - uf7Var2.getX();
        float y3 = this.A - uf7Var2.getY();
        bf2 bf2Var3 = this.s;
        int textX = bf2Var3.getTextX();
        if2 if2Var3 = bf2Var3.Hb;
        ImageReceiver imageReceiver2 = bf2Var3.b8;
        ArrayList arrayList2 = bf2Var3.sc;
        this.J = textX;
        this.K = bf2Var3.getTextY();
        if (bf2Var3.getMessageObject().m1 == this.x) {
            float x2 = (bn9Var.getX() + bf2Var3.getX()) - uf7Var2.getX();
            float top = ((bn9Var.getTop() + (bf2Var3.getPaddingTop() + bf2Var3.getTop())) - uf7Var2.getY()) - (this.U - bn9Var.getPaddingBottom());
            float interpolation = fe2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float j = xv2.j(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = cyb.B(j, 2.0f, 3.0f, j * j);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = i83.g.getInterpolation(i83.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (uf7Var2.getMeasuredHeight() * f51));
            boolean z4 = bf2Var3.getBottom() - cm.M(4.0f) > bn9Var.getMeasuredHeight() && (((float) bf2Var3.getMeasuredHeight()) + top) - ((float) cm.M(8.0f)) > ((float) measuredHeight) && uf7Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = uf7Var2.getMeasuredWidth();
                float measuredHeight2 = uf7Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                if2Var = if2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                uf7Var = uf7Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, v18.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                if2Var = if2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                uf7Var = uf7Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = bn9Var.getY();
            zw1 zw1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + zw1Var3.V9) - uf7Var.getY()) - cm.M(f8), uf7Var.getMeasuredWidth(), uf7Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + bf2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = bf2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - uf7Var.getY()) * f53);
            float e = cyb.e(backgroundDrawableTop, bf2Var3.getBackgroundDrawableBottom() - bf2Var3.getBackgroundDrawableTop(), f14, (this.y - uf7Var.getY()) * f53);
            int M = (int) ((cm.M(4.0f) * f7) + f4 + bf2Var3.getBackgroundDrawableRight());
            ug7 ug7Var3 = this.k;
            float f54 = f12;
            sf7 O1 = !ug7Var3.N2() ? bf2Var3.O1(true) : null;
            if (O1 != null) {
                f15 = f14;
                bf2Var3.setBackgroundTopY(uf7Var.getTop() - bn9Var.getTop());
                Drawable l = O1.l();
                if (f6 != 1.0f) {
                    ug7Var = ug7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    zw1Var = zw1Var3;
                    if (ninePatchDrawable != null) {
                        bf2Var = bf2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) e);
                        ninePatchDrawable.draw(canvas2);
                        if (l != null) {
                            l.setAlpha((int) (f54 * 255.0f));
                            l.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) e);
                            l.draw(canvas2);
                            l.setAlpha(v18.d4);
                        }
                        O1.setAlpha((int) (f6 * 255.0f));
                        O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) e);
                        O1.I = true;
                        O1.draw(canvas2);
                        O1.I = false;
                        O1.setAlpha(v18.d4);
                    }
                } else {
                    ug7Var = ug7Var3;
                    zw1Var = zw1Var3;
                }
                bf2Var = bf2Var3;
                if (l != null) {
                }
                O1.setAlpha((int) (f6 * 255.0f));
                O1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) e);
                O1.I = true;
                O1.draw(canvas2);
                O1.I = false;
                O1.setAlpha(v18.d4);
            } else {
                ug7Var = ug7Var3;
                zw1Var = zw1Var3;
                f15 = f14;
                bf2Var = bf2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (O1 != null) {
                if (ug7Var.T3()) {
                    canvas2.clipRect(cm.M(4.0f) + backgroundDrawableLeft, cm.M(4.0f) + y5, M - cm.M(10.0f), e - cm.M(4.0f));
                } else {
                    canvas2.clipRect(cm.M(4.0f) + backgroundDrawableLeft, cm.M(4.0f) + y5, M - cm.M(4.0f), e - cm.M(4.0f));
                }
            }
            float x3 = (bn9Var.getX() + bf2Var.getLeft()) - uf7Var.getX();
            float z5 = nk4.z(y3, f10, f53, f11);
            canvas2.translate(x3, z5);
            bf2 bf2Var4 = bf2Var;
            bf2Var4.z1(f6, canvas2, false);
            bf2Var4.g1(canvas2, f6);
            bf2Var4.T0(canvas2, f6);
            bf2Var4.P0(f6, canvas2, false);
            bf2Var4.p1(canvas2, f6, null);
            bf2Var4.U0(canvas2, f6);
            bf2Var4.d1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                zw1 zw1Var4 = zw1Var;
                ((qg2[]) zw1Var4.f0.b)[0].c.setAlpha(0.0f);
                ((qg2[]) zw1Var4.f0.b)[0].d.setAlpha(0.0f);
                int M2 = cm.M(10.0f);
                float x4 = this.e - uf7Var.getX();
                float y6 = this.g - uf7Var.getY();
                i2 = M;
                float f55 = f4 + bf2Var4.c8;
                f16 = backgroundDrawableLeft;
                float f56 = bf2Var4.d8 + f11;
                ar9 ar9Var = bf2Var4.x8;
                if (ar9Var == null) {
                    ar9Var = new ar9(bf2Var4);
                    bf2Var4.x8 = ar9Var;
                }
                ar9Var.a(bf2Var4.getMessageObject(), bf2Var4.getCurrentUser(), bf2Var4.getCurrentChat(), this.O, 0);
                boolean W5 = ug7Var.W5();
                f19 = f10;
                f6c f6cVar = this.O;
                if (W5) {
                    u0 = j6c.u0(j6c.Id, f6cVar);
                    f38 = x4;
                    b(j6c.Gd);
                } else {
                    f38 = x4;
                    ar9 ar9Var2 = bf2Var4.x8;
                    if (ar9Var2 != null) {
                        u0 = ar9Var2.I.c;
                    } else if (ug7Var.T3()) {
                        u0 = j6c.u0(j6c.Nb, f6cVar);
                        b(j6c.Lb);
                    } else {
                        u0 = j6c.u0(j6c.Hd, f6cVar);
                        b(j6c.Fd);
                    }
                }
                if (ug7Var.W5()) {
                    f18 = f53;
                    f20 = e;
                    ug7Var2 = ug7Var;
                    f17 = y5;
                    ar9 ar9Var3 = bf2Var4.x8;
                    if (ar9Var3 != null) {
                        u02 = ar9Var3.I.c;
                    } else {
                        if (ug7Var2.G2()) {
                            ug7 ug7Var4 = ug7Var2.C;
                            if (ug7Var4.D == 0 || !TextUtils.isEmpty(ug7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = ug7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    u02 = j6c.u0(j6c.Ob, f6cVar);
                                }
                            }
                        }
                        u02 = j6c.u0(j6c.Pb, f6cVar);
                    }
                } else if (!ug7Var.T3()) {
                    f18 = f53;
                    f20 = e;
                    ug7Var2 = ug7Var;
                    f17 = y5;
                    if (!ug7Var2.j4()) {
                        int u03 = j6c.u0(j6c.Jd, f6cVar);
                        if (!ug7Var2.l2) {
                            if (ug7Var2.G2()) {
                                ug7 ug7Var5 = ug7Var2.C;
                                if (ug7Var5.D != 0) {
                                }
                                if (!(ug7.o1(ug7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!bf2Var4.V7) {
                                u03 = j6c.u0(j6c.Kd, f6cVar);
                                f43 = 0.6f;
                                u02 = lq2.f(f43, u03, j6c.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = lq2.f(f43, u03, j6c.b(u03, u0));
                    }
                    u02 = u0;
                } else if (ug7Var.j4()) {
                    f18 = f53;
                    f20 = e;
                    ug7Var2 = ug7Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = j6c.u0(j6c.Ob, f6cVar);
                    ug7Var2 = ug7Var;
                    f17 = y5;
                    if (ug7Var2.l2) {
                        f18 = f53;
                    } else {
                        if (ug7Var2.G2()) {
                            ug7 ug7Var6 = ug7Var2.C;
                            f18 = f53;
                            if (ug7Var6.D != 0) {
                            }
                            if (!(ug7.o1(ug7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!bf2Var4.V7) {
                            i7 = j6c.u0(j6c.Pb, f6cVar);
                            f44 = 0.6f;
                            f20 = e;
                            u02 = lq2.f(f44, i7, j6c.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = e;
                    u02 = lq2.f(f44, i7, j6c.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                j6c.T2.setColor(lq2.f(f27, this.i, u02));
                j6c.S2.setColor(lq2.f(f27, this.h, u0));
                float M3 = bf2Var4.l8 ? f38 - cm.M(44.0f) : f38;
                f26 = f54;
                float U1 = cm.U1(M3, f55, f26);
                float U12 = cm.U1((cm.M(12.0f) * f27) + y6, f56, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f55;
                    float M4 = cm.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f55;
                }
                RectF rectF2 = cm.P;
                rectF2.set(M3, y6, this.f + M3, cm.M(35.0f) + y6);
                rectF2.offset(0.0f, cm.M(12.0f) * f27);
                RectF rectF3 = bf2Var4.lb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, z5);
                RectF rectF5 = this.Q;
                cm.Y1(f26, rectF2, rectF4, rectF5);
                f21 = z5;
                f25 = f52;
                ug7 ug7Var7 = ug7Var2;
                float f57 = f6;
                bf2Var4.x8.e(canvas, rectF5, f57, bf2Var4.V7, bf2Var4.getMessageObject().W5());
                canvas2 = canvas;
                bf2Var4.x8.f(canvas2, rectF5, f57);
                if (bf2Var4.l8) {
                    canvas2.save();
                    float U13 = cm.U1(cm.M(35.0f), Math.min(rectF5.height() - cm.M(10.0f), j6c.T2.getTextSize() + j6c.S2.getTextSize() + cm.M(bf2Var4.V7 ? f8 : 7.0f)), f26);
                    float U14 = cm.U1(U1, rectF5.left + cm.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!bf2Var4.V7 || (staticLayout = bf2Var4.Z7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float U15 = cm.U1(U12, f58 + cm.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.h0(U14, U15, U13, U13);
                            imageReceiver3.g(canvas2);
                            canvas2.restore();
                            f41 = U13;
                        }
                    }
                    i6 = 0;
                    float U152 = cm.U1(U12, f58 + cm.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.h0(U14, U152, U13, U13);
                    imageReceiver32.g(canvas2);
                    canvas2.restore();
                    f41 = U13;
                } else {
                    f40 = f57;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f59 = M2 * f26;
                canvas2.translate(f59, 0.0f);
                float f60 = -(ug7Var7.W5() ? cm.M(6.0f) : cm.M(1.0f));
                float M5 = ug7Var7.W5() ? cm.M(1.0f) : cm.M(f8);
                float f61 = (f39 - bf2Var4.j8) + f60;
                float U16 = cm.U1(M3, (f39 - this.L) + f60, f26) + (bf2Var4.l8 ? cm.M(f8) + f41 : 0.0f);
                if (bf2Var4.Y7 != null) {
                    canvas2.save();
                    canvas2.translate(U16, (M5 * f26) + U12);
                    int alpha = j6c.S2.getAlpha();
                    j6c.S2.setAlpha((int) (alpha * f26));
                    bf2Var4.Y7.draw(canvas2);
                    j6c.S2.setAlpha(alpha);
                    t3b t3bVar = ((qg2[]) zw1Var4.f0.b)[0].c;
                    f23 = f40;
                    zw1Var2 = zw1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, t3bVar.getWidth(), t3bVar.getHeight(), (int) (f7 * 255.0f), 31);
                    t3bVar.setAlpha(1.0f);
                    t3bVar.draw(canvas2);
                    t3bVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    zw1Var2 = zw1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (bf2Var4.V7 && bf2Var4.R7 != null) {
                    if (bf2Var4.x8.h() != bf2Var4.O7) {
                        Drawable drawable = bf2Var4.R7;
                        int h = bf2Var4.x8.h();
                        bf2Var4.O7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    bf2Var4.R7.setBounds((int) (((rectF.right - f42) - cm.M((!bf2Var4.L ? 1 : 0) + 2)) - bf2Var4.R7.getIntrinsicWidth()), (int) (rectF.top + cm.M((!bf2Var4.L ? 1 : 0) + 2)), (int) ((rectF.right - f42) - cm.M((!bf2Var4.L ? 1 : 0) + 2)), (int) (rectF.top + cm.M((!bf2Var4.L ? 1 : 0) + 2) + bf2Var4.R7.getIntrinsicHeight()));
                    bf2Var4.R7.setAlpha((int) (f26 * 255.0f));
                    bf2Var4.R7.draw(canvas2);
                }
                if (bf2Var4.Z7 != null) {
                    canvas2.save();
                    float U17 = cm.U1(cm.M(19.0f), j6c.S2.getTextSize() + cm.M(4.0f) + M5, f26) + U12;
                    if (bf2Var4.V7 && bf2Var4.l8) {
                        f61 -= cm.M(f9);
                    }
                    if (bf2Var4.l8 && (!bf2Var4.V7 || bf2Var4.k8)) {
                        f61 = f41 + cm.M(f8) + f61;
                    }
                    float f62 = f61;
                    if (bf2Var4.W7 && bf2Var4.X7 != null) {
                        float U18 = cm.U1(M3 - bf2Var4.j8, f62, f26);
                        bf2Var4.X7.e((int) U18, cm.M(f9) + ((int) U17), cm.M(12.0f), cm.M(12.0f));
                        j6c.V1.setColor(j6c.u0(ug7Var7.T3() ? j6c.Eb : j6c.ld, f6cVar));
                        canvas2.drawCircle(U18 + cm.M(6.0f), cm.M(8.0f) + U17, cm.M(5.0f), j6c.V1);
                        bf2Var4.X7.h(-1, ug7Var7.T3() ? j6c.kc : j6c.ie, j6c.e7);
                        CheckBoxBase checkBoxBase = bf2Var4.X7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        bf2Var4.X7.a(canvas2);
                    }
                    if (bf2Var4.W7) {
                        f62 += cm.M(16.0f);
                    }
                    if (bf2Var4.k8 && bf2Var4.j8 > 0) {
                        f62 = ((rectF.right - cm.M(8.0f)) - bf2Var4.Z7.getWidth()) - f42;
                    }
                    canvas2.translate(cm.U1(M3 - bf2Var4.j8, f62, f26), U17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    b7b.d(canvas2, arrayList3);
                    t3cVar = this;
                    f24 = f5;
                    cn.drawAnimatedEmojis(canvas2, bf2Var4.Z7, bf2Var4.ab, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    bf2Var4.Z7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        b7b b7bVar = (b7b) obj;
                        boolean z6 = b7bVar.p;
                        b7bVar.p = false;
                        if (z6) {
                            b7bVar.h(bf2Var4.Z7.getPaint().getColor());
                        }
                        b7bVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    t3cVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                t3cVar = this;
                f20 = e;
                f21 = z5;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                zw1Var2 = zw1Var;
                f27 = f15;
                i2 = M;
            }
            canvas2.save();
            if (bf2Var4.getMessageObject() == null || bf2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + cm.M(4.0f), f17 + cm.M(4.0f), i2 - cm.M(4.0f), f20 - cm.M(4.0f));
            }
            float f63 = (t3cVar.D * f7) + f26;
            canvas2.save();
            float f64 = f13 * f7;
            float z7 = nk4.z(f24, f25, f26, f64);
            float f65 = f22 * f18;
            ArrayList arrayList4 = bf2Var4.getMessageObject().B2;
            rg7 rg7Var2 = t3cVar.F;
            if2 if2Var4 = if2Var;
            canvas2.translate(z7, ((rg7Var2.r(arrayList4, if2Var4) + f19) * f27) + f65);
            float f66 = f63 * 1.0f;
            canvas2.scale(f63, f66, 0.0f, 0.0f);
            int i9 = t3cVar.M;
            boolean z8 = t3cVar.p;
            int i10 = t3cVar.N;
            boolean z9 = t3cVar.n;
            StaticLayout staticLayout2 = t3cVar.q;
            if (!z9) {
                f28 = f66;
                i3 = i9;
                if2Var2 = if2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                bf2Var2 = bf2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f64;
                f33 = f63;
                rg7Var = rg7Var2;
                staticLayout2.draw(canvas2);
                cn.drawAnimatedEmojis(canvas2, t3cVar.q, t3cVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z8) {
                int color = staticLayout2.getPaint().getColor();
                float f67 = f23;
                staticLayout2.getPaint().setColor(lq2.f(f67, i9, i10));
                z2 = z9;
                z = z8;
                if2Var2 = if2Var4;
                i4 = i10;
                f28 = f66;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                f31 = f67;
                rg7Var = rg7Var2;
                float f68 = f2;
                f33 = f63;
                f29 = f27;
                bf2Var2 = bf2Var4;
                f32 = f64;
                cn.drawAnimatedEmojis(canvas, t3cVar.q, t3cVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f68;
            } else {
                rg7Var = rg7Var2;
                float f69 = f2;
                f33 = f63;
                f28 = f66;
                i3 = i9;
                if2Var2 = if2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                bf2Var2 = bf2Var4;
                f31 = f23;
                f32 = f64;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f69 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                cn.drawAnimatedEmojis(canvas2, t3cVar.q, t3cVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                f30 = f69;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = t3cVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(nk4.z(f24, t3cVar.m, f26, f32), ((rg7Var.r(bf2Var2.getMessageObject().B2, if2Var2) + f19) * f29) + f65);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(lq2.o(lq2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(nk4.z(f13, f24, f7, (bn9Var.getX() + bf2Var2.getLeft()) - uf7Var.getX()), f21);
                canvas2.scale(f34, f35, bf2Var2.getTextX(), bf2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = j6c.i2.getColor();
                j6c.i2.setColor(i5);
                ArrayList arrayList5 = bf2Var2.getMessageObject().B2;
                bf2 bf2Var5 = bf2Var2;
                float f70 = bf2Var5.x0;
                if2 if2Var5 = bf2Var5.Hb;
                if (if2Var5.m2) {
                    float f71 = if2Var5.o2;
                    float f72 = if2Var5.L1;
                    f37 = 1.0f;
                    f70 = (f70 * f72) + ((1.0f - f72) * f71);
                } else {
                    f37 = 1.0f;
                }
                float f73 = f70;
                float f74 = bf2Var5.r0;
                ug7 ug7Var8 = bf2Var5.W5;
                f36 = 0.0f;
                float f75 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                bf2Var5.e1(f74, f73, canvas3, arrayList5, ug7Var8 == null ? 0.0f : ug7Var8.x2, true, f75, false, true, false, false);
                canvas2 = canvas3;
                bf2Var5.I0(canvas2, f75);
                if (j6c.i2.getColor() != color3) {
                    j6c.i2.setColor(color3);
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
                Matrix matrix = t3cVar.v;
                matrix.setTranslate(f36, f76);
                t3cVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f76, uf7Var.getMeasuredWidth(), uf7Var.getMeasuredHeight(), t3cVar.w);
                canvas2.restore();
            }
            float f77 = t3cVar.a;
            float f78 = f77 > 0.4f ? f37 : f77 / 0.4f;
            ot1 ot1Var = t3cVar.H;
            if (f78 == f37) {
                ot1Var.setTextTransitionIsRunning(z3);
            }
            if (ot1Var.getSendButton().getVisibility() != 0 || f78 >= f37) {
                return;
            }
            View sendButton = ot1Var.getSendButton();
            nv1 nv1Var = zw1Var2.p1;
            PointF pointF = t3cVar.P;
            s3d.b(sendButton, nv1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - uf7Var.getX(), pointF.y - uf7Var.getY());
            View sendButton2 = ot1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f78) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return j6c.u0(i, this.O);
    }
}
