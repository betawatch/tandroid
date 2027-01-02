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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class axe implements ave {
    public ave a;
    public final SparseIntArray b = new SparseIntArray();
    public final b8a c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ oxe g;
    public final /* synthetic */ oxe h;

    public axe(oxe oxeVar) {
        this.h = oxeVar;
        this.g = oxeVar;
        b8a b8aVar = new b8a();
        this.c = b8aVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(pm.M(Math.max(16, yda.S0) - 2));
        textPaint2.setTextSize(pm.M(Math.max(16, yda.S0) - 2));
        textPaint3.setTextSize(pm.M(15.0f));
        textPaint3.setTypeface(pm.o());
        b8aVar.i(3).c.a(TLObject.FLAG_30);
        if (b8aVar.f != Integer.MAX_VALUE) {
            b8aVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            b8aVar.j++;
        }
    }

    @Override // ave
    public final boolean a() {
        kxe kxeVar = this.h.u1;
        if (kxeVar != null) {
            return kxeVar.a();
        }
        kxe kxeVar2 = this.g.u1;
        if (kxeVar2 != null) {
            return kxeVar2.a();
        }
        ave aveVar = this.a;
        return aveVar != null ? aveVar.a() : eve.I.o();
    }

    @Override // ave
    public final ColorFilter b() {
        return eve.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ave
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
        b8a b8aVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return b8aVar.c(1);
            case 2:
                return this.f;
            case 3:
                return b8aVar.c(2);
            case 4:
                return this.d;
            default:
                ave aveVar = this.a;
                return aveVar != null ? aveVar.c(str) : eve.W0(str);
        }
    }

    @Override // ave
    public final b8a d() {
        return this.c;
    }

    @Override // ave
    public final boolean e() {
        return yda.B0;
    }

    @Override // ave
    public final int f(int i) {
        return h(i);
    }

    @Override // ave
    public final boolean g() {
        ave aveVar = this.a;
        return aveVar != null ? aveVar.g() : eve.X.e();
    }

    @Override // ave
    public final Drawable getDrawable(String str) {
        ave aveVar = this.a;
        return aveVar != null ? aveVar.getDrawable(str) : eve.R0(str);
    }

    @Override // ave
    public final int h(int i) {
        ave aveVar = this.a;
        return aveVar != null ? aveVar.h(i) : eve.v0(null, i, false);
    }

    @Override // ave
    public final int j(int i) {
        ave aveVar = this.a;
        return aveVar != null ? aveVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        pcb pcbVar;
        int i = eve.Wc;
        int h = h(i);
        int h2 = h(eve.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof gi7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        b8a b8aVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && a3i.e(32)) {
            if (z) {
                gi7 gi7Var = (gi7) drawable;
                bitmap = gi7Var.h;
                pcbVar = new pcb(gi7Var, (byte) 3);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                pcbVar = null;
            } else {
                bitmap = null;
                pcbVar = null;
            }
            b8aVar.h(bitmap, pcbVar);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            b8aVar.h(null, null);
            int i2 = eve.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(eve.Uc);
        }
        b8aVar.i(1).c.a(h);
        b8aVar.i(2).c.a(h2);
        if (b8aVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            b8aVar.f(1, null, jq7.d4);
            b8aVar.f(2, null, jq7.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((gi7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    pm.p2(colorMatrix, a() ? 0.97f : 0.92f);
                    pm.h(colorMatrix, a() ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    pm.p2(colorMatrix, a() ? 0.4f : 0.8f);
                    pm.h(colorMatrix, a() ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                pm.p2(colorMatrix, a() ? 0.9f : 0.84f);
                pm.h(colorMatrix, a() ? -0.04f : 0.06f);
            }
            if (z) {
                float f2 = ((gi7) drawable).s;
                if (f != null) {
                    f2 = f.floatValue();
                }
                if (f2 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    pm.p2(colorMatrix, 0.97f);
                    pm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    pm.p2(colorMatrix, 0.35f);
                    pm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                pm.p2(colorMatrix, 0.97f);
                pm.h(colorMatrix, 0.06f);
            }
            b8aVar.f(1, colorMatrix, jq7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            pm.p2(colorMatrix2, 0.85f);
            b8aVar.f(2, colorMatrix2, jq7.d4);
        }
        int i3 = g() ? 352321536 : 0;
        if (b8aVar.g != i3) {
            b8aVar.g = i3;
            b8aVar.j++;
        }
    }

    @Override // ave
    public final void i(int i, int i2) {
    }
}
