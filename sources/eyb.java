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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eyb implements iwb {
    public iwb a;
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
    public final /* synthetic */ dzb l;
    public final /* synthetic */ dzb m;

    public eyb(dzb dzbVar) {
        this.m = dzbVar;
        this.l = dzbVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, bna.R0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, bna.R0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        paint.setColor(352321536);
    }

    public final void a(Drawable drawable, Drawable drawable2, Float f) {
        int i = nwb.cd;
        int j = j(i);
        int j2 = j(nwb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof kn7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && bna.o() != 0 && be6.e(32)) {
            Bitmap bitmap = z ? ((kn7) drawable).h : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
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
            int i2 = nwb.Zc;
            textPaint2.setColor(j(i2));
            textPaint.setColor(j(i2));
            textPaint2.linkColor = j(nwb.ad);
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
            if (((kn7) drawable).s >= 0.0f) {
                colorMatrix.setSaturation(1.6f);
                bm.o2(colorMatrix, b() ? 0.97f : 0.92f);
                bm.h(colorMatrix, b() ? 0.12f : -0.06f);
            } else {
                colorMatrix.setSaturation(1.1f);
                bm.o2(colorMatrix, b() ? 0.4f : 0.8f);
                bm.h(colorMatrix, b() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            bm.o2(colorMatrix, b() ? 0.9f : 0.84f);
            bm.h(colorMatrix, b() ? -0.04f : 0.06f);
        }
        if (z) {
            float f2 = ((kn7) drawable).s;
            if (f != null) {
                f2 = f.floatValue();
            }
            if (f2 >= 0.0f) {
                colorMatrix.setSaturation(1.8f);
                bm.o2(colorMatrix, 0.97f);
                bm.h(colorMatrix, 0.03f);
            } else {
                colorMatrix.setSaturation(0.5f);
                bm.o2(colorMatrix, 0.35f);
                bm.h(colorMatrix, 0.03f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            bm.o2(colorMatrix, 0.97f);
            bm.h(colorMatrix, 0.06f);
        }
        paint.setShader(this.j);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paint.setAlpha(dv7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        bm.o2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(dv7.d4);
    }

    @Override // iwb
    public final boolean b() {
        vyb vybVar = this.m.r1;
        if (vybVar != null) {
            return vybVar.b();
        }
        vyb vybVar2 = this.l.r1;
        if (vybVar2 != null) {
            return vybVar2.b();
        }
        iwb iwbVar = this.a;
        return iwbVar != null ? iwbVar.b() : nwb.I.o();
    }

    @Override // iwb
    public final void c(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            nwb.q(f, f2, i, i2);
        } else {
            nwb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // iwb
    public final ColorFilter d() {
        return nwb.v3;
    }

    @Override // iwb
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
                iwb iwbVar = this.a;
                return iwbVar != null ? iwbVar.e(str) : nwb.U0(str);
        }
    }

    @Override // iwb
    public final boolean f() {
        return bna.C0;
    }

    @Override // iwb
    public final int g(int i) {
        return j(i);
    }

    @Override // iwb
    public final Drawable getDrawable(String str) {
        iwb iwbVar = this.a;
        return iwbVar != null ? iwbVar.getDrawable(str) : nwb.Q0(str);
    }

    @Override // iwb
    public final boolean h() {
        iwb iwbVar = this.a;
        return iwbVar != null ? iwbVar.h() : nwb.d1();
    }

    @Override // iwb
    public final int j(int i) {
        iwb iwbVar = this.a;
        return iwbVar != null ? iwbVar.j(i) : nwb.x0(null, i, false);
    }

    @Override // iwb
    public final int l(int i) {
        iwb iwbVar = this.a;
        return iwbVar != null ? iwbVar.l(i) : j(i);
    }

    @Override // iwb
    public final iwb i() {
        return this;
    }

    @Override // iwb
    public final void k(int i, int i2) {
    }
}
