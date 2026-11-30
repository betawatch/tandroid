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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gsb implements kqb {
    public kqb a;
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
    public final /* synthetic */ ftb l;
    public final /* synthetic */ ftb m;

    public gsb(ftb ftbVar) {
        this.m = ftbVar;
        this.l = ftbVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(gl.M(Math.max(16, kha.S0) - 2));
        textPaint2.setTextSize(gl.M(Math.max(16, kha.S0) - 2));
        textPaint3.setTextSize(gl.M(15.0f));
        textPaint3.setTypeface(gl.o());
        paint.setColor(352321536);
    }

    @Override // kqb
    public final boolean a() {
        xsb xsbVar = this.m.r1;
        if (xsbVar != null) {
            return xsbVar.a();
        }
        xsb xsbVar2 = this.l.r1;
        if (xsbVar2 != null) {
            return xsbVar2.a();
        }
        kqb kqbVar = this.a;
        return kqbVar != null ? kqbVar.a() : pqb.I.o();
    }

    @Override // kqb
    public final void b(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            pqb.q(f, f2, i, i2);
        } else {
            pqb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // kqb
    public final ColorFilter c() {
        return pqb.v3;
    }

    @Override // kqb
    public final Paint d(String str) {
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
                kqb kqbVar = this.a;
                return kqbVar != null ? kqbVar.d(str) : pqb.T0(str);
        }
    }

    @Override // kqb
    public final boolean e() {
        return kha.D0;
    }

    @Override // kqb
    public final int f(int i) {
        return h(i);
    }

    @Override // kqb
    public final boolean g() {
        kqb kqbVar = this.a;
        return kqbVar != null ? kqbVar.g() : pqb.b1();
    }

    @Override // kqb
    public final Drawable getDrawable(String str) {
        kqb kqbVar = this.a;
        return kqbVar != null ? kqbVar.getDrawable(str) : pqb.P0(str);
    }

    @Override // kqb
    public final int h(int i) {
        kqb kqbVar = this.a;
        return kqbVar != null ? kqbVar.h(i) : pqb.w0(null, i, false);
    }

    @Override // kqb
    public final int j(int i) {
        kqb kqbVar = this.a;
        return kqbVar != null ? kqbVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        int i = pqb.cd;
        int h = h(i);
        int h2 = h(pqb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof pi7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && kha.o() != 0 && l96.e(32)) {
            Bitmap bitmap = z ? ((pi7) drawable).k : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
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
            int i2 = pqb.Zc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(pqb.ad);
        }
        Paint paint = this.c;
        paint.setColor(h);
        Paint paint2 = this.d;
        paint2.setColor(h2);
        if (this.j == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            paint.setColorFilter(null);
            paint.setShader(null);
            paint2.setColorFilter(null);
            paint2.setShader(null);
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        if (z) {
            if (((pi7) drawable).q >= 0.0f) {
                colorMatrix.setSaturation(1.6f);
                gl.m2(colorMatrix, a() ? 0.97f : 0.92f);
                gl.h(colorMatrix, a() ? 0.12f : -0.06f);
            } else {
                colorMatrix.setSaturation(1.1f);
                gl.m2(colorMatrix, a() ? 0.4f : 0.8f);
                gl.h(colorMatrix, a() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            gl.m2(colorMatrix, a() ? 0.9f : 0.84f);
            gl.h(colorMatrix, a() ? -0.04f : 0.06f);
        }
        if (z) {
            float f2 = ((pi7) drawable).q;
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
        paint.setAlpha(ep7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        gl.m2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(ep7.d4);
    }

    @Override // kqb
    public final void i(int i, int i2) {
    }
}
