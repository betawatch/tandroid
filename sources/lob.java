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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lob implements t57 {
    public final float A;
    public final zv1 B;
    public final LinearGradient C;
    public final float D;
    public final qo E;
    public final p67 F;
    public final NinePatchDrawable G;
    public final ns1 H;
    public final dn I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final wqb O;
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
    public final s67 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final bd2 s;
    public final u99 t;
    public final n22 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public lob(bd2 bd2Var, zv1 zv1Var, u99 u99Var, n22 n22Var, wqb wqbVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        s57 O1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new qo((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = wqbVar;
        if (bd2Var.getMessageObject().B2 == null || bd2Var.getMessageObject().B2.size() > 1 || bd2Var.getMessageObject().B2.isEmpty() || ((p67) bd2Var.getMessageObject().B2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = bd2Var;
        this.t = u99Var;
        this.u = n22Var;
        this.B = zv1Var;
        ns1 ns1Var = zv1Var.a0;
        this.H = ns1Var;
        if (ns1Var == null || ns1Var.getEditField() == null || ns1Var.getEditField().getLayout() == null) {
            return;
        }
        ns1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = bd2Var.getMessageObject();
        if (!bd2Var.getTransitionParams().w0) {
            bd2Var.draw(new Canvas());
        }
        bd2Var.setEnterTransitionInProgress(true);
        Editable editText = ns1Var.getEditText();
        CharSequence charSequence = bd2Var.getMessageObject().v;
        this.n = false;
        this.o = ns1Var.E6 != 0 && SystemClock.uptimeMillis() - ns1Var.E6 < 1500;
        ns1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = brb.o2;
        Typeface typeface = hm.a;
        if (bd2Var.getMessageObject().P1 != 0) {
            boolean z = bd2Var.getMessageObject().P1 == bd2Var.getMessageObject().Q1;
            switch (Math.max(bd2Var.getMessageObject().P1, bd2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = brb.y2[0];
                        break;
                    } else {
                        textPaint = brb.y2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = brb.y2[1];
                        break;
                    } else {
                        textPaint = brb.y2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = brb.y2[2];
                        break;
                    } else {
                        textPaint = brb.y2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = brb.y2[3];
                        break;
                    } else {
                        textPaint = brb.y2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = brb.y2[4];
                        break;
                    } else {
                        textPaint = brb.y2[5];
                        break;
                    }
                default:
                    textPaint = brb.y2[5];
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
            CharSequence J3 = hm.J3(editText, iArr);
            if (iArr[0] > 0) {
                i = ns1Var.getEditField().getLayout().getLineTop(ns1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                ns1Var.getEditField().getLayout().getLineBottom(ns1Var.getEditField().getLayout().getLineForOffset(J3.length() + iArr[0]));
            } else {
                i = 0;
            }
            hn.cloneSpans(charSequence);
            charSequence = uw3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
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
        this.I = hn.update(2, (View) null, this.I, staticLayout);
        amc.b(ns1Var.getEditField(), zv1Var.m1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((hm.L(10.0f) + f) - ns1Var.getEditField().getScrollY()) + i;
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
        float L = hm.L(4.0f) + f;
        this.j = L;
        if (this.H.c1()) {
            this.j = L - hm.L(12.0f);
        }
        this.y = f + ns1Var.getEditField().getMeasuredHeight();
        p67 p67Var = (p67) bd2Var.getMessageObject().B2.get(0);
        this.F = p67Var;
        StaticLayout staticLayout3 = p67Var.e;
        int i5 = brb.Wc;
        double h = co2.h(brb.v0(i5, this.O));
        int i6 = brb.Le;
        if (Math.abs(h - co2.h(brb.v0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = brb.v0(i6, this.O);
        this.N = brb.v0(i5, this.O);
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
                    spannableString2.setSpan(new lz2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new lz2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((p67) bd2Var.getMessageObject().B2.get(0)).e.getWidth();
        boolean z3 = (bd2Var.getMessageObject().N1() == 0 || bd2Var.Q7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            yoa yoaVar = ((me2[]) zv1Var.c0.b)[0].c;
            amc.b(yoaVar, zv1Var.m1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) yoaVar.getParent()).getWidth();
            yoa yoaVar2 = ((me2[]) zv1Var.c0.b)[0].d;
            amc.b(yoaVar2, zv1Var.m1, this.P);
            float f4 = this.P.y;
            this.h = yoaVar.getTextColor();
            this.i = yoaVar2.getTextColor();
            this.j -= hm.L(46.0f);
        }
        this.U = u99Var.getPaddingBottom() - (zv1Var.rd - ns1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, hm.L(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = bd2Var.getMessageObject().m1;
        ns1Var.getEditField().setAlpha(0.0f);
        ns1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = bd2Var.Q7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && bd2Var.Q7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = bd2Var.Q7.getWidth() - bd2Var.Q7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new nl(this, ns1Var, n22Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        ((ArrayList) n22Var.c).add(this);
        n22Var.a();
        ((ViewGroup) n22Var.d).invalidate();
        this.E.d();
        ofFloat.addListener(new gc5(this, n22Var, bd2Var, ns1Var, zv1Var));
        if (rha.o() != 2 || (O1 = bd2Var.O1(true)) == null) {
            return;
        }
        int v0 = brb.v0(brb.Je, this.O);
        Rect rect = O1.o;
        if (O1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(O1.b(50.0f), O1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(O1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            O1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            O1.c(canvas, paint3);
            O1.F = new NinePatchDrawable(createBitmap, wxe.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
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
    
        if ((s67.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x044c, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0464, code lost:
    
        if ((s67.n1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0246  */
    @Override // t57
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
        id2 id2Var;
        float f10;
        float f11;
        float f12;
        n22 n22Var;
        float f13;
        s67 s67Var;
        zv1 zv1Var;
        float f14;
        bd2 bd2Var;
        int i2;
        float f15;
        float f16;
        float f17;
        float f18;
        lob lobVar;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        zv1 zv1Var2;
        float f26;
        float f27;
        int i3;
        id2 id2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f28;
        bd2 bd2Var2;
        float f29;
        float f30;
        float f31;
        float f32;
        p67 p67Var;
        float f33;
        float f34;
        int i5;
        int i6;
        float f35;
        float f36;
        float f37;
        int v0;
        s67 s67Var2;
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
        u99 u99Var = this.t;
        float y = u99Var.getY();
        n22 n22Var2 = this.u;
        float y2 = (y - n22Var2.getY()) + u99Var.getMeasuredHeight();
        float x = this.z - n22Var2.getX();
        float y3 = this.A - n22Var2.getY();
        bd2 bd2Var3 = this.s;
        int textX = bd2Var3.getTextX();
        id2 id2Var3 = bd2Var3.vb;
        ImageReceiver imageReceiver2 = bd2Var3.T7;
        ArrayList arrayList2 = bd2Var3.gc;
        this.J = textX;
        this.K = bd2Var3.getTextY();
        if (bd2Var3.getMessageObject().m1 == this.x) {
            float x2 = (u99Var.getX() + bd2Var3.getX()) - n22Var2.getX();
            float top = ((u99Var.getTop() + (bd2Var3.getPaddingTop() + bd2Var3.getTop())) - n22Var2.getY()) - (this.U - u99Var.getPaddingBottom());
            float interpolation = fc2.V.getInterpolation(this.a);
            float f44 = this.a;
            float f45 = f44 > 0.4f ? 1.0f : f44 / 0.4f;
            float f46 = 1.0f - f45;
            float f47 = f45;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f44 / 0.14f);
                float max = Math.max(0.0f, Math.min(1.0f, (this.a - 0.08f) / 0.16f));
                f = min;
                f2 = yqb.B(max, 2.0f, 3.0f, max * max);
            } else {
                f = f46;
                f2 = f47;
            }
            float interpolation2 = r53.g.getInterpolation(r53.h.getInterpolation(this.a));
            float f48 = this.J + x2;
            float f49 = this.K + top;
            float f50 = 1.0f - interpolation2;
            int measuredHeight = (int) ((y2 * interpolation2) + (n22Var2.getMeasuredHeight() * f50));
            boolean z3 = bd2Var3.getBottom() - hm.L(4.0f) > u99Var.getMeasuredHeight() && (((float) bd2Var3.getMeasuredHeight()) + top) - ((float) hm.L(8.0f)) > ((float) measuredHeight) && n22Var2.getMeasuredHeight() > 0;
            if (z3) {
                float max2 = Math.max(0.0f, top);
                float measuredWidth = n22Var2.getMeasuredWidth();
                float measuredHeight2 = n22Var2.getMeasuredHeight();
                arrayList = arrayList2;
                f11 = interpolation2;
                f5 = x2;
                i = measuredHeight;
                f3 = x;
                f4 = f48;
                f7 = 3.0f;
                f9 = interpolation;
                id2Var = id2Var3;
                f10 = f47;
                n22Var = n22Var2;
                f13 = top;
                canvas2 = canvas;
                f6 = f50;
                imageReceiver = imageReceiver2;
                f12 = f49;
                f8 = 2.0f;
                canvas2.saveLayerAlpha(0.0f, max2, measuredWidth, measuredHeight2, op7.d4, 31);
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
                id2Var = id2Var3;
                f10 = f47;
                f11 = interpolation2;
                f12 = f49;
                n22Var = n22Var2;
                f13 = top;
            }
            canvas2.save();
            float y4 = u99Var.getY();
            zv1 zv1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + zv1Var3.Q9) - n22Var.getY()) - hm.L(f7), n22Var.getMeasuredWidth(), n22Var.getMeasuredHeight());
            canvas2.save();
            float f51 = this.l;
            float backgroundDrawableLeft = f5 + bd2Var3.getBackgroundDrawableLeft() + ((f3 - (f4 - f51)) * f6);
            float backgroundDrawableTop = bd2Var3.getBackgroundDrawableTop() + f13;
            float f52 = 1.0f - f9;
            float y5 = (backgroundDrawableTop * f9) + ((this.j - n22Var.getY()) * f52);
            float v = mk9.v(backgroundDrawableTop, bd2Var3.getBackgroundDrawableBottom() - bd2Var3.getBackgroundDrawableTop(), f9, (this.y - n22Var.getY()) * f52);
            int L = (int) ((hm.L(4.0f) * f6) + f5 + bd2Var3.getBackgroundDrawableRight());
            s67 s67Var3 = this.k;
            float f53 = f11;
            s57 O1 = !s67Var3.I2() ? bd2Var3.O1(true) : null;
            if (O1 != null) {
                f14 = f9;
                bd2Var3.setBackgroundTopY(n22Var.getTop() - u99Var.getTop());
                Drawable k = O1.k();
                if (f10 != 1.0f) {
                    s67Var = s67Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    zv1Var = zv1Var3;
                    if (ninePatchDrawable != null) {
                        bd2Var = bd2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, L, (int) v);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f53 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, L, (int) v);
                            k.draw(canvas2);
                            k.setAlpha(op7.d4);
                        }
                        O1.setAlpha((int) (f10 * 255.0f));
                        O1.setBounds((int) backgroundDrawableLeft, (int) y5, L, (int) v);
                        O1.I = true;
                        O1.draw(canvas2);
                        O1.I = false;
                        O1.setAlpha(op7.d4);
                    }
                } else {
                    s67Var = s67Var3;
                    zv1Var = zv1Var3;
                }
                bd2Var = bd2Var3;
                if (k != null) {
                }
                O1.setAlpha((int) (f10 * 255.0f));
                O1.setBounds((int) backgroundDrawableLeft, (int) y5, L, (int) v);
                O1.I = true;
                O1.draw(canvas2);
                O1.I = false;
                O1.setAlpha(op7.d4);
            } else {
                s67Var = s67Var3;
                zv1Var = zv1Var3;
                f14 = f9;
                bd2Var = bd2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (O1 != null) {
                if (s67Var.O3()) {
                    canvas2.clipRect(hm.L(4.0f) + backgroundDrawableLeft, hm.L(4.0f) + y5, L - hm.L(10.0f), v - hm.L(4.0f));
                } else {
                    canvas2.clipRect(hm.L(4.0f) + backgroundDrawableLeft, hm.L(4.0f) + y5, L - hm.L(4.0f), v - hm.L(4.0f));
                }
            }
            float x3 = (u99Var.getX() + bd2Var.getLeft()) - n22Var.getX();
            float A = te4.A(y3, f12, f52, f13);
            canvas2.translate(x3, A);
            bd2 bd2Var4 = bd2Var;
            bd2Var4.A1(f10, canvas2, false);
            bd2Var4.h1(canvas2, f10);
            bd2Var4.U0(canvas2, f10);
            bd2Var4.Q0(f10, canvas2, false);
            bd2Var4.q1(canvas2, f10, null);
            bd2Var4.V0(canvas2, f10);
            bd2Var4.e1(canvas2, f10);
            canvas2.restore();
            if (this.c) {
                zv1 zv1Var4 = zv1Var;
                ((me2[]) zv1Var4.c0.b)[0].c.setAlpha(0.0f);
                ((me2[]) zv1Var4.c0.b)[0].d.setAlpha(0.0f);
                int L2 = hm.L(10.0f);
                float x4 = this.e - n22Var.getX();
                float y6 = this.g - n22Var.getY();
                i2 = L;
                float f54 = f5 + bd2Var4.U7;
                f15 = backgroundDrawableLeft;
                float f55 = bd2Var4.V7 + f13;
                td9 td9Var = bd2Var4.p8;
                if (td9Var == null) {
                    td9Var = new td9(bd2Var4);
                    bd2Var4.p8 = td9Var;
                }
                td9Var.a(bd2Var4.getMessageObject(), bd2Var4.getCurrentUser(), bd2Var4.getCurrentChat(), this.O, 0);
                boolean O5 = s67Var.O5();
                f18 = f12;
                wqb wqbVar = this.O;
                if (O5) {
                    v0 = brb.v0(brb.Od, wqbVar);
                    f37 = x4;
                    b(brb.Md);
                } else {
                    f37 = x4;
                    td9 td9Var2 = bd2Var4.p8;
                    if (td9Var2 != null) {
                        v0 = td9Var2.I.c;
                    } else if (s67Var.O3()) {
                        v0 = brb.v0(brb.Tb, wqbVar);
                        b(brb.Rb);
                    } else {
                        v0 = brb.v0(brb.Nd, wqbVar);
                        b(brb.Ld);
                    }
                }
                if (s67Var.O5()) {
                    f17 = f52;
                    f19 = v;
                    s67Var2 = s67Var;
                    f16 = y5;
                    td9 td9Var3 = bd2Var4.p8;
                    if (td9Var3 != null) {
                        v02 = td9Var3.I.c;
                    } else {
                        if (s67Var2.B2()) {
                            s67 s67Var4 = s67Var2.C;
                            if (s67Var4.D == 0 || !TextUtils.isEmpty(s67Var4.z)) {
                                TLRPC.MessageMedia messageMedia = s67Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    v02 = brb.v0(brb.Ub, wqbVar);
                                }
                            }
                        }
                        v02 = brb.v0(brb.Vb, wqbVar);
                    }
                } else if (!s67Var.O3()) {
                    f17 = f52;
                    f19 = v;
                    s67Var2 = s67Var;
                    f16 = y5;
                    if (!s67Var2.e4()) {
                        int v03 = brb.v0(brb.Pd, wqbVar);
                        if (!s67Var2.l2) {
                            if (s67Var2.B2()) {
                                s67 s67Var5 = s67Var2.C;
                                if (s67Var5.D != 0) {
                                }
                                if (!(s67.n1(s67Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!bd2Var4.N7) {
                                v03 = brb.v0(brb.Qd, wqbVar);
                                f42 = 0.6f;
                                v02 = co2.f(f42, v03, brb.b(v03, v0));
                            }
                        }
                        f42 = 0.0f;
                        v02 = co2.f(f42, v03, brb.b(v03, v0));
                    }
                    v02 = v0;
                } else if (s67Var.e4()) {
                    f17 = f52;
                    f19 = v;
                    s67Var2 = s67Var;
                    f16 = y5;
                    v02 = v0;
                } else {
                    int v04 = brb.v0(brb.Ub, wqbVar);
                    s67Var2 = s67Var;
                    f16 = y5;
                    if (s67Var2.l2) {
                        f17 = f52;
                    } else {
                        if (s67Var2.B2()) {
                            s67 s67Var6 = s67Var2.C;
                            f17 = f52;
                            if (s67Var6.D != 0) {
                            }
                            if (!(s67.n1(s67Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f17 = f52;
                        }
                        if (!bd2Var4.N7) {
                            i8 = brb.v0(brb.Vb, wqbVar);
                            f43 = 0.6f;
                            f19 = v;
                            v02 = co2.f(f43, i8, brb.b(i8, v0));
                        }
                    }
                    i8 = v04;
                    f43 = 0.0f;
                    f19 = v;
                    v02 = co2.f(f43, i8, brb.b(i8, v0));
                }
                f21 = y3;
                f26 = f14;
                brb.Z2.setColor(co2.f(f26, this.i, v02));
                brb.Y2.setColor(co2.f(f26, this.h, v0));
                float L3 = bd2Var4.d8 ? f37 - hm.L(44.0f) : f37;
                f25 = f53;
                float R1 = hm.R1(L3, f54, f25);
                float R12 = hm.R1((hm.L(12.0f) * f26) + y6, f55, f26);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f38 = f54;
                    float L4 = hm.L(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f38 = f54;
                }
                RectF rectF2 = hm.P;
                rectF2.set(L3, y6, this.f + L3, hm.L(35.0f) + y6);
                rectF2.offset(0.0f, hm.L(12.0f) * f26);
                RectF rectF3 = bd2Var4.Za;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f5, A);
                RectF rectF5 = this.Q;
                hm.X1(rectF2, rectF4, f25, rectF5);
                f20 = A;
                f24 = f51;
                s67 s67Var7 = s67Var2;
                float f56 = f10;
                bd2Var4.p8.e(canvas, rectF5, f56, bd2Var4.N7, bd2Var4.getMessageObject().O5());
                canvas2 = canvas;
                bd2Var4.p8.f(canvas2, rectF5, f56);
                if (bd2Var4.d8) {
                    canvas2.save();
                    float R13 = hm.R1(hm.L(35.0f), Math.min(rectF5.height() - hm.L(10.0f), brb.Z2.getTextSize() + brb.Y2.getTextSize() + hm.L(bd2Var4.N7 ? f7 : 7.0f)), f25);
                    float R14 = hm.R1(R1, rectF5.left + hm.L(8.0f), f25);
                    float f57 = rectF5.top;
                    if (!bd2Var4.N7 || (staticLayout = bd2Var4.R7) == null) {
                        f39 = f56;
                    } else {
                        f39 = f56;
                        if (staticLayout.getLineCount() <= 1) {
                            i7 = 2;
                            float R15 = hm.R1(R12, f57 + hm.L(i7 + 5), f25);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.i0(R14, R15, R13, R13);
                            imageReceiver3.h(canvas2, null);
                            canvas2.restore();
                            f40 = R13;
                        }
                    }
                    i7 = 0;
                    float R152 = hm.R1(R12, f57 + hm.L(i7 + 5), f25);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.i0(R14, R152, R13, R13);
                    imageReceiver32.h(canvas2, null);
                    canvas2.restore();
                    f40 = R13;
                } else {
                    f39 = f56;
                    f40 = 0.0f;
                }
                canvas2.save();
                float f58 = L2 * f25;
                canvas2.translate(f58, 0.0f);
                float f59 = -(s67Var7.O5() ? hm.L(6.0f) : hm.L(1.0f));
                float L5 = s67Var7.O5() ? hm.L(1.0f) : hm.L(f7);
                float f60 = (f38 - bd2Var4.b8) + f59;
                float R16 = hm.R1(L3, (f38 - this.L) + f59, f25) + (bd2Var4.d8 ? hm.L(f7) + f40 : 0.0f);
                if (bd2Var4.Q7 != null) {
                    canvas2.save();
                    canvas2.translate(R16, (L5 * f25) + R12);
                    int alpha = brb.Y2.getAlpha();
                    brb.Y2.setAlpha((int) (alpha * f25));
                    bd2Var4.Q7.draw(canvas2);
                    brb.Y2.setAlpha(alpha);
                    yoa yoaVar = ((me2[]) zv1Var4.c0.b)[0].c;
                    f22 = f39;
                    zv1Var2 = zv1Var4;
                    rectF = rectF5;
                    f41 = f58;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, yoaVar.getWidth(), yoaVar.getHeight(), (int) (f6 * 255.0f), 31);
                    yoaVar.setAlpha(1.0f);
                    yoaVar.draw(canvas2);
                    yoaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    zv1Var2 = zv1Var4;
                    f22 = f39;
                    f41 = f58;
                }
                if (bd2Var4.N7 && bd2Var4.J7 != null) {
                    if (bd2Var4.p8.h() != bd2Var4.G7) {
                        Drawable drawable = bd2Var4.J7;
                        int h = bd2Var4.p8.h();
                        bd2Var4.G7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    bd2Var4.J7.setBounds((int) (((rectF.right - f41) - hm.L((!bd2Var4.J ? 1 : 0) + 2)) - bd2Var4.J7.getIntrinsicWidth()), (int) (rectF.top + hm.L((!bd2Var4.J ? 1 : 0) + 2)), (int) ((rectF.right - f41) - hm.L((!bd2Var4.J ? 1 : 0) + 2)), (int) (rectF.top + hm.L((!bd2Var4.J ? 1 : 0) + 2) + bd2Var4.J7.getIntrinsicHeight()));
                    bd2Var4.J7.setAlpha((int) (f25 * 255.0f));
                    bd2Var4.J7.draw(canvas2);
                }
                if (bd2Var4.R7 != null) {
                    canvas2.save();
                    float R17 = hm.R1(hm.L(19.0f), brb.Y2.getTextSize() + hm.L(4.0f) + L5, f25) + R12;
                    if (bd2Var4.N7 && bd2Var4.d8) {
                        f60 -= hm.L(f8);
                    }
                    if (bd2Var4.d8 && (!bd2Var4.N7 || bd2Var4.c8)) {
                        f60 = f40 + hm.L(f7) + f60;
                    }
                    float f61 = f60;
                    if (bd2Var4.O7 && bd2Var4.P7 != null) {
                        float R18 = hm.R1(L3 - bd2Var4.b8, f61, f25);
                        bd2Var4.P7.e((int) R18, hm.L(f8) + ((int) R17), hm.L(12.0f), hm.L(12.0f));
                        brb.X1.setColor(brb.v0(s67Var7.O3() ? brb.Kb : brb.rd, wqbVar));
                        canvas2.drawCircle(R18 + hm.L(6.0f), hm.L(8.0f) + R17, hm.L(5.0f), brb.X1);
                        bd2Var4.P7.h(-1, s67Var7.O3() ? brb.qc : brb.oe, brb.k7);
                        CheckBoxBase checkBoxBase = bd2Var4.P7;
                        if (checkBoxBase.h != f26) {
                            checkBoxBase.h = f26;
                            checkBoxBase.b();
                        }
                        bd2Var4.P7.a(canvas2);
                    }
                    if (bd2Var4.O7) {
                        f61 += hm.L(16.0f);
                    }
                    if (bd2Var4.c8 && bd2Var4.b8 > 0) {
                        f61 = ((rectF.right - hm.L(8.0f)) - bd2Var4.R7.getWidth()) - f41;
                    }
                    canvas2.translate(hm.R1(L3 - bd2Var4.b8, f61, f25), R17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    isa.d(canvas2, arrayList3);
                    lobVar = this;
                    f23 = f4;
                    hn.drawAnimatedEmojis(canvas2, bd2Var4.R7, bd2Var4.Oa, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    bd2Var4.R7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        isa isaVar = (isa) obj;
                        boolean z4 = isaVar.p;
                        isaVar.p = false;
                        if (z4) {
                            isaVar.h(bd2Var4.R7.getPaint().getColor());
                        }
                        isaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    lobVar = this;
                    f23 = f4;
                }
                canvas2.restore();
            } else {
                i2 = L;
                f15 = backgroundDrawableLeft;
                f16 = y5;
                f17 = f52;
                f18 = f12;
                lobVar = this;
                f19 = v;
                f20 = A;
                f21 = y3;
                f22 = f10;
                f23 = f4;
                f24 = f51;
                f25 = f53;
                zv1Var2 = zv1Var;
                f26 = f14;
            }
            canvas2.save();
            if (bd2Var4.getMessageObject() == null || bd2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f15 + hm.L(4.0f), f16 + hm.L(4.0f), i2 - hm.L(4.0f), f19 - hm.L(4.0f));
            }
            float f62 = (lobVar.D * f6) + f25;
            canvas2.save();
            float f63 = f3 * f6;
            float A2 = te4.A(f23, f24, f25, f63);
            float f64 = f21 * f17;
            ArrayList arrayList4 = bd2Var4.getMessageObject().B2;
            p67 p67Var2 = lobVar.F;
            id2 id2Var4 = id2Var;
            canvas2.translate(A2, ((p67Var2.p(arrayList4, id2Var4) + f18) * f26) + f64);
            float f65 = f62 * 1.0f;
            canvas2.scale(f62, f65, 0.0f, 0.0f);
            int i10 = lobVar.M;
            boolean z5 = lobVar.p;
            int i11 = lobVar.N;
            boolean z6 = lobVar.n;
            StaticLayout staticLayout2 = lobVar.q;
            if (!z6) {
                f27 = f65;
                i3 = i10;
                id2Var2 = id2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                bd2Var2 = bd2Var4;
                f29 = f;
                f30 = f22;
                f31 = f63;
                f32 = f62;
                p67Var = p67Var2;
                staticLayout2.draw(canvas2);
                hn.drawAnimatedEmojis(canvas2, lobVar.q, lobVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z5) {
                int color = staticLayout2.getPaint().getColor();
                float f66 = f22;
                staticLayout2.getPaint().setColor(co2.f(f66, i10, i11));
                z2 = z6;
                z = z5;
                id2Var2 = id2Var4;
                i4 = i11;
                f27 = f65;
                i3 = i10;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f * 255.0f), 31);
                staticLayout2.draw(canvas);
                p67Var = p67Var2;
                float f67 = f;
                f32 = f62;
                f28 = f26;
                bd2Var2 = bd2Var4;
                f31 = f63;
                f30 = f66;
                hn.drawAnimatedEmojis(canvas, lobVar.q, lobVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f67);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f29 = f67;
            } else {
                p67Var = p67Var2;
                float f68 = f;
                f32 = f62;
                f27 = f65;
                i3 = i10;
                id2Var2 = id2Var4;
                z = z5;
                i4 = i11;
                z2 = z6;
                f28 = f26;
                bd2Var2 = bd2Var4;
                f30 = f22;
                f31 = f63;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f68 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                hn.drawAnimatedEmojis(canvas2, lobVar.q, lobVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                f29 = f68;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = lobVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(te4.A(f23, lobVar.m, f25, f31), ((p67Var.p(bd2Var2.getMessageObject().B2, id2Var2) + f18) * f28) + f64);
                f33 = f32;
                f34 = f27;
                canvas2.scale(f33, f34, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(co2.p(co2.f(f30, i3, i5), (int) (Color.alpha(color2) * f29)));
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
                canvas2.translate(te4.A(f3, f23, f6, (u99Var.getX() + bd2Var2.getLeft()) - n22Var.getX()), f20);
                canvas2.scale(f33, f34, bd2Var2.getTextX(), bd2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = brb.o2.getColor();
                brb.o2.setColor(i5);
                ArrayList arrayList5 = bd2Var2.getMessageObject().B2;
                bd2 bd2Var5 = bd2Var2;
                float f69 = bd2Var5.u0;
                id2 id2Var5 = bd2Var5.vb;
                if (id2Var5.m2) {
                    float f70 = id2Var5.o2;
                    float f71 = id2Var5.L1;
                    f36 = 1.0f;
                    f69 = (f69 * f71) + ((1.0f - f71) * f70);
                } else {
                    f36 = 1.0f;
                }
                float f72 = f69;
                float f73 = bd2Var5.o0;
                s67 s67Var8 = bd2Var5.Q5;
                f35 = 0.0f;
                float f74 = f2;
                Canvas canvas3 = canvas2;
                i6 = i;
                bd2Var5.f1(f73, f72, canvas3, arrayList5, s67Var8 == null ? 0.0f : s67Var8.x2, true, f74, false, true, false, false);
                canvas2 = canvas3;
                bd2Var5.J0(canvas2, f74);
                if (brb.o2.getColor() != color3) {
                    brb.o2.setColor(color3);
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
                Matrix matrix = lobVar.v;
                matrix.setTranslate(f35, f75);
                lobVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f75, n22Var.getMeasuredWidth(), n22Var.getMeasuredHeight(), lobVar.w);
                canvas2.restore();
            }
            float f76 = lobVar.a;
            float f77 = f76 > 0.4f ? f36 : f76 / 0.4f;
            ns1 ns1Var = lobVar.H;
            if (f77 == f36) {
                ns1Var.setTextTransitionIsRunning(false);
            }
            if (ns1Var.getSendButton().getVisibility() != 0 || f77 >= f36) {
                return;
            }
            View sendButton = ns1Var.getSendButton();
            nu1 nu1Var = zv1Var2.m1;
            PointF pointF = lobVar.P;
            amc.b(sendButton, nu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - n22Var.getX(), pointF.y - n22Var.getY());
            View sendButton2 = ns1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f36 - f77) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return brb.v0(i, this.O);
    }
}
