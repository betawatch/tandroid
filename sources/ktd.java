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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ktd implements krd {
    public krd a;
    public final SparseIntArray b = new SparseIntArray();
    public final era c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ jud g;
    public final /* synthetic */ jud h;

    public ktd(jud judVar) {
        this.h = judVar;
        this.g = judVar;
        era eraVar = new era();
        this.c = eraVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
        textPaint2.setTextSize(an.M(Math.max(16, pxa.S0) - 2));
        textPaint3.setTextSize(an.M(15.0f));
        textPaint3.setTypeface(an.o());
        eraVar.i(3).c.a(TLObject.FLAG_30);
        if (eraVar.f != Integer.MAX_VALUE) {
            eraVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            eraVar.j++;
        }
    }

    @Override // krd
    public final boolean a() {
        bud budVar = this.h.u1;
        if (budVar != null) {
            return budVar.a();
        }
        bud budVar2 = this.g.u1;
        if (budVar2 != null) {
            return budVar2.a();
        }
        krd krdVar = this.a;
        return krdVar != null ? krdVar.a() : ord.I.o();
    }

    @Override // krd
    public final ColorFilter b() {
        return ord.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // krd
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
        era eraVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return eraVar.c(1);
            case 2:
                return this.f;
            case 3:
                return eraVar.c(2);
            case 4:
                return this.d;
            default:
                krd krdVar = this.a;
                return krdVar != null ? krdVar.c(str) : ord.W0(str);
        }
    }

    @Override // krd
    public final era d() {
        return this.c;
    }

    @Override // krd
    public final boolean e() {
        return pxa.B0;
    }

    @Override // krd
    public final int f(int i) {
        return h(i);
    }

    @Override // krd
    public final boolean g() {
        krd krdVar = this.a;
        return krdVar != null ? krdVar.g() : ord.X.e();
    }

    @Override // krd
    public final Drawable getDrawable(String str) {
        krd krdVar = this.a;
        return krdVar != null ? krdVar.getDrawable(str) : ord.R0(str);
    }

    @Override // krd
    public final int h(int i) {
        krd krdVar = this.a;
        return krdVar != null ? krdVar.h(i) : ord.v0(null, i, false);
    }

    @Override // krd
    public final int j(int i) {
        krd krdVar = this.a;
        return krdVar != null ? krdVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        qs8 qs8Var;
        int i = ord.Wc;
        int h = h(i);
        int h2 = h(ord.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof zu7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        era eraVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && il6.e(32)) {
            if (z) {
                zu7 zu7Var = (zu7) drawable;
                bitmap = zu7Var.h;
                qs8Var = new qs8((Object) zu7Var, (byte) 21);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                qs8Var = null;
            } else {
                bitmap = null;
                qs8Var = null;
            }
            eraVar.h(bitmap, qs8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            eraVar.h(null, null);
            int i2 = ord.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(ord.Uc);
        }
        eraVar.i(1).c.a(h);
        eraVar.i(2).c.a(h2);
        if (eraVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            eraVar.f(1, null, e38.d4);
            eraVar.f(2, null, e38.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((zu7) drawable).s >= 0.0f) {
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
                float f2 = ((zu7) drawable).s;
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
            eraVar.f(1, colorMatrix, e38.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            an.p2(colorMatrix2, 0.85f);
            eraVar.f(2, colorMatrix2, e38.d4);
        }
        int i3 = g() ? 352321536 : 0;
        if (eraVar.g != i3) {
            eraVar.g = i3;
            eraVar.j++;
        }
    }

    @Override // krd
    public final void i(int i, int i2) {
    }
}
