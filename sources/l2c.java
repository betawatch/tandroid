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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class l2c implements k0c {
    public k0c a;
    public final SparseIntArray b = new SparseIntArray();
    public final uja c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ k3c g;
    public final /* synthetic */ k3c h;

    public l2c(k3c k3cVar) {
        this.h = k3cVar;
        this.g = k3cVar;
        uja ujaVar = new uja();
        this.c = ujaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, hqa.T0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        ujaVar.i(3).c.a(TLObject.FLAG_30);
        if (ujaVar.f != Integer.MAX_VALUE) {
            ujaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            ujaVar.j++;
        }
    }

    @Override // k0c
    public final boolean a() {
        c3c c3cVar = this.h.r1;
        if (c3cVar != null) {
            return c3cVar.a();
        }
        c3c c3cVar2 = this.g.r1;
        if (c3cVar2 != null) {
            return c3cVar2.a();
        }
        k0c k0cVar = this.a;
        return k0cVar != null ? k0cVar.a() : p0c.I.o();
    }

    @Override // k0c
    public final ColorFilter b() {
        return p0c.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // k0c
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
        uja ujaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return ujaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return ujaVar.c(2);
            case 4:
                return this.d;
            default:
                k0c k0cVar = this.a;
                return k0cVar != null ? k0cVar.c(str) : p0c.V0(str);
        }
    }

    @Override // k0c
    public final uja d() {
        return this.c;
    }

    @Override // k0c
    public final boolean e() {
        return hqa.B0;
    }

    @Override // k0c
    public final int f(int i) {
        return h(i);
    }

    @Override // k0c
    public final boolean g() {
        k0c k0cVar = this.a;
        return k0cVar != null ? k0cVar.g() : p0c.X.e();
    }

    @Override // k0c
    public final Drawable getDrawable(String str) {
        k0c k0cVar = this.a;
        return k0cVar != null ? k0cVar.getDrawable(str) : p0c.Q0(str);
    }

    @Override // k0c
    public final int h(int i) {
        k0c k0cVar = this.a;
        return k0cVar != null ? k0cVar.h(i) : p0c.v0(null, i, false);
    }

    @Override // k0c
    public final int j(int i) {
        k0c k0cVar = this.a;
        return k0cVar != null ? k0cVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        k59 k59Var;
        int i = p0c.Wc;
        int h = h(i);
        int h2 = h(p0c.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof cp7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        uja ujaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && nf6.e(32)) {
            if (z) {
                cp7 cp7Var = (cp7) drawable;
                bitmap = cp7Var.h;
                k59Var = new k59((Object) cp7Var, (byte) 18);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                k59Var = null;
            } else {
                bitmap = null;
                k59Var = null;
            }
            ujaVar.h(bitmap, k59Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            ujaVar.h(null, null);
            int i2 = p0c.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(p0c.Uc);
        }
        ujaVar.i(1).c.a(h);
        ujaVar.i(2).c.a(h2);
        if (ujaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            ujaVar.f(1, null, xw7.d4);
            ujaVar.f(2, null, xw7.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((cp7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    bm.p2(colorMatrix, a() ? 0.97f : 0.92f);
                    bm.h(colorMatrix, a() ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    bm.p2(colorMatrix, a() ? 0.4f : 0.8f);
                    bm.h(colorMatrix, a() ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                bm.p2(colorMatrix, a() ? 0.9f : 0.84f);
                bm.h(colorMatrix, a() ? -0.04f : 0.06f);
            }
            if (z) {
                float f2 = ((cp7) drawable).s;
                if (f != null) {
                    f2 = f.floatValue();
                }
                if (f2 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    bm.p2(colorMatrix, 0.97f);
                    bm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    bm.p2(colorMatrix, 0.35f);
                    bm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                bm.p2(colorMatrix, 0.97f);
                bm.h(colorMatrix, 0.06f);
            }
            ujaVar.f(1, colorMatrix, xw7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            bm.p2(colorMatrix2, 0.85f);
            ujaVar.f(2, colorMatrix2, xw7.d4);
        }
        int i3 = g() ? 352321536 : 0;
        if (ujaVar.g != i3) {
            ujaVar.g = i3;
            ujaVar.j++;
        }
    }

    @Override // k0c
    public final void i(int i, int i2) {
    }
}
