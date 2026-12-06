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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kxb implements nvb {
    public nvb a;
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
    public final /* synthetic */ jyb l;
    public final /* synthetic */ jyb m;

    public kxb(jyb jybVar) {
        this.m = jybVar;
        this.l = jybVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(ul.M(Math.max(16, fma.R0) - 2));
        textPaint2.setTextSize(ul.M(Math.max(16, fma.R0) - 2));
        textPaint3.setTextSize(ul.M(15.0f));
        textPaint3.setTypeface(ul.o());
        paint.setColor(352321536);
    }

    public final void a(Drawable drawable, Drawable drawable2, Float f) {
        int i = svb.cd;
        int j = j(i);
        int j2 = j(svb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof em7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && fma.o() != 0 && wc6.e(32)) {
            Bitmap bitmap = z ? ((em7) drawable).h : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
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
            int i2 = svb.Zc;
            textPaint2.setColor(j(i2));
            textPaint.setColor(j(i2));
            textPaint2.linkColor = j(svb.ad);
        }
        Paint paint = this.c;
        paint.setColor(j);
        Paint paint2 = this.d;
        paint2.setColor(j2);
        if (this.j == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            paint.setColorFilter(null);
            paint.setShader(null);
            paint2.setColorFilter(null);
            paint2.setShader(null);
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        if (z) {
            if (((em7) drawable).s >= 0.0f) {
                colorMatrix.setSaturation(1.6f);
                ul.n2(colorMatrix, b() ? 0.97f : 0.92f);
                ul.h(colorMatrix, b() ? 0.12f : -0.06f);
            } else {
                colorMatrix.setSaturation(1.1f);
                ul.n2(colorMatrix, b() ? 0.4f : 0.8f);
                ul.h(colorMatrix, b() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            ul.n2(colorMatrix, b() ? 0.9f : 0.84f);
            ul.h(colorMatrix, b() ? -0.04f : 0.06f);
        }
        if (z) {
            float f2 = ((em7) drawable).s;
            if (f != null) {
                f2 = f.floatValue();
            }
            if (f2 >= 0.0f) {
                colorMatrix.setSaturation(1.8f);
                ul.n2(colorMatrix, 0.97f);
                ul.h(colorMatrix, 0.03f);
            } else {
                colorMatrix.setSaturation(0.5f);
                ul.n2(colorMatrix, 0.35f);
                ul.h(colorMatrix, 0.03f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            ul.n2(colorMatrix, 0.97f);
            ul.h(colorMatrix, 0.06f);
        }
        paint.setShader(this.j);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paint.setAlpha(yt7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        ul.n2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(yt7.d4);
    }

    @Override // nvb
    public final boolean b() {
        byb bybVar = this.m.r1;
        if (bybVar != null) {
            return bybVar.b();
        }
        byb bybVar2 = this.l.r1;
        if (bybVar2 != null) {
            return bybVar2.b();
        }
        nvb nvbVar = this.a;
        return nvbVar != null ? nvbVar.b() : svb.I.o();
    }

    @Override // nvb
    public final void c(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            svb.q(f, f2, i, i2);
        } else {
            svb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // nvb
    public final ColorFilter d() {
        return svb.v3;
    }

    @Override // nvb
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
                nvb nvbVar = this.a;
                return nvbVar != null ? nvbVar.e(str) : svb.U0(str);
        }
    }

    @Override // nvb
    public final boolean f() {
        return fma.C0;
    }

    @Override // nvb
    public final int g(int i) {
        return j(i);
    }

    @Override // nvb
    public final Drawable getDrawable(String str) {
        nvb nvbVar = this.a;
        return nvbVar != null ? nvbVar.getDrawable(str) : svb.Q0(str);
    }

    @Override // nvb
    public final boolean h() {
        nvb nvbVar = this.a;
        return nvbVar != null ? nvbVar.h() : svb.d1();
    }

    @Override // nvb
    public final int j(int i) {
        nvb nvbVar = this.a;
        return nvbVar != null ? nvbVar.j(i) : svb.x0(null, i, false);
    }

    @Override // nvb
    public final int l(int i) {
        nvb nvbVar = this.a;
        return nvbVar != null ? nvbVar.l(i) : j(i);
    }

    @Override // nvb
    public final nvb i() {
        return this;
    }

    @Override // nvb
    public final void k(int i, int i2) {
    }
}
