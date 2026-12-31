// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class f45 implements j45 {
    public static final tk4 s = new tk4((byte) 26);
    public final Paint a;
    public final d45 b;
    public final hh2 c;
    public e45 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public f45() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new d45();
        this.c = new hh2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        d45 d45Var = this.b;
        Matrix matrix = d45Var.a;
        if (bitmap != null) {
            return d45Var.a(this.d, bitmap, this.h, this.n);
        }
        matrix.reset();
        return matrix;
    }

    public final void b(Bitmap bitmap) {
        if (this.f != bitmap) {
            this.f = bitmap;
            Paint paint = this.a;
            paint.setShader(null);
            this.e = null;
            if (bitmap != null) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
            }
        }
    }

    public final void c(Matrix matrix) {
        hh2 hh2Var = this.c;
        ((Matrix) hh2Var.c).set(matrix);
        hh2Var.b++;
        this.d = hh2Var;
    }

    @Override // j45
    public final void d(Paint paint, float f, float f2, float f3, float f4, float f5) {
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled()) {
            paint.setShader(null);
            paint.setColor(0);
            return;
        }
        c45 c45Var = ((paint.getShader() instanceof c45) && ((c45) paint.getShader()).a == this.f) ? (c45) paint.getShader() : new c45(this.f);
        Matrix matrix = c45Var.c;
        matrix.set(c45Var.b.a(this.d, this.f, f, f2));
        matrix.postTranslate(-f3, -f4);
        c45Var.setLocalMatrix(matrix);
        paint.setShader(c45Var);
        paint.setFilterBitmap(true);
        paint.setColor(-16777216);
        paint.setAlpha(of4.e(f5, ws7.d4));
    }

    @Override // b45
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled() || (bitmapShader = this.e) == null) {
            return;
        }
        bitmapShader.setLocalMatrix(a());
        canvas.drawRect(f, f2, f3, f4, this.a);
    }
}
