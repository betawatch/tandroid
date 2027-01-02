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
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ose implements r47 {
    public final float A;
    public final ku1 B;
    public final LinearGradient C;
    public final float D;
    public final ep E;
    public final k57 F;
    public final NinePatchDrawable G;
    public final pr1 H;
    public final ln I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final ave O;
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
    public final n57 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final nb2 s;
    public final a89 t;
    public final s47 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public ose(nb2 nb2Var, ku1 ku1Var, a89 a89Var, s47 s47Var, ave aveVar) {
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        q47 U1;
        Object[] spans;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new ep((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = aveVar;
        if (nb2Var.getMessageObject().C2 == null || nb2Var.getMessageObject().C2.size() > 1 || nb2Var.getMessageObject().C2.isEmpty() || ((k57) nb2Var.getMessageObject().C2.get(0)).e.getLineCount() > 10) {
            return;
        }
        this.s = nb2Var;
        this.t = a89Var;
        this.u = s47Var;
        this.B = ku1Var;
        pr1 pr1Var = ku1Var.e0;
        this.H = pr1Var;
        if (pr1Var == null || pr1Var.getEditField() == null || pr1Var.getEditField().getLayout() == null) {
            return;
        }
        pr1Var.getRecordCircle();
        paint.setFilterBitmap(true);
        this.k = nb2Var.getMessageObject();
        if (!nb2Var.getTransitionParams().w0) {
            nb2Var.draw(new Canvas());
        }
        nb2Var.setEnterTransitionInProgress(true);
        Editable editText = pr1Var.getEditText();
        CharSequence charSequence = nb2Var.getMessageObject().v;
        this.n = false;
        this.o = pr1Var.G6 != 0 && SystemClock.uptimeMillis() - pr1Var.G6 < 1500;
        pr1Var.getEditField().getLayout().getHeight();
        TextPaint textPaint = eve.i2;
        Typeface typeface = pm.a;
        if (nb2Var.getMessageObject().P1 != 0) {
            boolean z = nb2Var.getMessageObject().P1 == nb2Var.getMessageObject().Q1;
            switch (Math.max(nb2Var.getMessageObject().P1, nb2Var.getMessageObject().Q1)) {
                case 0:
                case 1:
                case 2:
                    if (z) {
                        textPaint = eve.s2[0];
                        break;
                    } else {
                        textPaint = eve.s2[2];
                        break;
                    }
                case 3:
                    if (z) {
                        textPaint = eve.s2[1];
                        break;
                    } else {
                        textPaint = eve.s2[3];
                        break;
                    }
                case 4:
                    if (z) {
                        textPaint = eve.s2[2];
                        break;
                    } else {
                        textPaint = eve.s2[4];
                        break;
                    }
                case 5:
                    if (z) {
                        textPaint = eve.s2[3];
                        break;
                    } else {
                        textPaint = eve.s2[5];
                        break;
                    }
                case 6:
                    if (z) {
                        textPaint = eve.s2[4];
                        break;
                    } else {
                        textPaint = eve.s2[5];
                        break;
                    }
                default:
                    textPaint = eve.s2[5];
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
            CharSequence O3 = pm.O3(editText, iArr);
            if (iArr[0] > 0) {
                i = pr1Var.getEditField().getLayout().getLineTop(pr1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                pr1Var.getEditField().getLayout().getLineBottom(pr1Var.getEditField().getLayout().getLineForOffset(O3.length() + iArr[0]));
            } else {
                i = 0;
            }
            pn.cloneSpans(charSequence);
            charSequence = lw3.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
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
        this.I = pn.update(2, (View) null, this.I, staticLayout);
        vrf.b(pr1Var.getEditField(), ku1Var.q1, pointF);
        float f = pointF.y;
        this.z = pointF.x;
        this.A = ((pm.M(10.0f) + f) - pr1Var.getEditField().getScrollY()) + i;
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
        float M = pm.M(4.0f) + f;
        this.j = M;
        if (this.H.h1()) {
            this.j = M - pm.M(12.0f);
        }
        this.y = f + pr1Var.getEditField().getMeasuredHeight();
        k57 k57Var = (k57) nb2Var.getMessageObject().C2.get(0);
        this.F = k57Var;
        StaticLayout staticLayout3 = k57Var.e;
        int i5 = eve.Qc;
        double h = im2.h(eve.u0(i5, this.O));
        int i6 = eve.Fe;
        if (Math.abs(h - im2.h(eve.u0(i6, this.O))) > 0.20000000298023224d) {
            this.n = true;
            this.p = true;
        }
        this.M = eve.u0(i6, this.O);
        this.N = eve.u0(i5, this.O);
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
                    spannableString2.setSpan(new nx2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                } else {
                    spannableString.setSpan(new nx2((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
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
        this.m = this.q.getWidth() - ((k57) nb2Var.getMessageObject().C2.get(0)).e.getWidth();
        boolean z3 = (nb2Var.getMessageObject().S1() == 0 || nb2Var.Y7 == null) ? false : true;
        this.c = z3;
        if (z3) {
            nka nkaVar = ((xc2[]) ku1Var.g0.b)[0].c;
            vrf.b(nkaVar, ku1Var.q1, this.P);
            PointF pointF2 = this.P;
            this.e = pointF2.x;
            this.g = pointF2.y;
            this.f = ((View) nkaVar.getParent()).getWidth();
            nka nkaVar2 = ((xc2[]) ku1Var.g0.b)[0].d;
            vrf.b(nkaVar2, ku1Var.q1, this.P);
            float f4 = this.P.y;
            this.h = nkaVar.getTextColor();
            this.i = nkaVar2.getTextColor();
            this.j -= pm.M(46.0f);
        }
        this.U = a89Var.getPaddingBottom() - (ku1Var.Jd - pr1Var.getRestingFieldHeight());
        this.v = new Matrix();
        Paint paint2 = new Paint(1);
        this.w = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, pm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
        this.C = linearGradient;
        paint2.setShader(linearGradient);
        this.x = nb2Var.getMessageObject().m1;
        pr1Var.getEditField().setAlpha(0.0f);
        pr1Var.setTextTransitionIsRunning(true);
        StaticLayout staticLayout6 = nb2Var.Y7;
        if (staticLayout6 != null && staticLayout6.getText().length() > 1 && nb2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
            this.L = nb2Var.Y7.getWidth() - nb2Var.Y7.getLineWidth(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new vl(this, pr1Var, s47Var, (byte) 6));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(250L);
        ((ArrayList) s47Var.b).add(this);
        s47Var.a();
        ((ViewGroup) s47Var.d).invalidate();
        this.E.d();
        ofFloat.addListener(new vc5(this, s47Var, nb2Var, pr1Var, ku1Var));
        if (yda.o() != 2 || (U1 = nb2Var.U1(true)) == null) {
            return;
        }
        int u0 = eve.u0(eve.De, this.O);
        Rect rect = U1.o;
        if (U1.F == null) {
            Bitmap createBitmap = Bitmap.createBitmap(U1.b(50.0f), U1.b(40.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            rect.set(U1.getBounds());
            Paint paint3 = new Paint(1);
            paint3.setColor(-1);
            U1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
            U1.c(canvas, paint3);
            U1.F = new NinePatchDrawable(createBitmap, n5i.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
            U1.setBounds(rect);
        }
        if (U1.G != u0) {
            U1.G = u0;
            U1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        this.G = U1.F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:218:0x03e0, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.z) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f8, code lost:
    
        if ((n57.s1(r4.C.k) instanceof wec) != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0449, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.z) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0461, code lost:
    
        if ((n57.s1(r4.C.k) instanceof wec) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
    @Override // r47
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
        tb2 tb2Var;
        float f6;
        float f7;
        float f8;
        float f9;
        ImageReceiver imageReceiver;
        s47 s47Var;
        float f10;
        float f11;
        ArrayList arrayList;
        float f12;
        float f13;
        float f14;
        n57 n57Var;
        ku1 ku1Var;
        float f15;
        nb2 nb2Var;
        float f16;
        float f17;
        float f18;
        float f19;
        ose oseVar;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        ku1 ku1Var2;
        float f27;
        int i2;
        float f28;
        int i3;
        tb2 tb2Var2;
        boolean z;
        int i4;
        boolean z2;
        float f29;
        nb2 nb2Var2;
        float f30;
        float f31;
        float f32;
        float f33;
        k57 k57Var;
        float f34;
        float f35;
        int i5;
        boolean z3;
        float f36;
        float f37;
        float f38;
        int u0;
        n57 n57Var2;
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
        a89 a89Var = this.t;
        float y = a89Var.getY();
        s47 s47Var2 = this.u;
        float y2 = (y - s47Var2.getY()) + a89Var.getMeasuredHeight();
        float x = this.z - s47Var2.getX();
        float y3 = this.A - s47Var2.getY();
        nb2 nb2Var3 = this.s;
        int textX = nb2Var3.getTextX();
        tb2 tb2Var3 = nb2Var3.Vb;
        ImageReceiver imageReceiver2 = nb2Var3.b8;
        ArrayList arrayList2 = nb2Var3.Gc;
        this.J = textX;
        this.K = nb2Var3.getTextY();
        if (nb2Var3.getMessageObject().m1 == this.x) {
            float x2 = (a89Var.getX() + nb2Var3.getX()) - s47Var2.getX();
            float top = ((a89Var.getTop() + (nb2Var3.getPaddingTop() + nb2Var3.getTop())) - s47Var2.getY()) - (this.U - a89Var.getPaddingBottom());
            float interpolation = oa2.V.getInterpolation(this.a);
            float f45 = this.a;
            float f46 = f45 > 0.4f ? 1.0f : f45 / 0.4f;
            float f47 = 1.0f - f46;
            float f48 = f46;
            if (this.o) {
                float min = 1.0f - Math.min(1.0f, f45 / 0.14f);
                f = y2;
                float j = sr2.j(this.a, 0.08f, 0.16f, 1.0f, 0.0f);
                f2 = min;
                f3 = dja.A(j, 2.0f, 3.0f, j * j);
            } else {
                f = y2;
                f2 = f47;
                f3 = f48;
            }
            float interpolation2 = q33.g.getInterpolation(q33.h.getInterpolation(this.a));
            float f49 = this.J + x2;
            float f50 = this.K + top;
            float f51 = 1.0f - interpolation2;
            int measuredHeight = (int) ((f * interpolation2) + (s47Var2.getMeasuredHeight() * f51));
            boolean z4 = nb2Var3.getBottom() - pm.M(4.0f) > a89Var.getMeasuredHeight() && (((float) nb2Var3.getMeasuredHeight()) + top) - ((float) pm.M(8.0f)) > ((float) measuredHeight) && s47Var2.getMeasuredHeight() > 0;
            if (z4) {
                float max = Math.max(0.0f, top);
                float measuredWidth = s47Var2.getMeasuredWidth();
                float measuredHeight2 = s47Var2.getMeasuredHeight();
                f5 = f49;
                f4 = x2;
                tb2Var = tb2Var3;
                f6 = f48;
                i = measuredHeight;
                f8 = 3.0f;
                f9 = 2.0f;
                s47Var = s47Var2;
                f11 = top;
                f7 = f51;
                imageReceiver = imageReceiver2;
                f10 = f50;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, max, measuredWidth, measuredHeight2, jq7.d4, 31);
            } else {
                canvas2 = canvas;
                f4 = x2;
                f5 = f49;
                i = measuredHeight;
                tb2Var = tb2Var3;
                f6 = f48;
                f7 = f51;
                f8 = 3.0f;
                f9 = 2.0f;
                imageReceiver = imageReceiver2;
                s47Var = s47Var2;
                f10 = f50;
                f11 = top;
                arrayList = arrayList2;
                f12 = interpolation2;
                f13 = x;
                f14 = interpolation;
            }
            canvas2.save();
            float y4 = a89Var.getY();
            ku1 ku1Var3 = this.B;
            canvas2.clipRect(0.0f, ((y4 + ku1Var3.Y9) - s47Var.getY()) - pm.M(f8), s47Var.getMeasuredWidth(), s47Var.getMeasuredHeight());
            canvas2.save();
            float f52 = this.l;
            float backgroundDrawableLeft = f4 + nb2Var3.getBackgroundDrawableLeft() + ((f13 - (f5 - f52)) * f7);
            float backgroundDrawableTop = nb2Var3.getBackgroundDrawableTop() + f11;
            float f53 = 1.0f - f14;
            float y5 = (backgroundDrawableTop * f14) + ((this.j - s47Var.getY()) * f53);
            float v = dja.v(backgroundDrawableTop, nb2Var3.getBackgroundDrawableBottom() - nb2Var3.getBackgroundDrawableTop(), f14, (this.y - s47Var.getY()) * f53);
            int M = (int) ((pm.M(4.0f) * f7) + f4 + nb2Var3.getBackgroundDrawableRight());
            n57 n57Var3 = this.k;
            float f54 = f12;
            q47 U1 = !n57Var3.U2() ? nb2Var3.U1(true) : null;
            if (U1 != null) {
                f15 = f14;
                nb2Var3.setBackgroundTopY(s47Var.getTop() - a89Var.getTop());
                Drawable k = U1.k();
                if (f6 != 1.0f) {
                    n57Var = n57Var3;
                    NinePatchDrawable ninePatchDrawable = this.G;
                    ku1Var = ku1Var3;
                    if (ninePatchDrawable != null) {
                        nb2Var = nb2Var3;
                        ninePatchDrawable.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        ninePatchDrawable.draw(canvas2);
                        if (k != null) {
                            k.setAlpha((int) (f54 * 255.0f));
                            k.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                            k.draw(canvas2);
                            k.setAlpha(jq7.d4);
                        }
                        U1.setAlpha((int) (f6 * 255.0f));
                        U1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                        U1.I = true;
                        U1.draw(canvas2);
                        U1.I = false;
                        U1.setAlpha(jq7.d4);
                    }
                } else {
                    n57Var = n57Var3;
                    ku1Var = ku1Var3;
                }
                nb2Var = nb2Var3;
                if (k != null) {
                }
                U1.setAlpha((int) (f6 * 255.0f));
                U1.setBounds((int) backgroundDrawableLeft, (int) y5, M, (int) v);
                U1.I = true;
                U1.draw(canvas2);
                U1.I = false;
                U1.setAlpha(jq7.d4);
            } else {
                n57Var = n57Var3;
                ku1Var = ku1Var3;
                f15 = f14;
                nb2Var = nb2Var3;
            }
            canvas2.restore();
            canvas2.save();
            if (U1 != null) {
                if (n57Var.c4()) {
                    canvas2.clipRect(pm.M(4.0f) + backgroundDrawableLeft, pm.M(4.0f) + y5, M - pm.M(10.0f), v - pm.M(4.0f));
                } else {
                    canvas2.clipRect(pm.M(4.0f) + backgroundDrawableLeft, pm.M(4.0f) + y5, M - pm.M(4.0f), v - pm.M(4.0f));
                }
            }
            float x3 = (a89Var.getX() + nb2Var.getLeft()) - s47Var.getX();
            float A = vd4.A(y3, f10, f53, f11);
            canvas2.translate(x3, A);
            nb2 nb2Var4 = nb2Var;
            nb2Var4.D1(f6, canvas2, false);
            nb2Var4.j1(canvas2, f6);
            nb2Var4.V0(canvas2, f6);
            nb2Var4.R0(f6, canvas2, false);
            nb2Var4.s1(canvas2, f6, null);
            nb2Var4.W0(canvas2, f6);
            nb2Var4.g1(canvas2, f6);
            canvas2.restore();
            if (this.c) {
                ku1 ku1Var4 = ku1Var;
                ((xc2[]) ku1Var4.g0.b)[0].c.setAlpha(0.0f);
                ((xc2[]) ku1Var4.g0.b)[0].d.setAlpha(0.0f);
                int M2 = pm.M(10.0f);
                float x4 = this.e - s47Var.getX();
                float y6 = this.g - s47Var.getY();
                i2 = M;
                float f55 = f4 + nb2Var4.c8;
                f16 = backgroundDrawableLeft;
                float f56 = nb2Var4.d8 + f11;
                wb9 wb9Var = nb2Var4.x8;
                if (wb9Var == null) {
                    wb9Var = new wb9(nb2Var4);
                    nb2Var4.x8 = wb9Var;
                }
                wb9Var.a(nb2Var4.getMessageObject(), nb2Var4.getCurrentUser(), nb2Var4.getCurrentChat(), this.O, 0);
                boolean f62 = n57Var.f6();
                f19 = f10;
                ave aveVar = this.O;
                if (f62) {
                    u0 = eve.u0(eve.Id, aveVar);
                    f38 = x4;
                    b(eve.Gd);
                } else {
                    f38 = x4;
                    wb9 wb9Var2 = nb2Var4.x8;
                    if (wb9Var2 != null) {
                        u0 = wb9Var2.I.c;
                    } else if (n57Var.c4()) {
                        u0 = eve.u0(eve.Nb, aveVar);
                        b(eve.Lb);
                    } else {
                        u0 = eve.u0(eve.Hd, aveVar);
                        b(eve.Fd);
                    }
                }
                if (n57Var.f6()) {
                    f18 = f53;
                    f20 = v;
                    n57Var2 = n57Var;
                    f17 = y5;
                    wb9 wb9Var3 = nb2Var4.x8;
                    if (wb9Var3 != null) {
                        u02 = wb9Var3.I.c;
                    } else {
                        if (n57Var2.N2()) {
                            n57 n57Var4 = n57Var2.C;
                            if (n57Var4.D == 0 || !TextUtils.isEmpty(n57Var4.z)) {
                                fec fecVar = n57Var2.C.k.media;
                                if (!(fecVar instanceof oec) && !(fecVar instanceof wec)) {
                                    u02 = eve.u0(eve.Ob, aveVar);
                                }
                            }
                        }
                        u02 = eve.u0(eve.Pb, aveVar);
                    }
                } else if (!n57Var.c4()) {
                    f18 = f53;
                    f20 = v;
                    n57Var2 = n57Var;
                    f17 = y5;
                    if (!n57Var2.s4()) {
                        int u03 = eve.u0(eve.Jd, aveVar);
                        if (!n57Var2.m2) {
                            if (n57Var2.N2()) {
                                n57 n57Var5 = n57Var2.C;
                                if (n57Var5.D != 0) {
                                }
                                if (!(n57.s1(n57Var2.C.k) instanceof oec)) {
                                }
                            }
                            if (!nb2Var4.V7) {
                                u03 = eve.u0(eve.Kd, aveVar);
                                f43 = 0.6f;
                                u02 = im2.f(f43, u03, eve.b(u03, u0));
                            }
                        }
                        f43 = 0.0f;
                        u02 = im2.f(f43, u03, eve.b(u03, u0));
                    }
                    u02 = u0;
                } else if (n57Var.s4()) {
                    f18 = f53;
                    f20 = v;
                    n57Var2 = n57Var;
                    f17 = y5;
                    u02 = u0;
                } else {
                    int u04 = eve.u0(eve.Ob, aveVar);
                    n57Var2 = n57Var;
                    f17 = y5;
                    if (n57Var2.m2) {
                        f18 = f53;
                    } else {
                        if (n57Var2.N2()) {
                            n57 n57Var6 = n57Var2.C;
                            f18 = f53;
                            if (n57Var6.D != 0) {
                            }
                            if (!(n57.s1(n57Var2.C.k) instanceof oec)) {
                            }
                        } else {
                            f18 = f53;
                        }
                        if (!nb2Var4.V7) {
                            i7 = eve.u0(eve.Pb, aveVar);
                            f44 = 0.6f;
                            f20 = v;
                            u02 = im2.f(f44, i7, eve.b(i7, u0));
                        }
                    }
                    i7 = u04;
                    f44 = 0.0f;
                    f20 = v;
                    u02 = im2.f(f44, i7, eve.b(i7, u0));
                }
                f22 = y3;
                f27 = f15;
                eve.T2.setColor(im2.f(f27, this.i, u02));
                eve.S2.setColor(im2.f(f27, this.h, u0));
                float M3 = nb2Var4.l8 ? f38 - pm.M(44.0f) : f38;
                f26 = f54;
                float V1 = pm.V1(M3, f55, f26);
                float V12 = pm.V1((pm.M(12.0f) * f27) + y6, f56, f27);
                if (this.T == null) {
                    this.T = new float[]{r2, r2, 0.0f, 0.0f, 0.0f, 0.0f, r2, r2};
                    f39 = f55;
                    float M4 = pm.M(4.0f);
                    float[] fArr = this.T;
                    fArr[5] = 0.0f;
                    fArr[4] = 0.0f;
                    fArr[3] = 0.0f;
                    fArr[2] = 0.0f;
                } else {
                    f39 = f55;
                }
                RectF rectF2 = pm.P;
                rectF2.set(M3, y6, this.f + M3, pm.M(35.0f) + y6);
                rectF2.offset(0.0f, pm.M(12.0f) * f27);
                RectF rectF3 = nb2Var4.yb;
                RectF rectF4 = this.R;
                rectF4.set(rectF3);
                rectF4.offset(f4, A);
                RectF rectF5 = this.Q;
                pm.Z1(f26, rectF2, rectF4, rectF5);
                f21 = A;
                f25 = f52;
                n57 n57Var7 = n57Var2;
                float f57 = f6;
                nb2Var4.x8.e(canvas, rectF5, f57, nb2Var4.V7, nb2Var4.getMessageObject().f6());
                canvas2 = canvas;
                nb2Var4.x8.f(canvas2, rectF5, f57);
                if (nb2Var4.l8) {
                    canvas2.save();
                    float V13 = pm.V1(pm.M(35.0f), Math.min(rectF5.height() - pm.M(10.0f), eve.T2.getTextSize() + eve.S2.getTextSize() + pm.M(nb2Var4.V7 ? f8 : 7.0f)), f26);
                    float V14 = pm.V1(V1, rectF5.left + pm.M(8.0f), f26);
                    float f58 = rectF5.top;
                    if (!nb2Var4.V7 || (staticLayout = nb2Var4.Z7) == null) {
                        f40 = f57;
                    } else {
                        f40 = f57;
                        if (staticLayout.getLineCount() <= 1) {
                            i6 = 2;
                            float V15 = pm.V1(V12, f58 + pm.M(i6 + 5), f26);
                            ImageReceiver imageReceiver3 = imageReceiver;
                            imageReceiver3.g0(V14, V15, V13, V13);
                            imageReceiver3.g(canvas2);
                            canvas2.restore();
                            f41 = V13;
                        }
                    }
                    i6 = 0;
                    float V152 = pm.V1(V12, f58 + pm.M(i6 + 5), f26);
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
                float f60 = -(n57Var7.f6() ? pm.M(6.0f) : pm.M(1.0f));
                float M5 = n57Var7.f6() ? pm.M(1.0f) : pm.M(f8);
                float f61 = (f39 - nb2Var4.j8) + f60;
                float V16 = pm.V1(M3, (f39 - this.L) + f60, f26) + (nb2Var4.l8 ? pm.M(f8) + f41 : 0.0f);
                if (nb2Var4.Y7 != null) {
                    canvas2.save();
                    canvas2.translate(V16, (M5 * f26) + V12);
                    int alpha = eve.S2.getAlpha();
                    eve.S2.setAlpha((int) (alpha * f26));
                    nb2Var4.Y7.draw(canvas2);
                    eve.S2.setAlpha(alpha);
                    nka nkaVar = ((xc2[]) ku1Var4.g0.b)[0].c;
                    f23 = f40;
                    ku1Var2 = ku1Var4;
                    rectF = rectF5;
                    f42 = f59;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, nkaVar.getWidth(), nkaVar.getHeight(), (int) (f7 * 255.0f), 31);
                    nkaVar.setAlpha(1.0f);
                    nkaVar.draw(canvas2);
                    nkaVar.setAlpha(0.0f);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    rectF = rectF5;
                    ku1Var2 = ku1Var4;
                    f23 = f40;
                    f42 = f59;
                }
                if (nb2Var4.V7 && nb2Var4.R7 != null) {
                    if (nb2Var4.x8.h() != nb2Var4.O7) {
                        Drawable drawable = nb2Var4.R7;
                        int h = nb2Var4.x8.h();
                        nb2Var4.O7 = h;
                        drawable.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
                    }
                    nb2Var4.R7.setBounds((int) (((rectF.right - f42) - pm.M((!nb2Var4.L ? 1 : 0) + 2)) - nb2Var4.R7.getIntrinsicWidth()), (int) (rectF.top + pm.M((!nb2Var4.L ? 1 : 0) + 2)), (int) ((rectF.right - f42) - pm.M((!nb2Var4.L ? 1 : 0) + 2)), (int) (rectF.top + pm.M((!nb2Var4.L ? 1 : 0) + 2) + nb2Var4.R7.getIntrinsicHeight()));
                    nb2Var4.R7.setAlpha((int) (f26 * 255.0f));
                    nb2Var4.R7.draw(canvas2);
                }
                if (nb2Var4.Z7 != null) {
                    canvas2.save();
                    float V17 = pm.V1(pm.M(19.0f), eve.S2.getTextSize() + pm.M(4.0f) + M5, f26) + V12;
                    if (nb2Var4.V7 && nb2Var4.l8) {
                        f61 -= pm.M(f9);
                    }
                    if (nb2Var4.l8 && (!nb2Var4.V7 || nb2Var4.k8)) {
                        f61 = f41 + pm.M(f8) + f61;
                    }
                    float f63 = f61;
                    if (nb2Var4.W7 && nb2Var4.X7 != null) {
                        float V18 = pm.V1(M3 - nb2Var4.j8, f63, f26);
                        nb2Var4.X7.e((int) V18, pm.M(f9) + ((int) V17), pm.M(12.0f), pm.M(12.0f));
                        eve.V1.setColor(eve.u0(n57Var7.c4() ? eve.Eb : eve.ld, aveVar));
                        canvas2.drawCircle(V18 + pm.M(6.0f), pm.M(8.0f) + V17, pm.M(5.0f), eve.V1);
                        nb2Var4.X7.h(-1, n57Var7.c4() ? eve.kc : eve.ie, eve.e7);
                        CheckBoxBase checkBoxBase = nb2Var4.X7;
                        if (checkBoxBase.h != f27) {
                            checkBoxBase.h = f27;
                            checkBoxBase.b();
                        }
                        nb2Var4.X7.a(canvas2);
                    }
                    if (nb2Var4.W7) {
                        f63 += pm.M(16.0f);
                    }
                    if (nb2Var4.k8 && nb2Var4.j8 > 0) {
                        f63 = ((rectF.right - pm.M(8.0f)) - nb2Var4.Z7.getWidth()) - f42;
                    }
                    canvas2.translate(pm.V1(M3 - nb2Var4.j8, f63, f26), V17);
                    canvas2.save();
                    ArrayList arrayList3 = arrayList;
                    wna.d(canvas2, arrayList3);
                    oseVar = this;
                    f24 = f5;
                    pn.drawAnimatedEmojis(canvas2, nb2Var4.Z7, nb2Var4.nb, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f);
                    nb2Var4.Z7.draw(canvas2);
                    canvas2.restore();
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        wna wnaVar = (wna) obj;
                        boolean z5 = wnaVar.p;
                        wnaVar.p = false;
                        if (z5) {
                            wnaVar.h(nb2Var4.Z7.getPaint().getColor());
                        }
                        wnaVar.draw(canvas2);
                    }
                    canvas2.restore();
                } else {
                    oseVar = this;
                    f24 = f5;
                }
                canvas2.restore();
            } else {
                f16 = backgroundDrawableLeft;
                f17 = y5;
                f18 = f53;
                f19 = f10;
                oseVar = this;
                f20 = v;
                f21 = A;
                f22 = y3;
                f23 = f6;
                f24 = f5;
                f25 = f52;
                f26 = f54;
                ku1Var2 = ku1Var;
                f27 = f15;
                i2 = M;
            }
            canvas2.save();
            if (nb2Var4.getMessageObject() == null || nb2Var4.getMessageObject().D != 19) {
                canvas2.clipRect(f16 + pm.M(4.0f), f17 + pm.M(4.0f), i2 - pm.M(4.0f), f20 - pm.M(4.0f));
            }
            float f64 = (oseVar.D * f7) + f26;
            canvas2.save();
            float f65 = f13 * f7;
            float A2 = vd4.A(f24, f25, f26, f65);
            float f66 = f22 * f18;
            ArrayList arrayList4 = nb2Var4.getMessageObject().C2;
            k57 k57Var2 = oseVar.F;
            tb2 tb2Var4 = tb2Var;
            canvas2.translate(A2, ((k57Var2.t(arrayList4, tb2Var4) + f19) * f27) + f66);
            float f67 = f64 * 1.0f;
            canvas2.scale(f64, f67, 0.0f, 0.0f);
            int i9 = oseVar.M;
            boolean z6 = oseVar.p;
            int i10 = oseVar.N;
            boolean z7 = oseVar.n;
            StaticLayout staticLayout2 = oseVar.q;
            if (!z7) {
                f28 = f67;
                i3 = i9;
                tb2Var2 = tb2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                nb2Var2 = nb2Var4;
                f30 = f2;
                f31 = f23;
                f32 = f65;
                f33 = f64;
                k57Var = k57Var2;
                staticLayout2.draw(canvas2);
                pn.drawAnimatedEmojis(canvas2, oseVar.q, oseVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            } else if (z6) {
                int color = staticLayout2.getPaint().getColor();
                float f68 = f23;
                staticLayout2.getPaint().setColor(im2.f(f68, i9, i10));
                z2 = z7;
                z = z6;
                tb2Var2 = tb2Var4;
                i4 = i10;
                f28 = f67;
                i3 = i9;
                canvas.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f2 * 255.0f), 31);
                staticLayout2.draw(canvas);
                f31 = f68;
                k57Var = k57Var2;
                float f69 = f2;
                f33 = f64;
                f29 = f27;
                nb2Var2 = nb2Var4;
                f32 = f65;
                pn.drawAnimatedEmojis(canvas, oseVar.q, oseVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f69);
                staticLayout2.getPaint().setColor(color);
                canvas.restore();
                canvas2 = canvas;
                f30 = f69;
            } else {
                k57Var = k57Var2;
                float f70 = f2;
                f33 = f64;
                f28 = f67;
                i3 = i9;
                tb2Var2 = tb2Var4;
                z = z6;
                i4 = i10;
                z2 = z7;
                f29 = f27;
                nb2Var2 = nb2Var4;
                f31 = f23;
                f32 = f65;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, staticLayout2.getWidth(), staticLayout2.getHeight(), (int) (f70 * 255.0f), 31);
                staticLayout2.draw(canvas2);
                pn.drawAnimatedEmojis(canvas2, oseVar.q, oseVar.I, 0.0f, null, 0.0f, 0.0f, 0.0f, f70);
                f30 = f70;
                canvas2.restore();
            }
            canvas2.restore();
            StaticLayout staticLayout3 = oseVar.r;
            if (staticLayout3 != null) {
                canvas2.save();
                canvas2.translate(vd4.A(f24, oseVar.m, f26, f32), ((k57Var.t(nb2Var2.getMessageObject().C2, tb2Var2) + f19) * f29) + f66);
                f34 = f33;
                f35 = f28;
                canvas2.scale(f34, f35, 0.0f, 0.0f);
                if (!z2) {
                    i5 = i4;
                    staticLayout3.draw(canvas2);
                } else if (z) {
                    int color2 = staticLayout3.getPaint().getColor();
                    i5 = i4;
                    staticLayout3.getPaint().setColor(im2.p(im2.f(f31, i3, i5), (int) (Color.alpha(color2) * f30)));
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
                canvas2.translate(vd4.A(f13, f24, f7, (a89Var.getX() + nb2Var2.getLeft()) - s47Var.getX()), f21);
                canvas2.scale(f34, f35, nb2Var2.getTextX(), nb2Var2.getTextY());
                canvas2.translate(0.0f, -0.0f);
                int color3 = eve.i2.getColor();
                eve.i2.setColor(i5);
                ArrayList arrayList5 = nb2Var2.getMessageObject().C2;
                nb2 nb2Var5 = nb2Var2;
                float f71 = nb2Var5.x0;
                tb2 tb2Var5 = nb2Var5.Vb;
                if (tb2Var5.o2) {
                    float f72 = tb2Var5.q2;
                    float f73 = tb2Var5.N1;
                    f37 = 1.0f;
                    f71 = (f71 * f73) + ((1.0f - f73) * f72);
                } else {
                    f37 = 1.0f;
                }
                float f74 = f71;
                float f75 = nb2Var5.r0;
                n57 n57Var8 = nb2Var5.W5;
                f36 = 0.0f;
                float f76 = f3;
                Canvas canvas3 = canvas2;
                z3 = false;
                nb2Var5.h1(f75, f74, canvas3, arrayList5, n57Var8 == null ? 0.0f : n57Var8.y2, true, f76, false, true, false, false);
                canvas2 = canvas3;
                nb2Var5.J0(canvas2, f76);
                if (eve.i2.getColor() != color3) {
                    eve.i2.setColor(color3);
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
                Matrix matrix = oseVar.v;
                matrix.setTranslate(f36, f77);
                oseVar.C.setLocalMatrix(matrix);
                canvas2.drawRect(0.0f, f77, s47Var.getMeasuredWidth(), s47Var.getMeasuredHeight(), oseVar.w);
                canvas2.restore();
            }
            float f78 = oseVar.a;
            float f79 = f78 > 0.4f ? f37 : f78 / 0.4f;
            pr1 pr1Var = oseVar.H;
            if (f79 == f37) {
                pr1Var.setTextTransitionIsRunning(z3);
            }
            if (pr1Var.getSendButton().getVisibility() != 0 || f79 >= f37) {
                return;
            }
            View sendButton = pr1Var.getSendButton();
            it1 it1Var = ku1Var2.q1;
            PointF pointF = oseVar.P;
            vrf.b(sendButton, it1Var, pointF);
            canvas2.save();
            canvas2.translate(pointF.x - s47Var.getX(), pointF.y - s47Var.getY());
            View sendButton2 = pr1Var.getSendButton();
            canvas.saveLayerAlpha(0.0f, 0.0f, sendButton2.getWidth(), sendButton2.getHeight(), (int) ((f37 - f79) * 255.0f));
            sendButton2.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.restore();
        }
    }

    public final int b(int i) {
        return eve.u0(i, this.O);
    }
}
