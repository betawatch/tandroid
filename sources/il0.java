// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class il0 extends mi9 implements vp5 {
    public final Rect E;
    public final RectF F;
    public Bitmap G;
    public float[] H;
    public int I;
    public int J;
    public float K;
    public boolean L;
    public zh9 M;
    public float[] N;
    public int[] O;
    public short[] P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public float[] Z;
    public final bi9 a;
    public float[] a0;
    public final dqc b;
    public short[] b0;
    public final dqc c;
    public int c0;
    public final gh9 d;
    public int d0;
    public final int e;
    public boolean e0;
    public final float f;
    public float[] f0;
    public int g0;
    public final boolean h;
    public float[] h0;
    public int i0;
    public final Paint n = new Paint(3);
    public final Paint r = new Paint(3);
    public final Paint s = new Paint();
    public final Paint w = new Paint();
    public final Paint x;
    public final RectF y;

    public il0(bi9 bi9Var, dqc dqcVar, dqc dqcVar2, int i, float f, gh9 gh9Var, boolean z, boolean z2, zh9 zh9Var) {
        Paint paint = new Paint();
        this.x = paint;
        this.y = new RectF();
        this.E = new Rect();
        this.F = new RectF();
        this.H = new float[32];
        this.K = -1.0f;
        this.N = new float[128];
        this.O = new int[64];
        this.P = new short[96];
        this.Z = new float[128];
        this.a0 = new float[128];
        this.b0 = new short[96];
        this.f0 = new float[48];
        this.h0 = new float[32];
        this.a = bi9Var;
        this.b = dqcVar;
        this.c = dqcVar2;
        this.e = i;
        this.f = f;
        this.d = gh9Var;
        this.h = z;
        this.L = z2;
        this.M = zh9Var;
        paint.setColor(-1);
    }

    @Override // vp5
    public final void a(erb erbVar, RectF rectF) {
        erbVar.b = true;
    }

    @Override // mi9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        int b;
        if (t(view)) {
            int i = this.e;
            rect.right = i;
            rect.left = i;
            cj9 W = recyclerView.W(view);
            gi9 adapter = recyclerView.getAdapter();
            if (W == null || adapter == null || (b = W.b()) == -1) {
                return;
            }
            if (b == 0) {
                rect.top = this.h ? i : bm.M(4.0f);
            }
            if (b == adapter.b() - 1) {
                rect.bottom = i;
            }
        }
    }

    @Override // vp5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        try {
            canvas.clipRect(rectF);
            this.V = true;
            o(canvas);
        } finally {
            this.V = false;
            canvas.restore();
        }
    }

    @Override // mi9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        bi9 bi9Var = this.a;
        if (recyclerView == bi9Var) {
            int sectionsBackgroundColorForDecoration = bi9Var.getSectionsBackgroundColorForDecoration();
            Paint paint = this.s;
            if (paint.getColor() != sectionsBackgroundColorForDecoration) {
                paint.setColor(sectionsBackgroundColorForDecoration);
                this.G = null;
                this.K = -1.0f;
            }
            if (!this.L) {
                o(canvas);
                return;
            }
            int ordinal = this.M.ordinal();
            if (ordinal == 0) {
                canvas.drawRect(0.0f, 0.0f, bi9Var.getWidth(), bi9Var.getHeight(), paint);
                o(canvas);
                return;
            }
            if (ordinal == 1) {
                int q = q(1.0f);
                Paint paint2 = this.w;
                paint2.setColor(q);
                canvas.drawRect(0.0f, 0.0f, bi9Var.getWidth(), bi9Var.getHeight(), paint2);
                l(canvas, 0.0f);
                this.U = true;
                o(canvas);
                this.U = false;
                return;
            }
            if (ordinal != 3) {
                l(canvas, 1.0f);
                o(canvas);
                return;
            }
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = true;
            l(canvas, 0.0f);
            o(canvas);
            this.T = false;
            int i = this.Q;
            if (i == 0) {
                return;
            }
            canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i, this.N, 0, null, 0, this.O, 0, this.P, 0, this.S, this.x);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    @Override // mi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        int i;
        Canvas canvas2;
        float f;
        il0 il0Var;
        float f2;
        int i2;
        int i3;
        il0 il0Var2 = this;
        bi9 bi9Var = il0Var2.a;
        if (recyclerView != bi9Var) {
            return;
        }
        float f3 = il0Var2.f;
        float f4 = 0.0f;
        if (f3 <= 0.0f) {
            return;
        }
        int sectionsBackgroundColorForDecoration = bi9Var.getSectionsBackgroundColorForDecoration();
        Paint paint = il0Var2.s;
        if (paint.getColor() != sectionsBackgroundColorForDecoration) {
            paint.setColor(sectionsBackgroundColorForDecoration);
            il0Var2.G = null;
            il0Var2.K = -1.0f;
        }
        int max = Math.max(1, (int) Math.ceil(f3));
        Bitmap bitmap = il0Var2.G;
        Paint paint2 = il0Var2.r;
        if (bitmap == null || il0Var2.J != max || il0Var2.K != f3) {
            il0Var2.J = max;
            il0Var2.K = f3;
            int i4 = max << 1;
            il0Var2.G = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
            Canvas canvas3 = new Canvas(il0Var2.G);
            canvas3.drawColor(paint.getColor());
            Paint paint3 = new Paint(1);
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            float f5 = max;
            canvas3.drawCircle(f5, f5, f3, paint3);
            Bitmap bitmap2 = il0Var2.G;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint2.setShader(new BitmapShader(bitmap2, tileMode, tileMode));
        }
        int i5 = -1;
        for (int i6 = 0; i6 < bi9Var.getChildCount(); i6++) {
            View childAt = bi9Var.getChildAt(i6);
            int max2 = ((childAt instanceof vh9) && childAt.getVisibility() == 0) ? Math.max(0, ((kua) ((vh9) childAt)).getSectionContentAboveTop()) : 0;
            if (max2 > 0) {
                if (i5 < 0) {
                    i5 = canvas.save();
                }
                float D1 = bi9.D1(childAt);
                canvas.clipRect(0.0f, D1 - max2, bi9Var.getWidth(), D1, Region.Op.DIFFERENCE);
            }
        }
        boolean z = il0Var2.L && il0Var2.M == zh9.b;
        il0Var2.e0 = z;
        if (z) {
            il0Var2.c0 = 0;
            il0Var2.d0 = 0;
        }
        if (bi9Var.f0()) {
            int paddingLeft = bi9Var.getPaddingLeft();
            int i7 = il0Var2.e;
            float f6 = paddingLeft + i7;
            float width = (bi9Var.getWidth() - bi9Var.getPaddingRight()) - i7;
            float f7 = f3 * 0.2f;
            int i8 = 0;
            for (il0 il0Var3 = il0Var2; i8 < il0Var3.i0; il0Var3 = il0Var) {
                float[] fArr = il0Var3.h0;
                float f8 = f6;
                float f9 = width;
                float f10 = fArr[i8];
                float f11 = fArr[i8 + 1];
                float f12 = fArr[i8 + 2];
                float f13 = fArr[i8 + 3];
                float f14 = 1.0f;
                if (f7 > f4 && i8 > 0) {
                    f12 = Math.min(f12, xu2.g(f10, fArr[i8 - 3], f7, 1.0f, f4));
                }
                float f15 = f12;
                if (f7 > f4 && (i3 = i8 + 4) < il0Var3.i0) {
                    f13 = Math.min(f13, xu2.g(il0Var3.h0[i3], f11, f7, 1.0f, f4));
                }
                int i9 = 0;
                while (true) {
                    if (i9 >= bi9Var.getChildCount()) {
                        canvas2 = canvas;
                        f = f4;
                        il0Var3.p(f8, f9, f10, f15, canvas2);
                        il0Var = this;
                        break;
                    }
                    View childAt2 = bi9Var.getChildAt(i9);
                    f = f4;
                    if ((childAt2 instanceof vh9) && childAt2.getVisibility() == 0) {
                        f2 = f14;
                        i2 = Math.max(0, ((kua) ((vh9) childAt2)).getSectionContentAboveTop());
                    } else {
                        f2 = f14;
                        i2 = 0;
                    }
                    if (i2 > 0 && Math.abs(bi9.D1(childAt2) - f10) < f2) {
                        canvas2 = canvas;
                        il0Var = il0Var3;
                        break;
                    } else {
                        i9++;
                        f4 = f;
                        f14 = f2;
                    }
                }
                il0Var.j(f8, f9, f11, f13, canvas2);
                i8 += 4;
                width = f9;
                f4 = f;
                f6 = f8;
            }
        } else {
            int i10 = 0;
            il0 il0Var4 = il0Var2;
            while (i10 < bi9Var.getChildCount()) {
                View childAt3 = bi9Var.getChildAt(i10);
                cj9 W = bi9Var.W(childAt3);
                int U = RecyclerView.U(childAt3);
                if (childAt3 != bi9Var.getEmptyView() && childAt3.getVisibility() == 0 && childAt3.getAlpha() > 0.0f && U != -1 && ((W == null || !W.j()) && il0Var4.t(childAt3) && !bi9Var.o1(U))) {
                    float x = childAt3.getX();
                    float width2 = childAt3.getWidth() + x;
                    if (!il0Var4.u(U - 1)) {
                        if ((((childAt3 instanceof vh9) && childAt3.getVisibility() == 0) ? Math.max(0, ((kua) ((vh9) childAt3)).getSectionContentAboveTop()) : 0) <= 0) {
                            il0Var4.p(x, width2, bi9.D1(childAt3), 1.0f, canvas);
                        }
                    }
                    if (!il0Var4.u(U + 1)) {
                        il0Var4.j(x, width2, bi9.N0(childAt3), 1.0f, canvas);
                    }
                }
                i10++;
                il0Var4 = this;
            }
        }
        if (bi9Var.L2 != null) {
            for (int i11 = 0; i11 < bi9Var.L2.size(); i11++) {
                long longValue = ((Long) bi9Var.L2.get(i11)).longValue();
                Typeface typeface = bm.a;
                View b1 = bi9Var.b1((int) (longValue >> 32));
                View b12 = bi9Var.b1((int) longValue);
                if (b1 != 0) {
                    if ((((b1 instanceof vh9) && b1.getVisibility() == 0) ? Math.max(0, ((kua) ((vh9) b1)).getSectionContentAboveTop()) : 0) <= 0) {
                        p(b1.getX(), b1.getX() + b1.getWidth(), bi9.D1(b1), 1.0f, canvas);
                    }
                }
                if (b12 != null) {
                    j(b12.getX(), b12.getWidth() + b12.getX(), bi9.N0(b12), 1.0f, canvas);
                }
            }
        }
        if (this.e0) {
            this.e0 = false;
            int i12 = this.c0;
            if (i12 != 0) {
                i = i5;
                canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i12, this.Z, 0, this.a0, 0, null, 0, this.b0, 0, this.d0, paint2);
                if (i < 0) {
                    canvas.restoreToCount(i);
                    return;
                }
                return;
            }
        }
        i = i5;
        if (i < 0) {
        }
    }

    public final void h(float f, float f2, float f3, float f4, int i) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        int i2 = this.Q;
        int i3 = i2 + 8;
        float[] fArr = this.N;
        if (i3 > fArr.length) {
            float[] fArr2 = new float[fArr.length << 1];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            this.N = fArr2;
        }
        int i4 = this.R;
        int i5 = i4 + 4;
        int[] iArr = this.O;
        if (i5 > iArr.length) {
            int[] iArr2 = new int[iArr.length << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i4);
            this.O = iArr2;
        }
        int i6 = this.S;
        int i7 = i6 + 6;
        short[] sArr = this.P;
        if (i7 > sArr.length) {
            short[] sArr2 = new short[sArr.length << 1];
            System.arraycopy(sArr, 0, sArr2, 0, i6);
            this.P = sArr2;
            sArr = sArr2;
        }
        int i8 = this.R;
        float[] fArr3 = this.N;
        int i9 = this.Q;
        int i10 = i9 + 1;
        this.Q = i10;
        fArr3[i9] = f;
        int i11 = i9 + 2;
        this.Q = i11;
        fArr3[i10] = f2;
        int i12 = i9 + 3;
        this.Q = i12;
        fArr3[i11] = f3;
        int i13 = i9 + 4;
        this.Q = i13;
        fArr3[i12] = f2;
        int i14 = i9 + 5;
        this.Q = i14;
        fArr3[i13] = f;
        int i15 = i9 + 6;
        this.Q = i15;
        fArr3[i14] = f4;
        int i16 = i9 + 7;
        this.Q = i16;
        fArr3[i15] = f3;
        this.Q = i9 + 8;
        fArr3[i16] = f4;
        int[] iArr3 = this.O;
        int i17 = i8 + 1;
        this.R = i17;
        iArr3[i8] = i;
        int i18 = i8 + 2;
        this.R = i18;
        iArr3[i17] = i;
        int i19 = i8 + 3;
        this.R = i19;
        iArr3[i18] = i;
        this.R = i8 + 4;
        iArr3[i19] = i;
        int i20 = this.S;
        int i21 = i20 + 1;
        this.S = i21;
        sArr[i20] = (short) i8;
        int i22 = i20 + 2;
        this.S = i22;
        short s = (short) i17;
        sArr[i21] = s;
        int i23 = i20 + 3;
        this.S = i23;
        short s2 = (short) i18;
        sArr[i22] = s2;
        int i24 = i20 + 4;
        this.S = i24;
        sArr[i23] = s2;
        int i25 = i20 + 5;
        this.S = i25;
        sArr[i24] = s;
        this.S = i20 + 6;
        sArr[i25] = (short) i19;
    }

    public final void i(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        boolean z = this.T;
        Paint paint = this.s;
        if (z) {
            h(f, f2, f3, f4, paint.getColor());
        } else {
            canvas.drawRect(f, f2, f3, f4, paint);
        }
    }

    public final void j(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f4 <= 0.0f) {
            return;
        }
        float min = Math.min(1.0f, f4) * this.J;
        float f5 = f3 - min;
        k(canvas, 2, f, f5, f + min, f3);
        k(canvas, 3, f2 - min, f5, f2, f3);
    }

    public final void k(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        int i2 = (i & 1) == 0 ? 0 : this.J;
        int i3 = i < 2 ? 0 : this.J;
        boolean z = this.e0;
        int i4 = this.J;
        if (!z) {
            Rect rect = this.E;
            rect.set(i2, i3, i2 + i4, i4 + i3);
            RectF rectF = this.F;
            rectF.set(f, f2, f3, f4);
            canvas.drawBitmap(this.G, rect, rectF, this.n);
            return;
        }
        float f5 = i2;
        float f6 = i3;
        float f7 = i2 + i4;
        float f8 = i3 + i4;
        int i5 = this.c0;
        int i6 = i5 + 8;
        float[] fArr = this.Z;
        if (i6 > fArr.length) {
            int length = fArr.length << 1;
            float[] fArr2 = new float[length];
            float[] fArr3 = new float[length];
            System.arraycopy(fArr, 0, fArr2, 0, i5);
            System.arraycopy(this.a0, 0, fArr3, 0, this.c0);
            this.Z = fArr2;
            this.a0 = fArr3;
        }
        int i7 = this.d0;
        int i8 = i7 + 6;
        short[] sArr = this.b0;
        if (i8 > sArr.length) {
            short[] sArr2 = new short[sArr.length << 1];
            System.arraycopy(sArr, 0, sArr2, 0, i7);
            this.b0 = sArr2;
            sArr = sArr2;
        }
        int i9 = this.c0;
        int i10 = i9 >> 1;
        float[] fArr4 = this.Z;
        fArr4[i9] = f;
        float[] fArr5 = this.a0;
        int i11 = i9 + 1;
        this.c0 = i11;
        fArr5[i9] = f5;
        fArr4[i11] = f2;
        int i12 = i9 + 2;
        this.c0 = i12;
        fArr5[i11] = f6;
        fArr4[i12] = f3;
        int i13 = i9 + 3;
        this.c0 = i13;
        fArr5[i12] = f7;
        fArr4[i13] = f2;
        int i14 = i9 + 4;
        this.c0 = i14;
        fArr5[i13] = f6;
        fArr4[i14] = f;
        int i15 = i9 + 5;
        this.c0 = i15;
        fArr5[i14] = f5;
        fArr4[i15] = f4;
        int i16 = i9 + 6;
        this.c0 = i16;
        fArr5[i15] = f8;
        fArr4[i16] = f3;
        int i17 = i9 + 7;
        this.c0 = i17;
        fArr5[i16] = f7;
        fArr4[i17] = f4;
        this.c0 = i9 + 8;
        fArr5[i17] = f8;
        int i18 = this.d0;
        int i19 = i18 + 1;
        this.d0 = i19;
        sArr[i18] = (short) i10;
        int i20 = i18 + 2;
        this.d0 = i20;
        short s = (short) (i10 + 1);
        sArr[i19] = s;
        int i21 = i18 + 3;
        this.d0 = i21;
        short s2 = (short) (i10 + 2);
        sArr[i20] = s2;
        int i22 = i18 + 4;
        this.d0 = i22;
        sArr[i21] = s2;
        int i23 = i18 + 5;
        this.d0 = i23;
        sArr[i22] = s;
        this.d0 = i18 + 6;
        sArr[i23] = (short) (i10 + 3);
    }

    public final void l(Canvas canvas, float f) {
        il0 il0Var;
        float f2;
        float f3;
        bi9 bi9Var = this.a;
        float width = bi9Var.getWidth();
        float height = bi9Var.getHeight();
        int paddingLeft = bi9Var.getPaddingLeft();
        int i = this.e;
        float max = Math.max(0.0f, Math.min(width, paddingLeft + i));
        float max2 = Math.max(max, Math.min(width, (width - bi9Var.getPaddingRight()) - i));
        if (max >= max2) {
            i(0.0f, 0.0f, width, height, canvas);
            return;
        }
        this.I = 0;
        this.X = max;
        this.Y = max2;
        this.W = true;
        try {
            o(canvas);
            this.W = false;
            int i2 = 2;
            for (int i3 = 2; i3 < this.I; i3 += 2) {
                float[] fArr = this.H;
                float f4 = fArr[i3];
                float f5 = fArr[i3 + 1];
                int i4 = i3 - 2;
                while (i4 >= 0) {
                    float[] fArr2 = this.H;
                    float f6 = fArr2[i4];
                    if (f6 > f4) {
                        fArr2[i4 + 2] = f6;
                        fArr2[i4 + 3] = fArr2[i4 + 1];
                        i4 -= 2;
                    }
                }
                float[] fArr3 = this.H;
                fArr3[i4 + 2] = f4;
                fArr3[i4 + 3] = f5;
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.I; i6 += 2) {
                float max3 = Math.max(0.0f, this.H[i6]);
                float min = Math.min(height, this.H[i6 + 1]);
                if (min > max3) {
                    if (i5 > 0) {
                        float[] fArr4 = this.H;
                        int i7 = i5 - 1;
                        float f7 = fArr4[i7];
                        if (max3 <= f7) {
                            fArr4[i7] = Math.max(f7, min);
                        }
                    }
                    float[] fArr5 = this.H;
                    int i8 = i5 + 1;
                    fArr5[i5] = max3;
                    i5 += 2;
                    fArr5[i8] = min;
                }
            }
            this.I = i5;
            if (i5 == 0) {
                i(0.0f, 0.0f, width, height, canvas);
                return;
            }
            float[] fArr6 = this.H;
            float f8 = fArr6[0];
            float f9 = fArr6[i5 - 1];
            if (f8 > 0.0f) {
                i(0.0f, 0.0f, width, Math.min(height, f8 + f), canvas);
            }
            if (f9 < height) {
                i(0.0f, Math.max(0.0f, f9 - f), width, height, canvas);
            }
            float f10 = f8 > 0.0f ? f8 : 0.0f;
            float f11 = f9 < height ? f9 : height;
            if (f11 > f10) {
                i(0.0f, f10, Math.min(width, max + f), f11, canvas);
                il0Var = this;
                il0Var.i(Math.max(0.0f, max2 - f), f10, width, f11, canvas);
            } else {
                il0Var = this;
            }
            while (i2 < il0Var.I) {
                float[] fArr7 = il0Var.H;
                float f12 = fArr7[i2 - 1];
                float f13 = fArr7[i2];
                if (f13 > f12) {
                    float max4 = Math.max(0.0f, f12 - f);
                    float min2 = Math.min(height, f13 + f);
                    f2 = max2;
                    f3 = max;
                    il0Var.i(f3, max4, f2, min2, canvas);
                } else {
                    f2 = max2;
                    f3 = max;
                }
                i2 += 2;
                max = f3;
                max2 = f2;
            }
        } catch (Throwable th) {
            this.W = false;
            throw th;
        }
    }

    public final void m(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        if (view == null || view2 == null) {
            return;
        }
        float bottomInfoMargin = view2 instanceof n36 ? ((n36) view2).getBottomInfoMargin() : 0.0f;
        float left = view.getLeft();
        float f = this.f;
        bi9 bi9Var = this.a;
        float max = Math.max((-f) - bi9Var.getSectionsOverscanTop(), bi9.D1(view) - (z ? f : 0.0f));
        float right = view.getRight();
        float min = Math.min(bi9Var.getHeight() - (-f), (bi9.N0(view2) + (z2 ? f : 0.0f)) - bottomInfoMargin);
        RectF rectF = this.y;
        rectF.set(left, max, right, min);
        if (rectF.bottom >= rectF.top) {
            n(canvas, rectF, view.getAlpha());
        }
    }

    public final void n(Canvas canvas, RectF rectF, float f) {
        Float valueOf = Float.valueOf(0.0f);
        if (!this.W) {
            boolean z = this.V;
            Paint paint = this.w;
            if (z) {
                paint.setColor(fp2.p(this.a.getSectionColorForDecoration(), Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(r1))));
                float f2 = this.f;
                canvas.drawRoundRect(rectF, f2, f2, paint);
                return;
            }
            if (!this.L) {
                this.d.j(canvas, rectF, valueOf, valueOf, Float.valueOf(f));
                return;
            }
            paint.setColor(q(f));
            if (!this.U || f < 1.0f) {
                if (this.T) {
                    h(rectF.left, rectF.top, rectF.right, rectF.bottom, paint.getColor());
                    return;
                } else {
                    canvas.drawRect(rectF, paint);
                    return;
                }
            }
            return;
        }
        if (!this.L || rectF.left > this.X || rectF.right < this.Y) {
            return;
        }
        float f3 = rectF.top;
        float f4 = rectF.bottom;
        if (f4 > f3) {
            int i = this.I;
            int i2 = i + 2;
            float[] fArr = this.H;
            if (i2 > fArr.length) {
                float[] fArr2 = new float[fArr.length << 1];
                System.arraycopy(fArr, 0, fArr2, 0, i);
                this.H = fArr2;
                fArr = fArr2;
            }
            int i3 = this.I;
            int i4 = i3 + 1;
            this.I = i4;
            fArr[i3] = f3;
            this.I = i3 + 2;
            fArr[i4] = f4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        float[] fArr;
        View b1;
        cj9 W;
        Canvas canvas2 = canvas;
        bi9 bi9Var = this.a;
        boolean f0 = bi9Var.f0();
        RectF rectF = this.y;
        int i4 = this.e;
        float f2 = 0.0f;
        int i5 = 0;
        if (f0) {
            this.g0 = 0;
            this.i0 = 0;
            for (int i6 = 0; i6 < bi9Var.getChildCount(); i6++) {
                View childAt = bi9Var.getChildAt(i6);
                if (childAt != bi9Var.getEmptyView() && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && t(childAt)) {
                    float D1 = bi9.D1(childAt);
                    float N0 = bi9.N0(childAt);
                    cj9 W2 = bi9Var.W(childAt);
                    if (W2 == null || !W2.j() || childAt.getAlpha() >= 1.0f) {
                        if (bi9Var.o1(RecyclerView.U(childAt))) {
                        }
                        float alpha = childAt.getAlpha();
                        int i7 = this.g0;
                        i3 = i7 + 3;
                        fArr = this.f0;
                        if (i3 > fArr.length) {
                            float[] fArr2 = new float[fArr.length << 1];
                            System.arraycopy(fArr, 0, fArr2, 0, i7);
                            this.f0 = fArr2;
                            fArr = fArr2;
                        }
                        int i8 = this.g0;
                        int i9 = i8 + 1;
                        this.g0 = i9;
                        fArr[i8] = D1;
                        int i10 = i8 + 2;
                        this.g0 = i10;
                        fArr[i9] = N0;
                        this.g0 = i8 + 3;
                        fArr[i10] = alpha;
                    } else {
                        int i11 = W2.i;
                        if (i11 >= 0 && (b1 = bi9Var.b1(((int) Math.ceil(i11 / 1000.0d)) + 1)) != null && N0 > b1.getY() && t(b1) && (W = bi9Var.W(b1)) != null && !W.j()) {
                            D1 -= 1.0f;
                            N0 = b1.getY();
                            if (N0 < D1) {
                            }
                        }
                        float alpha2 = childAt.getAlpha();
                        int i72 = this.g0;
                        i3 = i72 + 3;
                        fArr = this.f0;
                        if (i3 > fArr.length) {
                        }
                        int i82 = this.g0;
                        int i92 = i82 + 1;
                        this.g0 = i92;
                        fArr[i82] = D1;
                        int i102 = i82 + 2;
                        this.g0 = i102;
                        fArr[i92] = N0;
                        this.g0 = i82 + 3;
                        fArr[i102] = alpha2;
                    }
                }
            }
            for (int i12 = 3; i12 < this.g0; i12 += 3) {
                float[] fArr3 = this.f0;
                float f3 = fArr3[i12];
                float f4 = fArr3[i12 + 1];
                float f5 = fArr3[i12 + 2];
                int i13 = i12 - 3;
                while (i13 >= 0) {
                    float[] fArr4 = this.f0;
                    float f6 = fArr4[i13];
                    if (f6 > f3) {
                        fArr4[i13 + 3] = f6;
                        fArr4[i13 + 4] = fArr4[i13 + 1];
                        fArr4[i13 + 5] = fArr4[i13 + 2];
                        i13 -= 3;
                    }
                }
                float[] fArr5 = this.f0;
                fArr5[i13 + 3] = f3;
                fArr5[i13 + 4] = f4;
                fArr5[i13 + 5] = f5;
            }
            int i14 = 0;
            while (i14 < this.g0) {
                float f7 = this.f0[i14 + 1];
                int i15 = i14 + 3;
                while (i15 < this.g0) {
                    float[] fArr6 = this.f0;
                    if (fArr6[i15] > 1.5f + f7) {
                        break;
                    }
                    f7 = Math.max(f7, fArr6[i15 + 1]);
                    i15 += 3;
                }
                float f8 = -3.4028235E38f;
                int i16 = i14;
                float f9 = -3.4028235E38f;
                float f10 = f2;
                float f11 = Float.MAX_VALUE;
                float f12 = Float.MAX_VALUE;
                while (true) {
                    f = f2;
                    if (i16 >= i15) {
                        break;
                    }
                    float[] fArr7 = this.f0;
                    float f13 = fArr7[i16];
                    float f14 = fArr7[i16 + 1];
                    float f15 = fArr7[i16 + 2];
                    f12 = Math.min(f12, f13);
                    f8 = Math.max(f8, f14);
                    f10 = Math.max(f10, f15);
                    if (f15 >= 0.99f) {
                        f11 = Math.min(f11, f13);
                        f9 = Math.max(f9, f14);
                    }
                    i16 += 3;
                    f2 = f;
                }
                if (f10 >= 0.001f) {
                    if (f11 != Float.MAX_VALUE) {
                        float f16 = f;
                        float f17 = f16;
                        while (i14 < i15) {
                            float[] fArr8 = this.f0;
                            float f18 = fArr8[i14];
                            float f19 = fArr8[i14 + 1];
                            float f20 = fArr8[i14 + 2];
                            if (f20 < 0.99f) {
                                if (f18 < f11) {
                                    f16 = Math.max(f16, (f11 - f18) * f20);
                                }
                                if (f19 > f9) {
                                    f17 = Math.max(f17, (f19 - f9) * f20);
                                }
                            }
                            i14 += 3;
                        }
                        f12 = f11 - f16;
                        f8 = f9 + f17;
                        f10 = 1.0f;
                    }
                    if (f8 > f12) {
                        rectF.set(bi9Var.getPaddingLeft() + i4, f12, (bi9Var.getWidth() - bi9Var.getPaddingRight()) - i4, f8);
                        n(canvas2, rectF, f10);
                        if (!this.W) {
                            int i17 = this.i0;
                            int i18 = i17 + 4;
                            float[] fArr9 = this.h0;
                            if (i18 > fArr9.length) {
                                float[] fArr10 = new float[fArr9.length << 1];
                                i2 = 0;
                                System.arraycopy(fArr9, 0, fArr10, 0, i17);
                                this.h0 = fArr10;
                                fArr9 = fArr10;
                            } else {
                                i2 = 0;
                            }
                            int i19 = this.i0;
                            int i20 = i19 + 1;
                            this.i0 = i20;
                            fArr9[i19] = f12;
                            int i21 = i19 + 2;
                            this.i0 = i21;
                            fArr9[i20] = f8;
                            int i22 = i19 + 3;
                            this.i0 = i22;
                            fArr9[i21] = f10;
                            this.i0 = i19 + 4;
                            fArr9[i22] = f10;
                            i14 = i15;
                            i5 = i2;
                            f2 = f;
                        }
                    }
                }
                i2 = 0;
                i14 = i15;
                i5 = i2;
                f2 = f;
            }
            i = i5;
        } else {
            i = 0;
            int i23 = -1;
            int i24 = -1;
            int i25 = 0;
            View view = null;
            View view2 = null;
            while (i25 < bi9Var.getChildCount()) {
                View childAt2 = bi9Var.getChildAt(i25);
                if (childAt2 == bi9Var.getEmptyView() || childAt2.getVisibility() != 0 || childAt2.getAlpha() <= 0.0f || !t(childAt2) || bi9Var.o1(RecyclerView.U(childAt2))) {
                    m(canvas, view, view2, r(i23, view), s(i24, view2));
                    i23 = -1;
                    i24 = -1;
                    view = null;
                    view2 = null;
                } else {
                    if (view != null && Math.abs(view2.getAlpha() - childAt2.getAlpha()) > 0.1f) {
                        m(canvas2, view, view2, r(i23, view), s(i24, view2));
                        i23 = -1;
                        view = null;
                    }
                    if (view == null) {
                        i23 = i25;
                        view = childAt2;
                    }
                    i24 = i25;
                    view2 = childAt2;
                }
                i25++;
                canvas2 = canvas;
            }
            canvas2 = canvas;
            m(canvas2, view, view2, r(i23, view), s(i24, view2));
        }
        if (bi9Var.L2 != null) {
            for (int i26 = i; i26 < bi9Var.L2.size(); i26++) {
                long longValue = ((Long) bi9Var.L2.get(i26)).longValue();
                Typeface typeface = bm.a;
                int i27 = (int) (longValue >> 32);
                int i28 = (int) longValue;
                float height = bi9Var.getHeight();
                float f21 = this.f;
                float f22 = height + f21;
                float f23 = -f21;
                for (int i29 = i; i29 < bi9Var.getChildCount(); i29++) {
                    View childAt3 = bi9Var.getChildAt(i29);
                    int U = RecyclerView.U(childAt3);
                    if (U >= i27 && U <= i28) {
                        f22 = Math.min(f22, bi9.D1(childAt3));
                        f23 = Math.max(f23, bi9.N0(childAt3));
                    }
                }
                if (f22 < f23) {
                    rectF.set(bi9Var.getPaddingLeft() + i4, f22, (bi9Var.getWidth() - bi9Var.getPaddingRight()) - i4, f23);
                    n(canvas2, rectF, 1.0f);
                }
            }
        }
    }

    public final void p(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f4 <= 0.0f) {
            return;
        }
        float min = Math.min(1.0f, f4) * this.J;
        float f5 = f3 + min;
        k(canvas, 0, f, f3, f + min, f5);
        k(canvas, 1, f2 - min, f3, f2, f5);
    }

    public final int q(float f) {
        return fp2.l(fp2.p(this.a.getSectionColorForDecoration(), Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(r0))), this.s.getColor());
    }

    public final boolean r(int i, View view) {
        if (view == null || i > 0) {
            return false;
        }
        gi9 adapter = this.a.getAdapter();
        int U = RecyclerView.U(view);
        if (adapter == null || U <= 0) {
            return false;
        }
        return ((Boolean) this.c.a(Integer.valueOf(adapter.d(U - 1)))).booleanValue();
    }

    public final boolean s(int i, View view) {
        if (view == null) {
            return false;
        }
        bi9 bi9Var = this.a;
        if (i < bi9Var.getChildCount() - 1) {
            return false;
        }
        gi9 adapter = bi9Var.getAdapter();
        int U = RecyclerView.U(view);
        if (adapter == null || U < 0 || U >= adapter.b() - 1) {
            return false;
        }
        return ((Boolean) this.c.a(Integer.valueOf(adapter.d(U + 1)))).booleanValue();
    }

    public final boolean t(View view) {
        return ((Boolean) this.b.a(view)).booleanValue();
    }

    public final boolean u(int i) {
        bi9 bi9Var = this.a;
        gi9 adapter = bi9Var.getAdapter();
        if (i < 0 || adapter == null || i >= adapter.b()) {
            return false;
        }
        View b1 = bi9Var.b1(i);
        if (b1 != null) {
            return t(b1) && !bi9Var.o1(i);
        }
        return ((Boolean) this.c.a(Integer.valueOf(adapter.d(i)))).booleanValue() && !bi9Var.o1(i);
    }
}
