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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pc4 extends View implements u06 {
    public final RectF E;
    public final Paint F;
    private final Path G;
    public final Drawable H;
    public nc4 I;
    public qt7 J;
    public oc4 K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public float Q;
    public Bitmap R;
    public final mc4 S;
    public final mc4 T;
    public StaticLayout U;
    public StaticLayout V;
    public CharSequence W;
    public final cyb a;
    public CharSequence[] a0;
    public final ImageReceiver b;
    public float b0;
    public final ImageReceiver c;
    public float c0;
    public final TextPaint d;
    public float d0;
    public final TextPaint e;
    public float e0;
    public final TextPaint f;
    public float f0;
    public float g0;
    public final TextPaint h;
    public final RectF h0;
    public final TextPaint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Paint w;
    public final Paint x;
    public final RectF y;

    public pc4(Context context, cyb cybVar) {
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
        this.E = new RectF();
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.G = new Path();
        this.K = new oc4();
        this.L = 1.5f;
        this.S = new mc4();
        this.T = new mc4();
        this.W = "";
        this.a0 = new CharSequence[0];
        this.f0 = -1.0f;
        this.h0 = new RectF();
        this.a = cybVar;
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(15.0f));
        textPaint2.setTextSize(bm.M(12.0f));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint4.setTextSize(bm.M(16.0f));
        textPaint5.setTypeface(bm.o());
        textPaint5.setTextSize(bm.M(15.0f));
        textPaint6.setTypeface(bm.o());
        textPaint6.setTextSize(bm.M(14.0f));
        textPaint7.setTextSize(bm.M(14.0f));
        this.H = context.getDrawable(R.drawable.mini_external_link).mutate();
        uv7.i(this);
    }

    public static float b(TextPaint textPaint, float f) {
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        return zu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, f);
    }

    public static StaticLayout k(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3) {
        int max = Math.max(1, i);
        return nab.c(ry3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0), textPaint, max, Layout.Alignment.ALIGN_NORMAL, Math.max(0.0f, bm.M(i3) - textPaint.getFontSpacing()), TextUtils.TruncateAt.END, max, i2, true);
    }

    public static void l(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(bm.U1(rectF2.left, rectF3.left, f), bm.U1(rectF2.top, rectF3.top, f), bm.U1(rectF2.right, rectF3.right, f), bm.U1(rectF2.bottom, rectF3.bottom, f));
    }

    public static float n(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public final boolean a() {
        if (!this.M) {
            return false;
        }
        byte b = this.K.b;
        return b == 1 || b == 2 || b == 3;
    }

    public final void c(RectF rectF, float f) {
        boolean a = a();
        mc4 mc4Var = this.T;
        mc4 mc4Var2 = this.S;
        if (!a) {
            l(f, rectF, mc4Var2.d, mc4Var.d);
            return;
        }
        RectF rectF2 = mc4Var2.b;
        RectF rectF3 = mc4Var.b;
        RectF rectF4 = this.E;
        l(f, rectF4, rectF2, rectF3);
        byte b = this.K.b;
        if (b == 2) {
            rectF.set(rectF4.left, rectF4.bottom - bm.M(48.0f), rectF4.right, rectF4.bottom);
        } else if (b != 3) {
            rectF.set(rectF4.left + bm.M(10.0f), rectF4.bottom - bm.M(50.0f), rectF4.right - bm.M(10.0f), rectF4.bottom - bm.M(10.0f));
        } else {
            rectF.set((rectF4.right - bm.M(10.0f)) - (this.c0 + bm.M(32.0f)), rectF4.bottom - bm.M(46.0f), rectF4.right - bm.M(10.0f), rectF4.bottom - bm.M(10.0f));
        }
    }

    @Override // u06
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // u06
    public final void e(Canvas canvas, float f) {
        this.O = true;
        draw(canvas);
        this.O = false;
    }

    public final void f(float f, float f2, float f3, int i, Canvas canvas) {
        TextPaint textPaint = this.n;
        textPaint.setColor(i);
        int i2 = (int) (f3 * 255.0f);
        textPaint.setAlpha(i2);
        canvas.drawText(this.J.e, f, b(textPaint, f2), textPaint);
        float measureText = textPaint.measureText(this.J.e) + f + bm.M(4.0f);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        Drawable drawable = this.H;
        drawable.setColorFilter(porterDuffColorFilter);
        drawable.setAlpha(i2);
        int i3 = (int) measureText;
        drawable.setBounds(i3, (int) (f2 - bm.M(8.0f)), bm.M(16.0f) + i3, (int) (f2 + bm.M(8.0f)));
        float f4 = bm.p * 0.05f;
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
        this.G.rewind();
        this.G.addRoundRect(rectF, height, height, Path.Direction.CW);
        canvas.clipPath(this.G);
        Paint paint = this.x;
        paint.setAlpha((int) (255.0f * f));
        canvas.drawBitmap(this.R, (Rect) null, this.E, paint);
        Paint paint2 = this.w;
        paint2.setColor(0);
        paint2.setAlpha((int) (64.0f * f));
        canvas.drawRect(rectF, paint2);
        canvas.restore();
        float max = Math.max(1, bm.M(0.66f));
        Paint paint3 = this.F;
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

    public qt7 getAd() {
        return this.J;
    }

    public int getMorphHeight() {
        return Math.round((1.0f - this.g0) * bm.X1(this.Q, this.S.p, this.T.p));
    }

    public float getProgress() {
        return this.Q;
    }

    public oc4 getStyle() {
        return this.K;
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
            mc4 mc4Var = this.T;
            RectF[] rectFArr = mc4Var.e;
            int length = rectFArr.length;
            mc4 mc4Var2 = this.S;
            if (i >= length) {
                RectF rectF = mc4Var2.d;
                RectF rectF2 = mc4Var.d;
                rectF.set(rectF2.left, f, rectF2.right, f);
                return;
            } else {
                RectF rectF3 = mc4Var2.e[i];
                RectF rectF4 = rectFArr[i];
                rectF3.set(rectF4.left, f, rectF4.right, f);
                i++;
            }
        }
    }

    public final float j(float f, float f2, int i) {
        return Math.min(f / this.L, Math.min(f * f2, bm.M(i)));
    }

    public final float m(float f) {
        String str = this.J.c;
        float max = Math.max(0.0f, f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint = this.d;
        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, max, truncateAt);
        return textPaint.measureText(ellipsize, 0, ellipsize.length());
    }

    public final float o(float f, float f2, float f3) {
        float u;
        float f4;
        mc4 mc4Var = this.T;
        RectF[] rectFArr = mc4Var.e;
        RectF rectF = mc4Var.d;
        int length = rectFArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i / 2;
            float M = ((f2 - f) - bm.M(8.0f)) / 2.0f;
            if (i == length + (-1) && i % 2 == 0) {
                u = f;
                f4 = f2;
            } else {
                u = ss9.u(M, bm.M(8.0f), i % 2, f);
                f4 = M + u;
            }
            float M2 = bm.M(10.0f) + f3 + (bm.M(48.0f) * i2);
            mc4Var.e[i].set(u, M2, f4, bm.M(40.0f) + M2);
            i++;
        }
        if (length > 0) {
            f3 = mc4Var.e[length - 1].bottom;
        }
        if (a()) {
            return f3;
        }
        if (this.K.b == 4) {
            return f3;
        }
        rectF.set(f, bm.M(10.0f) + f3, f2, f3 + bm.M(50.0f));
        return rectF.bottom;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
        this.c.I();
        p();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
        this.c.K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0423 A[LOOP:0: B:44:0x0420->B:46:0x0423, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x05bf A[ADDED_TO_REGION] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        Paint paint;
        mc4 mc4Var;
        cyb cybVar;
        boolean z;
        mc4 mc4Var2;
        RectF rectF;
        pc4 pc4Var;
        float max;
        float f;
        Canvas canvas2;
        int i2;
        float U1;
        float U12;
        float n;
        cyb cybVar2;
        float n2;
        pc4 pc4Var2;
        float f2;
        int i3;
        float f3;
        float f4;
        int indexOf;
        Bitmap bitmap;
        Canvas canvas3 = canvas;
        if (this.J == null) {
            return;
        }
        float f5 = this.Q;
        int i4 = gyb.h6;
        cyb cybVar3 = this.a;
        int u0 = gyb.u0(i4, cybVar3);
        int u02 = gyb.u0(gyb.X5, cybVar3);
        int u03 = gyb.u0(gyb.A6, cybVar3);
        boolean z2 = this.K.a == 2;
        Paint paint2 = this.w;
        mc4 mc4Var3 = this.T;
        mc4 mc4Var4 = this.S;
        RectF rectF2 = this.y;
        if (z2) {
            i = 0;
            l(f5, rectF2, mc4Var4.c, mc4Var3.c);
            paint2.setColor(hp2.f(gyb.I.o() ? 0.1f : 0.06f, u02, u0));
            canvas3.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), paint2);
            this.G.rewind();
            this.G.addRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), Path.Direction.CW);
            canvas3.save();
            canvas3.clipPath(this.G);
        } else {
            i = 0;
        }
        if (this.M) {
            RectF rectF3 = mc4Var4.b;
            RectF rectF4 = mc4Var3.b;
            RectF rectF5 = this.E;
            l(f5, rectF5, rectF3, rectF4);
            int round = Math.round(bm.U1(mc4Var4.n, mc4Var3.n, f5));
            int round2 = Math.round(bm.U1(mc4Var4.o, mc4Var3.o, f5));
            ImageReceiver imageReceiver = this.c;
            imageReceiver.r0(round, round, round2, round2);
            z = z2;
            imageReceiver.i0(rectF5.left, rectF5.top, rectF5.width(), rectF5.height());
            imageReceiver.h(canvas3, null);
            if (a()) {
                float n3 = n(f5, 0.45f, 1.0f);
                if (this.R != null || imageReceiver.n() == null) {
                    f2 = n3;
                } else {
                    Bitmap n4 = imageReceiver.n();
                    if (n4 == null || n4.isRecycled()) {
                        f2 = n3;
                        bitmap = null;
                    } else {
                        int max2 = Math.max(1, n4.getWidth() / 12);
                        int max3 = Math.max(1, n4.getHeight() / 12);
                        f2 = n3;
                        bitmap = Bitmap.createScaledBitmap(n4, max2, max3, true).copy(Bitmap.Config.ARGB_8888, true);
                        Utilities.stackBlurBitmap(bitmap, Math.max(3, Math.min(max2, max3) / 10));
                    }
                    this.R = bitmap;
                }
                if (f2 > 0.0f && this.R != null) {
                    c(rectF2, f5);
                    byte b = this.K.b;
                    String str = "";
                    TextPaint textPaint = this.s;
                    if (b == 2) {
                        canvas3.save();
                        this.G.rewind();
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
                        this.G.addRoundRect(rectF5, fArr, Path.Direction.CW);
                        canvas3.clipPath(this.G);
                        canvas3.clipRect(rectF2);
                        Paint paint3 = this.x;
                        paint3.setAlpha((int) (f2 * 255.0f));
                        canvas3.drawBitmap(this.R, (Rect) null, rectF5, paint3);
                        paint2.setColor(i);
                        paint2.setAlpha((int) (85.0f * f2));
                        canvas3.drawRect(rectF2, paint2);
                        canvas3.restore();
                        textPaint.setTextSize(bm.M(14.0f));
                        textPaint.setColor(-1);
                        textPaint.setAlpha((int) (204.0f * f2));
                        String str2 = this.J.f;
                        if (str2 != null && (indexOf = (str = str2.replaceFirst("^https?://", "")).indexOf(47)) > 0) {
                            str = str.substring(0, indexOf);
                        }
                        CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, (rectF2.width() - this.c0) - bm.M(42.0f), TextUtils.TruncateAt.END);
                        canvas3.drawText(ellipsize, 0, ellipsize.length(), rectF2.left + bm.M(14.0f), b(textPaint, rectF2.centerY()), textPaint);
                        canvas3 = canvas;
                        f((rectF2.right - bm.M(14.0f)) - this.c0, rectF2.centerY(), f2, -1, canvas3);
                        pc4Var = this;
                        cybVar = cybVar3;
                        rectF = rectF2;
                        paint = paint2;
                        mc4Var = mc4Var3;
                        mc4Var2 = mc4Var4;
                    } else {
                        pc4Var = this;
                        float f8 = f2;
                        if (b == 3) {
                            textPaint.setTextSize(bm.M(13.0f));
                            float M = ((rectF2.left - bm.M(8.0f)) - (rectF5.left + bm.M(10.0f))) - bm.M(24.0f);
                            String str3 = pc4Var.J.f;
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
                                float measureText = textPaint.measureText(ellipsize2, i3, ellipsize2.length()) + bm.M(24.0f);
                                float M2 = rectF5.left + bm.M(10.0f);
                                float f9 = rectF2.top;
                                float M3 = rectF5.left + bm.M(10.0f) + measureText;
                                float f10 = rectF2.bottom;
                                RectF rectF6 = pc4Var.h0;
                                rectF6.set(M2, f9, M3, f10);
                                pc4Var.g(canvas3, rectF6, f8);
                                textPaint.setColor(-1);
                                textPaint.setAlpha((int) (217.0f * f8));
                                int length = ellipsize2.length();
                                float M4 = rectF6.left + bm.M(12.0f);
                                float b2 = b(textPaint, rectF6.centerY());
                                f4 = f8;
                                cybVar = cybVar3;
                                paint = paint2;
                                mc4Var2 = mc4Var4;
                                rectF = rectF2;
                                mc4Var = mc4Var3;
                                canvas.drawText(ellipsize2, 0, length, M4, b2, textPaint);
                                canvas3 = canvas;
                            } else {
                                f4 = f8;
                                paint = paint2;
                                cybVar = cybVar3;
                                mc4Var = mc4Var3;
                                mc4Var2 = mc4Var4;
                                rectF = rectF2;
                            }
                            pc4Var.g(canvas3, rectF, f4);
                            pc4Var.f(bm.M(16.0f) + rectF.left, rectF.centerY(), f4, -1, canvas3);
                        } else {
                            paint = paint2;
                            cybVar = cybVar3;
                            mc4Var = mc4Var3;
                            mc4Var2 = mc4Var4;
                            rectF = rectF2;
                            pc4Var.g(canvas3, rectF, f8);
                            pc4Var.f(rectF.centerX() - (pc4Var.c0 / 2.0f), rectF.centerY(), f8, -1, canvas3);
                        }
                    }
                    if (z) {
                        canvas3.restore();
                    }
                    l(f5, rectF, mc4Var2.a, mc4Var.a);
                    int width = (int) (rectF.width() / 2.0f);
                    ImageReceiver imageReceiver2 = pc4Var.b;
                    imageReceiver2.q0(width);
                    imageReceiver2.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
                    imageReceiver2.h(canvas3, null);
                    max = Math.max(0.0f, bm.U1(pc4Var.d0, pc4Var.e0, f5));
                    f = pc4Var.f0;
                    TextPaint textPaint2 = pc4Var.d;
                    if (max != f) {
                        pc4Var.f0 = max;
                        pc4Var.W = TextUtils.ellipsize(pc4Var.J.c, textPaint2, max, TextUtils.TruncateAt.END);
                    }
                    float U13 = bm.U1(mc4Var2.h, mc4Var.h, f5);
                    textPaint2.setColor(u03);
                    canvas3.save();
                    canvas3.translate(bm.U1(mc4Var2.f, mc4Var.f, f5), bm.U1(mc4Var2.g, mc4Var.g, f5));
                    canvas3.scale(U13, U13);
                    CharSequence charSequence = pc4Var.W;
                    canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, b(textPaint2, 0.0f), textPaint2);
                    canvas2 = canvas;
                    canvas2.restore();
                    float U14 = bm.U1(mc4Var2.i, mc4Var.i, f5);
                    float U15 = bm.U1(mc4Var2.j, mc4Var.j, f5);
                    rectF.set(U14, U15 - bm.M(9.0f), pc4Var.b0 + U14, bm.M(9.0f) + U15);
                    paint.setColor(hp2.o(u0, 34));
                    canvas2.drawRoundRect(rectF, bm.M(9.0f), bm.M(9.0f), paint);
                    TextPaint textPaint3 = pc4Var.e;
                    textPaint3.setColor(u0);
                    canvas2.drawText(pc4Var.K.c, bm.M(7.0f) + U14, b(textPaint3, U15), textPaint3);
                    pc4Var.K.getClass();
                    paint.setColor(u0);
                    float M5 = (U14 + pc4Var.b0) - bm.M(8.5f);
                    float M6 = bm.M(1.1f);
                    for (i2 = -1; i2 <= 1; i2++) {
                        canvas2.drawCircle(M5, (bm.M(3.4f) * i2) + U15, M6, paint);
                    }
                    U1 = bm.U1(mc4Var2.k, mc4Var.k, f5);
                    U12 = bm.U1(mc4Var2.l, mc4Var.l, f5);
                    float n5 = n(f5, 0.0f, 0.6f);
                    n = n(f5, 0.3f, 1.0f);
                    if (pc4Var.U != null || n5 >= 1.0f) {
                        cybVar2 = cybVar;
                    } else {
                        cybVar2 = cybVar;
                        int u04 = gyb.u0(gyb.a9, cybVar2);
                        TextPaint textPaint4 = pc4Var.f;
                        textPaint4.setColor(u04);
                        textPaint4.setAlpha((int) ((1.0f - n5) * 255.0f));
                        float U16 = bm.U1(1.0f, 1.0666667f, f5);
                        canvas2.save();
                        canvas2.translate(U1, U12);
                        canvas2.scale(U16, U16);
                        pc4Var.U.draw(canvas2);
                        canvas2.restore();
                    }
                    if (pc4Var.V != null && n > 0.0f) {
                        TextPaint textPaint5 = pc4Var.h;
                        textPaint5.setColor(u03);
                        textPaint5.setAlpha((int) (n * 255.0f));
                        float U17 = bm.U1(0.875f, 1.0f, f5);
                        int round3 = Math.round(bm.X1(f5, pc4Var.U == null ? r3.getHeight() : 0, pc4Var.V.getHeight()) / U17);
                        canvas2.save();
                        canvas2.translate(U1, U12);
                        canvas2.scale(U17, U17);
                        canvas2.clipRect(0, 0, pc4Var.V.getWidth(), round3);
                        pc4Var.V.draw(canvas2);
                        canvas2.restore();
                    }
                    n2 = n(f5, 0.35f, 1.0f);
                    if (n2 > 0.0f) {
                        int i5 = 0;
                        while (true) {
                            RectF[] rectFArr = mc4Var.e;
                            if (i5 >= rectFArr.length) {
                                break;
                            }
                            l(f5, rectF, mc4Var2.e[i5], rectFArr[i5]);
                            pc4Var.h(canvas2, rectF, hp2.o(u0, z ? 38 : 26), n2);
                            if (rectF.height() > bm.M(20.0f)) {
                                TextPaint textPaint6 = pc4Var.r;
                                textPaint6.setColor(u0);
                                textPaint6.setAlpha((int) (n2 * 255.0f));
                                CharSequence ellipsize3 = TextUtils.ellipsize(pc4Var.a0[i5], textPaint6, rectF.width() - bm.M(16.0f), TextUtils.TruncateAt.END);
                                Canvas canvas4 = canvas2;
                                canvas4.drawText(ellipsize3, 0, ellipsize3.length(), rectF.centerX() - (textPaint6.measureText(ellipsize3, 0, ellipsize3.length()) / 2.0f), b(textPaint6, rectF.centerY()), textPaint6);
                                canvas2 = canvas4;
                            }
                            i5++;
                        }
                        if (!pc4Var.a() && pc4Var.K.b != 4) {
                            pc4Var.c(rectF, f5);
                            boolean z3 = pc4Var.K.a == 3;
                            pc4Var.h(canvas2, rectF, z3 ? gyb.u0(gyb.xi, cybVar2) : hp2.o(u0, z ? 38 : 26), n2);
                            if (rectF.height() > bm.M(20.0f)) {
                                float centerX = rectF.centerX() - (pc4Var.c0 / 2.0f);
                                float centerY = rectF.centerY();
                                if (z3) {
                                    u0 = gyb.u0(gyb.Bi, cybVar2);
                                }
                                pc4Var2 = pc4Var;
                                pc4Var2.f(centerX, centerY, n2, u0, canvas2);
                                if (!pc4Var2.N || z || pc4Var2.O) {
                                    return;
                                }
                                canvas.drawLine(bm.U1(mc4Var2.m, mc4Var.m, f5), pc4Var2.getHeight() - 1, pc4Var2.getWidth(), pc4Var2.getHeight() - 1, gyb.h0);
                                return;
                            }
                        }
                    }
                    pc4Var2 = pc4Var;
                    if (pc4Var2.N) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            paint = paint2;
            cybVar = cybVar3;
            mc4Var = mc4Var3;
            mc4Var2 = mc4Var4;
        } else {
            paint = paint2;
            mc4Var = mc4Var3;
            cybVar = cybVar3;
            z = z2;
            mc4Var2 = mc4Var4;
        }
        rectF = rectF2;
        pc4Var = this;
        if (z) {
        }
        l(f5, rectF, mc4Var2.a, mc4Var.a);
        int width2 = (int) (rectF.width() / 2.0f);
        ImageReceiver imageReceiver22 = pc4Var.b;
        imageReceiver22.q0(width2);
        imageReceiver22.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
        imageReceiver22.h(canvas3, null);
        max = Math.max(0.0f, bm.U1(pc4Var.d0, pc4Var.e0, f5));
        f = pc4Var.f0;
        TextPaint textPaint22 = pc4Var.d;
        if (max != f) {
        }
        float U132 = bm.U1(mc4Var2.h, mc4Var.h, f5);
        textPaint22.setColor(u03);
        canvas3.save();
        canvas3.translate(bm.U1(mc4Var2.f, mc4Var.f, f5), bm.U1(mc4Var2.g, mc4Var.g, f5));
        canvas3.scale(U132, U132);
        CharSequence charSequence2 = pc4Var.W;
        canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, b(textPaint22, 0.0f), textPaint22);
        canvas2 = canvas;
        canvas2.restore();
        float U142 = bm.U1(mc4Var2.i, mc4Var.i, f5);
        float U152 = bm.U1(mc4Var2.j, mc4Var.j, f5);
        rectF.set(U142, U152 - bm.M(9.0f), pc4Var.b0 + U142, bm.M(9.0f) + U152);
        paint.setColor(hp2.o(u0, 34));
        canvas2.drawRoundRect(rectF, bm.M(9.0f), bm.M(9.0f), paint);
        TextPaint textPaint32 = pc4Var.e;
        textPaint32.setColor(u0);
        canvas2.drawText(pc4Var.K.c, bm.M(7.0f) + U142, b(textPaint32, U152), textPaint32);
        pc4Var.K.getClass();
        paint.setColor(u0);
        float M52 = (U142 + pc4Var.b0) - bm.M(8.5f);
        float M62 = bm.M(1.1f);
        while (i2 <= 1) {
        }
        U1 = bm.U1(mc4Var2.k, mc4Var.k, f5);
        U12 = bm.U1(mc4Var2.l, mc4Var.l, f5);
        float n52 = n(f5, 0.0f, 0.6f);
        n = n(f5, 0.3f, 1.0f);
        if (pc4Var.U != null) {
        }
        cybVar2 = cybVar;
        if (pc4Var.V != null) {
            TextPaint textPaint52 = pc4Var.h;
            textPaint52.setColor(u03);
            textPaint52.setAlpha((int) (n * 255.0f));
            float U172 = bm.U1(0.875f, 1.0f, f5);
            int round32 = Math.round(bm.X1(f5, pc4Var.U == null ? r3.getHeight() : 0, pc4Var.V.getHeight()) / U172);
            canvas2.save();
            canvas2.translate(U1, U12);
            canvas2.scale(U172, U172);
            canvas2.clipRect(0, 0, pc4Var.V.getWidth(), round32);
            pc4Var.V.draw(canvas2);
            canvas2.restore();
        }
        n2 = n(f5, 0.35f, 1.0f);
        if (n2 > 0.0f) {
        }
        pc4Var2 = pc4Var;
        if (pc4Var2.N) {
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
        if (this.J == null) {
            setMeasuredDimension(size, 0);
            return;
        }
        float measureText = this.e.measureText(this.K.c) + bm.M(14.0f);
        this.K.getClass();
        this.b0 = measureText + bm.M(10.0f);
        this.c0 = this.n.measureText(this.J.e) + bm.M(20.0f);
        this.f0 = -1.0f;
        int length = this.a0.length;
        mc4 mc4Var = this.T;
        RectF[] rectFArr = mc4Var.e;
        RectF rectF = mc4Var.c;
        RectF rectF2 = mc4Var.a;
        RectF rectF3 = mc4Var.b;
        int length2 = rectFArr.length;
        mc4 mc4Var2 = this.S;
        if (length2 != length) {
            mc4Var.e = new RectF[length];
            mc4Var2.e = new RectF[length];
            for (int i4 = 0; i4 < length; i4++) {
                mc4Var.e[i4] = new RectF();
                mc4Var2.e[i4] = new RectF();
            }
        }
        boolean z = this.K.a;
        TextPaint textPaint = this.h;
        TextPaint textPaint2 = this.f;
        if (z == 2) {
            int M = bm.M(12.0f);
            int M2 = bm.M(14.0f);
            int M3 = bm.M(6.0f);
            float f4 = size - (M << 1);
            int M4 = bm.M(56.0f);
            float f5 = M2;
            float f6 = f4 - f5;
            this.U = k(this.J.d, textPaint2, (int) (((f6 - bm.M(52.0f)) - f5) - (this.M ? bm.M(12.0f) + M4 : 0)), 2, 19);
            float max = Math.max(bm.M(40.0f), this.U.getHeight() + bm.M(22.0f));
            if (this.M) {
                max = Math.max(max, M4);
            }
            float f7 = M3 + M2;
            float f8 = max + f7 + f5;
            float f9 = M3;
            mc4Var2.p = (int) (f8 + f9);
            RectF rectF4 = mc4Var2.c;
            RectF rectF5 = mc4Var2.b;
            RectF rectF6 = mc4Var2.a;
            float f10 = M;
            int i5 = size - M;
            float f11 = i5;
            rectF4.set(f10, f9, f11, r1 - M3);
            float f12 = M + M2;
            rectF6.set(f12, f7, bm.M(40.0f) + r2, bm.M(40.0f) + r13);
            mc4Var2.h = 1.0f;
            mc4Var2.f = rectF6.right + bm.M(12.0f);
            mc4Var2.g = bm.M(10.0f) + r13;
            mc4Var2.k = mc4Var2.f;
            mc4Var2.l = bm.M(22.0f) + r13;
            int i6 = i5 - M2;
            float f13 = i6 - M4;
            float f14 = i6;
            rectF5.set(f13, f7, f14, r13 + M4);
            float M5 = bm.M(10.0f);
            mc4Var2.o = M5;
            mc4Var2.n = M5;
            if (this.M) {
                f3 = j(f4, 0.75f, uv7.W4) + f9;
                rectF3.set(f10, f9, f11, f3);
            } else {
                rectF3.set(rectF5);
                f3 = f9;
            }
            mc4Var.n = bm.M(16.0f);
            mc4Var.o = 0.0f;
            float f15 = f3 + f5;
            rectF2.set(f12, f15, bm.M(40.0f) + r2, bm.M(40.0f) + f15);
            mc4Var.h = 1.0f;
            mc4Var.f = rectF2.right + bm.M(12.0f);
            mc4Var.g = bm.M(20.0f) + f15;
            this.V = k(this.J.d, textPaint, (int) (f4 - (M2 << 1)), 40, 21);
            mc4Var.k = f12;
            float M6 = f15 + bm.M(52.0f);
            mc4Var.l = M6;
            rectF.set(f10, f9, f11, o(f12, f14, M6 + this.V.getHeight()) + f5);
            mc4Var.p = (int) (rectF.bottom + f9);
            i(rectF4.bottom - f5);
            mc4Var2.i = f14 - this.b0;
            if (this.M) {
                mc4Var2.i = (rectF5.left - bm.M(10.0f)) - this.b0;
            }
            mc4Var2.j = rectF6.top + bm.M(10.0f);
            this.d0 = (mc4Var2.i - bm.M(8.0f)) - mc4Var2.f;
            float M7 = (((f6 - bm.M(52.0f)) - f5) - this.b0) - bm.M(8.0f);
            this.e0 = M7;
            mc4Var.i = m(M7) + mc4Var.f + bm.M(8.0f);
            mc4Var.j = mc4Var.g;
            i3 = size;
        } else if (z == 3) {
            this.U = k(this.J.d, textPaint2, ((size - bm.M(66.0f)) - bm.M(14.0f)) - (this.M ? bm.M(12.0f) + bm.M(48.0f) : 0), 1, 19);
            mc4Var2.p = bm.M(64.0f);
            RectF rectF7 = mc4Var2.b;
            mc4Var2.a.set(bm.M(14.0f), bm.M(12.0f), bm.M(54.0f), bm.M(52.0f));
            mc4Var2.h = 1.0f;
            mc4Var2.f = bm.M(66.0f);
            mc4Var2.g = bm.M(22.0f);
            mc4Var2.k = bm.M(66.0f);
            mc4Var2.l = bm.M(33.0f);
            i3 = size;
            rectF7.set(g37.x(14.0f, i3, r2), bm.M(8.0f), i3 - bm.M(14.0f), bm.M(8.0f) + r2);
            float M8 = bm.M(8.0f);
            mc4Var2.o = M8;
            mc4Var2.n = M8;
            mc4Var2.m = bm.M(66.0f);
            if (this.M) {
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
            mc4Var.o = f;
            mc4Var.n = f;
            float M9 = f2 + bm.M(12.0f);
            rectF2.set(bm.M(14.0f), M9, bm.M(54.0f), bm.M(40.0f) + M9);
            mc4Var.h = 1.0f;
            mc4Var.f = bm.M(66.0f);
            mc4Var.g = bm.M(10.0f) + M9;
            this.V = k(this.J.d, textPaint, i3 - bm.M(80.0f), 40, 21);
            mc4Var.k = bm.M(66.0f);
            mc4Var.l = M9 + bm.M(22.0f);
            mc4Var.p = bm.M(14.0f) + ((int) o(bm.M(66.0f), i3 - bm.M(14.0f), mc4Var.l + this.V.getHeight()));
            mc4Var.m = bm.M(14.0f);
            i(mc4Var2.p - bm.M(4.0f));
            this.d0 = ((r4 + (this.M ? r2 + bm.M(12.0f) : 0)) - this.b0) - bm.M(8.0f);
            this.e0 = ((i3 - bm.M(80.0f)) - this.b0) - bm.M(8.0f);
            mc4Var2.i = m(this.d0) + bm.M(66.0f) + bm.M(6.0f);
            mc4Var.i = m(this.e0) + bm.M(66.0f) + bm.M(6.0f);
            mc4Var2.j = mc4Var2.g;
            mc4Var.j = mc4Var.g;
        } else {
            i3 = size;
            int M10 = i3 - bm.M(this.M ? 112.0f : 25.0f);
            this.U = k(this.J.d, textPaint2, M10, 3, 19);
            mc4Var2.p = Math.max(bm.M((Math.max(1, r4.getLineCount()) * 19) + 42), this.M ? bm.M(94.0f) : 0);
            RectF rectF8 = mc4Var2.b;
            mc4Var2.a.set(bm.M(14.0f), bm.M(10.0f), bm.M(30.0f), bm.M(26.0f));
            mc4Var2.h = 0.8666667f;
            mc4Var2.f = bm.M(36.0f);
            mc4Var2.g = bm.M(18.0f);
            mc4Var2.k = bm.M(14.0f);
            mc4Var2.l = bm.M(31.0f);
            rectF8.set(i3 - bm.M(83.0f), bm.M(10.0f), i3 - bm.M(11.0f), bm.M(82.0f));
            float M11 = bm.M(8.0f);
            mc4Var2.o = M11;
            mc4Var2.n = M11;
            mc4Var2.m = bm.M(14.0f);
            int M12 = i3 - bm.M(74.0f);
            this.V = k(this.J.d, textPaint, M12, 40, 21);
            rectF2.set(bm.M(14.0f), bm.M(12.0f), bm.M(50.0f), bm.M(48.0f));
            mc4Var.h = 1.0f;
            mc4Var.f = bm.M(60.0f);
            mc4Var.g = bm.M(22.0f);
            mc4Var.k = bm.M(60.0f);
            float M13 = bm.M(36.0f);
            mc4Var.l = M13;
            float height = M13 + this.V.getHeight();
            if (this.M) {
                rectF3.set(bm.M(60.0f), bm.M(10.0f) + height, bm.M(60.0f) + M12, height + bm.M(10.0f) + j(M12, 1.25f, 420));
                height = rectF3.bottom;
            } else {
                rectF3.set(rectF8);
            }
            float M14 = bm.M(10.0f);
            mc4Var.o = M14;
            mc4Var.n = M14;
            mc4Var.p = bm.M(14.0f) + ((int) o(bm.M(60.0f), bm.M(60.0f) + M12, height));
            mc4Var.m = bm.M(60.0f);
            i(mc4Var2.p - bm.M(4.0f));
            float M15 = M10 - bm.M(28.0f);
            float f17 = this.b0;
            this.d0 = (M15 - f17) / mc4Var2.h;
            this.e0 = (M12 - f17) - bm.M(8.0f);
            mc4Var2.i = (m(this.d0) * mc4Var2.h) + mc4Var2.f + bm.M(6.0f);
            mc4Var.i = m(this.e0) + mc4Var.f + bm.M(8.0f);
            mc4Var2.j = mc4Var2.g;
            mc4Var.j = mc4Var.g;
        }
        setMeasuredDimension(i3, Math.round((1.0f - this.g0) * bm.X1(this.Q, mc4Var2.p, mc4Var.p)));
    }

    public final void p() {
        nc4 nc4Var = this.I;
        if (nc4Var != null) {
            setProgress(((kt7) nc4Var).F3.V.a);
        }
    }

    public void setCollapse(float f) {
        if (this.g0 == f) {
            return;
        }
        this.g0 = f;
        requestLayout();
    }

    public void setHost(nc4 nc4Var) {
        this.I = nc4Var;
    }

    public void setProgress(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (this.Q == max) {
            return;
        }
        this.Q = max;
        requestLayout();
        invalidate();
    }

    @Override // u06
    public void setScrimHidden(boolean z) {
        if (this.P != z) {
            this.P = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
