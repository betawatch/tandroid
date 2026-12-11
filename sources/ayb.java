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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ayb implements ewb {
    public ewb a;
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
    public final /* synthetic */ zyb l;
    public final /* synthetic */ zyb m;

    public ayb(zyb zybVar) {
        this.m = zybVar;
        this.l = zybVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint2.setTextSize(am.M(Math.max(16, uma.R0) - 2));
        textPaint3.setTextSize(am.M(15.0f));
        textPaint3.setTypeface(am.o());
        paint.setColor(352321536);
    }

    public final void a(Drawable drawable, Drawable drawable2, Float f) {
        int i = jwb.cd;
        int j = j(i);
        int j2 = j(jwb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof xm7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && uma.o() != 0 && ae6.e(32)) {
            Bitmap bitmap = z ? ((xm7) drawable).h : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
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
            int i2 = jwb.Zc;
            textPaint2.setColor(j(i2));
            textPaint.setColor(j(i2));
            textPaint2.linkColor = j(jwb.ad);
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
            if (((xm7) drawable).s >= 0.0f) {
                colorMatrix.setSaturation(1.6f);
                am.o2(colorMatrix, b() ? 0.97f : 0.92f);
                am.h(colorMatrix, b() ? 0.12f : -0.06f);
            } else {
                colorMatrix.setSaturation(1.1f);
                am.o2(colorMatrix, b() ? 0.4f : 0.8f);
                am.h(colorMatrix, b() ? 0.08f : -0.06f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            am.o2(colorMatrix, b() ? 0.9f : 0.84f);
            am.h(colorMatrix, b() ? -0.04f : 0.06f);
        }
        if (z) {
            float f2 = ((xm7) drawable).s;
            if (f != null) {
                f2 = f.floatValue();
            }
            if (f2 >= 0.0f) {
                colorMatrix.setSaturation(1.8f);
                am.o2(colorMatrix, 0.97f);
                am.h(colorMatrix, 0.03f);
            } else {
                colorMatrix.setSaturation(0.5f);
                am.o2(colorMatrix, 0.35f);
                am.h(colorMatrix, 0.03f);
            }
        } else {
            colorMatrix.setSaturation(1.6f);
            am.o2(colorMatrix, 0.97f);
            am.h(colorMatrix, 0.06f);
        }
        paint.setShader(this.j);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paint.setAlpha(ru7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        am.o2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(ru7.d4);
    }

    @Override // ewb
    public final boolean b() {
        ryb rybVar = this.m.r1;
        if (rybVar != null) {
            return rybVar.b();
        }
        ryb rybVar2 = this.l.r1;
        if (rybVar2 != null) {
            return rybVar2.b();
        }
        ewb ewbVar = this.a;
        return ewbVar != null ? ewbVar.b() : jwb.I.o();
    }

    @Override // ewb
    public final void c(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            jwb.q(f, f2, i, i2);
        } else {
            jwb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // ewb
    public final ColorFilter d() {
        return jwb.v3;
    }

    @Override // ewb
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
                ewb ewbVar = this.a;
                return ewbVar != null ? ewbVar.e(str) : jwb.U0(str);
        }
    }

    @Override // ewb
    public final boolean f() {
        return uma.C0;
    }

    @Override // ewb
    public final int g(int i) {
        return j(i);
    }

    @Override // ewb
    public final Drawable getDrawable(String str) {
        ewb ewbVar = this.a;
        return ewbVar != null ? ewbVar.getDrawable(str) : jwb.Q0(str);
    }

    @Override // ewb
    public final boolean h() {
        ewb ewbVar = this.a;
        return ewbVar != null ? ewbVar.h() : jwb.d1();
    }

    @Override // ewb
    public final int j(int i) {
        ewb ewbVar = this.a;
        return ewbVar != null ? ewbVar.j(i) : jwb.x0(null, i, false);
    }

    @Override // ewb
    public final int l(int i) {
        ewb ewbVar = this.a;
        return ewbVar != null ? ewbVar.l(i) : j(i);
    }

    @Override // ewb
    public final ewb i() {
        return this;
    }

    @Override // ewb
    public final void k(int i, int i2) {
    }
}
