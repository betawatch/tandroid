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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iac implements h8c {
    public h8c a;
    public final SparseIntArray b = new SparseIntArray();
    public final mra c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ hbc g;
    public final /* synthetic */ hbc h;

    public iac(hbc hbcVar) {
        this.h = hbcVar;
        this.g = hbcVar;
        mra mraVar = new mra();
        this.c = mraVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        textPaint2.setTextSize(cn.M(Math.max(16, yxa.S0) - 2));
        textPaint3.setTextSize(cn.M(15.0f));
        textPaint3.setTypeface(cn.o());
        mraVar.i(3).c.a(TLObject.FLAG_30);
        if (mraVar.f != Integer.MAX_VALUE) {
            mraVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            mraVar.j++;
        }
    }

    @Override // h8c
    public final boolean a() {
        zac zacVar = this.h.u1;
        if (zacVar != null) {
            return zacVar.a();
        }
        zac zacVar2 = this.g.u1;
        if (zacVar2 != null) {
            return zacVar2.a();
        }
        h8c h8cVar = this.a;
        return h8cVar != null ? h8cVar.a() : l8c.I.o();
    }

    @Override // h8c
    public final ColorFilter b() {
        return l8c.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // h8c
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
        mra mraVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return mraVar.c(1);
            case 2:
                return this.f;
            case 3:
                return mraVar.c(2);
            case 4:
                return this.d;
            default:
                h8c h8cVar = this.a;
                return h8cVar != null ? h8cVar.c(str) : l8c.W0(str);
        }
    }

    @Override // h8c
    public final mra d() {
        return this.c;
    }

    @Override // h8c
    public final boolean e() {
        return yxa.B0;
    }

    @Override // h8c
    public final int f(int i) {
        return h(i);
    }

    @Override // h8c
    public final boolean g() {
        h8c h8cVar = this.a;
        return h8cVar != null ? h8cVar.g() : l8c.X.e();
    }

    @Override // h8c
    public final Drawable getDrawable(String str) {
        h8c h8cVar = this.a;
        return h8cVar != null ? h8cVar.getDrawable(str) : l8c.R0(str);
    }

    @Override // h8c
    public final int h(int i) {
        h8c h8cVar = this.a;
        return h8cVar != null ? h8cVar.h(i) : l8c.v0(null, i, false);
    }

    @Override // h8c
    public final int j(int i) {
        h8c h8cVar = this.a;
        return h8cVar != null ? h8cVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        zp8 zp8Var;
        int i = l8c.Wc;
        int h = h(i);
        int h2 = h(l8c.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof dv7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        mra mraVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && ol6.e(32)) {
            if (z) {
                dv7 dv7Var = (dv7) drawable;
                bitmap = dv7Var.h;
                zp8Var = new zp8(dv7Var, (byte) 26);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                zp8Var = null;
            } else {
                bitmap = null;
                zp8Var = null;
            }
            mraVar.h(bitmap, zp8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            mraVar.h(null, null);
            int i2 = l8c.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(l8c.Uc);
        }
        mraVar.i(1).c.a(h);
        mraVar.i(2).c.a(h2);
        if (mraVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            mraVar.f(1, null, j38.d4);
            mraVar.f(2, null, j38.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((dv7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    cn.p2(colorMatrix, a() ? 0.97f : 0.92f);
                    cn.h(colorMatrix, a() ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    cn.p2(colorMatrix, a() ? 0.4f : 0.8f);
                    cn.h(colorMatrix, a() ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cn.p2(colorMatrix, a() ? 0.9f : 0.84f);
                cn.h(colorMatrix, a() ? -0.04f : 0.06f);
            }
            if (z) {
                float f2 = ((dv7) drawable).s;
                if (f != null) {
                    f2 = f.floatValue();
                }
                if (f2 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    cn.p2(colorMatrix, 0.97f);
                    cn.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    cn.p2(colorMatrix, 0.35f);
                    cn.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cn.p2(colorMatrix, 0.97f);
                cn.h(colorMatrix, 0.06f);
            }
            mraVar.f(1, colorMatrix, j38.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            cn.p2(colorMatrix2, 0.85f);
            mraVar.f(2, colorMatrix2, j38.d4);
        }
        int i3 = g() ? 352321536 : 0;
        if (mraVar.g != i3) {
            mraVar.g = i3;
            mraVar.j++;
        }
    }

    @Override // h8c
    public final void i(int i, int i2) {
    }
}
