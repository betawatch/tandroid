// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eh4 extends View implements c76 {
    public final RectF H;
    public final Paint I;
    private final Path J;
    public final Drawable K;
    public ch4 L;
    public p08 M;
    public dh4 N;
    public float O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public float T;
    public Bitmap U;
    public final bh4 V;
    public final bh4 W;
    public final z6c a;
    public StaticLayout a0;
    public final ImageReceiver b;
    public StaticLayout b0;
    public final ImageReceiver c;
    public CharSequence c0;
    public final TextPaint d;
    public CharSequence[] d0;
    public final TextPaint e;
    public float e0;
    public final TextPaint f;
    public float f0;
    public float g0;
    public final TextPaint h;
    public float h0;
    public float i0;
    public float j0;
    public final RectF k0;
    public final TextPaint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Paint w;
    public final Paint x;
    public final RectF y;

    public eh4(Context context, z6c z6cVar) {
        super(context);
        this.b = new ImageReceiver(this);
        this.c = new ImageReceiver(this);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.f = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.h = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.n = textPaint5;
        TextPaint textPaint6 = new TextPaint(1);
        this.r = textPaint6;
        TextPaint textPaint7 = new TextPaint(1);
        this.s = textPaint7;
        this.w = new Paint(1);
        this.x = new Paint(3);
        this.y = new RectF();
        this.H = new RectF();
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.J = new Path();
        this.N = new dh4();
        this.O = 1.5f;
        this.V = new bh4();
        this.W = new bh4();
        this.c0 = "";
        this.d0 = new CharSequence[0];
        this.i0 = -1.0f;
        this.k0 = new RectF();
        this.a = z6cVar;
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(15.0f));
        textPaint2.setTextSize(cn.M(12.0f));
        textPaint3.setTextSize(cn.M(15.0f));
        textPaint4.setTextSize(cn.M(16.0f));
        textPaint5.setTypeface(cn.o());
        textPaint5.setTextSize(cn.M(15.0f));
        textPaint6.setTypeface(cn.o());
        textPaint6.setTextSize(cn.M(14.0f));
        textPaint7.setTextSize(cn.M(14.0f));
        this.K = context.getDrawable(R.drawable.mini_external_link).mutate();
        v28.i(this);
    }

    public static float b(TextPaint textPaint, float f) {
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return yw2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f);
    }

    public static StaticLayout k(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3) {
        int max = Math.max(1, i);
        return fjb.c(s24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0), textPaint, max, Layout.Alignment.ALIGN_NORMAL, Math.max(0.0f, cn.M(i3) - textPaint.getFontSpacing()), TextUtils.TruncateAt.END, max, i2, true);
    }

    public static void l(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(cn.V1(rectF2.left, rectF3.left, f), cn.V1(rectF2.top, rectF3.top, f), cn.V1(rectF2.right, rectF3.right, f), cn.V1(rectF2.bottom, rectF3.bottom, f));
    }

    public static float n(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public final boolean a() {
        if (!this.P) {
            return false;
        }
        byte b = this.N.b;
        return b == 1 || b == 2 || b == 3;
    }

    public final void c(RectF rectF, float f) {
        boolean a = a();
        bh4 bh4Var = this.W;
        bh4 bh4Var2 = this.V;
        if (!a) {
            l(f, rectF, bh4Var2.d, bh4Var.d);
            return;
        }
        RectF rectF2 = bh4Var2.b;
        RectF rectF3 = bh4Var.b;
        RectF rectF4 = this.H;
        l(f, rectF4, rectF2, rectF3);
        byte b = this.N.b;
        if (b == 2) {
            rectF.set(rectF4.left, rectF4.bottom - cn.M(48.0f), rectF4.right, rectF4.bottom);
        } else if (b != 3) {
            rectF.set(rectF4.left + cn.M(10.0f), rectF4.bottom - cn.M(50.0f), rectF4.right - cn.M(10.0f), rectF4.bottom - cn.M(10.0f));
        } else {
            rectF.set((rectF4.right - cn.M(10.0f)) - (this.f0 + cn.M(32.0f)), rectF4.bottom - cn.M(46.0f), rectF4.right - cn.M(10.0f), rectF4.bottom - cn.M(10.0f));
        }
    }

    @Override // c76
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // c76
    public final void e(Canvas canvas, float f) {
        this.R = true;
        draw(canvas);
        this.R = false;
    }

    public final void f(float f, float f2, float f3, int i, Canvas canvas) {
        TextPaint textPaint = this.n;
        textPaint.setColor(i);
        int i2 = (int) (f3 * 255.0f);
        textPaint.setAlpha(i2);
        canvas.drawText(this.M.e, f, b(textPaint, f2), textPaint);
        float measureText = textPaint.measureText(this.M.e) + f + cn.M(4.0f);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        Drawable drawable = this.K;
        drawable.setColorFilter(porterDuffColorFilter);
        drawable.setAlpha(i2);
        int i3 = (int) measureText;
        drawable.setBounds(i3, (int) (f2 - cn.M(8.0f)), cn.M(16.0f) + i3, (int) (f2 + cn.M(8.0f)));
        float f4 = cn.p * 0.05f;
        int i4 = 0;
        while (i4 < 4) {
            canvas.save();
            float f5 = 0.0f;
            float f6 = i4 == 0 ? -f4 : i4 == 1 ? f4 : 0.0f;
            if (i4 == 2) {
                f5 = -f4;
            } else if (i4 == 3) {
                f5 = f4;
            }
            canvas.translate(f6, f5);
            drawable.draw(canvas);
            canvas.restore();
            i4++;
        }
    }

    public final void g(Canvas canvas, RectF rectF, float f) {
        float height = rectF.height() / 2.0f;
        canvas.save();
        this.J.rewind();
        this.J.addRoundRect(rectF, height, height, Path.Direction.CW);
        canvas.clipPath(this.J);
        Paint paint = this.x;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawBitmap(this.U, (Rect) null, this.H, paint);
        Paint paint2 = this.w;
        paint2.setColor(0);
        paint2.setAlpha((int) (64.0f * f));
        canvas.drawRect(rectF, paint2);
        canvas.restore();
        float max = Math.max(1, cn.M(0.66f));
        Paint paint3 = this.I;
        paint3.setStrokeWidth(max);
        paint3.setColor(16777215);
        paint3.setAlpha((int) (f * 77.0f));
        float strokeWidth = paint3.getStrokeWidth() / 2.0f;
        rectF.inset(strokeWidth, strokeWidth);
        float f2 = height - strokeWidth;
        canvas.drawRoundRect(rectF, f2, f2, paint3);
        float f3 = -strokeWidth;
        rectF.inset(f3, f3);
    }

    public p08 getAd() {
        return this.M;
    }

    public int getMorphHeight() {
        return Math.round((1.0f - this.j0) * cn.Y1(this.T, this.V.p, this.W.p));
    }

    public float getProgress() {
        return this.T;
    }

    public dh4 getStyle() {
        return this.N;
    }

    public final void h(Canvas canvas, RectF rectF, int i, float f) {
        Paint paint = this.w;
        paint.setColor(i);
        paint.setAlpha((int) ((i >>> 24) * f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
    }

    public final void i(float f) {
        int i = 0;
        while (true) {
            bh4 bh4Var = this.W;
            RectF[] rectFArr = bh4Var.e;
            int length = rectFArr.length;
            bh4 bh4Var2 = this.V;
            if (i >= length) {
                RectF rectF = bh4Var2.d;
                RectF rectF2 = bh4Var.d;
                rectF.set(rectF2.left, f, rectF2.right, f);
                return;
            } else {
                RectF rectF3 = bh4Var2.e[i];
                RectF rectF4 = rectFArr[i];
                rectF3.set(rectF4.left, f, rectF4.right, f);
                i++;
            }
        }
    }

    public final float j(float f, float f2, int i) {
        return Math.min(f / this.O, Math.min(f * f2, cn.M(i)));
    }

    public final float m(float f) {
        String str = this.M.c;
        float max = Math.max(0.0f, f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint = this.d;
        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, max, truncateAt);
        return textPaint.measureText(ellipsize, 0, ellipsize.length());
    }

    public final float o(float f, float f2, float f3) {
        float f4;
        float f5;
        bh4 bh4Var = this.W;
        RectF[] rectFArr = bh4Var.e;
        RectF rectF = bh4Var.d;
        int length = rectFArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i / 2;
            float M = ((f2 - f) - cn.M(8.0f)) / 2.0f;
            if (i == length + (-1) && i % 2 == 0) {
                f4 = f;
                f5 = f2;
            } else {
                f4 = bxb.f(M, cn.M(8.0f), i % 2, f);
                f5 = M + f4;
            }
            float M2 = cn.M(10.0f) + f3 + (cn.M(48.0f) * i2);
            bh4Var.e[i].set(f4, M2, f5, cn.M(40.0f) + M2);
            i++;
        }
        if (length > 0) {
            f3 = bh4Var.e[length - 1].bottom;
        }
        if (a()) {
            return f3;
        }
        if (this.N.b == 4) {
            return f3;
        }
        rectF.set(f, cn.M(10.0f) + f3, f2, f3 + cn.M(50.0f));
        return rectF.bottom;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.H();
        this.c.H();
        p();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
        this.c.J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x041f A[LOOP:0: B:44:0x041c->B:46:0x041f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x05bb A[ADDED_TO_REGION] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        Paint paint;
        bh4 bh4Var;
        z6c z6cVar;
        boolean z;
        bh4 bh4Var2;
        RectF rectF;
        eh4 eh4Var;
        float max;
        float f;
        Canvas canvas2;
        int i2;
        float V1;
        float V12;
        float n;
        z6c z6cVar2;
        float n2;
        eh4 eh4Var2;
        float f2;
        int i3;
        float f3;
        float f4;
        int indexOf;
        Bitmap bitmap;
        Canvas canvas3 = canvas;
        if (this.M == null) {
            return;
        }
        float f5 = this.T;
        int i4 = d7c.h6;
        z6c z6cVar3 = this.a;
        int u0 = d7c.u0(i4, z6cVar3);
        int u02 = d7c.u0(d7c.X5, z6cVar3);
        int u03 = d7c.u0(d7c.A6, z6cVar3);
        boolean z2 = this.N.a == 2;
        Paint paint2 = this.w;
        bh4 bh4Var3 = this.W;
        bh4 bh4Var4 = this.V;
        RectF rectF2 = this.y;
        if (z2) {
            i = 0;
            l(f5, rectF2, bh4Var4.c, bh4Var3.c);
            paint2.setColor(mr2.f(d7c.I.o() ? 0.1f : 0.06f, u02, u0));
            canvas3.drawRoundRect(rectF2, cn.M(16.0f), cn.M(16.0f), paint2);
            this.J.rewind();
            this.J.addRoundRect(rectF2, cn.M(16.0f), cn.M(16.0f), Path.Direction.CW);
            canvas3.save();
            canvas3.clipPath(this.J);
        } else {
            i = 0;
        }
        if (this.P) {
            RectF rectF3 = bh4Var4.b;
            RectF rectF4 = bh4Var3.b;
            RectF rectF5 = this.H;
            l(f5, rectF5, rectF3, rectF4);
            int round = Math.round(cn.V1(bh4Var4.n, bh4Var3.n, f5));
            int round2 = Math.round(cn.V1(bh4Var4.o, bh4Var3.o, f5));
            ImageReceiver imageReceiver = this.c;
            imageReceiver.q0(round, round, round2, round2);
            z = z2;
            imageReceiver.h0(rectF5.left, rectF5.top, rectF5.width(), rectF5.height());
            imageReceiver.g(canvas3);
            if (a()) {
                float n3 = n(f5, 0.45f, 1.0f);
                if (this.U != null || imageReceiver.m() == null) {
                    f2 = n3;
                } else {
                    Bitmap m = imageReceiver.m();
                    if (m == null || m.isRecycled()) {
                        f2 = n3;
                        bitmap = null;
                    } else {
                        int max2 = Math.max(1, m.getWidth() / 12);
                        int max3 = Math.max(1, m.getHeight() / 12);
                        f2 = n3;
                        bitmap = Bitmap.createScaledBitmap(m, max2, max3, true).copy(Bitmap.Config.ARGB_8888, true);
                        Utilities.stackBlurBitmap(bitmap, Math.max(3, Math.min(max2, max3) / 10));
                    }
                    this.U = bitmap;
                }
                if (f2 > 0.0f && this.U != null) {
                    c(rectF2, f5);
                    byte b = this.N.b;
                    String str = "";
                    TextPaint textPaint = this.s;
                    if (b == 2) {
                        canvas3.save();
                        this.J.rewind();
                        float f6 = round;
                        float f7 = round2;
                        float[] fArr = new float[8];
                        fArr[i] = f6;
                        fArr[1] = f6;
                        fArr[2] = f6;
                        fArr[3] = f6;
                        fArr[4] = f7;
                        fArr[5] = f7;
                        fArr[6] = f7;
                        fArr[7] = f7;
                        this.J.addRoundRect(rectF5, fArr, Path.Direction.CW);
                        canvas3.clipPath(this.J);
                        canvas3.clipRect(rectF2);
                        Paint paint3 = this.x;
                        paint3.setAlpha((int) (f2 * 255.0f));
                        canvas3.drawBitmap(this.U, (Rect) null, rectF5, paint3);
                        paint2.setColor(i);
                        paint2.setAlpha((int) (85.0f * f2));
                        canvas3.drawRect(rectF2, paint2);
                        canvas3.restore();
                        textPaint.setTextSize(cn.M(14.0f));
                        textPaint.setColor(-1);
                        textPaint.setAlpha((int) (204.0f * f2));
                        String str2 = this.M.f;
                        if (str2 != null && (indexOf = (str = str2.replaceFirst("^https?://", "")).indexOf(47)) > 0) {
                            str = str.substring(0, indexOf);
                        }
                        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, (rectF2.width() - this.f0) - cn.M(42.0f), TextUtils.TruncateAt.END);
                        paint = paint2;
                        canvas3.drawText(ellipsize, 0, ellipsize.length(), rectF2.left + cn.M(14.0f), b(textPaint, rectF2.centerY()), textPaint);
                        canvas3 = canvas;
                        f((rectF2.right - cn.M(14.0f)) - this.f0, rectF2.centerY(), f2, -1, canvas3);
                        eh4Var = this;
                        z6cVar = z6cVar3;
                        rectF = rectF2;
                        bh4Var = bh4Var3;
                        bh4Var2 = bh4Var4;
                    } else {
                        eh4Var = this;
                        float f8 = f2;
                        if (b == 3) {
                            textPaint.setTextSize(cn.M(13.0f));
                            float M = ((rectF2.left - cn.M(8.0f)) - (rectF5.left + cn.M(10.0f))) - cn.M(24.0f);
                            String str3 = eh4Var.M.f;
                            if (str3 == null) {
                                f3 = 0.0f;
                                i3 = 0;
                            } else {
                                str = str3.replaceFirst("^https?://", "");
                                int indexOf2 = str.indexOf(47);
                                i3 = 0;
                                if (indexOf2 > 0) {
                                    str = str.substring(0, indexOf2);
                                }
                                f3 = 0.0f;
                            }
                            CharSequence ellipsize2 = TextUtils.ellipsize(str, textPaint, Math.max(f3, M), TextUtils.TruncateAt.END);
                            if (ellipsize2.length() > 0) {
                                float measureText = textPaint.measureText(ellipsize2, i3, ellipsize2.length()) + cn.M(24.0f);
                                float M2 = rectF5.left + cn.M(10.0f);
                                float f9 = rectF2.top;
                                float M3 = rectF5.left + cn.M(10.0f) + measureText;
                                float f10 = rectF2.bottom;
                                RectF rectF6 = eh4Var.k0;
                                rectF6.set(M2, f9, M3, f10);
                                eh4Var.g(canvas3, rectF6, f8);
                                textPaint.setColor(-1);
                                textPaint.setAlpha((int) (f8 * 217.0f));
                                int length = ellipsize2.length();
                                float M4 = rectF6.left + cn.M(12.0f);
                                float b2 = b(textPaint, rectF6.centerY());
                                z6cVar = z6cVar3;
                                rectF = rectF2;
                                bh4Var2 = bh4Var4;
                                f4 = f8;
                                paint = paint2;
                                bh4Var = bh4Var3;
                                canvas3.drawText(ellipsize2, 0, length, M4, b2, textPaint);
                                canvas3 = canvas3;
                            } else {
                                f4 = f8;
                                paint = paint2;
                                z6cVar = z6cVar3;
                                bh4Var = bh4Var3;
                                bh4Var2 = bh4Var4;
                                rectF = rectF2;
                            }
                            eh4Var.g(canvas3, rectF, f4);
                            eh4Var.f(cn.M(16.0f) + rectF.left, rectF.centerY(), f4, -1, canvas3);
                        } else {
                            paint = paint2;
                            z6cVar = z6cVar3;
                            bh4Var = bh4Var3;
                            bh4Var2 = bh4Var4;
                            rectF = rectF2;
                            eh4Var.g(canvas3, rectF, f8);
                            eh4Var.f(rectF.centerX() - (eh4Var.f0 / 2.0f), rectF.centerY(), f8, -1, canvas3);
                        }
                    }
                    if (z) {
                        canvas3.restore();
                    }
                    l(f5, rectF, bh4Var2.a, bh4Var.a);
                    int width = (int) (rectF.width() / 2.0f);
                    ImageReceiver imageReceiver2 = eh4Var.b;
                    imageReceiver2.p0(width);
                    imageReceiver2.h0(rectF.left, rectF.top, rectF.width(), rectF.height());
                    imageReceiver2.g(canvas3);
                    max = Math.max(0.0f, cn.V1(eh4Var.g0, eh4Var.h0, f5));
                    f = eh4Var.i0;
                    TextPaint textPaint2 = eh4Var.d;
                    if (max != f) {
                        eh4Var.i0 = max;
                        eh4Var.c0 = TextUtils.ellipsize(eh4Var.M.c, textPaint2, max, TextUtils.TruncateAt.END);
                    }
                    float V13 = cn.V1(bh4Var2.h, bh4Var.h, f5);
                    textPaint2.setColor(u03);
                    canvas3.save();
                    canvas3.translate(cn.V1(bh4Var2.f, bh4Var.f, f5), cn.V1(bh4Var2.g, bh4Var.g, f5));
                    canvas3.scale(V13, V13);
                    CharSequence charSequence = eh4Var.c0;
                    canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, b(textPaint2, 0.0f), textPaint2);
                    canvas2 = canvas;
                    canvas2.restore();
                    float V14 = cn.V1(bh4Var2.i, bh4Var.i, f5);
                    float V15 = cn.V1(bh4Var2.j, bh4Var.j, f5);
                    rectF.set(V14, V15 - cn.M(9.0f), eh4Var.e0 + V14, cn.M(9.0f) + V15);
                    paint.setColor(mr2.p(u0, 34));
                    canvas2.drawRoundRect(rectF, cn.M(9.0f), cn.M(9.0f), paint);
                    TextPaint textPaint3 = eh4Var.e;
                    textPaint3.setColor(u0);
                    canvas2.drawText(eh4Var.N.c, cn.M(7.0f) + V14, b(textPaint3, V15), textPaint3);
                    eh4Var.N.getClass();
                    paint.setColor(u0);
                    float M5 = (V14 + eh4Var.e0) - cn.M(8.5f);
                    float M6 = cn.M(1.1f);
                    for (i2 = -1; i2 <= 1; i2++) {
                        canvas2.drawCircle(M5, (cn.M(3.4f) * i2) + V15, M6, paint);
                    }
                    V1 = cn.V1(bh4Var2.k, bh4Var.k, f5);
                    V12 = cn.V1(bh4Var2.l, bh4Var.l, f5);
                    float n4 = n(f5, 0.0f, 0.6f);
                    n = n(f5, 0.3f, 1.0f);
                    if (eh4Var.a0 != null || n4 >= 1.0f) {
                        z6cVar2 = z6cVar;
                    } else {
                        z6cVar2 = z6cVar;
                        int u04 = d7c.u0(d7c.a9, z6cVar2);
                        TextPaint textPaint4 = eh4Var.f;
                        textPaint4.setColor(u04);
                        textPaint4.setAlpha((int) ((1.0f - n4) * 255.0f));
                        float V16 = cn.V1(1.0f, 1.0666667f, f5);
                        canvas2.save();
                        canvas2.translate(V1, V12);
                        canvas2.scale(V16, V16);
                        eh4Var.a0.draw(canvas2);
                        canvas2.restore();
                    }
                    if (eh4Var.b0 != null && n > 0.0f) {
                        TextPaint textPaint5 = eh4Var.h;
                        textPaint5.setColor(u03);
                        textPaint5.setAlpha((int) (n * 255.0f));
                        float V17 = cn.V1(0.875f, 1.0f, f5);
                        int round3 = Math.round(cn.Y1(f5, eh4Var.a0 == null ? r3.getHeight() : 0, eh4Var.b0.getHeight()) / V17);
                        canvas2.save();
                        canvas2.translate(V1, V12);
                        canvas2.scale(V17, V17);
                        canvas2.clipRect(0, 0, eh4Var.b0.getWidth(), round3);
                        eh4Var.b0.draw(canvas2);
                        canvas2.restore();
                    }
                    n2 = n(f5, 0.35f, 1.0f);
                    if (n2 > 0.0f) {
                        int i5 = 0;
                        while (true) {
                            RectF[] rectFArr = bh4Var.e;
                            if (i5 >= rectFArr.length) {
                                break;
                            }
                            l(f5, rectF, bh4Var2.e[i5], rectFArr[i5]);
                            eh4Var.h(canvas2, rectF, mr2.p(u0, z ? 38 : 26), n2);
                            if (rectF.height() > cn.M(20.0f)) {
                                TextPaint textPaint6 = eh4Var.r;
                                textPaint6.setColor(u0);
                                textPaint6.setAlpha((int) (n2 * 255.0f));
                                CharSequence ellipsize3 = TextUtils.ellipsize(eh4Var.d0[i5], textPaint6, rectF.width() - cn.M(16.0f), TextUtils.TruncateAt.END);
                                Canvas canvas4 = canvas2;
                                canvas4.drawText(ellipsize3, 0, ellipsize3.length(), rectF.centerX() - (textPaint6.measureText(ellipsize3, 0, ellipsize3.length()) / 2.0f), b(textPaint6, rectF.centerY()), textPaint6);
                                canvas2 = canvas4;
                            }
                            i5++;
                        }
                        if (!eh4Var.a() && eh4Var.N.b != 4) {
                            eh4Var.c(rectF, f5);
                            boolean z3 = eh4Var.N.a == 3;
                            eh4Var.h(canvas2, rectF, z3 ? d7c.u0(d7c.xi, z6cVar2) : mr2.p(u0, z ? 38 : 26), n2);
                            if (rectF.height() > cn.M(20.0f)) {
                                float centerX = rectF.centerX() - (eh4Var.f0 / 2.0f);
                                float centerY = rectF.centerY();
                                if (z3) {
                                    u0 = d7c.u0(d7c.Bi, z6cVar2);
                                }
                                eh4Var2 = eh4Var;
                                eh4Var2.f(centerX, centerY, n2, u0, canvas2);
                                if (!eh4Var2.Q || z || eh4Var2.R) {
                                    return;
                                }
                                canvas.drawLine(cn.V1(bh4Var2.m, bh4Var.m, f5), eh4Var2.getHeight() - 1, eh4Var2.getWidth(), eh4Var2.getHeight() - 1, d7c.h0);
                                return;
                            }
                        }
                    }
                    eh4Var2 = eh4Var;
                    if (eh4Var2.Q) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            paint = paint2;
            z6cVar = z6cVar3;
            bh4Var = bh4Var3;
            bh4Var2 = bh4Var4;
        } else {
            paint = paint2;
            bh4Var = bh4Var3;
            z6cVar = z6cVar3;
            z = z2;
            bh4Var2 = bh4Var4;
        }
        rectF = rectF2;
        eh4Var = this;
        if (z) {
        }
        l(f5, rectF, bh4Var2.a, bh4Var.a);
        int width2 = (int) (rectF.width() / 2.0f);
        ImageReceiver imageReceiver22 = eh4Var.b;
        imageReceiver22.p0(width2);
        imageReceiver22.h0(rectF.left, rectF.top, rectF.width(), rectF.height());
        imageReceiver22.g(canvas3);
        max = Math.max(0.0f, cn.V1(eh4Var.g0, eh4Var.h0, f5));
        f = eh4Var.i0;
        TextPaint textPaint22 = eh4Var.d;
        if (max != f) {
        }
        float V132 = cn.V1(bh4Var2.h, bh4Var.h, f5);
        textPaint22.setColor(u03);
        canvas3.save();
        canvas3.translate(cn.V1(bh4Var2.f, bh4Var.f, f5), cn.V1(bh4Var2.g, bh4Var.g, f5));
        canvas3.scale(V132, V132);
        CharSequence charSequence2 = eh4Var.c0;
        canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, b(textPaint22, 0.0f), textPaint22);
        canvas2 = canvas;
        canvas2.restore();
        float V142 = cn.V1(bh4Var2.i, bh4Var.i, f5);
        float V152 = cn.V1(bh4Var2.j, bh4Var.j, f5);
        rectF.set(V142, V152 - cn.M(9.0f), eh4Var.e0 + V142, cn.M(9.0f) + V152);
        paint.setColor(mr2.p(u0, 34));
        canvas2.drawRoundRect(rectF, cn.M(9.0f), cn.M(9.0f), paint);
        TextPaint textPaint32 = eh4Var.e;
        textPaint32.setColor(u0);
        canvas2.drawText(eh4Var.N.c, cn.M(7.0f) + V142, b(textPaint32, V152), textPaint32);
        eh4Var.N.getClass();
        paint.setColor(u0);
        float M52 = (V142 + eh4Var.e0) - cn.M(8.5f);
        float M62 = cn.M(1.1f);
        while (i2 <= 1) {
        }
        V1 = cn.V1(bh4Var2.k, bh4Var.k, f5);
        V12 = cn.V1(bh4Var2.l, bh4Var.l, f5);
        float n42 = n(f5, 0.0f, 0.6f);
        n = n(f5, 0.3f, 1.0f);
        if (eh4Var.a0 != null) {
        }
        z6cVar2 = z6cVar;
        if (eh4Var.b0 != null) {
            TextPaint textPaint52 = eh4Var.h;
            textPaint52.setColor(u03);
            textPaint52.setAlpha((int) (n * 255.0f));
            float V172 = cn.V1(0.875f, 1.0f, f5);
            int round32 = Math.round(cn.Y1(f5, eh4Var.a0 == null ? r3.getHeight() : 0, eh4Var.b0.getHeight()) / V172);
            canvas2.save();
            canvas2.translate(V1, V12);
            canvas2.scale(V172, V172);
            canvas2.clipRect(0, 0, eh4Var.b0.getWidth(), round32);
            eh4Var.b0.draw(canvas2);
            canvas2.restore();
        }
        n2 = n(f5, 0.35f, 1.0f);
        if (n2 > 0.0f) {
        }
        eh4Var2 = eh4Var;
        if (eh4Var2.Q) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        if (this.M == null) {
            setMeasuredDimension(size, 0);
            return;
        }
        float measureText = this.e.measureText(this.N.c) + cn.M(14.0f);
        this.N.getClass();
        this.e0 = measureText + cn.M(10.0f);
        this.f0 = this.n.measureText(this.M.e) + cn.M(20.0f);
        this.i0 = -1.0f;
        int length = this.d0.length;
        bh4 bh4Var = this.W;
        RectF[] rectFArr = bh4Var.e;
        RectF rectF = bh4Var.c;
        RectF rectF2 = bh4Var.a;
        RectF rectF3 = bh4Var.b;
        int length2 = rectFArr.length;
        bh4 bh4Var2 = this.V;
        if (length2 != length) {
            bh4Var.e = new RectF[length];
            bh4Var2.e = new RectF[length];
            for (int i4 = 0; i4 < length; i4++) {
                bh4Var.e[i4] = new RectF();
                bh4Var2.e[i4] = new RectF();
            }
        }
        boolean z = this.N.a;
        TextPaint textPaint = this.h;
        TextPaint textPaint2 = this.f;
        if (z == 2) {
            int M = cn.M(12.0f);
            int M2 = cn.M(14.0f);
            int M3 = cn.M(6.0f);
            float f4 = size - (M << 1);
            int M4 = cn.M(56.0f);
            float f5 = M2;
            float f6 = f4 - f5;
            this.a0 = k(this.M.d, textPaint2, (int) (((f6 - cn.M(52.0f)) - f5) - (this.P ? cn.M(12.0f) + M4 : 0)), 2, 19);
            float max = Math.max(cn.M(40.0f), this.a0.getHeight() + cn.M(22.0f));
            if (this.P) {
                max = Math.max(max, M4);
            }
            float f7 = M3 + M2;
            float f8 = max + f7 + f5;
            float f9 = M3;
            bh4Var2.p = (int) (f8 + f9);
            RectF rectF4 = bh4Var2.c;
            RectF rectF5 = bh4Var2.b;
            RectF rectF6 = bh4Var2.a;
            float f10 = M;
            int i5 = size - M;
            float f11 = i5;
            rectF4.set(f10, f9, f11, r1 - M3);
            float f12 = M + M2;
            rectF6.set(f12, f7, cn.M(40.0f) + r2, cn.M(40.0f) + r13);
            bh4Var2.h = 1.0f;
            bh4Var2.f = rectF6.right + cn.M(12.0f);
            bh4Var2.g = cn.M(10.0f) + r13;
            bh4Var2.k = bh4Var2.f;
            bh4Var2.l = cn.M(22.0f) + r13;
            int i6 = i5 - M2;
            float f13 = i6 - M4;
            float f14 = i6;
            rectF5.set(f13, f7, f14, r13 + M4);
            float M5 = cn.M(10.0f);
            bh4Var2.o = M5;
            bh4Var2.n = M5;
            if (this.P) {
                f3 = j(f4, 0.75f, v28.W4) + f9;
                rectF3.set(f10, f9, f11, f3);
            } else {
                rectF3.set(rectF5);
                f3 = f9;
            }
            bh4Var.n = cn.M(16.0f);
            bh4Var.o = 0.0f;
            float f15 = f3 + f5;
            rectF2.set(f12, f15, cn.M(40.0f) + r2, cn.M(40.0f) + f15);
            bh4Var.h = 1.0f;
            bh4Var.f = rectF2.right + cn.M(12.0f);
            bh4Var.g = cn.M(20.0f) + f15;
            this.b0 = k(this.M.d, textPaint, (int) (f4 - (M2 << 1)), 40, 21);
            bh4Var.k = f12;
            float M6 = f15 + cn.M(52.0f);
            bh4Var.l = M6;
            rectF.set(f10, f9, f11, o(f12, f14, M6 + this.b0.getHeight()) + f5);
            bh4Var.p = (int) (rectF.bottom + f9);
            i(rectF4.bottom - f5);
            bh4Var2.i = f14 - this.e0;
            if (this.P) {
                bh4Var2.i = (rectF5.left - cn.M(10.0f)) - this.e0;
            }
            bh4Var2.j = rectF6.top + cn.M(10.0f);
            this.g0 = (bh4Var2.i - cn.M(8.0f)) - bh4Var2.f;
            float M7 = (((f6 - cn.M(52.0f)) - f5) - this.e0) - cn.M(8.0f);
            this.h0 = M7;
            bh4Var.i = m(M7) + bh4Var.f + cn.M(8.0f);
            bh4Var.j = bh4Var.g;
            i3 = size;
        } else if (z == 3) {
            this.a0 = k(this.M.d, textPaint2, ((size - cn.M(66.0f)) - cn.M(14.0f)) - (this.P ? cn.M(12.0f) + cn.M(48.0f) : 0), 1, 19);
            bh4Var2.p = cn.M(64.0f);
            RectF rectF7 = bh4Var2.b;
            bh4Var2.a.set(cn.M(14.0f), cn.M(12.0f), cn.M(54.0f), cn.M(52.0f));
            bh4Var2.h = 1.0f;
            bh4Var2.f = cn.M(66.0f);
            bh4Var2.g = cn.M(22.0f);
            bh4Var2.k = cn.M(66.0f);
            bh4Var2.l = cn.M(33.0f);
            i3 = size;
            rectF7.set(jz6.z(14.0f, i3, r2), cn.M(8.0f), i3 - cn.M(14.0f), cn.M(8.0f) + r2);
            float M8 = cn.M(8.0f);
            bh4Var2.o = M8;
            bh4Var2.n = M8;
            bh4Var2.m = cn.M(66.0f);
            if (this.P) {
                float f16 = i3;
                float j = j(f16, 0.66f, 360);
                f = 0.0f;
                rectF3.set(0.0f, 0.0f, f16, j);
                f2 = j;
            } else {
                f = 0.0f;
                rectF3.set(rectF7);
                f2 = 0.0f;
            }
            bh4Var.o = f;
            bh4Var.n = f;
            float M9 = f2 + cn.M(12.0f);
            rectF2.set(cn.M(14.0f), M9, cn.M(54.0f), cn.M(40.0f) + M9);
            bh4Var.h = 1.0f;
            bh4Var.f = cn.M(66.0f);
            bh4Var.g = cn.M(10.0f) + M9;
            this.b0 = k(this.M.d, textPaint, i3 - cn.M(80.0f), 40, 21);
            bh4Var.k = cn.M(66.0f);
            bh4Var.l = M9 + cn.M(22.0f);
            bh4Var.p = cn.M(14.0f) + ((int) o(cn.M(66.0f), i3 - cn.M(14.0f), bh4Var.l + this.b0.getHeight()));
            bh4Var.m = cn.M(14.0f);
            i(bh4Var2.p - cn.M(4.0f));
            this.g0 = ((r4 + (this.P ? r2 + cn.M(12.0f) : 0)) - this.e0) - cn.M(8.0f);
            this.h0 = ((i3 - cn.M(80.0f)) - this.e0) - cn.M(8.0f);
            bh4Var2.i = m(this.g0) + cn.M(66.0f) + cn.M(6.0f);
            bh4Var.i = m(this.h0) + cn.M(66.0f) + cn.M(6.0f);
            bh4Var2.j = bh4Var2.g;
            bh4Var.j = bh4Var.g;
        } else {
            i3 = size;
            int M10 = i3 - cn.M(this.P ? 112.0f : 25.0f);
            this.a0 = k(this.M.d, textPaint2, M10, 3, 19);
            bh4Var2.p = Math.max(cn.M((Math.max(1, r4.getLineCount()) * 19) + 42), this.P ? cn.M(94.0f) : 0);
            RectF rectF8 = bh4Var2.b;
            bh4Var2.a.set(cn.M(14.0f), cn.M(10.0f), cn.M(30.0f), cn.M(26.0f));
            bh4Var2.h = 0.8666667f;
            bh4Var2.f = cn.M(36.0f);
            bh4Var2.g = cn.M(18.0f);
            bh4Var2.k = cn.M(14.0f);
            bh4Var2.l = cn.M(31.0f);
            rectF8.set(i3 - cn.M(83.0f), cn.M(10.0f), i3 - cn.M(11.0f), cn.M(82.0f));
            float M11 = cn.M(8.0f);
            bh4Var2.o = M11;
            bh4Var2.n = M11;
            bh4Var2.m = cn.M(14.0f);
            int M12 = i3 - cn.M(74.0f);
            this.b0 = k(this.M.d, textPaint, M12, 40, 21);
            rectF2.set(cn.M(14.0f), cn.M(12.0f), cn.M(50.0f), cn.M(48.0f));
            bh4Var.h = 1.0f;
            bh4Var.f = cn.M(60.0f);
            bh4Var.g = cn.M(22.0f);
            bh4Var.k = cn.M(60.0f);
            float M13 = cn.M(36.0f);
            bh4Var.l = M13;
            float height = M13 + this.b0.getHeight();
            if (this.P) {
                rectF3.set(cn.M(60.0f), cn.M(10.0f) + height, cn.M(60.0f) + M12, height + cn.M(10.0f) + j(M12, 1.25f, 420));
                height = rectF3.bottom;
            } else {
                rectF3.set(rectF8);
            }
            float M14 = cn.M(10.0f);
            bh4Var.o = M14;
            bh4Var.n = M14;
            bh4Var.p = cn.M(14.0f) + ((int) o(cn.M(60.0f), cn.M(60.0f) + M12, height));
            bh4Var.m = cn.M(60.0f);
            i(bh4Var2.p - cn.M(4.0f));
            float M15 = M10 - cn.M(28.0f);
            float f17 = this.e0;
            this.g0 = (M15 - f17) / bh4Var2.h;
            this.h0 = (M12 - f17) - cn.M(8.0f);
            bh4Var2.i = (m(this.g0) * bh4Var2.h) + bh4Var2.f + cn.M(6.0f);
            bh4Var.i = m(this.h0) + bh4Var.f + cn.M(8.0f);
            bh4Var2.j = bh4Var2.g;
            bh4Var.j = bh4Var.g;
        }
        setMeasuredDimension(i3, Math.round((1.0f - this.j0) * cn.Y1(this.T, bh4Var2.p, bh4Var.p)));
    }

    public final void p() {
        ch4 ch4Var = this.L;
        if (ch4Var != null) {
            setProgress(((j08) ch4Var).F3.Y.a);
        }
    }

    public void setCollapse(float f) {
        if (this.j0 == f) {
            return;
        }
        this.j0 = f;
        requestLayout();
    }

    public void setHost(ch4 ch4Var) {
        this.L = ch4Var;
    }

    public void setProgress(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (this.T == max) {
            return;
        }
        this.T = max;
        requestLayout();
        invalidate();
    }

    @Override // c76
    public void setScrimHidden(boolean z) {
        if (this.S != z) {
            this.S = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
