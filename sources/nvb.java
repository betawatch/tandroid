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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nvb implements rtb {
    public rtb a;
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
    public final /* synthetic */ mwb l;
    public final /* synthetic */ mwb m;

    public nvb(mwb mwbVar) {
        this.m = mwbVar;
        this.l = mwbVar;
        Paint paint = new Paint(3);
        this.e = paint;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.h = textPaint3;
        textPaint.setTextSize(ol.M(Math.max(16, lka.R0) - 2));
        textPaint2.setTextSize(ol.M(Math.max(16, lka.R0) - 2));
        textPaint3.setTextSize(ol.M(15.0f));
        textPaint3.setTypeface(ol.o());
        paint.setColor(352321536);
    }

    public final void a(Drawable drawable, Drawable drawable2, Float f) {
        int i = wtb.cd;
        int i2 = i(i);
        int i3 = i(wtb.dd);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof ml7;
        TextPaint textPaint = this.g;
        TextPaint textPaint2 = this.f;
        if ((z || (drawable instanceof BitmapDrawable)) && lka.o() != 0 && fc6.e(32)) {
            Bitmap bitmap = z ? ((ml7) drawable).h : drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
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
            int i4 = wtb.Zc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(wtb.ad);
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
            if (((ml7) drawable).o >= 0.0f) {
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
            float f2 = ((ml7) drawable).o;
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
        paint.setAlpha(ds7.d4);
        paint2.setShader(this.j);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        ol.m2(colorMatrix2, 0.85f);
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        paint2.setAlpha(ds7.d4);
    }

    @Override // rtb
    public final boolean b() {
        ewb ewbVar = this.m.r1;
        if (ewbVar != null) {
            return ewbVar.b();
        }
        ewb ewbVar2 = this.l.r1;
        if (ewbVar2 != null) {
            return ewbVar2.b();
        }
        rtb rtbVar = this.a;
        return rtbVar != null ? rtbVar.b() : wtb.I.o();
    }

    @Override // rtb
    public final void c(float f, float f2, int i, int i2) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.i;
        if (bitmap == null || (bitmapShader = this.j) == null) {
            wtb.q(f, f2, i, i2);
        } else {
            wtb.r(bitmap, bitmapShader, this.k, i, i2, f, f2);
        }
    }

    @Override // rtb
    public final ColorFilter d() {
        return wtb.v3;
    }

    @Override // rtb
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
                rtb rtbVar = this.a;
                return rtbVar != null ? rtbVar.e(str) : wtb.T0(str);
        }
    }

    @Override // rtb
    public final boolean f() {
        return lka.C0;
    }

    @Override // rtb
    public final int g(int i) {
        return i(i);
    }

    @Override // rtb
    public final Drawable getDrawable(String str) {
        rtb rtbVar = this.a;
        return rtbVar != null ? rtbVar.getDrawable(str) : wtb.P0(str);
    }

    @Override // rtb
    public final boolean h() {
        rtb rtbVar = this.a;
        return rtbVar != null ? rtbVar.h() : wtb.b1();
    }

    @Override // rtb
    public final int i(int i) {
        rtb rtbVar = this.a;
        return rtbVar != null ? rtbVar.i(i) : wtb.w0(null, i, false);
    }

    @Override // rtb
    public final int k(int i) {
        rtb rtbVar = this.a;
        return rtbVar != null ? rtbVar.k(i) : i(i);
    }

    @Override // rtb
    public final void j(int i, int i2) {
    }
}
