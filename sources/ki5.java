// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ki5 {
    public final uo9 a;
    public final gi5 b;
    public final ji5 c;
    public boolean d;
    public final float[] e = new float[2];
    public final float[] f = new float[4];
    public final float[] g = new float[3];
    private Path h;
    public int i;
    public Paint j;
    public Paint k;

    public ki5(uo9 uo9Var, gi5 gi5Var, ji5 ji5Var) {
        this.a = uo9Var;
        this.b = gi5Var;
        this.c = ji5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final void a(Canvas canvas, RectF rectF, long j) {
        boolean z;
        int i;
        int i2;
        int i3;
        float f;
        char c;
        float f2;
        float f3;
        float f4;
        float f5;
        ji5 ji5Var;
        Canvas canvas2;
        int i4;
        int i5;
        int i6;
        ki5 ki5Var = this;
        RectF rectF2 = rectF;
        gi5 gi5Var = ki5Var.b;
        ii5 ii5Var = gi5Var.c;
        if (!gi5Var.g()) {
            return;
        }
        gi5Var.n();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 > 1) {
                return;
            }
            int i10 = 1;
            ?? r9 = i7;
            while (i10 <= 3) {
                ii5Var.getClass();
                float f6 = i10 != i9 ? i10 != 2 ? i10 != 3 ? 0.0f : ii5Var.G : 1.0f - ii5Var.G : 1.0f;
                if (f6 > 0.0f) {
                    float f7 = ii5Var.B;
                    float f8 = ii5Var.C;
                    boolean z2 = ii5Var.j;
                    float[] fArr = ki5Var.e;
                    if (z2 && ii5Var.d(i8, -1) == i10 && ii5Var.l(i8, -1, fArr)) {
                        f2 = fArr[r9];
                        f4 = fArr[i9];
                        f3 = f2 + f7;
                        f = 1.0f;
                        c = 2;
                        f5 = (ii5Var.C * 2.0f) + ii5Var.D + f4;
                    } else {
                        f = 1.0f;
                        c = 2;
                        f2 = Float.MAX_VALUE;
                        f3 = -3.4028235E38f;
                        f4 = Float.MAX_VALUE;
                        f5 = -3.4028235E38f;
                    }
                    uo9 uo9Var = ki5Var.a;
                    ?? r21 = r9;
                    int childCount = uo9Var.getChildCount();
                    float f9 = f4;
                    boolean z3 = i9;
                    float f10 = f9;
                    float f11 = f6;
                    float f12 = f3;
                    int i11 = r21;
                    while (true) {
                        ji5Var = ki5Var.c;
                        if (i11 >= childCount) {
                            break;
                        }
                        float f13 = f7;
                        int c2 = ji5Var.c(uo9Var.getChildAt(i11));
                        if (c2 != Integer.MIN_VALUE && c2 != -1 && ii5Var.d(i8, c2) == i10 && ii5Var.l(i8, c2, fArr)) {
                            boolean z4 = c2 == -2 ? z3 ? 1 : 0 : r21;
                            float min = Math.min(f2, z4 != 0 ? 0.0f : fArr[r21]);
                            f10 = Math.min(f10, fArr[z3 ? 1 : 0]);
                            f12 = Math.max(f12, z4 != 0 ? uo9Var.getWidth() : fArr[r21] + f13);
                            f5 = Math.max(f5, fArr[z3 ? 1 : 0] + (z4 != 0 ? r5.getHeight() : f8));
                            f2 = min;
                        }
                        i11++;
                        f7 = f13;
                    }
                    float max = Math.max(f2, 0.0f);
                    float[] fArr2 = ki5Var.f;
                    fArr2[r21] = max;
                    fArr2[z3 ? 1 : 0] = Math.max(f10, rectF2 != null ? rectF2.top : 0.0f);
                    fArr2[c] = Math.min(f12, uo9Var.getWidth());
                    float min2 = Math.min(f5, rectF2 != null ? rectF2.bottom : uo9Var.getHeight());
                    fArr2[3] = min2;
                    if (fArr2[r21] >= fArr2[c] || fArr2[z3 ? 1 : 0] >= min2) {
                        i = i8;
                        i3 = i10;
                        i2 = z3 ? 1 : 0;
                        z = r21;
                    } else {
                        int saveCount = canvas.getSaveCount();
                        if (f11 < f) {
                            canvas2 = canvas;
                            canvas2.saveLayerAlpha(fArr2[r21], fArr2[z3 ? 1 : 0], fArr2[c], fArr2[3], (int) (255.0f * f11));
                            i = i8;
                            i3 = i10;
                            ki5Var.c(canvas2, j, i, i3, rectF2);
                            ki5Var.b(canvas2, z3, i);
                            i2 = z3 ? 1 : 0;
                        } else {
                            canvas2 = canvas;
                            int i12 = i8;
                            i3 = i10;
                            if (ji5Var.i() == 0) {
                                int f0 = ji5Var.f0();
                                if (f0 > 0) {
                                    float[] fArr3 = ki5Var.g;
                                    ii5Var.e(i12, fArr3);
                                    float f14 = fArr3[z3 ? 1 : 0];
                                    float f15 = fArr2[3];
                                    if (f14 < f15) {
                                        float f16 = f0 + f14;
                                        float f17 = fArr2[z3 ? 1 : 0];
                                        if (f16 > f17) {
                                            float max2 = Math.max(f17, f14);
                                            float min3 = Math.min(f15, fArr3[z3 ? 1 : 0] + ji5Var.f0());
                                            if (f17 >= max2) {
                                                i4 = i12;
                                            } else {
                                                canvas2.save();
                                                canvas2.clipRect(fArr2[r21], f17, fArr2[c], max2);
                                                i4 = i12;
                                                ki5Var.c(canvas2, j, i4, i3, rectF);
                                                canvas2.restore();
                                            }
                                            if (min3 >= f15) {
                                                i5 = i4;
                                                i6 = i3;
                                            } else {
                                                canvas2.save();
                                                canvas2.clipRect(fArr2[r21], min3, fArr2[c], f15);
                                                c(canvas2, j, i4, i3, rectF);
                                                i5 = i4;
                                                i6 = i3;
                                                canvas2.restore();
                                            }
                                            int save = canvas2.save();
                                            canvas2.clipRect(fArr2[r21], max2, fArr2[c], min3);
                                            canvas.saveLayerAlpha(fArr2[r21], max2, fArr2[c], min3, j38.d4);
                                            canvas2 = canvas;
                                            i = i5;
                                            i3 = i6;
                                            ki5Var = this;
                                            ki5Var.c(canvas2, j, i, i3, rectF);
                                            i2 = 1;
                                            ki5Var.b(canvas2, true, i);
                                            canvas2.restoreToCount(save);
                                        }
                                    }
                                }
                                i = i12;
                                i2 = z3 ? 1 : 0;
                            } else {
                                i2 = z3 ? 1 : 0;
                                i = i12;
                            }
                            ki5Var.c(canvas2, j, i, i3, rectF);
                            z = r21;
                            ki5Var.b(canvas2, z, i);
                            canvas2.restoreToCount(saveCount);
                        }
                        z = r21;
                        canvas2.restoreToCount(saveCount);
                    }
                } else {
                    z = r9;
                    i = i8;
                    i2 = i9;
                    i3 = i10;
                }
                i10 = i3 + 1;
                r9 = z;
                i8 = i;
                i9 = i2;
                rectF2 = rectF;
            }
            i8++;
            rectF2 = rectF;
            i7 = r9;
        }
    }

    public final void b(Canvas canvas, boolean z, int i) {
        Paint paint;
        ji5 ji5Var = this.c;
        int f0 = ji5Var.f0();
        if (f0 > 0) {
            ii5 ii5Var = this.b.c;
            float[] fArr = this.g;
            ii5Var.e(i, fArr);
            float f = fArr[1];
            float f2 = f0;
            if (f + f2 < 0.0f || f > this.a.getHeight()) {
                return;
            }
            if (this.h == null || this.i != f0) {
                this.i = f0;
                Path path = new Path();
                this.h = path;
                path.moveTo(0.0f, 0.0f);
                this.h.lineTo(f2, 0.0f);
                float f3 = f0 << 1;
                this.h.arcTo(new RectF(0.0f, 0.0f, f3, f3), 270.0f, -90.0f, false);
                this.h.close();
            }
            if (z) {
                if (this.k == null) {
                    Paint paint2 = new Paint(1);
                    this.k = paint2;
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                }
                paint = this.k;
            } else {
                paint = this.j;
                if (paint == null) {
                    paint = new Paint(1);
                    this.j = paint;
                }
                paint.setColor(ji5Var.i());
            }
            float f4 = ii5Var.f();
            int[] iArr = ii5Var.h;
            float i2 = ii5.i(iArr[ii5Var.v], iArr[ii5Var.w], ii5Var.G) + f4;
            float max = Math.max(fArr[0], f4);
            float min = Math.min(fArr[2], i2);
            canvas.save();
            canvas.translate(max, f);
            canvas.drawPath(this.h, paint);
            canvas.restore();
            canvas.save();
            canvas.translate(min, f);
            canvas.scale(-1.0f, 1.0f);
            canvas.drawPath(this.h, paint);
            canvas.restore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, long j, int i, int i2, RectF rectF) {
        float height;
        float f;
        float[] fArr;
        float f2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        Canvas canvas2;
        int childCount;
        int i5;
        int i6;
        float f6;
        boolean z;
        ?? r6;
        float[] fArr2;
        boolean z2;
        int i7 = i;
        int i8 = i2;
        ii5 ii5Var = this.b.c;
        float f7 = ii5Var.B;
        float f8 = ii5Var.C;
        uo9 uo9Var = this.a;
        if (rectF != null) {
            float f9 = rectF.top;
            height = rectF.bottom;
            f = f9;
        } else {
            height = uo9Var.getHeight();
            f = 0.0f;
        }
        float f10 = height;
        float f11 = ii5Var.f();
        int[] iArr = ii5Var.h;
        float i9 = ii5.i(iArr[ii5Var.v], iArr[ii5Var.w], ii5Var.G) + f11;
        boolean z3 = ii5Var.j;
        ji5 ji5Var = this.c;
        float[] fArr3 = this.e;
        ?? r16 = 1;
        if (z3 && ii5Var.d(i7, -1) == i8 && ii5Var.l(i7, -1, fArr3)) {
            float f12 = ii5Var.D + (ii5Var.C * 2.0f);
            float f13 = fArr3[1];
            if (f13 < f10 && f13 + f12 > f) {
                float f14 = fArr3[0];
                fArr = fArr3;
                if (rectF != null) {
                    i3 = 0;
                    z2 = true;
                } else {
                    z2 = false;
                    i3 = 0;
                }
                f2 = f8;
                f5 = i9;
                f4 = f11;
                f3 = f;
                i4 = -1;
                canvas2 = canvas;
                ji5Var.m(canvas2, f14, f13, f7, f12, z2);
                childCount = uo9Var.getChildCount();
                i5 = i3;
                while (i5 < childCount) {
                    View childAt = uo9Var.getChildAt(i5);
                    int c = ji5Var.c(childAt);
                    int i10 = childCount;
                    if (c == Integer.MIN_VALUE || c == i4 || childAt.getWidth() <= 0 || ii5Var.d(i7, c) != i8) {
                        i6 = i5;
                        f6 = f7;
                        z = r16;
                        r6 = i3;
                        fArr2 = fArr;
                    } else {
                        float[] fArr4 = fArr;
                        if (ii5Var.l(i7, c, fArr4)) {
                            float f15 = fArr4[i3];
                            float f16 = fArr4[r16];
                            canvas2.save();
                            fArr2 = fArr4;
                            if (c != -2) {
                                float max = Math.max(f15, f4);
                                float min = Math.min(f15 + f7, f5);
                                if (f16 <= f10) {
                                    i6 = i5;
                                    float f17 = f16 + f2;
                                    if (f17 >= f3 && min > max) {
                                        f6 = f7;
                                        float width = f6 / childAt.getWidth();
                                        float height2 = childAt.getHeight() > 0 ? f2 / childAt.getHeight() : width;
                                        canvas2.clipRect(max, f16, min, f17);
                                        canvas2.translate(f15, f16);
                                        canvas2.scale(width, height2);
                                        canvas2.translate(-childAt.getLeft(), -childAt.getTop());
                                    }
                                } else {
                                    i6 = i5;
                                }
                                f6 = f7;
                                z = r16;
                                r6 = i3;
                                canvas2.restore();
                            } else if (f16 > f10 || childAt.getHeight() + f16 < f3) {
                                canvas2.restore();
                            } else {
                                canvas2.translate(0.0f, f16 - childAt.getTop());
                                i6 = i5;
                                f6 = f7;
                            }
                            z = r16;
                            this.d = z;
                            try {
                                ji5Var.E0(canvas2, childAt, j);
                                r6 = i3;
                                this.d = r6;
                                canvas2.restore();
                            } catch (Throwable th) {
                                this.d = i3;
                                throw th;
                            }
                        } else {
                            fArr2 = fArr4;
                        }
                        i6 = i5;
                        f6 = f7;
                        z = r16;
                        r6 = i3;
                    }
                    i8 = i2;
                    childCount = i10;
                    r16 = z;
                    i3 = r6;
                    i5 = i6 + 1;
                    fArr = fArr2;
                    f7 = f6;
                    i4 = -1;
                    i7 = i;
                }
            }
            fArr = fArr3;
            f2 = f8;
            i3 = 0;
            f3 = f;
            i4 = -1;
            f4 = f11;
            f5 = i9;
        } else {
            fArr = fArr3;
            f2 = f8;
            i3 = 0;
            f3 = f;
            f4 = f11;
            f5 = i9;
            i4 = -1;
        }
        canvas2 = canvas;
        childCount = uo9Var.getChildCount();
        i5 = i3;
        while (i5 < childCount) {
        }
    }
}
