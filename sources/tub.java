// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tub implements ysb {
    public ysb a;
    public final SparseIntArray b = new SparseIntArray();
    public final Paint c = new Paint(3);
    public final Paint d = new Paint(3);
    public final Paint e;
    public final TextPaint f;
    public final TextPaint g;
    public final TextPaint h;
    public Bitmap i;
    public BitmapShader j;
    public Matrix k;
    public final /* synthetic */ svb l;
    public final /* synthetic */ svb m;

    public tub(svb svbVar) {
        this.m = svbVar;
        this.l = svbVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(gl.M(Math.max(16, vja.S0) - 2));
        textPaint2.setTextSize(gl.M(Math.max(16, vja.S0) - 2));
        textPaint3.setTextSize(gl.M(15.0f));
        textPaint3.setTypeface(gl.o());
        paint.setColor(352321536);
    }

    public final void a(Drawable drawable, Drawable drawable2, Float f) {
        int i = ctb.cd;
        int i2 = i(i);
        int i3 = i(ctb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof tk7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && vja.o() != 0 && mb6.e(32)) {
            Bitmap bitmap = z ? ((tk7) drawable).k : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
            if (this.i != bitmap) {
                this.i = bitmap;
                Bitmap bitmap2 = this.i;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.j = new BitmapShader(bitmap2, tileMode, tileMode);
                if (this.k == null) {
                    this.k = new Matrix();
                }
            }
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.h.setColor(-1);
        } else {
            this.i = null;
            this.j = null;
            int i4 = ctb.Zc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(ctb.ad);
        }
        Paint paint = this.c;
        paint.setColor(i2);
        Paint paint2 = this.d;
        paint2.setColor(i3);
        if (this.j == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            paint.setColorFilter(null);
            paint.setShader(null);
            paint2.setColorFilter(null);
            paint2.setShader(null);
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        if (z) {
            if (((tk7) drawable).q >= 0.0f) {
                colorMatrix.setSaturation(1.6f);
                gl.m2(colorMatrix, b() ? 0.97f : 0.92f);
                gl.h(colorMatrix, b() ? 0.12f : -0.06f);
            } else {
                colorMatrix.setSaturation(1.1f);
                gl.m2(colorMatrix, b() ? 0.4f : 0.8f);
                gl.h(colorMatrix, b() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            gl.m2(colorMatrix, b() ? 0.9f : 0.84f);
            gl.h(colorMatrix, b() ? -0.04f : 0.06f);
        }
        if (z) {
            float f2 = ((tk7) drawable).q;
            if (f != null) {
                f2 = f.floatValue();
            }
            if (f2 >= 0.0f) {
                colorMatrix.setSaturation(1.8f);
                gl.m2(colorMatrix, 0.97f);
                gl.h(colorMatrix, 0.03f);
            } else {
                colorMatrix.setSaturation(0.5f);
                gl.m2(colorMatrix, 0.35f);
                gl.h(colorMatrix, 0.03f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            gl.m2(colorMatrix, 0.97f);
            gl.h(colorMatrix, 0.06f);
        }
        paint.setShader(this.j);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paint.setAlpha(nr7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        gl.m2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(nr7.d4);
    }

    @Override // ysb
    public final boolean b() {
        kvb kvbVar = this.m.r1;
        if (kvbVar != null) {
            return kvbVar.b();
        }
        kvb kvbVar2 = this.l.r1;
        if (kvbVar2 != null) {
            return kvbVar2.b();
        }
        ysb ysbVar = this.a;
        return ysbVar != null ? ysbVar.b() : ctb.I.o();
    }

    @Override // ysb
    public final void c(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            ctb.q(f, f2, i, i2);
        } else {
            ctb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // ysb
    public final ColorFilter d() {
        return ctb.v3;
    }

    @Override // ysb
    public final Paint e(String str) {
        str.getClass();
        switch (str) {
            case "paintChatActionText2":
                return this.g;
            case "paintChatActionBackground":
                return this.c;
            case "paintChatBotButton":
                return this.h;
            case "paintChatActionBackgroundDarken":
                return this.e;
            case "paintChatActionBackgroundSelected":
                return this.d;
            case "paintChatActionText":
                return this.f;
            default:
                ysb ysbVar = this.a;
                return ysbVar != null ? ysbVar.e(str) : ctb.T0(str);
        }
    }

    @Override // ysb
    public final boolean f() {
        return vja.D0;
    }

    @Override // ysb
    public final int g(int i) {
        return i(i);
    }

    @Override // ysb
    public final Drawable getDrawable(String str) {
        ysb ysbVar = this.a;
        return ysbVar != null ? ysbVar.getDrawable(str) : ctb.P0(str);
    }

    @Override // ysb
    public final boolean h() {
        ysb ysbVar = this.a;
        return ysbVar != null ? ysbVar.h() : ctb.b1();
    }

    @Override // ysb
    public final int i(int i) {
        ysb ysbVar = this.a;
        return ysbVar != null ? ysbVar.i(i) : ctb.w0(null, i, false);
    }

    @Override // ysb
    public final int k(int i) {
        ysb ysbVar = this.a;
        return ysbVar != null ? ysbVar.k(i) : i(i);
    }

    @Override // ysb
    public final void j(int i, int i2) {
    }
}
