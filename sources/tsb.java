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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tsb implements wqb {
    public wqb a;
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
    public final /* synthetic */ stb l;
    public final /* synthetic */ stb m;

    public tsb(stb stbVar) {
        this.m = stbVar;
        this.l = stbVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(hm.L(Math.max(16, rha.S0) - 2));
        textPaint2.setTextSize(hm.L(Math.max(16, rha.S0) - 2));
        textPaint3.setTextSize(hm.L(15.0f));
        textPaint3.setTypeface(hm.o());
        paint.setColor(352321536);
    }

    @Override // wqb
    public final boolean a() {
        ktb ktbVar = this.m.r1;
        if (ktbVar != null) {
            return ktbVar.a();
        }
        ktb ktbVar2 = this.l.r1;
        if (ktbVar2 != null) {
            return ktbVar2.a();
        }
        wqb wqbVar = this.a;
        return wqbVar != null ? wqbVar.a() : brb.I.o();
    }

    @Override // wqb
    public final void b(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            brb.q(f, f2, i, i2);
        } else {
            brb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // wqb
    public final ColorFilter c() {
        return brb.v3;
    }

    @Override // wqb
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
                wqb wqbVar = this.a;
                return wqbVar != null ? wqbVar.d(str) : brb.T0(str);
        }
    }

    @Override // wqb
    public final boolean e() {
        return rha.D0;
    }

    @Override // wqb
    public final int f(int i) {
        return h(i);
    }

    @Override // wqb
    public final boolean g() {
        wqb wqbVar = this.a;
        return wqbVar != null ? wqbVar.g() : brb.b1();
    }

    @Override // wqb
    public final Drawable getDrawable(String str) {
        wqb wqbVar = this.a;
        return wqbVar != null ? wqbVar.getDrawable(str) : brb.P0(str);
    }

    @Override // wqb
    public final int h(int i) {
        wqb wqbVar = this.a;
        return wqbVar != null ? wqbVar.h(i) : brb.w0(null, i, false);
    }

    @Override // wqb
    public final int j(int i) {
        wqb wqbVar = this.a;
        return wqbVar != null ? wqbVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        int i = brb.cd;
        int h = h(i);
        int h2 = h(brb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof lj7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && rha.o() != 0 && ga6.e(32)) {
            Bitmap bitmap = z ? ((lj7) drawable).k : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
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
            int i2 = brb.Zc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(brb.ad);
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
            if (((lj7) drawable).q >= 0.0f) {
                colorMatrix.setSaturation(1.6f);
                hm.l2(colorMatrix, a() ? 0.97f : 0.92f);
                hm.h(colorMatrix, a() ? 0.12f : -0.06f);
            } else {
                colorMatrix.setSaturation(1.1f);
                hm.l2(colorMatrix, a() ? 0.4f : 0.8f);
                hm.h(colorMatrix, a() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            hm.l2(colorMatrix, a() ? 0.9f : 0.84f);
            hm.h(colorMatrix, a() ? -0.04f : 0.06f);
        }
        if (z) {
            float f2 = ((lj7) drawable).q;
            if (f != null) {
                f2 = f.floatValue();
            }
            if (f2 >= 0.0f) {
                colorMatrix.setSaturation(1.8f);
                hm.l2(colorMatrix, 0.97f);
                hm.h(colorMatrix, 0.03f);
            } else {
                colorMatrix.setSaturation(0.5f);
                hm.l2(colorMatrix, 0.35f);
                hm.h(colorMatrix, 0.03f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            hm.l2(colorMatrix, 0.97f);
            hm.h(colorMatrix, 0.06f);
        }
        paint.setShader(this.j);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paint.setAlpha(op7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        hm.l2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(op7.d4);
    }

    @Override // wqb
    public final void i(int i, int i2) {
    }
}
