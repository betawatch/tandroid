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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lge implements y97 {
    public final float A;
    public final yv1 B;
    public final LinearGradient C;
    public final float D;
    public final cp E;
    public final ta7 F;
    public final NinePatchDrawable G;
    public final rs1 H;
    public final jn I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final wie O;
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
    public final od2 s;
    public final kf9 t;
    public final z97 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public lge(od2 od2Var, yv1 yv1Var, kf9 kf9Var, z97 z97Var, wie wieVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        x97 S1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new cp((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = wieVar;
        if (od2Var.getMessageObject().C2 == null || od2Var.getMessageObject().C2.size() > 1 || od2Var.getMessageObject().C2.isEmpty() || ((ta7) od2Var.getMessageObject().C2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = od2Var;
        this.t = kf9Var;
        this.u = z97Var;
        this.B = yv1Var;
        rs1 rs1Var = yv1Var.e0;
        this.H = rs1Var;
        if (rs1Var == null || rs1Var.getEditField() == null || rs1Var.getEditField().getLayout() == null) {
            return;
        }
        rs1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = od2Var.getMessageObject();
        if (!od2Var.getTransitionParams().w0) {
            od2Var.draw(new Canvas());
        }
        od2Var.setEnterTransitionInProgress(true);
        Editable editText = rs1Var.getEditText();
        CharSequence charSequence = od2Var.getMessageObject().v;
        this.n = false;
        this.o = rs1Var.G6 != 0 && SystemClock.uptimeMillis() - rs1Var.G6 < 1500;
        rs1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = aje.i2;
        Typeface typeface = nm.a;
        if (od2Var.getMessageObject().P1 != 0) {
            boolean z = od2Var.getMessageObject().P1 == od2Var.getMessageObject().Q1;
            switch (Math.max(od2Var.getMessageObject().P1, od2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = aje.s2[0];
                        break;
                    } else {
                        textPaint = aje.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = aje.s2[1];
                        break;
                    } else {
                        textPaint = aje.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = aje.s2[2];
                        break;
                    } else {
                        textPaint = aje.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = aje.s2[3];
                        break;
                    } else {
                        textPaint = aje.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = aje.s2[4];
                        break;
                    } else {
                        textPaint = aje.s2[5];
                        break;
                    }
                default:
                    textPaint = aje.s2[5];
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
            CharSequence O3 = nm.O3(editText, iArr);
            if (iArr[0] > 0) {
                i = rs1Var.getEditField().getLayout().getLineTop(rs1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                rs1Var.getEditField().getLayout().getLineBottom(rs1Var.getEditField().getLayout().getLineForOffset(O3.length() + iArr[0]));
            } else {
                i = 0;
            }
            nn.cloneSpans(charSequence);
            charSequence = nz3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            i = 0;
        }
        float textSize = rs1Var.getEditField().getTextSize() / textPaint.getTextSize();
        this.D = textSize;
        int lineCount = rs1Var.getEditField().getLayout().getLineCount();
        int width = (int) (rs1Var.getEditField().getLayout().getWidth() / textSize);
        if (Build.VERSION.SDK_INT >= 24) {
            staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            this.q = staticLayout;
        } else {
            StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.q = staticLayout2;
            staticLayout = staticLayout2;
        }
        this.I = nn.update(2, (View) null, this.I, staticLayout);
        wff.b(rs1Var.getEditField(), yv1Var.q1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((nm.M(10.0f) + f) - rs1Var.getEditField().getScrollY()) + i;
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
        float M = nm.M(4.0f) + f;
        this.j = M;
        if (this.H.g1()) {
            this.j = M - nm.M(12.0f);
        }
        this.y = f + rs1Var.getEditField().getMeasuredHeight();
        ta7 ta7Var = (ta7) od2Var.getMessageObject().C2.get(0);
        this.F = ta7Var;
        StaticLayout staticLayout3 = ta7Var.e;
        int i5 = aje.Qc;
        double h = ro2.h(aje.u0(i5, this.O));
        int i6 = aje.Fe;
        if (Math.abs(h - ro2.h(aje.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = aje.u0(i6, this.O);
        this.N = aje.u0(i5, this.O);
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
                    spannableString2.setSpan(new a03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new a03((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((ta7) od2Var.getMessageObject().C2.get(0)).e.getWidth();
        boolean z3 = (od2Var.getMessageObject().S1() == 0 || od2Var.Y7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            hua huaVar = ((bf2[]) yv1Var.g0.b)[0].c;
            wff.b(huaVar, yv1Var.q1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) huaVar.getParent()).getWidth();
            hua huaVar2 = ((bf2[]) yv1Var.g0.b)[0].d;
            wff.b(huaVar2, yv1Var.q1, this.P);
            float f4 = this.P.y;
            this.h = huaVar.getTextColor();
            this.i = huaVar2.getTextColor();
            this.j -= nm.M(46.0f);
        }
        this.U = kf9Var.getPaddingBottom() - (yv1Var.Jd - rs1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, nm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = od2Var.getMessageObject().m1;
        rs1Var.getEditField().setAlpha(0.0f);
        rs1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = od2Var.Y7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && od2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = od2Var.Y7.getWidth() - od2Var.Y7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new tl(this, rs1Var, z97Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        ((ArrayList) z97Var.c).add(this);
        z97Var.a();
        ((ViewGroup) z97Var.d).invalidate();
        this.E.d();
        ofFloat.addListener(new mh5(this, z97Var, od2Var, rs1Var, yv1Var));
        if (fna.o() != 2 || (S1 = od2Var.S1(true)) == null) {
            return;
        }
        int u0 = aje.u0(aje.De, this.O);
        Rect rect = S1.o;
        if (S1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(S1.b(50.0f), S1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(S1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            S1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            S1.c(canvas, paint3);
            S1.F = new NinePatchDrawable(createBitmap, hth.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            S1.setBounds(rect);
        }
        if (S1.G != u0) {
            S1.G = u0;
            S1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = S1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((xa7.s1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((xa7.s1(r4.C.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // y97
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
        vd2 vd2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        z97 z97Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        xa7 xa7Var;
        yv1 yv1Var;
        float f15;
        od2 od2Var;
        float f16;
        float f17;
        float f18;
        float f19;
        lge lgeVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        yv1 yv1Var2;
        float f27;
        int i2;
        float f28;
        int i3;
        vd2 vd2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        od2 od2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        ta7 ta7Var;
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
        kf9 kf9Var = this.t;
        float y = kf9Var.getY();
        z97 z97Var2 = this.u;
        float y2 = (y - z97Var2.getY()) + kf9Var.getMeasuredHeight();
        float x = this.z - z97Var2.getX();
        float y3 = this.A - z97Var2.getY();
        od2 od2Var3 = this.s;
        int textX = od2Var3.getTextX();
        vd2 vd2Var3 = od2Var3.Hb;
        ImageReceiver imageReceiver2 = od2Var3.b8;
        ArrayList arrayList2 = od2Var3.sc;
        this.J = textX;
        this.K = od2Var3.getTextY();
        if (od2Var3.getMessageObject().m1 == this.x) {
            float x2 = (kf9Var.getX() + od2Var3.getX()) - z97Var2.getX();
            float top = ((kf9Var.getTop() + (od2Var3.getPaddingTop() + od2Var3.getTop())) - z97Var2.getY()) - (this.U - kf9Var.getPaddingBottom());
            float interpolation = qc2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float j = du2.j(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = emb.B(j, 2.0f, 3.0f, j * j);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = h63.g.getInterpolation(h63.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (z97Var2.getMeasuredHeight() * f51));
            boolean z4 = od2Var3.getBottom() - nm.M(4.0f) > kf9Var.getMeasuredHeight() && (((float) od2Var3.getMeasuredHeight()) + top) - ((float) nm.M(8.0f)) > ((float) measuredHeight) && z97Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = z97Var2.getMeasuredWidth();
                float measuredHeight2 = z97Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                vd2Var = vd2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                z97Var = z97Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, yv7.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                vd2Var = vd2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                z97Var = z97Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = kf9Var.getY();
            yv1 yv1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + yv1Var3.Y9) - z97Var.getY()) - nm.M(f8), z97Var.getMeasuredWidth(), z97Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + od2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = od2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - z97Var.getY()) * f53);
            float g = emb.g(backgroundDrawableTop, od2Var3.getBackgroundDrawableBottom() - od2Var3.getBackgroundDrawableTop(), f14, (this.y - z97Var.getY()) * f53);
            int M = (int) ((nm.M(4.0f) * f7) + f4 + od2Var3.getBackgroundDrawableRight());
            xa7 xa7Var3 = this.k;
            float f54 = f12;
            x97 S1 = !xa7Var3.T2() ? od2Var3.S1(true) : null;
            if (S1 != null) {
                f15 = f14;
                od2Var3.setBackgroundTopY(z97Var.getTop() - kf9Var.getTop());
                Drawable k = S1.k();
                if (f6 != 1.0f) {
                    xa7Var = xa7Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    yv1Var = yv1Var3;
                    if (ninePatchDrawable != null) {
                        od2Var = od2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) g);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f54 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) g);
                            k.draw(canvas2);
                            k.setAlpha(yv7.d4);
                        }
                        S1.setAlpha((int) (f6 * 255.0f));
                        S1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) g);
                        S1.I = true;
                        S1.draw(canvas2);
                        S1.I = false;
                        S1.setAlpha(yv7.d4);
                    }
                } else {
                    xa7Var = xa7Var3;
                    yv1Var = yv1Var3;
                }
                od2Var = od2Var3;
                if (k != null) {
                }
                S1.setAlpha((int) (f6 * 255.0f));
                S1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) g);
                S1.I = true;
                S1.draw(canvas2);
                S1.I = false;
                S1.setAlpha(yv7.d4);
            } else {
                xa7Var = xa7Var3;
                yv1Var = yv1Var3;
                f15 = f14;
                od2Var = od2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (S1 != null) {
                if (xa7Var.b4()) {
                    canvas2.clipRect(nm.M(4.0f) + backgroundDrawableLeft, nm.M(4.0f) + y5, M - nm.M(10.0f), g - nm.M(4.0f));
                } else {
                    canvas2.clipRect(nm.M(4.0f) + backgroundDrawableLeft, nm.M(4.0f) + y5, M - nm.M(4.0f), g - nm.M(4.0f));
                }
            }
            float x3 = (kf9Var.getX() + od2Var.getLeft()) - z97Var.getX();
            float z5 = rh4.z(y3, f10, f53, f11);
            canvas2.translate(x3, z5);
            od2 od2Var4 = od2Var;
            od2Var4.C1(f6, canvas2, false);
            od2Var4.j1(canvas2, f6);
            od2Var4.V0(canvas2, f6);
            od2Var4.R0(f6, canvas2, false);
            od2Var4.s1(canvas2, f6, null);
            od2Var4.W0(canvas2, f6);
            od2Var4.g1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                yv1 yv1Var4 = yv1Var;
                ((bf2[]) yv1Var4.g0.b)[0].c.setAlpha(0.0f);
                ((bf2[]) yv1Var4.g0.b)[0].d.setAlpha(0.0f);
                int M2 = nm.M(10.0f);
                float x4 = this.e - z97Var.getX();
                float y6 = this.g - z97Var.getY();
                i2 = M;
                float f55 = f4 + od2Var4.c8;
                f16 = backgroundDrawableLeft;
                float f56 = od2Var4.d8 + f11;
                ij9 ij9Var = od2Var4.x8;
                if (ij9Var == null) {
                    ij9Var = new ij9(od2Var4);
                    od2Var4.x8 = ij9Var;
                }
                ij9Var.a(od2Var4.getMessageObject(), od2Var4.getCurrentUser(), od2Var4.getCurrentChat(), this.O, 0);
                boolean e6 = xa7Var.e6();
                f19 = f10;
                wie wieVar = this.O;
                if (e6) {
                    u0 = aje.u0(aje.Id, wieVar);
                    f38 = x4;
                    b(aje.Gd);
                } else {
                    f38 = x4;
                    ij9 ij9Var2 = od2Var4.x8;
                    if (ij9Var2 != null) {
                        u0 = ij9Var2.I.c;
                    } else if (xa7Var.b4()) {
                        u0 = aje.u0(aje.Nb, wieVar);
                        b(aje.Lb);
                    } else {
                        u0 = aje.u0(aje.Hd, wieVar);
                        b(aje.Fd);
                    }
                }
                if (xa7Var.e6()) {
                    f18 = f53;
                    f20 = g;
                    xa7Var2 = xa7Var;
                    f17 = y5;
                    ij9 ij9Var3 = od2Var4.x8;
                    if (ij9Var3 != null) {
                        u02 = ij9Var3.I.c;
                    } else {
                        if (xa7Var2.M2()) {
                            xa7 xa7Var4 = xa7Var2.C;
                            if (xa7Var4.D == 0 || !TextUtils.isEmpty(xa7Var4.z)) {
                                TLRPC.MessageMedia messageMedia = xa7Var2.C.k.media;
                                if (!(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                                    u02 = aje.u0(aje.Ob, wieVar);
                                }
                            }
                        }
                        u02 = aje.u0(aje.Pb, wieVar);
                    }
                } else if (!xa7Var.b4()) {
                    f18 = f53;
                    f20 = g;
                    xa7Var2 = xa7Var;
                    f17 = y5;
                    if (!xa7Var2.r4()) {
                        int u03 = aje.u0(aje.Jd, wieVar);
                        if (!xa7Var2.m2) {
                            if (xa7Var2.M2()) {
                                xa7 xa7Var5 = xa7Var2.C;
                                if (xa7Var5.D != 0) {
                                }
                                if (!(xa7.s1(xa7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                                }
                            }
                            if (!od2Var4.V7) {
                                u03 = aje.u0(aje.Kd, wieVar);
                                f43 = 0.6f;
                                u02 = ro2.f(f43, u03, aje.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = ro2.f(f43, u03, aje.b(u03, u0));
                    }
                    u02 = u0;
                } else if (xa7Var.r4()) {
                    f18 = f53;
                    f20 = g;
                    xa7Var2 = xa7Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = aje.u0(aje.Ob, wieVar);
                    xa7Var2 = xa7Var;
                    f17 = y5;
                    if (xa7Var2.m2) {
                        f18 = f53;
                    } else {
                        if (xa7Var2.M2()) {
                            xa7 xa7Var6 = xa7Var2.C;
                            f18 = f53;
                            if (xa7Var6.D != 0) {
                            }
                            if (!(xa7.s1(xa7Var2.C.k) instanceof TLRPC.TL_messageMediaGame)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!od2Var4.V7) {
                            i7 = aje.u0(aje.Pb, wieVar);
                            f44 = 0.6f;
                            f20 = g;
                            u02 = ro2.f(f44, i7, aje.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = g;
                    u02 = ro2.f(f44, i7, aje.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                aje.T2.setColor(ro2.f(f27, this.i, u02));
                aje.S2.setColor(ro2.f(f27, this.h, u0));
                float M3 = od2Var4.l8 ? f38 - nm.M(44.0f) : f38;
                f26 = f54;
                float V1 = nm.V1(M3, f55, f26);
                float V12 = nm.V1((nm.M(12.0f) * f27) + y6, f56, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f55;
                    float M4 = nm.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f55;
                }
                RectF rectF2 = nm.P;
                rectF2.set(M3, y6, this.f + M3, nm.M(35.0f) + y6);
                rectF2.offset(0.0f, nm.M(12.0f) * f27);
                RectF rectF3 = od2Var4.lb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, z5);
                RectF rectF5 = this.Q;
                nm.Z1(f26, rectF2, rectF4, rectF5);
                f21 = z5;
                f25 = f52;
                xa7 xa7Var7 = xa7Var2;
                float f57 = f6;
                od2Var4.x8.e(canvas, rectF5, f57, od2Var4.V7, od2Var4.getMessageObject().e6());
                canvas2 = canvas;
                od2Var4.x8.f(canvas2, rectF5, f57);
                if (od2Var4.l8) {
                    canvas2.save();
                    float V13 = nm.V1(nm.M(35.0f), Math.min(rectF5.height() - nm.M(10.0f), aje.T2.getTextSize() + aje.S2.getTextSize() + nm.M(od2Var4.V7 ? f8 : 7.0f)), f26);
                    float V14 = nm.V1(V1, rectF5.left + nm.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!od2Var4.V7 || (staticLayout = od2Var4.Z7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float V15 = nm.V1(V12, f58 + nm.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.g0(V14, V15, V13, V13);
                            imageReceiver3.g(canvas2);
                            canvas2.restore();
                            f41 = V13;
                        }
                    }
                    i6 = 0;
                    float V152 = nm.V1(V12, f58 + nm.M(i6 + 5), f26);
                    ImageReceiver imageReceiver32 = imageReceiver;
                    imageReceiver32.g0(V14, V152, V13, V13);
                    imageReceiver32.g(canvas2);
                    canvas2.restore();
                    f41 = V13;
                } else {
                    f40 = f57;
                    f41 = 0.0f;
                }
                canvas2.save();
                float f59 = M2 * f26;
                canvas2.translate(f59, 0.0f);
                float f60 = -(xa7Var7.e6() ? nm.M(6.0f) : nm.M(1.0f));
                float M5 = xa7Var7.e6() ? nm.M(1.0f) : nm.M(f8);
                float f61 = (f39 - od2Var4.j8) + f60;
                float V16 = nm.V1(M3, (f39 - this.L) + f60, f26) + (od2Var4.l8 ? nm.M(f8) + f41 : 0.0f);
                if (od2Var4.Y7 != null) {
                    canvas2.save();
                    canvas2.translate(V16, (M5 * f26) + V12);
                    int alpha = aje.S2.getAlpha();
                    aje.S2.setAlpha((int) (alpha * f26));
                    od2Var4.Y7.draw(canvas2);
                    aje.S2.setAlpha(alpha);
                    hua huaVar = ((bf2[]) yv1Var4.g0.b)[0].c;
                    f23 = f40;
                    yv1Var2 = yv1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, huaVar.getWidth(), huaVar.getHeight(), (int) (f7 * 255.0f), 31);
                    huaVar.setAlpha(1.0f);
                    huaVar.draw(canvas2);
                    huaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    yv1Var2 = yv1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (od2Var4.V7 && od2Var4.R7 != null) {
                    if (od2Var4.x8.h() != od2Var4.O7) {
                        Drawable drawable = od2Var4.R7;
                        int h = od2Var4.x8.h();
                        od2Var4.O7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    od2Var4.R7.setBounds((int) (((rectF.right - f42) - nm.M((!od2Var4.L ? 1 : 0) + 2)) - od2Var4.R7.getIntrinsicWidth()), (int) (rectF.top + nm.M((!od2Var4.L ? 1 : 0) + 2)), (int) ((rectF.right - f42) - nm.M((!od2Var4.L ? 1 : 0) + 2)), (int) (rectF.top + nm.M((!od2Var4.L ? 1 : 0) + 2) + od2Var4.R7.getIntrinsicHeight()));
                    od2Var4.R7.setAlpha((int) (f26 * 255.0f));
                    od2Var4.R7.draw(canvas2);
                }
                if (od2Var4.Z7 != null) {
                    canvas2.save();
                    float V17 = nm.V1(nm.M(19.0f), aje.S2.getTextSize() + nm.M(4.0f) + M5, f26) + V12;
                    if (od2Var4.V7 && od2Var4.l8) {
                        f61 -= nm.M(f9);
                    }
                    if (od2Var4.l8 && (!od2Var4.V7 || od2Var4.k8)) {
                        f61 = f41 + nm.M(f8) + f61;
                    }
                    float f62 = f61;
                    if (od2Var4.W7 && od2Var4.X7 != null) {
                        float V18 = nm.V1(M3 - od2Var4.j8, f62, f26);
                        od2Var4.X7.e((int) V18, nm.M(f9) + ((int) V17), nm.M(12.0f), nm.M(12.0f));
                        aje.V1.setColor(aje.u0(xa7Var7.b4() ? aje.Eb : aje.ld, wieVar));
                        canvas2.drawCircle(V18 + nm.M(6.0f), nm.M(8.0f) + V17, nm.M(5.0f), aje.V1);
                        od2Var4.X7.h(-1, xa7Var7.b4() ? aje.kc : aje.ie, aje.e7);
                        CheckBoxBase checkBoxBase = od2Var4.X7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        od2Var4.X7.a(canvas2);
                    }
                    if (od2Var4.W7) {
                        f62 += nm.M(16.0f);
                    }
                    if (od2Var4.k8 && od2Var4.j8 > 0) {
                        f62 = ((rectF.right - nm.M(8.0f)) - od2Var4.Z7.getWidth()) - f42;
                    }
                    canvas2.translate(nm.V1(M3 - od2Var4.j8, f62, f26), V17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    pxa.d(canvas2, arrayList3);
                    lgeVar = this;
                    f24 = f5;
                    nn.drawAnimatedEmojis(canvas2, od2Var4.Z7, od2Var4.ab, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    od2Var4.Z7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        pxa pxaVar = (pxa) obj;
                        boolean z6 = pxaVar.p;
                        pxaVar.p = false;
                        if (z6) {
                            pxaVar.h(od2Var4.Z7.getPaint().getColor());
                        }
                        pxaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    lgeVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                lgeVar = this;
                f20 = g;
                f21 = z5;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                yv1Var2 = yv1Var;
                f27 = f15;
                i2 = M;
            }
            canvas2.save();
            if (od2Var4.getMessageObject() == null || od2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + nm.M(4.0f), f17 + nm.M(4.0f), i2 - nm.M(4.0f), f20 - nm.M(4.0f));
            }
            float f63 = (lgeVar.D * f7) + f26;
            canvas2.save();
            float f64 = f13 * f7;
            float z7 = rh4.z(f24, f25, f26, f64);
            float f65 = f22 * f18;
            ArrayList arrayList4 = od2Var4.getMessageObject().C2;
            ta7 ta7Var2 = lgeVar.F;
            vd2 vd2Var4 = vd2Var;
            canvas2.translate(z7, ((ta7Var2.r(arrayList4, vd2Var4) + f19) * f27) + f65);
            float f66 = f63 * 1.0f;
            canvas2.scale(f63, f66, 0.0f, 0.0f);
            int i9 = lgeVar.M;
            boolean z8 = lgeVar.p;
            int i10 = lgeVar.N;
            boolean z9 = lgeVar.n;
            StaticLayout staticLayout2 = lgeVar.q;
            if (!z9) {
                f28 = f66;
                i3 = i9;
                vd2Var2 = vd2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                od2Var2 = od2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f64;
                f33 = f63;
                ta7Var = ta7Var2;
                staticLayout2.draw(canvas2);
                nn.drawAnimatedEmojis(canvas2, lgeVar.q, lgeVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z8) {
                int color = staticLayout2.getPaint().getColor();
                float f67 = f23;
                staticLayout2.getPaint().setColor(ro2.f(f67, i9, i10));
                z2 = z9;
                z = z8;
                vd2Var2 = vd2Var4;
                i4 = i10;
                f28 = f66;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                f31 = f67;
                ta7Var = ta7Var2;
                float f68 = f2;
                f33 = f63;
                f29 = f27;
                od2Var2 = od2Var4;
                f32 = f64;
                nn.drawAnimatedEmojis(canvas, lgeVar.q, lgeVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f68);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f68;
            } else {
                ta7Var = ta7Var2;
                float f69 = f2;
                f33 = f63;
                f28 = f66;
                i3 = i9;
                vd2Var2 = vd2Var4;
                z = z8;
                i4 = i10;
                z2 = z9;
                f29 = f27;
                od2Var2 = od2Var4;
                f31 = f23;
                f32 = f64;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f69 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                nn.drawAnimatedEmojis(canvas2, lgeVar.q, lgeVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                f30 = f69;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = lgeVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(rh4.z(f24, lgeVar.m, f26, f32), ((ta7Var.r(od2Var2.getMessageObject().C2, vd2Var2) + f19) * f29) + f65);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(ro2.p(ro2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(rh4.z(f13, f24, f7, (kf9Var.getX() + od2Var2.getLeft()) - z97Var.getX()), f21);
                canvas2.scale(f34, f35, od2Var2.getTextX(), od2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = aje.i2.getColor();
                aje.i2.setColor(i5);
                ArrayList arrayList5 = od2Var2.getMessageObject().C2;
                od2 od2Var5 = od2Var2;
                float f70 = od2Var5.x0;
                vd2 vd2Var5 = od2Var5.Hb;
                if (vd2Var5.o2) {
                    float f71 = vd2Var5.q2;
                    float f72 = vd2Var5.N1;
                    f37 = 1.0f;
                    f70 = (f70 * f72) + ((1.0f - f72) * f71);
                } else {
                    f37 = 1.0f;
                }
                float f73 = f70;
                float f74 = od2Var5.r0;
                xa7 xa7Var8 = od2Var5.W5;
                f36 = 0.0f;
                float f75 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                od2Var5.h1(f74, f73, canvas3, arrayList5, xa7Var8 == null ? 0.0f : xa7Var8.y2, true, f75, false, true, false, false);
                canvas2 = canvas3;
                od2Var5.K0(canvas2, f75);
                if (aje.i2.getColor() != color3) {
                    aje.i2.setColor(color3);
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
                Matrix matrix = lgeVar.v;
                matrix.setTranslate(f36, f76);
                lgeVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f76, z97Var.getMeasuredWidth(), z97Var.getMeasuredHeight(), lgeVar.w);
                canvas2.restore();
            }
            float f77 = lgeVar.a;
            float f78 = f77 > 0.4f ? f37 : f77 / 0.4f;
            rs1 rs1Var = lgeVar.H;
            if (f78 == f37) {
                rs1Var.setTextTransitionIsRunning(z3);
            }
            if (rs1Var.getSendButton().getVisibility() != 0 || f78 >= f37) {
                return;
            }
            View sendButton = rs1Var.getSendButton();
            pu1 pu1Var = yv1Var2.q1;
            PointF pointF = lgeVar.P;
            wff.b(sendButton, pu1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - z97Var.getX(), pointF.y - z97Var.getY());
            View sendButton2 = rs1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f78) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return aje.u0(i, this.O);
    }
}
