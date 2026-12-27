// default package

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bsd implements bqd {
    public bqd a;
    public final SparseIntArray b = new SparseIntArray();
    public final fqa c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ atd g;
    public final /* synthetic */ atd h;

    public bsd(atd atdVar) {
        this.h = atdVar;
        this.g = atdVar;
        fqa fqaVar = new fqa();
        this.c = fqaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(an.M(Math.max(16, pwa.S0) - 2));
        textPaint2.setTextSize(an.M(Math.max(16, pwa.S0) - 2));
        textPaint3.setTextSize(an.M(15.0f));
        textPaint3.setTypeface(an.o());
        fqaVar.i(3).c.a(TLObject.FLAG_30);
        if (fqaVar.f != Integer.MAX_VALUE) {
            fqaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            fqaVar.j++;
        }
    }

    @Override // bqd
    public final boolean a() {
        ssd ssdVar = this.h.u1;
        if (ssdVar != null) {
            return ssdVar.a();
        }
        ssd ssdVar2 = this.g.u1;
        if (ssdVar2 != null) {
            return ssdVar2.a();
        }
        bqd bqdVar = this.a;
        return bqdVar != null ? bqdVar.a() : fqd.I.o();
    }

    @Override // bqd
    public final ColorFilter b() {
        return fqd.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // bqd
    public final Paint c(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1490966183:
                if (str.equals("paintChatActionText2")) {
                    c = 0;
                    break;
                }
                break;
            case 561929466:
                if (str.equals("paintChatActionBackground")) {
                    c = 1;
                    break;
                }
                break;
            case 1712385955:
                if (str.equals("paintChatBotButton")) {
                    c = 2;
                    break;
                }
                break;
            case 1897339317:
                if (str.equals("paintChatActionBackgroundSelected")) {
                    c = 3;
                    break;
                }
                break;
            case 2030114297:
                if (str.equals("paintChatActionText")) {
                    c = 4;
                    break;
                }
                break;
        }
        fqa fqaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return fqaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return fqaVar.c(2);
            case 4:
                return this.d;
            default:
                bqd bqdVar = this.a;
                return bqdVar != null ? bqdVar.c(str) : fqd.W0(str);
        }
    }

    @Override // bqd
    public final fqa d() {
        return this.c;
    }

    @Override // bqd
    public final boolean e() {
        return pwa.B0;
    }

    @Override // bqd
    public final int f(int i) {
        return h(i);
    }

    @Override // bqd
    public final boolean g() {
        bqd bqdVar = this.a;
        return bqdVar != null ? bqdVar.g() : fqd.X.e();
    }

    @Override // bqd
    public final Drawable getDrawable(String str) {
        bqd bqdVar = this.a;
        return bqdVar != null ? bqdVar.getDrawable(str) : fqd.R0(str);
    }

    @Override // bqd
    public final int h(int i) {
        bqd bqdVar = this.a;
        return bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false);
    }

    @Override // bqd
    public final int j(int i) {
        bqd bqdVar = this.a;
        return bqdVar != null ? bqdVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        qr8 qr8Var;
        int i = fqd.Wc;
        int h = h(i);
        int h2 = h(fqd.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof lu7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        fqa fqaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && gl6.e(32)) {
            if (z) {
                lu7 lu7Var = (lu7) drawable;
                bitmap = lu7Var.h;
                qr8Var = new qr8((Object) lu7Var, (byte) 21);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                qr8Var = null;
            } else {
                bitmap = null;
                qr8Var = null;
            }
            fqaVar.h(bitmap, qr8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            fqaVar.h(null, null);
            int i2 = fqd.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(fqd.Uc);
        }
        fqaVar.i(1).c.a(h);
        fqaVar.i(2).c.a(h2);
        if (fqaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            fqaVar.f(1, null, q28.d4);
            fqaVar.f(2, null, q28.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((lu7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    an.p2(colorMatrix, a() ? 0.97f : 0.92f);
                    an.h(colorMatrix, a() ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    an.p2(colorMatrix, a() ? 0.4f : 0.8f);
                    an.h(colorMatrix, a() ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                an.p2(colorMatrix, a() ? 0.9f : 0.84f);
                an.h(colorMatrix, a() ? -0.04f : 0.06f);
            }
            if (z) {
                float f2 = ((lu7) drawable).s;
                if (f != null) {
                    f2 = f.floatValue();
                }
                if (f2 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    an.p2(colorMatrix, 0.97f);
                    an.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    an.p2(colorMatrix, 0.35f);
                    an.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                an.p2(colorMatrix, 0.97f);
                an.h(colorMatrix, 0.06f);
            }
            fqaVar.f(1, colorMatrix, q28.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            an.p2(colorMatrix2, 0.85f);
            fqaVar.f(2, colorMatrix2, q28.d4);
        }
        int i3 = g() ? 352321536 : 0;
        if (fqaVar.g != i3) {
            fqaVar.g = i3;
            fqaVar.j++;
        }
    }

    @Override // bqd
    public final void i(int i, int i2) {
    }
}
