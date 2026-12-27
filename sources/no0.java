// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class no0 extends Drawable implements hrd {
    public final Paint H;
    public int I;
    public boolean J;
    public int K;
    public final Paint a;
    public final eo0 b;
    public final Matrix c;
    public LinearGradient d;
    public final Matrix e;
    public LinearGradient f;
    public BitmapShader h;
    public ComposeShader n;
    public final Matrix r;
    public final Paint s;
    public Bitmap w;
    public int x;
    public boolean y;

    public no0(eo0 eo0Var) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = new Matrix();
        this.e = new Matrix();
        this.r = new Matrix();
        Paint paint2 = new Paint(1);
        this.s = paint2;
        jp jpVar = new jp(this, (byte) 1);
        this.H = new Paint(1);
        this.K = e38.d4;
        this.b = eo0Var;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint2.setFilterBitmap(true);
        b(an.M(40.0f), false);
        eo0Var.setCallback(jpVar);
    }

    public static LinearGradient a(int i, boolean z) {
        int alpha = Color.alpha(i);
        return z ? new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{gr2.p(i, 0), gr2.p(i, (alpha * 96) / e38.H4), gr2.p(i, (alpha * e38.F2) / e38.H4), gr2.p(i, (alpha * e38.I3) / e38.H4)}, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{gr2.p(i, 0), gr2.p(i, (alpha * 96) / e38.d4), gr2.p(i, (alpha * e38.F2) / e38.d4), gr2.p(i, (alpha * e38.I3) / e38.d4), gr2.p(i, (alpha * e38.d4) / e38.d4)}, (float[]) null, Shader.TileMode.CLAMP);
    }

    public final void b(int i, boolean z) {
        if (this.x == i && this.y == z) {
            return;
        }
        this.x = i;
        this.y = z;
        LinearGradient a = a(-16777216, z);
        this.d = a;
        this.a.setShader(a);
        this.H.setShader(null);
        Matrix matrix = this.c;
        matrix.reset();
        matrix.setScale(1.0f, i);
        if (i < 0) {
            matrix.postTranslate(0.0f, -i);
        }
        this.d.setLocalMatrix(matrix);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int height;
        int i;
        boolean z;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || this.K == 0) {
            return;
        }
        eo0 eo0Var = this.b;
        wa5 w = eo0.w(eo0Var.r);
        if (!this.J) {
            boolean z2 = w instanceof bb5;
            Matrix matrix = this.c;
            Matrix matrix2 = this.e;
            if (z2) {
                int i2 = ((bb5) w).b;
                int i3 = this.I;
                Paint paint = this.H;
                if (i3 != i2 || this.f == null) {
                    LinearGradient a = a(i2, this.y);
                    this.f = a;
                    this.I = i2;
                    paint.setShader(a);
                }
                height = this.x < 0 ? bounds.height() + this.x : 0;
                matrix2.set(matrix);
                matrix2.postTranslate(bounds.left, bounds.top + height);
                this.f.setLocalMatrix(matrix2);
                paint.setAlpha(this.K);
                canvas.drawRect(bounds, paint);
                return;
            }
            if ((w instanceof ab5) && (i = Build.VERSION.SDK_INT) >= 28) {
                ab5 ab5Var = (ab5) w;
                Bitmap bitmap = ab5Var.f;
                if (bitmap != null) {
                    boolean z3 = true;
                    if (this.I != -16777216 || this.f == null) {
                        this.f = a(-16777216, this.y);
                        this.I = -16777216;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.h == null || this.w != bitmap) {
                        this.w = bitmap;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                        this.h = bitmapShader;
                        if (i >= 33) {
                            bitmapShader.setFilterMode(2);
                        }
                    } else {
                        z3 = z;
                    }
                    Paint paint2 = this.s;
                    if (z3 || this.n == null) {
                        ComposeShader composeShader = new ComposeShader(this.h, this.f, PorterDuff.Mode.DST_IN);
                        this.n = composeShader;
                        paint2.setShader(composeShader);
                    }
                    height = this.x < 0 ? bounds.height() + this.x : 0;
                    matrix2.set(matrix);
                    matrix2.postTranslate(bounds.left, bounds.top + height);
                    this.f.setLocalMatrix(matrix2);
                    Matrix a2 = ab5Var.a();
                    Matrix matrix3 = this.r;
                    matrix3.set(a2);
                    matrix3.postTranslate(-eo0Var.d, -eo0Var.e);
                    this.h.setLocalMatrix(matrix3);
                    paint2.setAlpha(this.K);
                    canvas.drawRect(bounds, paint2);
                    return;
                }
                return;
            }
        }
        int saveLayerAlpha = canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, this.K);
        height = this.x < 0 ? bounds.height() + this.x : 0;
        eo0Var.draw(canvas);
        canvas.translate(bounds.left, bounds.top + height);
        canvas.drawRect(0.0f, -height, bounds.width(), bounds.height() - height, this.a);
        canvas.restoreToCount(saveLayerAlpha);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.K;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.b.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.K = i;
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.b.updateColors();
            invalidateSelf();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
