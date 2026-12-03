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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ovb implements stb {
    public stb a;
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
    public final /* synthetic */ nwb l;
    public final /* synthetic */ nwb m;

    public ovb(nwb nwbVar) {
        this.m = nwbVar;
        this.l = nwbVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(ol.M(Math.max(16, mka.R0) - 2));
        textPaint2.setTextSize(ol.M(Math.max(16, mka.R0) - 2));
        textPaint3.setTextSize(ol.M(15.0f));
        textPaint3.setTypeface(ol.o());
        paint.setColor(352321536);
    }

    public final void a(Drawable drawable, Drawable drawable2, Float f) {
        int i = xtb.cd;
        int i2 = i(i);
        int i3 = i(xtb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof nl7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && mka.o() != 0 && gc6.e(32)) {
            Bitmap bitmap = z ? ((nl7) drawable).h : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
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
            int i4 = xtb.Zc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(xtb.ad);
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
            if (((nl7) drawable).o >= 0.0f) {
                colorMatrix.setSaturation(1.6f);
                ol.m2(colorMatrix, b() ? 0.97f : 0.92f);
                ol.h(colorMatrix, b() ? 0.12f : -0.06f);
            } else {
                colorMatrix.setSaturation(1.1f);
                ol.m2(colorMatrix, b() ? 0.4f : 0.8f);
                ol.h(colorMatrix, b() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            ol.m2(colorMatrix, b() ? 0.9f : 0.84f);
            ol.h(colorMatrix, b() ? -0.04f : 0.06f);
        }
        if (z) {
            float f2 = ((nl7) drawable).o;
            if (f != null) {
                f2 = f.floatValue();
            }
            if (f2 >= 0.0f) {
                colorMatrix.setSaturation(1.8f);
                ol.m2(colorMatrix, 0.97f);
                ol.h(colorMatrix, 0.03f);
            } else {
                colorMatrix.setSaturation(0.5f);
                ol.m2(colorMatrix, 0.35f);
                ol.h(colorMatrix, 0.03f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            ol.m2(colorMatrix, 0.97f);
            ol.h(colorMatrix, 0.06f);
        }
        paint.setShader(this.j);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paint.setAlpha(es7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        ol.m2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(es7.d4);
    }

    @Override // stb
    public final boolean b() {
        fwb fwbVar = this.m.r1;
        if (fwbVar != null) {
            return fwbVar.b();
        }
        fwb fwbVar2 = this.l.r1;
        if (fwbVar2 != null) {
            return fwbVar2.b();
        }
        stb stbVar = this.a;
        return stbVar != null ? stbVar.b() : xtb.I.o();
    }

    @Override // stb
    public final void c(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            xtb.q(f, f2, i, i2);
        } else {
            xtb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // stb
    public final ColorFilter d() {
        return xtb.v3;
    }

    @Override // stb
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
                stb stbVar = this.a;
                return stbVar != null ? stbVar.e(str) : xtb.T0(str);
        }
    }

    @Override // stb
    public final boolean f() {
        return mka.C0;
    }

    @Override // stb
    public final int g(int i) {
        return i(i);
    }

    @Override // stb
    public final Drawable getDrawable(String str) {
        stb stbVar = this.a;
        return stbVar != null ? stbVar.getDrawable(str) : xtb.P0(str);
    }

    @Override // stb
    public final boolean h() {
        stb stbVar = this.a;
        return stbVar != null ? stbVar.h() : xtb.b1();
    }

    @Override // stb
    public final int i(int i) {
        stb stbVar = this.a;
        return stbVar != null ? stbVar.i(i) : xtb.w0(null, i, false);
    }

    @Override // stb
    public final int k(int i) {
        stb stbVar = this.a;
        return stbVar != null ? stbVar.k(i) : i(i);
    }

    @Override // stb
    public final void j(int i, int i2) {
    }
}
