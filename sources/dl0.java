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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dl0 extends oe9 implements hn5 {
    public final Rect E;
    public final RectF F;
    public Bitmap G;
    public float[] H;
    public int I;
    public int J;
    public float K;
    public boolean L;
    public ae9 M;
    public float[] N;
    public int[] O;
    public short[] P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public float[] W;
    public float[] X;
    public short[] Y;
    public int Z;
    public final ce9 a;
    public int a0;
    public final nkc b;
    public boolean b0;
    public final nkc c;
    public float[] c0;
    public final kkc d;
    public int d0;
    public final int e;
    public float[] e0;
    public final float f;
    public int f0;
    public final boolean g0;
    public final boolean h;
    public final Paint n = new Paint(3);
    public final Paint r = new Paint(3);
    public final Paint s = new Paint();
    public final Paint w = new Paint();
    public final Paint x;
    public final RectF y;

    public dl0(ce9 ce9Var, nkc nkcVar, nkc nkcVar2, int i, float f, kkc kkcVar, boolean z, boolean z2, ae9 ae9Var, boolean z3) {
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
        this.W = new float[128];
        this.X = new float[128];
        this.Y = new short[96];
        this.c0 = new float[48];
        this.e0 = new float[32];
        this.a = ce9Var;
        this.b = nkcVar;
        this.c = nkcVar2;
        this.e = i;
        this.f = f;
        this.d = kkcVar;
        this.h = z;
        this.L = z2;
        this.M = ae9Var;
        this.g0 = z3;
        paint.setColor(-1);
    }

    @Override // hn5
    public final void a(imb imbVar, RectF rectF) {
        imbVar.b = true;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        int b;
        if (u(view)) {
            int i = this.e;
            rect.right = i;
            rect.left = i;
            ef9 U = recyclerView.U(view);
            ie9 adapter = recyclerView.getAdapter();
            if (U == null || adapter == null || (b = U.b()) == -1) {
                return;
            }
            if (b == 0) {
                rect.top = this.h ? i : ul.M(4.0f);
            }
            if (b == adapter.b() - 1) {
                rect.bottom = i;
            }
        }
    }

    @Override // oe9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        ce9 ce9Var = this.a;
        if (recyclerView == ce9Var) {
            int sectionsBackgroundColorForDecoration = ce9Var.getSectionsBackgroundColorForDecoration();
            Paint paint = this.s;
            if (paint.getColor() != sectionsBackgroundColorForDecoration) {
                paint.setColor(sectionsBackgroundColorForDecoration);
                this.G = null;
                this.K = -1.0f;
            }
            if (!this.L) {
                p(canvas);
                return;
            }
            int ordinal = this.M.ordinal();
            if (ordinal == 0) {
                canvas.drawRect(0.0f, 0.0f, ce9Var.getWidth(), ce9Var.getHeight(), paint);
                p(canvas);
                return;
            }
            if (ordinal == 1) {
                int r = r(1.0f);
                Paint paint2 = this.w;
                paint2.setColor(r);
                canvas.drawRect(0.0f, 0.0f, ce9Var.getWidth(), ce9Var.getHeight(), paint2);
                m(canvas, 0.0f);
                this.U = true;
                p(canvas);
                this.U = false;
                return;
            }
            if (ordinal != 3) {
                m(canvas, 1.0f);
                p(canvas);
                return;
            }
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = true;
            m(canvas, 0.0f);
            p(canvas);
            this.T = false;
            int i = this.Q;
            if (i == 0) {
                return;
            }
            canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i, this.N, 0, null, 0, this.O, 0, this.P, 0, this.S, this.x);
        }
    }

    @Override // hn5
    public final void f(Canvas canvas, RectF rectF) {
        canvas.save();
        try {
            canvas.clipRect(rectF);
            this.V = true;
            p(canvas);
        } finally {
            this.V = false;
            canvas.restore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    @Override // oe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        int i;
        dl0 dl0Var;
        Canvas canvas2;
        int i2;
        dl0 dl0Var2 = this;
        ce9 ce9Var = dl0Var2.a;
        if (recyclerView != ce9Var) {
            return;
        }
        float f = dl0Var2.f;
        if (f <= 0.0f || dl0Var2.g0) {
            return;
        }
        int sectionsBackgroundColorForDecoration = ce9Var.getSectionsBackgroundColorForDecoration();
        Paint paint = dl0Var2.s;
        if (paint.getColor() != sectionsBackgroundColorForDecoration) {
            paint.setColor(sectionsBackgroundColorForDecoration);
            dl0Var2.G = null;
            dl0Var2.K = -1.0f;
        }
        int max = Math.max(1, (int) Math.ceil(f));
        Bitmap bitmap = dl0Var2.G;
        Paint paint2 = dl0Var2.r;
        if (bitmap == null || dl0Var2.J != max || dl0Var2.K != f) {
            dl0Var2.J = max;
            dl0Var2.K = f;
            int i3 = max << 1;
            dl0Var2.G = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
            Canvas canvas3 = new Canvas(dl0Var2.G);
            canvas3.drawColor(paint.getColor());
            Paint paint3 = new Paint(1);
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            float f2 = max;
            canvas3.drawCircle(f2, f2, f, paint3);
            Bitmap bitmap2 = dl0Var2.G;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint2.setShader(new BitmapShader(bitmap2, tileMode, tileMode));
        }
        int i4 = -1;
        for (int i5 = 0; i5 < ce9Var.getChildCount(); i5++) {
            View childAt = ce9Var.getChildAt(i5);
            int max2 = ((childAt instanceof wd9) && childAt.getVisibility() == 0) ? Math.max(0, ((oqa) ((wd9) childAt)).getSectionContentAboveTop()) : 0;
            if (max2 > 0) {
                if (i4 < 0) {
                    i4 = canvas.save();
                }
                float C1 = ce9.C1(childAt);
                canvas.clipRect(0.0f, C1 - max2, ce9Var.getWidth(), C1, Region.Op.DIFFERENCE);
            }
        }
        boolean z = dl0Var2.L && dl0Var2.M == ae9.b;
        dl0Var2.b0 = z;
        if (z) {
            dl0Var2.Z = 0;
            dl0Var2.a0 = 0;
        }
        if (ce9Var.d0()) {
            int paddingLeft = ce9Var.getPaddingLeft();
            int i6 = dl0Var2.e;
            float f3 = paddingLeft + i6;
            float width = (ce9Var.getWidth() - ce9Var.getPaddingRight()) - i6;
            float f4 = f * 0.2f;
            int i7 = 0;
            for (dl0 dl0Var3 = dl0Var2; i7 < dl0Var3.f0; dl0Var3 = dl0Var) {
                float[] fArr = dl0Var3.e0;
                float f5 = f3;
                float f6 = width;
                float f7 = fArr[i7];
                float f8 = fArr[i7 + 1];
                float f9 = fArr[i7 + 2];
                float f10 = fArr[i7 + 3];
                if (f4 > 0.0f && i7 > 0) {
                    f9 = Math.min(f9, gu2.h(f7, fArr[i7 - 3], f4, 1.0f, 0.0f));
                }
                float f11 = f9;
                if (f4 > 0.0f && (i2 = i7 + 4) < dl0Var3.f0) {
                    f10 = Math.min(f10, gu2.h(dl0Var3.e0[i2], f8, f4, 1.0f, 0.0f));
                }
                if (dl0Var3.w(f7)) {
                    dl0Var = this;
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    dl0Var3.q(f5, f6, f7, f11, canvas2);
                    dl0Var = this;
                }
                dl0Var.k(f5, f6, f8, f10, canvas2);
                i7 += 4;
                width = f6;
                f3 = f5;
            }
        } else {
            int i8 = 0;
            dl0 dl0Var4 = dl0Var2;
            while (i8 < ce9Var.getChildCount()) {
                View childAt2 = ce9Var.getChildAt(i8);
                ef9 U = ce9Var.U(childAt2);
                int S = RecyclerView.S(childAt2);
                if (childAt2 != ce9Var.getEmptyView() && childAt2.getVisibility() == 0 && childAt2.getAlpha() > 0.0f && S != -1 && ((U == null || !U.j()) && dl0Var4.u(childAt2) && !ce9Var.n1(S))) {
                    float x = childAt2.getX();
                    float width2 = childAt2.getWidth() + x;
                    if (!dl0Var4.v(S - 1)) {
                        if ((((childAt2 instanceof wd9) && childAt2.getVisibility() == 0) ? Math.max(0, ((oqa) ((wd9) childAt2)).getSectionContentAboveTop()) : 0) <= 0) {
                            dl0Var4.q(x, width2, ce9.C1(childAt2), 1.0f, canvas);
                        }
                    }
                    if (!dl0Var4.v(S + 1)) {
                        dl0Var4.k(x, width2, ce9.L0(childAt2), 1.0f, canvas);
                    }
                }
                i8++;
                dl0Var4 = this;
            }
        }
        if (ce9Var.L2 != null) {
            for (int i9 = 0; i9 < ce9Var.L2.size(); i9++) {
                long longValue = ((Long) ce9Var.L2.get(i9)).longValue();
                Typeface typeface = ul.a;
                View Z0 = ce9Var.Z0((int) (longValue >> 32));
                View Z02 = ce9Var.Z0((int) longValue);
                if (Z0 != 0) {
                    if ((((Z0 instanceof wd9) && Z0.getVisibility() == 0) ? Math.max(0, ((oqa) ((wd9) Z0)).getSectionContentAboveTop()) : 0) <= 0) {
                        q(Z0.getX(), Z0.getX() + Z0.getWidth(), ce9.C1(Z0), 1.0f, canvas);
                    }
                }
                if (Z02 != null) {
                    k(Z02.getX(), Z02.getWidth() + Z02.getX(), ce9.L0(Z02), 1.0f, canvas);
                }
            }
        }
        if (this.b0) {
            this.b0 = false;
            int i10 = this.Z;
            if (i10 != 0) {
                i = i4;
                canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i10, this.W, 0, this.X, 0, null, 0, this.Y, 0, this.a0, paint2);
                if (i < 0) {
                    canvas.restoreToCount(i);
                    return;
                }
                return;
            }
        }
        i = i4;
        if (i < 0) {
        }
    }

    public final void h(float f, float f2) {
        if (f2 <= f) {
            return;
        }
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
        fArr[i3] = f;
        this.I = i3 + 2;
        fArr[i4] = f2;
    }

    public final void i(float f, float f2, float f3, float f4, int i) {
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

    public final void j(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        boolean z = this.T;
        Paint paint = this.s;
        if (z) {
            i(f, f2, f3, f4, paint.getColor());
        } else {
            canvas.drawRect(f, f2, f3, f4, paint);
        }
    }

    public final void k(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f4 <= 0.0f) {
            return;
        }
        float min = Math.min(1.0f, f4) * this.J;
        float f5 = f3 - min;
        l(canvas, 2, f, f5, f + min, f3);
        l(canvas, 3, f2 - min, f5, f2, f3);
    }

    public final void l(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        int i2 = (i & 1) == 0 ? 0 : this.J;
        int i3 = i < 2 ? 0 : this.J;
        boolean z = this.b0;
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
        int i5 = this.Z;
        int i6 = i5 + 8;
        float[] fArr = this.W;
        if (i6 > fArr.length) {
            int length = fArr.length << 1;
            float[] fArr2 = new float[length];
            float[] fArr3 = new float[length];
            System.arraycopy(fArr, 0, fArr2, 0, i5);
            System.arraycopy(this.X, 0, fArr3, 0, this.Z);
            this.W = fArr2;
            this.X = fArr3;
        }
        int i7 = this.a0;
        int i8 = i7 + 6;
        short[] sArr = this.Y;
        if (i8 > sArr.length) {
            short[] sArr2 = new short[sArr.length << 1];
            System.arraycopy(sArr, 0, sArr2, 0, i7);
            this.Y = sArr2;
            sArr = sArr2;
        }
        int i9 = this.Z;
        int i10 = i9 >> 1;
        float[] fArr4 = this.W;
        fArr4[i9] = f;
        float[] fArr5 = this.X;
        int i11 = i9 + 1;
        this.Z = i11;
        fArr5[i9] = f5;
        fArr4[i11] = f2;
        int i12 = i9 + 2;
        this.Z = i12;
        fArr5[i11] = f6;
        fArr4[i12] = f3;
        int i13 = i9 + 3;
        this.Z = i13;
        fArr5[i12] = f7;
        fArr4[i13] = f2;
        int i14 = i9 + 4;
        this.Z = i14;
        fArr5[i13] = f6;
        fArr4[i14] = f;
        int i15 = i9 + 5;
        this.Z = i15;
        fArr5[i14] = f5;
        fArr4[i15] = f4;
        int i16 = i9 + 6;
        this.Z = i16;
        fArr5[i15] = f8;
        fArr4[i16] = f3;
        int i17 = i9 + 7;
        this.Z = i17;
        fArr5[i16] = f7;
        fArr4[i17] = f4;
        this.Z = i9 + 8;
        fArr5[i17] = f8;
        int i18 = this.a0;
        int i19 = i18 + 1;
        this.a0 = i19;
        sArr[i18] = (short) i10;
        int i20 = i18 + 2;
        this.a0 = i20;
        short s = (short) (i10 + 1);
        sArr[i19] = s;
        int i21 = i18 + 3;
        this.a0 = i21;
        short s2 = (short) (i10 + 2);
        sArr[i20] = s2;
        int i22 = i18 + 4;
        this.a0 = i22;
        sArr[i21] = s2;
        int i23 = i18 + 5;
        this.a0 = i23;
        sArr[i22] = s;
        this.a0 = i18 + 6;
        sArr[i23] = (short) (i10 + 3);
    }

    public final void m(Canvas canvas, float f) {
        dl0 dl0Var;
        float f2;
        float f3;
        ce9 ce9Var = this.a;
        float width = ce9Var.getWidth();
        float height = ce9Var.getHeight();
        int paddingLeft = ce9Var.getPaddingLeft();
        int i = this.e;
        float max = Math.max(0.0f, Math.min(width, paddingLeft + i));
        float max2 = Math.max(max, Math.min(width, (width - ce9Var.getPaddingRight()) - i));
        if (max >= max2) {
            j(0.0f, 0.0f, width, height, canvas);
            return;
        }
        this.I = 0;
        for (int i2 = 0; i2 < ce9Var.getChildCount(); i2++) {
            View childAt = ce9Var.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            ef9 U = ce9Var.U(childAt);
            if (childAt != ce9Var.getEmptyView() && childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f && ((!ce9Var.d0() || U == null || !U.j() || childAt.getAlpha() >= 1.0f) && u(childAt) && !ce9Var.n1(S))) {
                float C1 = ce9.C1(childAt);
                float L0 = ce9.L0(childAt);
                if (childAt instanceof z06) {
                    L0 -= ((z06) childAt).getBottomInfoMargin();
                }
                h(C1, L0);
            }
        }
        if (ce9Var.L2 != null) {
            for (int i3 = 0; i3 < ce9Var.L2.size(); i3++) {
                long longValue = ((Long) ce9Var.L2.get(i3)).longValue();
                Typeface typeface = ul.a;
                int i4 = (int) (longValue >> 32);
                int i5 = (int) longValue;
                float f4 = height;
                float f5 = 0.0f;
                for (int i6 = 0; i6 < ce9Var.getChildCount(); i6++) {
                    View childAt2 = ce9Var.getChildAt(i6);
                    int S2 = RecyclerView.S(childAt2);
                    if (S2 >= i4 && S2 <= i5) {
                        f4 = Math.min(f4, ce9.C1(childAt2));
                        f5 = Math.max(f5, ce9.L0(childAt2));
                    }
                }
                h(f4, f5);
            }
        }
        int i7 = 2;
        for (int i8 = 2; i8 < this.I; i8 += 2) {
            float[] fArr = this.H;
            float f6 = fArr[i8];
            float f7 = fArr[i8 + 1];
            int i9 = i8 - 2;
            while (i9 >= 0) {
                float[] fArr2 = this.H;
                float f8 = fArr2[i9];
                if (f8 > f6) {
                    fArr2[i9 + 2] = f8;
                    fArr2[i9 + 3] = fArr2[i9 + 1];
                    i9 -= 2;
                }
            }
            float[] fArr3 = this.H;
            fArr3[i9 + 2] = f6;
            fArr3[i9 + 3] = f7;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.I; i11 += 2) {
            float max3 = Math.max(0.0f, this.H[i11]);
            float min = Math.min(height, this.H[i11 + 1]);
            if (min > max3) {
                if (i10 > 0) {
                    float[] fArr4 = this.H;
                    int i12 = i10 - 1;
                    float f9 = fArr4[i12];
                    if (max3 <= f9 + f) {
                        fArr4[i12] = Math.max(f9, min);
                    }
                }
                float[] fArr5 = this.H;
                int i13 = i10 + 1;
                fArr5[i10] = max3;
                i10 += 2;
                fArr5[i13] = min;
            }
        }
        this.I = i10;
        if (i10 == 0) {
            j(0.0f, 0.0f, width, height, canvas);
            return;
        }
        float[] fArr6 = this.H;
        float f10 = fArr6[0];
        float f11 = fArr6[i10 - 1];
        if (f10 > 0.0f) {
            j(0.0f, 0.0f, width, Math.min(height, f10 + f), canvas);
        }
        if (f11 < height) {
            j(0.0f, Math.max(0.0f, f11 - f), width, height, canvas);
        }
        float f12 = f10 > 0.0f ? f10 : 0.0f;
        float f13 = f11 < height ? f11 : height;
        if (f13 > f12) {
            j(0.0f, f12, Math.min(width, max + f), f13, canvas);
            dl0Var = this;
            dl0Var.j(Math.max(0.0f, max2 - f), f12, width, f13, canvas);
        } else {
            dl0Var = this;
        }
        while (i7 < dl0Var.I) {
            float[] fArr7 = dl0Var.H;
            float f14 = fArr7[i7 - 1];
            float f15 = fArr7[i7];
            if (f15 > f14) {
                float max4 = Math.max(0.0f, f14 - f);
                float min2 = Math.min(height, f15 + f);
                f2 = max;
                f3 = max2;
                dl0Var.j(f2, max4, f3, min2, canvas);
            } else {
                f2 = max;
                f3 = max2;
            }
            i7 += 2;
            dl0Var = this;
            max = f2;
            max2 = f3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        boolean z3;
        if (view == 0 || view2 == null) {
            return;
        }
        float bottomInfoMargin = view2 instanceof z06 ? ((z06) view2).getBottomInfoMargin() : 0.0f;
        float left = view.getLeft();
        float f = this.f;
        ce9 ce9Var = this.a;
        float max = Math.max((-f) - ce9Var.getSectionsOverscanTop(), ce9.C1(view) - (z ? f : 0.0f));
        float right = view.getRight();
        float min = Math.min(ce9Var.getHeight() - (-f), (ce9.L0(view2) + (z2 ? f : 0.0f)) - bottomInfoMargin);
        RectF rectF = this.y;
        rectF.set(left, max, right, min);
        if (rectF.bottom >= rectF.top) {
            if (!this.g0) {
                o(canvas, rectF, view.getAlpha());
                return;
            }
            int S = RecyclerView.S(view);
            int S2 = RecyclerView.S(view2);
            boolean z4 = false;
            if (!z && !v(S - 1)) {
                if ((((view instanceof wd9) && view.getVisibility() == 0) ? Math.max(0, ((oqa) ((wd9) view)).getSectionContentAboveTop()) : 0) <= 0) {
                    z3 = true;
                    if (!z2 && !v(S2 + 1)) {
                        z4 = true;
                    }
                    this.d.k(canvas, rectF, Float.valueOf(!z3 ? f : 0.0f), Float.valueOf(z4 ? f : 0.0f), Float.valueOf(view.getAlpha()));
                }
            }
            z3 = false;
            if (!z2) {
                z4 = true;
            }
            this.d.k(canvas, rectF, Float.valueOf(!z3 ? f : 0.0f), Float.valueOf(z4 ? f : 0.0f), Float.valueOf(view.getAlpha()));
        }
    }

    public final void o(Canvas canvas, RectF rectF, float f) {
        Float valueOf = Float.valueOf(0.0f);
        boolean z = this.V;
        Paint paint = this.w;
        if (z) {
            paint.setColor(qo2.o(this.a.getSectionColorForDecoration(), Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(r1))));
            float f2 = this.f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
            return;
        }
        if (!this.L) {
            this.d.k(canvas, rectF, valueOf, valueOf, Float.valueOf(f));
            return;
        }
        paint.setColor(r(f));
        if (!this.U || f < 1.0f) {
            if (this.T) {
                i(rectF.left, rectF.top, rectF.right, rectF.bottom, paint.getColor());
            } else {
                canvas.drawRect(rectF, paint);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
    
        if (r6 < r5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r7.n1(androidx.recyclerview.widget.RecyclerView.S(r3)) == false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Canvas canvas) {
        RectF rectF;
        float f;
        float f2;
        RectF rectF2;
        float f3;
        RectF rectF3;
        float f4;
        View Z0;
        ef9 U;
        ce9 ce9Var = this.a;
        boolean d0 = ce9Var.d0();
        boolean z = this.g0;
        RectF rectF4 = this.y;
        int i = this.e;
        float f5 = this.f;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (d0) {
            this.d0 = 0;
            this.f0 = 0;
            int i2 = 0;
            while (i2 < ce9Var.getChildCount()) {
                View childAt = ce9Var.getChildAt(i2);
                if (childAt != ce9Var.getEmptyView() && childAt.getVisibility() == 0 && childAt.getAlpha() > f7 && u(childAt)) {
                    float C1 = ce9.C1(childAt);
                    float L0 = ce9.L0(childAt);
                    ef9 U2 = ce9Var.U(childAt);
                    if (U2 != null && U2.j() && childAt.getAlpha() < 1.0f) {
                        int i3 = U2.i;
                        if (i3 >= 0 && (Z0 = ce9Var.Z0(((int) Math.ceil(i3 / 1000.0d)) + 1)) != null && L0 > Z0.getY() && u(Z0) && (U = ce9Var.U(Z0)) != null && !U.j()) {
                            C1 -= 1.0f;
                            L0 = Z0.getY();
                        }
                        float alpha = childAt.getAlpha();
                        int i4 = this.d0;
                        int i5 = i4 + 3;
                        float[] fArr = this.c0;
                        f4 = f7;
                        if (i5 > fArr.length) {
                            float[] fArr2 = new float[fArr.length << 1];
                            System.arraycopy(fArr, 0, fArr2, 0, i4);
                            this.c0 = fArr2;
                            fArr = fArr2;
                        }
                        int i6 = this.d0;
                        int i7 = i6 + 1;
                        this.d0 = i7;
                        fArr[i6] = C1;
                        int i8 = i6 + 2;
                        this.d0 = i8;
                        fArr[i7] = L0;
                        this.d0 = i6 + 3;
                        fArr[i8] = alpha;
                    }
                    i2++;
                    f7 = f4;
                }
                f4 = f7;
                i2++;
                f7 = f4;
            }
            f2 = f7;
            for (int i9 = 3; i9 < this.d0; i9 += 3) {
                float[] fArr3 = this.c0;
                float f8 = fArr3[i9];
                float f9 = fArr3[i9 + 1];
                float f10 = fArr3[i9 + 2];
                int i10 = i9 - 3;
                while (i10 >= 0) {
                    float[] fArr4 = this.c0;
                    float f11 = fArr4[i10];
                    if (f11 > f8) {
                        fArr4[i10 + 3] = f11;
                        fArr4[i10 + 4] = fArr4[i10 + 1];
                        fArr4[i10 + 5] = fArr4[i10 + 2];
                        i10 -= 3;
                    }
                }
                float[] fArr5 = this.c0;
                fArr5[i10 + 3] = f8;
                fArr5[i10 + 4] = f9;
                fArr5[i10 + 5] = f10;
            }
            int i11 = 0;
            while (i11 < this.d0) {
                float f12 = this.c0[i11 + 1];
                int i12 = i11 + 3;
                while (i12 < this.d0) {
                    float[] fArr6 = this.c0;
                    if (fArr6[i12] > 1.5f + f12) {
                        break;
                    }
                    f12 = Math.max(f12, fArr6[i12 + 1]);
                    i12 += 3;
                }
                float f13 = -3.4028235E38f;
                int i13 = i11;
                float f14 = -3.4028235E38f;
                float f15 = f2;
                float f16 = Float.MAX_VALUE;
                float f17 = Float.MAX_VALUE;
                while (i13 < i12) {
                    float f18 = f6;
                    float[] fArr7 = this.c0;
                    float f19 = fArr7[i13];
                    int i14 = i11;
                    float f20 = fArr7[i13 + 1];
                    float f21 = fArr7[i13 + 2];
                    f17 = Math.min(f17, f19);
                    f13 = Math.max(f13, f20);
                    f15 = Math.max(f15, f21);
                    if (f21 >= 0.99f) {
                        f16 = Math.min(f16, f19);
                        f14 = Math.max(f14, f20);
                    }
                    i13 += 3;
                    f6 = f18;
                    i11 = i14;
                }
                int i15 = i11;
                float f22 = f6;
                if (f15 >= 0.001f) {
                    if (f16 != Float.MAX_VALUE) {
                        float f23 = f2;
                        float f24 = f23;
                        for (int i16 = i15; i16 < i12; i16 += 3) {
                            float[] fArr8 = this.c0;
                            float f25 = fArr8[i16];
                            float f26 = fArr8[i16 + 1];
                            float f27 = fArr8[i16 + 2];
                            if (f27 < 0.99f) {
                                if (f25 < f16) {
                                    f23 = Math.max(f23, (f16 - f25) * f27);
                                }
                                if (f26 > f14) {
                                    f24 = Math.max(f24, (f26 - f14) * f27);
                                }
                            }
                        }
                        f17 = f16 - f23;
                        f13 = f14 + f24;
                        f15 = f22;
                    }
                    if (f13 > f17) {
                        rectF4.set(ce9Var.getPaddingLeft() + i, f17, (ce9Var.getWidth() - ce9Var.getPaddingRight()) - i, f13);
                        if (z) {
                            RectF rectF5 = rectF4;
                            this.d.k(canvas, rectF5, Float.valueOf(w(f17) ? f2 : f5 * f15), Float.valueOf(f5 * f15), Float.valueOf(f15));
                            rectF3 = rectF5;
                        } else {
                            rectF3 = rectF4;
                            o(canvas, rectF3, f15);
                            int i17 = this.f0;
                            int i18 = i17 + 4;
                            float[] fArr9 = this.e0;
                            if (i18 > fArr9.length) {
                                float[] fArr10 = new float[fArr9.length << 1];
                                System.arraycopy(fArr9, 0, fArr10, 0, i17);
                                this.e0 = fArr10;
                                fArr9 = fArr10;
                            }
                            int i19 = this.f0;
                            int i20 = i19 + 1;
                            this.f0 = i20;
                            fArr9[i19] = f17;
                            int i21 = i19 + 2;
                            this.f0 = i21;
                            fArr9[i20] = f13;
                            int i22 = i19 + 3;
                            this.f0 = i22;
                            fArr9[i21] = f15;
                            this.f0 = i19 + 4;
                            fArr9[i22] = f15;
                        }
                        rectF4 = rectF3;
                        i11 = i12;
                        f6 = f22;
                    }
                }
                rectF3 = rectF4;
                rectF4 = rectF3;
                i11 = i12;
                f6 = f22;
            }
            rectF = rectF4;
            f = f6;
        } else {
            Canvas canvas2 = canvas;
            rectF = rectF4;
            f = 1.0f;
            f2 = 0.0f;
            int i23 = 0;
            int i24 = -1;
            int i25 = -1;
            View view = null;
            View view2 = null;
            while (i23 < ce9Var.getChildCount()) {
                View childAt2 = ce9Var.getChildAt(i23);
                if (childAt2 == ce9Var.getEmptyView() || childAt2.getVisibility() != 0 || childAt2.getAlpha() <= 0.0f || !u(childAt2) || ce9Var.n1(RecyclerView.S(childAt2))) {
                    n(canvas, view, view2, s(i24, view), t(i25, view2));
                    i24 = -1;
                    i25 = -1;
                    view = null;
                    view2 = null;
                } else {
                    if (view != null && Math.abs(view2.getAlpha() - childAt2.getAlpha()) > 0.1f) {
                        n(canvas2, view, view2, s(i24, view), t(i25, view2));
                        i24 = -1;
                        view = null;
                    }
                    if (view == null) {
                        i24 = i23;
                        view = childAt2;
                    }
                    i25 = i23;
                    view2 = childAt2;
                }
                i23++;
                canvas2 = canvas;
            }
            n(canvas, view, view2, s(i24, view), t(i25, view2));
        }
        if (ce9Var.L2 != null) {
            int i26 = 0;
            while (i26 < ce9Var.L2.size()) {
                long longValue = ((Long) ce9Var.L2.get(i26)).longValue();
                Typeface typeface = ul.a;
                int i27 = (int) (longValue >> 32);
                int i28 = (int) longValue;
                float height = ce9Var.getHeight() + f5;
                float f28 = -f5;
                for (int i29 = 0; i29 < ce9Var.getChildCount(); i29++) {
                    View childAt3 = ce9Var.getChildAt(i29);
                    int S = RecyclerView.S(childAt3);
                    if (S >= i27 && S <= i28) {
                        height = Math.min(height, ce9.C1(childAt3));
                        f28 = Math.max(f28, ce9.L0(childAt3));
                    }
                }
                if (height < f28) {
                    rectF.set(ce9Var.getPaddingLeft() + i, height, (ce9Var.getWidth() - ce9Var.getPaddingRight()) - i, f28);
                    if (z) {
                        rectF2 = rectF;
                        this.d.k(canvas, rectF2, Float.valueOf(w(height) ? f2 : f5), Float.valueOf(f5), Float.valueOf(f));
                    } else {
                        rectF2 = rectF;
                        f3 = f;
                        o(canvas, rectF2, f3);
                        i26++;
                        f = f3;
                        rectF = rectF2;
                    }
                } else {
                    rectF2 = rectF;
                }
                f3 = f;
                i26++;
                f = f3;
                rectF = rectF2;
            }
        }
    }

    public final void q(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f4 <= 0.0f) {
            return;
        }
        float min = Math.min(1.0f, f4) * this.J;
        float f5 = f3 + min;
        l(canvas, 0, f, f3, f + min, f5);
        l(canvas, 1, f2 - min, f3, f2, f5);
    }

    public final int r(float f) {
        return qo2.k(qo2.o(this.a.getSectionColorForDecoration(), Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(r0))), this.s.getColor());
    }

    public final boolean s(int i, View view) {
        if (view == null || i > 0) {
            return false;
        }
        ie9 adapter = this.a.getAdapter();
        int S = RecyclerView.S(view);
        if (adapter == null || S <= 0) {
            return false;
        }
        return ((Boolean) this.c.a(Integer.valueOf(adapter.d(S - 1)))).booleanValue();
    }

    public final boolean t(int i, View view) {
        if (view == null) {
            return false;
        }
        ce9 ce9Var = this.a;
        if (i < ce9Var.getChildCount() - 1) {
            return false;
        }
        ie9 adapter = ce9Var.getAdapter();
        int S = RecyclerView.S(view);
        if (adapter == null || S < 0 || S >= adapter.b() - 1) {
            return false;
        }
        return ((Boolean) this.c.a(Integer.valueOf(adapter.d(S + 1)))).booleanValue();
    }

    public final boolean u(View view) {
        return ((Boolean) this.b.a(view)).booleanValue();
    }

    public final boolean v(int i) {
        ce9 ce9Var = this.a;
        ie9 adapter = ce9Var.getAdapter();
        if (i < 0 || adapter == null || i >= adapter.b()) {
            return false;
        }
        View Z0 = ce9Var.Z0(i);
        if (Z0 != null) {
            return u(Z0) && !ce9Var.n1(i);
        }
        return ((Boolean) this.c.a(Integer.valueOf(adapter.d(i)))).booleanValue() && !ce9Var.n1(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w(float f) {
        int i = 0;
        while (true) {
            ce9 ce9Var = this.a;
            if (i >= ce9Var.getChildCount()) {
                return false;
            }
            View childAt = ce9Var.getChildAt(i);
            if ((((childAt instanceof wd9) && childAt.getVisibility() == 0) ? Math.max(0, ((oqa) ((wd9) childAt)).getSectionContentAboveTop()) : 0) > 0 && Math.abs(ce9.C1(childAt) - f) < 1.0f) {
                return true;
            }
            i++;
        }
    }
}
