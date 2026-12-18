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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ul0 extends mn9 implements cu5 {
    public final Rect H;
    public final RectF I;
    public Bitmap J;
    public float[] K;
    public int L;
    public int M;
    public float N;
    public boolean O;
    public zm9 P;
    public float[] Q;
    public int[] R;
    public short[] S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final bn9 a;
    public float a0;
    public final zvc b;
    public float b0;
    public final zvc c;
    public float[] c0;
    public final wvc d;
    public float[] d0;
    public final int e;
    public short[] e0;
    public final float f;
    public int f0;
    public int g0;
    public final boolean h;
    public boolean h0;
    public float[] i0;
    public int j0;
    public float[] k0;
    public int l0;
    public final boolean m0;
    public final Paint n = new Paint(3);
    public final Paint r = new Paint(3);
    public final Paint s = new Paint();
    public final Paint w = new Paint();
    public final Paint x;
    public final RectF y;

    public ul0(bn9 bn9Var, zvc zvcVar, zvc zvcVar2, int i, float f, wvc wvcVar, boolean z, boolean z2, zm9 zm9Var, boolean z3) {
        Paint paint = new Paint();
        this.x = paint;
        this.y = new RectF();
        this.H = new Rect();
        this.I = new RectF();
        this.K = new float[32];
        this.N = -1.0f;
        this.Q = new float[128];
        this.R = new int[64];
        this.S = new short[96];
        this.c0 = new float[128];
        this.d0 = new float[128];
        this.e0 = new short[96];
        this.i0 = new float[48];
        this.k0 = new float[32];
        this.a = bn9Var;
        this.b = zvcVar;
        this.c = zvcVar2;
        this.e = i;
        this.f = f;
        this.d = wvcVar;
        this.h = z;
        this.O = z2;
        this.P = zm9Var;
        this.m0 = z3;
        paint.setColor(-1);
    }

    @Override // cu5
    public final void a(xwb xwbVar, RectF rectF) {
        xwbVar.b = true;
    }

    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int b;
        if (t(view)) {
            int i = this.e;
            rect.right = i;
            rect.left = i;
            co9 W = recyclerView.W(view);
            gn9 adapter = recyclerView.getAdapter();
            if (W == null || adapter == null || (b = W.b()) == -1) {
                return;
            }
            if (b == 0) {
                rect.top = this.h ? i : cm.M(4.0f);
            }
            if (b == adapter.b() - 1) {
                rect.bottom = i;
            }
        }
    }

    @Override // cu5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        try {
            canvas.clipRect(rectF);
            this.Y = true;
            o(canvas);
        } finally {
            this.Y = false;
            canvas.restore();
        }
    }

    @Override // mn9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        bn9 bn9Var = this.a;
        if (recyclerView == bn9Var) {
            int sectionsBackgroundColorForDecoration = bn9Var.getSectionsBackgroundColorForDecoration();
            Paint paint = this.s;
            if (paint.getColor() != sectionsBackgroundColorForDecoration) {
                paint.setColor(sectionsBackgroundColorForDecoration);
                this.J = null;
                this.N = -1.0f;
            }
            if (!this.O) {
                o(canvas);
                return;
            }
            int ordinal = this.P.ordinal();
            if (ordinal == 0) {
                canvas.drawRect(0.0f, 0.0f, bn9Var.getWidth(), bn9Var.getHeight(), paint);
                o(canvas);
                return;
            }
            if (ordinal == 1) {
                int q = q(1.0f);
                Paint paint2 = this.w;
                paint2.setColor(q);
                canvas.drawRect(0.0f, 0.0f, bn9Var.getWidth(), bn9Var.getHeight(), paint2);
                l(canvas, 0.0f);
                this.X = true;
                o(canvas);
                this.X = false;
                return;
            }
            if (ordinal != 3) {
                l(canvas, 1.0f);
                o(canvas);
                return;
            }
            this.T = 0;
            this.U = 0;
            this.V = 0;
            this.W = true;
            l(canvas, 0.0f);
            o(canvas);
            this.W = false;
            int i = this.T;
            if (i == 0) {
                return;
            }
            canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i, this.Q, 0, null, 0, this.R, 0, this.S, 0, this.V, this.x);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    @Override // mn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        int i;
        ul0 ul0Var;
        Canvas canvas2;
        int i2;
        ul0 ul0Var2 = this;
        bn9 bn9Var = ul0Var2.a;
        if (recyclerView != bn9Var) {
            return;
        }
        float f = ul0Var2.f;
        if (f <= 0.0f || ul0Var2.m0) {
            return;
        }
        int sectionsBackgroundColorForDecoration = bn9Var.getSectionsBackgroundColorForDecoration();
        Paint paint = ul0Var2.s;
        if (paint.getColor() != sectionsBackgroundColorForDecoration) {
            paint.setColor(sectionsBackgroundColorForDecoration);
            ul0Var2.J = null;
            ul0Var2.N = -1.0f;
        }
        int max = Math.max(1, (int) Math.ceil(f));
        Bitmap bitmap = ul0Var2.J;
        Paint paint2 = ul0Var2.r;
        if (bitmap == null || ul0Var2.M != max || ul0Var2.N != f) {
            ul0Var2.M = max;
            ul0Var2.N = f;
            int i3 = max << 1;
            ul0Var2.J = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
            Canvas canvas3 = new Canvas(ul0Var2.J);
            canvas3.drawColor(paint.getColor());
            Paint paint3 = new Paint(1);
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            float f2 = max;
            canvas3.drawCircle(f2, f2, f, paint3);
            Bitmap bitmap2 = ul0Var2.J;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint2.setShader(new BitmapShader(bitmap2, tileMode, tileMode));
        }
        int i4 = -1;
        for (int i5 = 0; i5 < bn9Var.getChildCount(); i5++) {
            View childAt = bn9Var.getChildAt(i5);
            int max2 = ((childAt instanceof vm9) && childAt.getVisibility() == 0) ? Math.max(0, ((m0b) ((vm9) childAt)).getSectionContentAboveTop()) : 0;
            if (max2 > 0) {
                if (i4 < 0) {
                    i4 = canvas.save();
                }
                float C1 = bn9.C1(childAt);
                canvas.clipRect(0.0f, C1 - max2, bn9Var.getWidth(), C1, Region.Op.DIFFERENCE);
            }
        }
        boolean z = ul0Var2.O && ul0Var2.P == zm9.b;
        ul0Var2.h0 = z;
        if (z) {
            ul0Var2.f0 = 0;
            ul0Var2.g0 = 0;
        }
        if (bn9Var.f0()) {
            int paddingLeft = bn9Var.getPaddingLeft();
            int i6 = ul0Var2.e;
            float f3 = paddingLeft + i6;
            float width = (bn9Var.getWidth() - bn9Var.getPaddingRight()) - i6;
            float f4 = f * 0.2f;
            int i7 = 0;
            for (ul0 ul0Var3 = ul0Var2; i7 < ul0Var3.l0; ul0Var3 = ul0Var) {
                float[] fArr = ul0Var3.k0;
                float f5 = f3;
                float f6 = width;
                float f7 = fArr[i7];
                float f8 = fArr[i7 + 1];
                float f9 = fArr[i7 + 2];
                float f10 = fArr[i7 + 3];
                if (f4 > 0.0f && i7 > 0) {
                    f9 = Math.min(f9, xv2.j(f7, fArr[i7 - 3], f4, 1.0f, 0.0f));
                }
                float f11 = f9;
                if (f4 > 0.0f && (i2 = i7 + 4) < ul0Var3.l0) {
                    f10 = Math.min(f10, xv2.j(ul0Var3.k0[i2], f8, f4, 1.0f, 0.0f));
                }
                if (ul0Var3.v(f7)) {
                    ul0Var = this;
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    ul0Var3.p(f5, f6, f7, f11, canvas2);
                    ul0Var = this;
                }
                ul0Var.j(f5, f6, f8, f10, canvas2);
                i7 += 4;
                width = f6;
                f3 = f5;
            }
        } else {
            int i8 = 0;
            ul0 ul0Var4 = ul0Var2;
            while (i8 < bn9Var.getChildCount()) {
                View childAt2 = bn9Var.getChildAt(i8);
                co9 W = bn9Var.W(childAt2);
                int U = RecyclerView.U(childAt2);
                if (childAt2 != bn9Var.getEmptyView() && childAt2.getVisibility() == 0 && childAt2.getAlpha() > 0.0f && U != -1 && ((W == null || !W.j()) && ul0Var4.t(childAt2) && !bn9Var.n1(U))) {
                    float x = childAt2.getX();
                    float width2 = childAt2.getWidth() + x;
                    if (!ul0Var4.u(U - 1)) {
                        if ((((childAt2 instanceof vm9) && childAt2.getVisibility() == 0) ? Math.max(0, ((m0b) ((vm9) childAt2)).getSectionContentAboveTop()) : 0) <= 0) {
                            ul0Var4.p(x, width2, bn9.C1(childAt2), 1.0f, canvas);
                        }
                    }
                    if (!ul0Var4.u(U + 1)) {
                        ul0Var4.j(x, width2, bn9.M0(childAt2), 1.0f, canvas);
                    }
                }
                i8++;
                ul0Var4 = this;
            }
        }
        if (bn9Var.O2 != null) {
            for (int i9 = 0; i9 < bn9Var.O2.size(); i9++) {
                long longValue = ((Long) bn9Var.O2.get(i9)).longValue();
                Typeface typeface = cm.a;
                View a1 = bn9Var.a1((int) (longValue >> 32));
                View a12 = bn9Var.a1((int) longValue);
                if (a1 != 0) {
                    if ((((a1 instanceof vm9) && a1.getVisibility() == 0) ? Math.max(0, ((m0b) ((vm9) a1)).getSectionContentAboveTop()) : 0) <= 0) {
                        p(a1.getX(), a1.getX() + a1.getWidth(), bn9.C1(a1), 1.0f, canvas);
                    }
                }
                if (a12 != null) {
                    j(a12.getX(), a12.getWidth() + a12.getX(), bn9.M0(a12), 1.0f, canvas);
                }
            }
        }
        if (this.h0) {
            this.h0 = false;
            int i10 = this.f0;
            if (i10 != 0) {
                i = i4;
                canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i10, this.c0, 0, this.d0, 0, null, 0, this.e0, 0, this.g0, paint2);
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

    public final void h(float f, float f2, float f3, float f4, int i) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        int i2 = this.T;
        int i3 = i2 + 8;
        float[] fArr = this.Q;
        if (i3 > fArr.length) {
            float[] fArr2 = new float[fArr.length << 1];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            this.Q = fArr2;
        }
        int i4 = this.U;
        int i5 = i4 + 4;
        int[] iArr = this.R;
        if (i5 > iArr.length) {
            int[] iArr2 = new int[iArr.length << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i4);
            this.R = iArr2;
        }
        int i6 = this.V;
        int i7 = i6 + 6;
        short[] sArr = this.S;
        if (i7 > sArr.length) {
            short[] sArr2 = new short[sArr.length << 1];
            System.arraycopy(sArr, 0, sArr2, 0, i6);
            this.S = sArr2;
            sArr = sArr2;
        }
        int i8 = this.U;
        float[] fArr3 = this.Q;
        int i9 = this.T;
        int i10 = i9 + 1;
        this.T = i10;
        fArr3[i9] = f;
        int i11 = i9 + 2;
        this.T = i11;
        fArr3[i10] = f2;
        int i12 = i9 + 3;
        this.T = i12;
        fArr3[i11] = f3;
        int i13 = i9 + 4;
        this.T = i13;
        fArr3[i12] = f2;
        int i14 = i9 + 5;
        this.T = i14;
        fArr3[i13] = f;
        int i15 = i9 + 6;
        this.T = i15;
        fArr3[i14] = f4;
        int i16 = i9 + 7;
        this.T = i16;
        fArr3[i15] = f3;
        this.T = i9 + 8;
        fArr3[i16] = f4;
        int[] iArr3 = this.R;
        int i17 = i8 + 1;
        this.U = i17;
        iArr3[i8] = i;
        int i18 = i8 + 2;
        this.U = i18;
        iArr3[i17] = i;
        int i19 = i8 + 3;
        this.U = i19;
        iArr3[i18] = i;
        this.U = i8 + 4;
        iArr3[i19] = i;
        int i20 = this.V;
        int i21 = i20 + 1;
        this.V = i21;
        sArr[i20] = (short) i8;
        int i22 = i20 + 2;
        this.V = i22;
        short s = (short) i17;
        sArr[i21] = s;
        int i23 = i20 + 3;
        this.V = i23;
        short s2 = (short) i18;
        sArr[i22] = s2;
        int i24 = i20 + 4;
        this.V = i24;
        sArr[i23] = s2;
        int i25 = i20 + 5;
        this.V = i25;
        sArr[i24] = s;
        this.V = i20 + 6;
        sArr[i25] = (short) i19;
    }

    public final void i(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f3 <= f || f4 <= f2) {
            return;
        }
        boolean z = this.W;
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
        float min = Math.min(1.0f, f4) * this.M;
        float f5 = f3 - min;
        k(f, f5, f + min, f3, 2, canvas);
        k(f2 - min, f5, f2, f3, 3, canvas);
    }

    public final void k(float f, float f2, float f3, float f4, int i, Canvas canvas) {
        int i2 = (i & 1) == 0 ? 0 : this.M;
        int i3 = i < 2 ? 0 : this.M;
        boolean z = this.h0;
        int i4 = this.M;
        if (!z) {
            Rect rect = this.H;
            rect.set(i2, i3, i2 + i4, i4 + i3);
            RectF rectF = this.I;
            rectF.set(f, f2, f3, f4);
            canvas.drawBitmap(this.J, rect, rectF, this.n);
            return;
        }
        float f5 = i2;
        float f6 = i3;
        float f7 = i2 + i4;
        float f8 = i3 + i4;
        int i5 = this.f0;
        int i6 = i5 + 8;
        float[] fArr = this.c0;
        if (i6 > fArr.length) {
            int length = fArr.length << 1;
            float[] fArr2 = new float[length];
            float[] fArr3 = new float[length];
            System.arraycopy(fArr, 0, fArr2, 0, i5);
            System.arraycopy(this.d0, 0, fArr3, 0, this.f0);
            this.c0 = fArr2;
            this.d0 = fArr3;
        }
        int i7 = this.g0;
        int i8 = i7 + 6;
        short[] sArr = this.e0;
        if (i8 > sArr.length) {
            short[] sArr2 = new short[sArr.length << 1];
            System.arraycopy(sArr, 0, sArr2, 0, i7);
            this.e0 = sArr2;
            sArr = sArr2;
        }
        int i9 = this.f0;
        int i10 = i9 >> 1;
        float[] fArr4 = this.c0;
        fArr4[i9] = f;
        float[] fArr5 = this.d0;
        int i11 = i9 + 1;
        this.f0 = i11;
        fArr5[i9] = f5;
        fArr4[i11] = f2;
        int i12 = i9 + 2;
        this.f0 = i12;
        fArr5[i11] = f6;
        fArr4[i12] = f3;
        int i13 = i9 + 3;
        this.f0 = i13;
        fArr5[i12] = f7;
        fArr4[i13] = f2;
        int i14 = i9 + 4;
        this.f0 = i14;
        fArr5[i13] = f6;
        fArr4[i14] = f;
        int i15 = i9 + 5;
        this.f0 = i15;
        fArr5[i14] = f5;
        fArr4[i15] = f4;
        int i16 = i9 + 6;
        this.f0 = i16;
        fArr5[i15] = f8;
        fArr4[i16] = f3;
        int i17 = i9 + 7;
        this.f0 = i17;
        fArr5[i16] = f7;
        fArr4[i17] = f4;
        this.f0 = i9 + 8;
        fArr5[i17] = f8;
        int i18 = this.g0;
        int i19 = i18 + 1;
        this.g0 = i19;
        sArr[i18] = (short) i10;
        int i20 = i18 + 2;
        this.g0 = i20;
        short s = (short) (i10 + 1);
        sArr[i19] = s;
        int i21 = i18 + 3;
        this.g0 = i21;
        short s2 = (short) (i10 + 2);
        sArr[i20] = s2;
        int i22 = i18 + 4;
        this.g0 = i22;
        sArr[i21] = s2;
        int i23 = i18 + 5;
        this.g0 = i23;
        sArr[i22] = s;
        this.g0 = i18 + 6;
        sArr[i23] = (short) (i10 + 3);
    }

    public final void l(Canvas canvas, float f) {
        ul0 ul0Var;
        float f2;
        float f3;
        bn9 bn9Var = this.a;
        float width = bn9Var.getWidth();
        float height = bn9Var.getHeight();
        int paddingLeft = bn9Var.getPaddingLeft();
        int i = this.e;
        float max = Math.max(0.0f, Math.min(width, paddingLeft + i));
        float z = cyb.z(width - bn9Var.getPaddingRight(), i, width, max);
        if (max >= z) {
            i(0.0f, 0.0f, width, height, canvas);
            return;
        }
        this.L = 0;
        this.a0 = max;
        this.b0 = z;
        this.Z = true;
        try {
            o(canvas);
            this.Z = false;
            int i2 = 2;
            for (int i3 = 2; i3 < this.L; i3 += 2) {
                float[] fArr = this.K;
                float f4 = fArr[i3];
                float f5 = fArr[i3 + 1];
                int i4 = i3 - 2;
                while (i4 >= 0) {
                    float[] fArr2 = this.K;
                    float f6 = fArr2[i4];
                    if (f6 > f4) {
                        fArr2[i4 + 2] = f6;
                        fArr2[i4 + 3] = fArr2[i4 + 1];
                        i4 -= 2;
                    }
                }
                float[] fArr3 = this.K;
                fArr3[i4 + 2] = f4;
                fArr3[i4 + 3] = f5;
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.L; i6 += 2) {
                float max2 = Math.max(0.0f, this.K[i6]);
                float min = Math.min(height, this.K[i6 + 1]);
                if (min > max2) {
                    if (i5 > 0) {
                        float[] fArr4 = this.K;
                        int i7 = i5 - 1;
                        float f7 = fArr4[i7];
                        if (max2 <= f7) {
                            fArr4[i7] = Math.max(f7, min);
                        }
                    }
                    float[] fArr5 = this.K;
                    int i8 = i5 + 1;
                    fArr5[i5] = max2;
                    i5 += 2;
                    fArr5[i8] = min;
                }
            }
            this.L = i5;
            if (i5 == 0) {
                i(0.0f, 0.0f, width, height, canvas);
                return;
            }
            float[] fArr6 = this.K;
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
                ul0Var = this;
                ul0Var.i(Math.max(0.0f, z - f), f10, width, f11, canvas);
            } else {
                ul0Var = this;
            }
            while (i2 < ul0Var.L) {
                float[] fArr7 = ul0Var.K;
                float f12 = fArr7[i2 - 1];
                float f13 = fArr7[i2];
                if (f13 > f12) {
                    float max3 = Math.max(0.0f, f12 - f);
                    float min2 = Math.min(height, f13 + f);
                    f2 = z;
                    f3 = max;
                    ul0Var.i(f3, max3, f2, min2, canvas);
                } else {
                    f2 = z;
                    f3 = max;
                }
                i2 += 2;
                max = f3;
                z = f2;
            }
        } catch (Throwable th) {
            this.Z = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        boolean z3;
        if (view == 0 || view2 == null) {
            return;
        }
        float bottomInfoMargin = view2 instanceof h86 ? ((h86) view2).getBottomInfoMargin() : 0.0f;
        float left = view.getLeft();
        float f = this.f;
        bn9 bn9Var = this.a;
        float max = Math.max((-f) - bn9Var.getSectionsOverscanTop(), bn9.C1(view) - (z ? f : 0.0f));
        float right = view.getRight();
        float min = Math.min(bn9Var.getHeight() - (-f), (bn9.M0(view2) + (z2 ? f : 0.0f)) - bottomInfoMargin);
        RectF rectF = this.y;
        rectF.set(left, max, right, min);
        if (rectF.bottom >= rectF.top) {
            if (!this.m0) {
                n(canvas, rectF, view.getAlpha());
                return;
            }
            if (this.Z) {
                return;
            }
            int U = RecyclerView.U(view);
            int U2 = RecyclerView.U(view2);
            boolean z4 = false;
            if (!z && !u(U - 1)) {
                if ((((view instanceof vm9) && view.getVisibility() == 0) ? Math.max(0, ((m0b) ((vm9) view)).getSectionContentAboveTop()) : 0) <= 0) {
                    z3 = true;
                    if (!z2 && !u(U2 + 1)) {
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

    public final void n(Canvas canvas, RectF rectF, float f) {
        Float valueOf = Float.valueOf(0.0f);
        if (!this.Z) {
            boolean z = this.Y;
            Paint paint = this.w;
            if (z) {
                paint.setColor(lq2.o(this.a.getSectionColorForDecoration(), Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(r1))));
                float f2 = this.f;
                canvas.drawRoundRect(rectF, f2, f2, paint);
                return;
            }
            if (!this.O) {
                this.d.k(canvas, rectF, valueOf, valueOf, Float.valueOf(f));
                return;
            }
            paint.setColor(q(f));
            if (!this.X || f < 1.0f) {
                if (this.W) {
                    h(rectF.left, rectF.top, rectF.right, rectF.bottom, paint.getColor());
                    return;
                } else {
                    canvas.drawRect(rectF, paint);
                    return;
                }
            }
            return;
        }
        if (!this.O || rectF.left > this.a0 || rectF.right < this.b0) {
            return;
        }
        float f3 = rectF.top;
        float f4 = rectF.bottom;
        if (f4 > f3) {
            int i = this.L;
            int i2 = i + 2;
            float[] fArr = this.K;
            if (i2 > fArr.length) {
                float[] fArr2 = new float[fArr.length << 1];
                System.arraycopy(fArr, 0, fArr2, 0, i);
                this.K = fArr2;
                fArr = fArr2;
            }
            int i3 = this.L;
            int i4 = i3 + 1;
            this.L = i4;
            fArr[i3] = f3;
            this.L = i3 + 2;
            fArr[i4] = f4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
    
        if (r6 < r5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        if (r7.n1(androidx.recyclerview.widget.RecyclerView.U(r3)) == false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(Canvas canvas) {
        RectF rectF;
        float f;
        float f2;
        RectF rectF2;
        float f3;
        RectF rectF3;
        float f4;
        View a1;
        co9 W;
        bn9 bn9Var = this.a;
        boolean f0 = bn9Var.f0();
        boolean z = this.m0;
        RectF rectF4 = this.y;
        int i = this.e;
        float f5 = this.f;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (f0) {
            this.j0 = 0;
            this.l0 = 0;
            int i2 = 0;
            while (i2 < bn9Var.getChildCount()) {
                View childAt = bn9Var.getChildAt(i2);
                if (childAt != bn9Var.getEmptyView() && childAt.getVisibility() == 0 && childAt.getAlpha() > f7 && t(childAt)) {
                    float C1 = bn9.C1(childAt);
                    float M0 = bn9.M0(childAt);
                    co9 W2 = bn9Var.W(childAt);
                    if (W2 != null && W2.j() && childAt.getAlpha() < 1.0f) {
                        int i3 = W2.i;
                        if (i3 >= 0 && (a1 = bn9Var.a1(((int) Math.ceil(i3 / 1000.0d)) + 1)) != null && M0 > a1.getY() && t(a1) && (W = bn9Var.W(a1)) != null && !W.j()) {
                            C1 -= 1.0f;
                            M0 = a1.getY();
                        }
                        float alpha = childAt.getAlpha();
                        int i4 = this.j0;
                        int i5 = i4 + 3;
                        float[] fArr = this.i0;
                        f4 = f7;
                        if (i5 > fArr.length) {
                            float[] fArr2 = new float[fArr.length << 1];
                            System.arraycopy(fArr, 0, fArr2, 0, i4);
                            this.i0 = fArr2;
                            fArr = fArr2;
                        }
                        int i6 = this.j0;
                        int i7 = i6 + 1;
                        this.j0 = i7;
                        fArr[i6] = C1;
                        int i8 = i6 + 2;
                        this.j0 = i8;
                        fArr[i7] = M0;
                        this.j0 = i6 + 3;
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
            for (int i9 = 3; i9 < this.j0; i9 += 3) {
                float[] fArr3 = this.i0;
                float f8 = fArr3[i9];
                float f9 = fArr3[i9 + 1];
                float f10 = fArr3[i9 + 2];
                int i10 = i9 - 3;
                while (i10 >= 0) {
                    float[] fArr4 = this.i0;
                    float f11 = fArr4[i10];
                    if (f11 > f8) {
                        fArr4[i10 + 3] = f11;
                        fArr4[i10 + 4] = fArr4[i10 + 1];
                        fArr4[i10 + 5] = fArr4[i10 + 2];
                        i10 -= 3;
                    }
                }
                float[] fArr5 = this.i0;
                fArr5[i10 + 3] = f8;
                fArr5[i10 + 4] = f9;
                fArr5[i10 + 5] = f10;
            }
            int i11 = 0;
            while (i11 < this.j0) {
                float f12 = this.i0[i11 + 1];
                int i12 = i11 + 3;
                while (i12 < this.j0) {
                    float[] fArr6 = this.i0;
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
                    float[] fArr7 = this.i0;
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
                            float[] fArr8 = this.i0;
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
                        rectF4.set(bn9Var.getPaddingLeft() + i, f17, (bn9Var.getWidth() - bn9Var.getPaddingRight()) - i, f13);
                        if (!z) {
                            rectF3 = rectF4;
                            n(canvas, rectF3, f15);
                            if (!this.Z) {
                                int i17 = this.l0;
                                int i18 = i17 + 4;
                                float[] fArr9 = this.k0;
                                if (i18 > fArr9.length) {
                                    float[] fArr10 = new float[fArr9.length << 1];
                                    System.arraycopy(fArr9, 0, fArr10, 0, i17);
                                    this.k0 = fArr10;
                                    fArr9 = fArr10;
                                }
                                int i19 = this.l0;
                                int i20 = i19 + 1;
                                this.l0 = i20;
                                fArr9[i19] = f17;
                                int i21 = i19 + 2;
                                this.l0 = i21;
                                fArr9[i20] = f13;
                                int i22 = i19 + 3;
                                this.l0 = i22;
                                fArr9[i21] = f15;
                                this.l0 = i19 + 4;
                                fArr9[i22] = f15;
                            }
                        } else if (!this.Z) {
                            RectF rectF5 = rectF4;
                            this.d.k(canvas, rectF5, Float.valueOf(v(f17) ? f2 : f5 * f15), Float.valueOf(f5 * f15), Float.valueOf(f15));
                            rectF3 = rectF5;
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
            while (i23 < bn9Var.getChildCount()) {
                View childAt2 = bn9Var.getChildAt(i23);
                if (childAt2 == bn9Var.getEmptyView() || childAt2.getVisibility() != 0 || childAt2.getAlpha() <= 0.0f || !t(childAt2) || bn9Var.n1(RecyclerView.U(childAt2))) {
                    m(canvas, view, view2, r(i24, view), s(i25, view2));
                    i24 = -1;
                    i25 = -1;
                    view = null;
                    view2 = null;
                } else {
                    if (view != null && Math.abs(view2.getAlpha() - childAt2.getAlpha()) > 0.1f) {
                        m(canvas2, view, view2, r(i24, view), s(i25, view2));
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
            m(canvas, view, view2, r(i24, view), s(i25, view2));
        }
        if (bn9Var.O2 != null) {
            int i26 = 0;
            while (i26 < bn9Var.O2.size()) {
                long longValue = ((Long) bn9Var.O2.get(i26)).longValue();
                Typeface typeface = cm.a;
                int i27 = (int) (longValue >> 32);
                int i28 = (int) longValue;
                float height = bn9Var.getHeight() + f5;
                float f28 = -f5;
                for (int i29 = 0; i29 < bn9Var.getChildCount(); i29++) {
                    View childAt3 = bn9Var.getChildAt(i29);
                    int U = RecyclerView.U(childAt3);
                    if (U >= i27 && U <= i28) {
                        height = Math.min(height, bn9.C1(childAt3));
                        f28 = Math.max(f28, bn9.M0(childAt3));
                    }
                }
                if (height < f28) {
                    rectF.set(bn9Var.getPaddingLeft() + i, height, (bn9Var.getWidth() - bn9Var.getPaddingRight()) - i, f28);
                    if (!z) {
                        rectF2 = rectF;
                        f3 = f;
                        n(canvas, rectF2, f3);
                        i26++;
                        f = f3;
                        rectF = rectF2;
                    } else if (!this.Z) {
                        rectF2 = rectF;
                        this.d.k(canvas, rectF2, Float.valueOf(v(height) ? f2 : f5), Float.valueOf(f5), Float.valueOf(f));
                        f3 = f;
                        i26++;
                        f = f3;
                        rectF = rectF2;
                    }
                }
                rectF2 = rectF;
                f3 = f;
                i26++;
                f = f3;
                rectF = rectF2;
            }
        }
    }

    public final void p(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f4 <= 0.0f) {
            return;
        }
        float min = Math.min(1.0f, f4) * this.M;
        float f5 = f3 + min;
        k(f, f3, f + min, f5, 0, canvas);
        k(f2 - min, f3, f2, f5, 1, canvas);
    }

    public final int q(float f) {
        return lq2.k(lq2.o(this.a.getSectionColorForDecoration(), Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(r0))), this.s.getColor());
    }

    public final boolean r(int i, View view) {
        if (view == null || i > 0) {
            return false;
        }
        gn9 adapter = this.a.getAdapter();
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
        bn9 bn9Var = this.a;
        if (i < bn9Var.getChildCount() - 1) {
            return false;
        }
        gn9 adapter = bn9Var.getAdapter();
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
        bn9 bn9Var = this.a;
        gn9 adapter = bn9Var.getAdapter();
        if (i < 0 || adapter == null || i >= adapter.b()) {
            return false;
        }
        View a1 = bn9Var.a1(i);
        if (a1 != null) {
            return t(a1) && !bn9Var.n1(i);
        }
        return ((Boolean) this.c.a(Integer.valueOf(adapter.d(i)))).booleanValue() && !bn9Var.n1(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean v(float f) {
        int i = 0;
        while (true) {
            bn9 bn9Var = this.a;
            if (i >= bn9Var.getChildCount()) {
                return false;
            }
            View childAt = bn9Var.getChildAt(i);
            if ((((childAt instanceof vm9) && childAt.getVisibility() == 0) ? Math.max(0, ((m0b) ((vm9) childAt)).getSectionContentAboveTop()) : 0) > 0 && Math.abs(bn9.C1(childAt) - f) < 1.0f) {
                return true;
            }
            i++;
        }
    }
}
