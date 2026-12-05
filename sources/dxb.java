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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dxb implements hvb {
    public hvb a;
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
    public final /* synthetic */ cyb l;
    public final /* synthetic */ cyb m;

    public dxb(cyb cybVar) {
        this.m = cybVar;
        this.l = cybVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(pl.M(Math.max(16, tla.R0) - 2));
        textPaint2.setTextSize(pl.M(Math.max(16, tla.R0) - 2));
        textPaint3.setTextSize(pl.M(15.0f));
        textPaint3.setTypeface(pl.o());
        paint.setColor(352321536);
    }

    public final void a(Drawable drawable, Drawable drawable2, Float f) {
        int i = lvb.cd;
        int i2 = i(i);
        int i3 = i(lvb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof yl7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && tla.o() != 0 && rc6.e(32)) {
            Bitmap bitmap = z ? ((yl7) drawable).h : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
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
            int i4 = lvb.Zc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(lvb.ad);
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
            if (((yl7) drawable).s >= 0.0f) {
                colorMatrix.setSaturation(1.6f);
                pl.n2(colorMatrix, b() ? 0.97f : 0.92f);
                pl.h(colorMatrix, b() ? 0.12f : -0.06f);
            } else {
                colorMatrix.setSaturation(1.1f);
                pl.n2(colorMatrix, b() ? 0.4f : 0.8f);
                pl.h(colorMatrix, b() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            pl.n2(colorMatrix, b() ? 0.9f : 0.84f);
            pl.h(colorMatrix, b() ? -0.04f : 0.06f);
        }
        if (z) {
            float f2 = ((yl7) drawable).s;
            if (f != null) {
                f2 = f.floatValue();
            }
            if (f2 >= 0.0f) {
                colorMatrix.setSaturation(1.8f);
                pl.n2(colorMatrix, 0.97f);
                pl.h(colorMatrix, 0.03f);
            } else {
                colorMatrix.setSaturation(0.5f);
                pl.n2(colorMatrix, 0.35f);
                pl.h(colorMatrix, 0.03f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            pl.n2(colorMatrix, 0.97f);
            pl.h(colorMatrix, 0.06f);
        }
        paint.setShader(this.j);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paint.setAlpha(rt7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        pl.n2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(rt7.d4);
    }

    @Override // hvb
    public final boolean b() {
        uxb uxbVar = this.m.r1;
        if (uxbVar != null) {
            return uxbVar.b();
        }
        uxb uxbVar2 = this.l.r1;
        if (uxbVar2 != null) {
            return uxbVar2.b();
        }
        hvb hvbVar = this.a;
        return hvbVar != null ? hvbVar.b() : lvb.I.o();
    }

    @Override // hvb
    public final void c(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            lvb.q(f, f2, i, i2);
        } else {
            lvb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // hvb
    public final ColorFilter d() {
        return lvb.v3;
    }

    @Override // hvb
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
                hvb hvbVar = this.a;
                return hvbVar != null ? hvbVar.e(str) : lvb.T0(str);
        }
    }

    @Override // hvb
    public final boolean f() {
        return tla.C0;
    }

    @Override // hvb
    public final int g(int i) {
        return i(i);
    }

    @Override // hvb
    public final Drawable getDrawable(String str) {
        hvb hvbVar = this.a;
        return hvbVar != null ? hvbVar.getDrawable(str) : lvb.P0(str);
    }

    @Override // hvb
    public final boolean h() {
        hvb hvbVar = this.a;
        return hvbVar != null ? hvbVar.h() : lvb.b1();
    }

    @Override // hvb
    public final int i(int i) {
        hvb hvbVar = this.a;
        return hvbVar != null ? hvbVar.i(i) : lvb.w0(null, i, false);
    }

    @Override // hvb
    public final int k(int i) {
        hvb hvbVar = this.a;
        return hvbVar != null ? hvbVar.k(i) : i(i);
    }

    @Override // hvb
    public final void j(int i, int i2) {
    }
}
