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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a0c implements ayb {
    public ayb a;
    public final SparseIntArray b = new SparseIntArray();
    public final wha c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ y0c g;
    public final /* synthetic */ y0c h;

    public a0c(y0c y0cVar) {
        this.h = y0cVar;
        this.g = y0cVar;
        wha whaVar = new wha();
        this.c = whaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, hoa.S0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, hoa.S0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        whaVar.i(3).c.a(TLObject.FLAG_30);
        if (whaVar.f != Integer.MAX_VALUE) {
            whaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            whaVar.j++;
        }
    }

    @Override // ayb
    public final boolean a() {
        q0c q0cVar = this.h.r1;
        if (q0cVar != null) {
            return q0cVar.a();
        }
        q0c q0cVar2 = this.g.r1;
        if (q0cVar2 != null) {
            return q0cVar2.a();
        }
        ayb aybVar = this.a;
        return aybVar != null ? aybVar.a() : eyb.I.o();
    }

    @Override // ayb
    public final ColorFilter b() {
        return eyb.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ayb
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
        wha whaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return whaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return whaVar.c(2);
            case 4:
                return this.d;
            default:
                ayb aybVar = this.a;
                return aybVar != null ? aybVar.c(str) : eyb.U0(str);
        }
    }

    @Override // ayb
    public final wha d() {
        return this.c;
    }

    @Override // ayb
    public final boolean e() {
        return hoa.C0;
    }

    @Override // ayb
    public final int f(int i) {
        return i(i);
    }

    @Override // ayb
    public final boolean g() {
        ayb aybVar = this.a;
        return aybVar != null ? aybVar.g() : eyb.X.e();
    }

    @Override // ayb
    public final Drawable getDrawable(String str) {
        ayb aybVar = this.a;
        return aybVar != null ? aybVar.getDrawable(str) : eyb.P0(str);
    }

    @Override // ayb
    public final int i(int i) {
        ayb aybVar = this.a;
        return aybVar != null ? aybVar.i(i) : eyb.v0(null, i, false);
    }

    @Override // ayb
    public final int k(int i) {
        ayb aybVar = this.a;
        return aybVar != null ? aybVar.k(i) : i(i);
    }

    public final void l(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        s89 s89Var;
        int i = eyb.Wc;
        int i2 = i(i);
        int i3 = i(eyb.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof yn7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        wha whaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && ze6.e(32)) {
            if (z) {
                yn7 yn7Var = (yn7) drawable;
                bitmap = yn7Var.h;
                s89Var = new s89((Object) yn7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                s89Var = null;
            } else {
                bitmap = null;
                s89Var = null;
            }
            whaVar.h(bitmap, s89Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            whaVar.h(null, null);
            int i4 = eyb.Tc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(eyb.Uc);
        }
        whaVar.i(1).c.a(i2);
        whaVar.i(2).c.a(i3);
        if (whaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            whaVar.f(1, null, sv7.d4);
            whaVar.f(2, null, sv7.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((yn7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    bm.o2(colorMatrix, a() ? 0.97f : 0.92f);
                    bm.h(colorMatrix, a() ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    bm.o2(colorMatrix, a() ? 0.4f : 0.8f);
                    bm.h(colorMatrix, a() ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                bm.o2(colorMatrix, a() ? 0.9f : 0.84f);
                bm.h(colorMatrix, a() ? -0.04f : 0.06f);
            }
            if (z) {
                float f2 = ((yn7) drawable).s;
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
            whaVar.f(1, colorMatrix, sv7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            bm.o2(colorMatrix2, 0.85f);
            whaVar.f(2, colorMatrix2, sv7.d4);
        }
        int i5 = g() ? 352321536 : 0;
        if (whaVar.g != i5) {
            whaVar.g = i5;
            whaVar.j++;
        }
    }

    @Override // ayb
    public final ayb h() {
        return this;
    }

    @Override // ayb
    public final void j(int i, int i2) {
    }
}
