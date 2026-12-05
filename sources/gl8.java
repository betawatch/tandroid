// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class gl8 {
    public static Paint B;
    public static final RectF C = new RectF();
    public int A;
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final TextPaint d;
    public final TextPaint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    private final Path j;
    public final Matrix k;
    public final RectF l;
    public final RectF m;
    public final Rect n;
    public final ArrayList o;
    public final ArrayList p;
    public final RectF q;
    public final RectF r;
    public final RectF s;
    public fl8 t;
    public boolean u;
    public float v;
    public float w;
    public dl8 x;
    public BitmapShader y;
    public int z;

    public gl8() {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.b = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.c = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.d = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.e = textPaint5;
        this.f = new Paint(3);
        Paint paint = new Paint();
        this.g = paint;
        this.h = new Paint(1);
        Paint paint2 = new Paint(1);
        this.i = paint2;
        this.j = new Path();
        this.k = new Matrix();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Rect();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        textPaint.setTextSize(pl.M(10.5f));
        textPaint.setTypeface(pl.o());
        textPaint2.setTextSize(pl.M(15.0f));
        textPaint3.setTextSize(pl.M(22.0f));
        textPaint4.setTextSize(pl.M(16.0f));
        textPaint4.setTypeface(pl.o());
        textPaint5.setTextSize(pl.M(12.0f));
        textPaint5.setColor(-16777216);
        paint.setFilterBitmap(false);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pl.M(2.0f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
    }

    public static void c(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        RectF rectF = C;
        rectF.set(f, f2, f3 + f, f4 + f2);
        canvas.drawRoundRect(rectF, f5, f5, B);
    }

    public final void a(Bitmap bitmap, float f, float f2, float f3, float f4) {
        el8 el8Var = new el8();
        el8Var.a = bitmap;
        el8Var.b.set(f, f2, f3 + f, f4 + f2);
        this.p.add(el8Var);
    }

    public final fl8 b(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, Layout.Alignment alignment, boolean z) {
        if (TextUtils.isEmpty(charSequence) || i <= 0) {
            return null;
        }
        CharSequence ellipsize = TextUtils.ellipsize(charSequence.toString().replace('\n', ' '), textPaint, i, TextUtils.TruncateAt.END);
        int min = z ? Math.min(i, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length()))) : i;
        fl8 fl8Var = new fl8();
        fl8Var.a = new StaticLayout(ellipsize, textPaint, Math.max(1, min), alignment, 1.0f, 0.0f, false);
        fl8Var.b = f;
        fl8Var.c = f2;
        this.o.add(fl8Var);
        return fl8Var;
    }

    public final void d(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        if (this.x == null) {
            return;
        }
        int i = (int) (255.0f * f3);
        canvas.save();
        canvas.translate(f, f2);
        float f4 = rectF.left - f;
        float f5 = rectF.top - f2;
        float f6 = rectF.right - f;
        float f7 = rectF.bottom - f2;
        RectF rectF2 = this.l;
        rectF2.set(f4, f5, f6, f7);
        int i2 = this.x.b;
        Paint paint = this.h;
        paint.setColor(i2);
        paint.setAlpha(i);
        canvas.drawRect(rectF2, paint);
        BitmapShader bitmapShader = this.y;
        Paint paint2 = this.f;
        if (bitmapShader != null) {
            Bitmap bitmap = this.x.n;
            float max = Math.max(rectF2.width() / bitmap.getWidth(), rectF2.height() / bitmap.getHeight());
            Matrix matrix = this.k;
            matrix.setScale(max, max);
            matrix.postTranslate(((rectF2.width() - (bitmap.getWidth() * max)) / 2.0f) + rectF2.left, ((rectF2.height() - (bitmap.getHeight() * max)) / 2.0f) + rectF2.top);
            this.y.setLocalMatrix(matrix);
            paint2.setShader(this.y);
            paint2.setAlpha(i);
            canvas.drawRect(rectF2, paint2);
            paint2.setShader(null);
        }
        RectF rectF3 = this.s;
        int i3 = 0;
        if (!rectF3.isEmpty()) {
            float f8 = rectF2.left;
            float f9 = rectF3.top;
            float f10 = rectF2.right;
            float f11 = rectF3.bottom;
            RectF rectF4 = this.m;
            rectF4.set(f8, f9, f10, f11);
            int width = this.x.l.getWidth();
            int height = this.x.l.getHeight();
            Rect rect = this.n;
            rect.set(0, 0, width, height);
            int min = (int) Math.min(rect.height(), rect.width() * (rectF4.height() / rectF4.width()));
            int height2 = (rect.height() - min) / 2;
            rect.top = height2;
            rect.bottom = height2 + min;
            paint2.setAlpha(i);
            canvas.drawBitmap(this.x.l, rect, rectF4, paint2);
        }
        paint2.setAlpha(i);
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.p;
            if (i4 >= arrayList.size()) {
                break;
            }
            el8 el8Var = (el8) arrayList.get(i4);
            canvas.drawBitmap(el8Var.a, (Rect) null, el8Var.b, paint2);
            i4++;
        }
        int i5 = this.x.d;
        TextPaint textPaint = this.a;
        textPaint.setColor(i5);
        int i6 = this.x.c;
        TextPaint textPaint2 = this.b;
        textPaint2.setColor(i6);
        int i7 = this.x.c;
        TextPaint textPaint3 = this.c;
        textPaint3.setColor(i7);
        int i8 = this.x.c;
        TextPaint textPaint4 = this.d;
        textPaint4.setColor(i8);
        textPaint.setAlpha((int) (textPaint.getAlpha() * f3));
        textPaint2.setAlpha(i);
        textPaint3.setAlpha(i);
        textPaint4.setAlpha(i);
        while (true) {
            ArrayList arrayList2 = this.o;
            if (i3 >= arrayList2.size()) {
                break;
            }
            fl8 fl8Var = (fl8) arrayList2.get(i3);
            canvas.save();
            canvas.translate(fl8Var.b, fl8Var.c);
            fl8Var.a.draw(canvas);
            canvas.restore();
            i3++;
        }
        if (this.u) {
            int i9 = this.x.c;
            Paint paint3 = this.i;
            paint3.setColor(i9);
            paint3.setAlpha(i);
            float M = pl.M(12.0f);
            this.j.rewind();
            this.j.moveTo(this.v - M, this.w);
            this.j.lineTo(this.v + M, this.w);
            this.j.moveTo((this.v + M) - pl.M(6.0f), this.w - pl.M(6.0f));
            this.j.lineTo(this.v + M, this.w);
            this.j.lineTo((this.v + M) - pl.M(6.0f), this.w + pl.M(6.0f));
            canvas.drawPath(this.j, paint3);
        }
        RectF rectF5 = this.q;
        if (!rectF5.isEmpty()) {
            paint.setColor(-1);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF5, pl.M(6.0f), pl.M(6.0f), paint);
            Paint paint4 = this.g;
            paint4.setAlpha(i);
            canvas.drawBitmap(this.x.q, (Rect) null, this.r, paint4);
            if (this.t != null) {
                this.e.setAlpha(i);
                canvas.save();
                fl8 fl8Var2 = this.t;
                canvas.translate(fl8Var2.b, fl8Var2.c);
                this.t.a.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    public final float e(cl8[] cl8VarArr, float f, int i, int i2, float f2, float f3) {
        TextPaint textPaint;
        int i3;
        TextPaint textPaint2;
        gl8 gl8Var = this;
        int min = Math.min(cl8VarArr.length, 4);
        if (min == 0) {
            return f;
        }
        int M = pl.M(10.0f);
        float[] fArr = new float[min];
        int i4 = 0;
        int i5 = 0;
        float f4 = 0.0f;
        while (true) {
            textPaint = gl8Var.b;
            i3 = i4;
            textPaint2 = gl8Var.a;
            if (i5 >= min) {
                break;
            }
            cl8 cl8Var = cl8VarArr[i5];
            String str = (String) cl8Var.b;
            float measureText = str != null ? textPaint2.measureText(str) : 0.0f;
            float ceil = (float) Math.ceil(Math.max(measureText, ((String) cl8Var.c) != null ? textPaint.measureText(r7) : 0.0f));
            fArr[i5] = ceil;
            f4 += ceil;
            i5++;
            i4 = i3;
        }
        int i6 = min - 1;
        float f5 = i2 - (M * i6);
        float f6 = M;
        byte b = 1;
        if (f4 > f5) {
            float f7 = f5 / f4;
            for (int i7 = i3; i7 < min; i7++) {
                fArr[i7] = (float) Math.floor(fArr[i7] * f7);
            }
        } else if (min > 1) {
            f6 += (f5 - f4) / i6;
        }
        float f8 = f6;
        float f9 = i;
        int i8 = i3;
        while (i8 < min) {
            cl8 cl8Var2 = cl8VarArr[i8];
            int i9 = (int) fArr[i8];
            if (min == b) {
                i9 = i2;
            }
            byte b2 = cl8Var2.a;
            Layout.Alignment alignment = b2 == b ? Layout.Alignment.ALIGN_NORMAL : b2 == 3 ? Layout.Alignment.ALIGN_OPPOSITE : b2 == 2 ? Layout.Alignment.ALIGN_CENTER : (min <= b || i8 != i6) ? (min <= 2 || i8 <= 0) ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE;
            gl8Var.b((String) cl8Var2.b, textPaint2, i9, f9, f, alignment, false);
            b((String) cl8Var2.c, textPaint, i9, f9, f + f2, alignment, false);
            f9 += fArr[i8] + f8;
            i8++;
            gl8Var = this;
            textPaint2 = textPaint2;
            b = 1;
        }
        return f + f2 + f3 + pl.M(12.0f);
    }

    public final int f(dl8 dl8Var, int i) {
        BitmapShader bitmapShader;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float max;
        float f9;
        float f10;
        float f11;
        int i2;
        int i3;
        gl8 gl8Var;
        float f12;
        float f13;
        float f14;
        float M;
        float f15;
        float M2;
        float min;
        float f16;
        float f17;
        float f18;
        boolean z;
        int i4;
        float f19;
        float f20;
        int i5;
        if (this.x == dl8Var && this.z == i) {
            return this.A;
        }
        this.x = dl8Var;
        this.z = i;
        if (dl8Var.n != null) {
            Bitmap bitmap = dl8Var.n;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            bitmapShader = null;
        }
        this.y = bitmapShader;
        ArrayList arrayList = this.o;
        arrayList.clear();
        this.p.clear();
        this.t = null;
        this.u = false;
        RectF rectF = this.s;
        rectF.setEmpty();
        RectF rectF2 = this.q;
        rectF2.setEmpty();
        int M3 = pl.M(12.0f);
        int i6 = this.z;
        int i7 = i6 - (M3 << 1);
        float f21 = M3;
        float f22 = i6 - M3;
        TextPaint textPaint = this.a;
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float f23 = fontMetrics.descent - fontMetrics.ascent;
        TextPaint textPaint2 = this.b;
        Paint.FontMetrics fontMetrics2 = textPaint2.getFontMetrics();
        float f24 = fontMetrics2.descent - fontMetrics2.ascent;
        cl8[] cl8VarArr = this.x.f;
        float M4 = pl.M(28.0f);
        if (this.x.k != null) {
            f = 12.0f;
            float width = r7.getWidth() / this.x.k.getHeight();
            f4 = M4 * width;
            f2 = 0.0f;
            float f25 = i7 * 0.5f;
            if (f4 > f25) {
                f4 = f25;
                f3 = f25 / width;
            } else {
                f3 = M4;
            }
        } else {
            f = 12.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
        }
        String str = this.x.e;
        TextPaint textPaint3 = this.d;
        if (str != null) {
            if (f4 > f2) {
                f5 = f22;
                i5 = pl.M(8.0f);
            } else {
                f5 = f22;
                i5 = 0;
            }
            f6 = textPaint3.measureText(this.x.e) + i5;
        } else {
            f5 = f22;
            f6 = f2;
        }
        float f26 = f6 + f4;
        TextPaint textPaint4 = textPaint3;
        int min2 = Math.min(2, cl8VarArr.length);
        if (min2 == 0) {
            f7 = f21;
            f8 = M4;
            max = f2;
        } else {
            float f27 = i7;
            f7 = f21;
            f8 = M4;
            max = Math.max(f27 / 4.0f, ((f27 - Math.min(f26, f27 * 0.5f)) - (pl.M(f) * min2)) / min2);
        }
        int length = cl8VarArr.length - 1;
        float f28 = f2;
        while (length >= 0 && length >= cl8VarArr.length - 2) {
            cl8 cl8Var = cl8VarArr[length];
            int i8 = (int) max;
            float f29 = max;
            String str2 = (String) cl8Var.b;
            float measureText = str2 != null ? textPaint.measureText(str2) : f2;
            int i9 = length;
            String str3 = (String) cl8Var.c;
            float max2 = Math.max(measureText, str3 != null ? textPaint2.measureText(str3) : f2);
            float f30 = i8;
            TextPaint textPaint5 = textPaint;
            TextPaint textPaint6 = textPaint2;
            float min3 = Math.min(f30, (float) Math.ceil(max2));
            float f31 = f5 - min3;
            String str4 = (String) cl8Var.b;
            int i10 = (int) min3;
            float f32 = f28;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_OPPOSITE;
            cl8[] cl8VarArr2 = cl8VarArr;
            float f33 = f7;
            b(str4, textPaint5, i10, f31, f33, alignment, false);
            b((String) cl8Var.c, textPaint6, i10, f31, f33 + f23, alignment, false);
            f28 = Math.max(f32, f23 + f24);
            f5 = f31 - pl.M(f);
            length = i9 - 1;
            textPaint2 = textPaint6;
            f4 = f4;
            cl8VarArr = cl8VarArr2;
            M3 = M3;
            max = f29;
            textPaint4 = textPaint4;
            f3 = f3;
            f7 = f33;
            textPaint = textPaint5;
        }
        TextPaint textPaint7 = textPaint;
        float f34 = f3;
        TextPaint textPaint8 = textPaint4;
        float f35 = f7;
        float f36 = f28;
        float f37 = f4;
        int i11 = M3;
        float f38 = f8;
        if (this.x.k != null) {
            float f39 = f37 / f34;
            float max3 = Math.max(pl.M(40.0f), f5 - f35);
            if (f37 > max3) {
                f20 = max3 / f39;
                f19 = max3;
            } else {
                f19 = f37;
                f20 = f34;
            }
            a(this.x.k, f35, ((Math.max(f36, f38) - f20) / 2.0f) + f35, f19, f20);
            f9 = f35;
            f11 = f19 + pl.M(8.0f) + f9;
            f10 = Math.max(f36, f20);
        } else {
            f9 = f35;
            f10 = f36;
            f11 = f9;
        }
        if (this.x.e != null) {
            Paint.FontMetrics fontMetrics3 = textPaint8.getFontMetrics();
            float f40 = fontMetrics3.descent - fontMetrics3.ascent;
            float max4 = Math.max(f10, f40);
            b(this.x.e, textPaint8, (int) (f5 - f11), f11, cq1.y(max4, f40, 2.0f, f9), Layout.Alignment.ALIGN_NORMAL, true);
            f10 = max4;
        }
        float M5 = f10 + pl.M(f) + f9;
        dl8 dl8Var2 = this.x;
        cl8[] cl8VarArr3 = dl8Var2.g;
        boolean z2 = dl8Var2.l != null && ((i4 = dl8Var2.a) == 2 || i4 == 3 || i4 == 4);
        boolean z3 = !z2 && dl8Var2.a == 1 && cl8VarArr3.length >= 2;
        float M6 = z3 ? (i7 - pl.M(48.0f)) / 2.0f : i7;
        if (!z2 && !z3 && this.x.m != null) {
            M6 -= pl.M(74.0f);
        }
        int i12 = z3 ? 2 : 1;
        float M7 = pl.M(22.0f);
        float M8 = pl.M(15.0f);
        float f41 = M6;
        TextPaint textPaint9 = this.c;
        textPaint9.setTextSize(M7);
        int i13 = 0;
        boolean z4 = z3;
        while (i13 < Math.min(i12, cl8VarArr3.length)) {
            String str5 = (String) cl8VarArr3[i13].c;
            if (str5 != null) {
                if (textPaint9.measureText(str5) > f41) {
                    z = z2;
                    M7 = Math.min(M7, Math.max(M8, (float) Math.floor((M7 * f41) / r1)));
                    i13++;
                    z2 = z;
                }
            }
            z = z2;
            i13++;
            z2 = z;
        }
        boolean z5 = z2;
        textPaint9.setTextSize(M7);
        Paint.FontMetrics fontMetrics4 = textPaint7.getFontMetrics();
        float f42 = fontMetrics4.descent - fontMetrics4.ascent;
        Paint.FontMetrics fontMetrics5 = textPaint9.getFontMetrics();
        float f43 = fontMetrics5.descent - fontMetrics5.ascent;
        if (z5) {
            float min4 = Math.min(this.z * (this.x.l.getHeight() / this.x.l.getWidth()), pl.M(150.0f));
            rectF.set(f2, M5, this.z, M5 + min4);
            float max5 = Math.max(pl.M(8.0f), ((min4 - f42) - f43) - pl.M(10.0f)) + M5;
            if (cl8VarArr3.length > 0) {
                cl8 cl8Var2 = cl8VarArr3[0];
                String str6 = (String) cl8Var2.b;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                f18 = f9;
                i3 = 3;
                b(str6, textPaint7, i7, f18, max5, alignment2, false);
                b((String) cl8Var2.c, textPaint9, i7, f18, max5 + f42, alignment2, false);
                i2 = i7;
            } else {
                f18 = f9;
                i2 = i7;
                i3 = 3;
            }
            gl8Var = this;
            f13 = min4 + pl.M(10.0f) + M5;
            f12 = f18;
        } else {
            float f44 = f9;
            i2 = i7;
            i3 = 3;
            if (z4) {
                int D = xq8.D(48.0f, i2, 2);
                cl8 cl8Var3 = cl8VarArr3[0];
                cl8 cl8Var4 = cl8VarArr3[1];
                String str7 = (String) cl8Var3.b;
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                b(str7, textPaint7, D, f44, M5, alignment3, false);
                String str8 = (String) cl8Var3.c;
                float f45 = M5 + f42;
                gl8Var = this;
                gl8Var.b(str8, textPaint9, D, f44, f45, alignment3, false);
                f12 = f44;
                String str9 = (String) cl8Var4.b;
                float f46 = (gl8Var.z - i11) - D;
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_OPPOSITE;
                gl8Var.b(str9, textPaint7, D, f46, M5, alignment4, false);
                gl8Var.b((String) cl8Var4.c, textPaint9, D, (gl8Var.z - i11) - D, f45, alignment4, false);
                gl8Var.u = true;
                gl8Var.v = gl8Var.z / 2.0f;
                gl8Var.w = (f43 / 2.0f) + f45;
                M = f42 + f43 + pl.M(f) + M5;
            } else {
                gl8Var = this;
                f12 = f44;
                if (cl8VarArr3.length > 0) {
                    float f47 = i2;
                    float f48 = f42 + f43;
                    if (gl8Var.x.m != null) {
                        float width2 = r1.getWidth() / gl8Var.x.m.getHeight();
                        float min5 = Math.min(pl.M(64.0f), pl.M(64.0f) * width2);
                        float f49 = min5 / width2;
                        gl8Var.a(gl8Var.x.m, (gl8Var.z - i11) - min5, M5, min5, f49);
                        f14 = M5;
                        f47 -= min5 + pl.M(10.0f);
                        f48 = Math.max(f48, f49);
                    } else {
                        f14 = M5;
                    }
                    cl8 cl8Var5 = cl8VarArr3[0];
                    String str10 = (String) cl8Var5.b;
                    int i14 = (int) f47;
                    Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                    b(str10, textPaint7, i14, f12, f14, alignment5, false);
                    float f50 = f14;
                    gl8Var = this;
                    gl8Var.b((String) cl8Var5.c, textPaint9, i14, f12, f50 + f42, alignment5, false);
                    f12 = f12;
                    M = f48 + pl.M(f) + f50;
                } else {
                    f13 = M5;
                }
            }
            f13 = M;
        }
        int i15 = i2;
        float e = gl8Var.e(gl8Var.x.i, gl8Var.e(gl8Var.x.h, f13, i11, i15, f23, f24), i11, i15, f23, f24);
        if (gl8Var.x.o != null) {
            float height = r2.getHeight() / gl8Var.x.o.getWidth();
            float min6 = Math.min(Math.min(i2, pl.M(286.0f)) * height, pl.M(24.0f));
            float f51 = min6 / height;
            gl8Var.a(gl8Var.x.o, (gl8Var.z - f51) / 2.0f, e, f51, min6);
            f15 = min6 + pl.M(10.0f) + e;
        } else {
            f15 = e;
        }
        if (gl8Var.x.q != null) {
            int M9 = pl.M(8.0f);
            int width3 = gl8Var.x.q.getWidth();
            int height2 = gl8Var.x.q.getHeight();
            int i16 = gl8Var.x.p;
            if (i16 == 1 || i16 == i3) {
                min = Math.min(pl.M(150.0f), i2 * 0.6f);
                f16 = min;
            } else if (i16 == 2) {
                min = Math.min(i2 - (M9 << 1), pl.M(260.0f));
                f16 = Math.min(pl.M(90.0f), (height2 * min) / width3);
            } else {
                min = Math.min(i2 - (M9 << 1), pl.M(260.0f));
                f16 = pl.M(56.0f);
            }
            float f52 = width3;
            float max6 = Math.max(1.0f, (float) Math.floor(min / f52));
            dl8 dl8Var3 = gl8Var.x;
            int i17 = dl8Var3.p;
            if (i17 == 4 || i17 == 2) {
                float f53 = f52 * max6;
                if (f53 <= i2 - (M9 << 1)) {
                    min = f53;
                }
            } else {
                f16 = f52 * max6;
                min = f16;
            }
            float f54 = M9 << 1;
            float f55 = min + f54;
            float f56 = f16 + f54;
            boolean isEmpty = TextUtils.isEmpty(dl8Var3.r);
            TextPaint textPaint10 = gl8Var.e;
            if (isEmpty) {
                f17 = 0.0f;
            } else {
                Paint.FontMetrics fontMetrics6 = textPaint10.getFontMetrics();
                f17 = pl.M(2.0f) + (fontMetrics6.descent - fontMetrics6.ascent);
                f55 = Math.max(f55, Math.min(i2, textPaint10.measureText(gl8Var.x.r) + f54));
            }
            float f57 = f56 + f17;
            float f58 = (gl8Var.z - f55) / 2.0f;
            rectF2.set(f58, f15, f58 + f55, f15 + f57);
            float f59 = gl8Var.z;
            float f60 = M9;
            float f61 = f15 + f60;
            RectF rectF3 = gl8Var.r;
            rectF3.set((f59 - min) / 2.0f, f61, (f59 + min) / 2.0f, f16 + f61);
            if (f17 > 0.0f) {
                fl8 b = gl8Var.b(gl8Var.x.r, textPaint10, (int) (f55 - f54), f58 + f60, rectF3.bottom + pl.M(2.0f), Layout.Alignment.ALIGN_CENTER, false);
                gl8Var.t = b;
                arrayList.remove(b);
            }
            M2 = f57 + f12 + f15;
        } else {
            M2 = f15 + (i11 - pl.M(f));
        }
        int ceil = (int) Math.ceil(M2);
        gl8Var.A = ceil;
        return ceil;
    }
}
