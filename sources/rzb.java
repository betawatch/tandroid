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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rzb implements rxb {
    public rxb a;
    public final SparseIntArray b = new SparseIntArray();
    public final sha c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ p0c g;
    public final /* synthetic */ p0c h;

    public rzb(p0c p0cVar) {
        this.h = p0cVar;
        this.g = p0cVar;
        sha shaVar = new sha();
        this.c = shaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, doa.S0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        shaVar.i(3).c.a(TLObject.FLAG_30);
        if (shaVar.f != Integer.MAX_VALUE) {
            shaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            shaVar.j++;
        }
    }

    @Override // rxb
    public final boolean a() {
        h0c h0cVar = this.h.r1;
        if (h0cVar != null) {
            return h0cVar.a();
        }
        h0c h0cVar2 = this.g.r1;
        if (h0cVar2 != null) {
            return h0cVar2.a();
        }
        rxb rxbVar = this.a;
        return rxbVar != null ? rxbVar.a() : vxb.I.o();
    }

    @Override // rxb
    public final ColorFilter b() {
        return vxb.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // rxb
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
        sha shaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return shaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return shaVar.c(2);
            case 4:
                return this.d;
            default:
                rxb rxbVar = this.a;
                return rxbVar != null ? rxbVar.c(str) : vxb.U0(str);
        }
    }

    @Override // rxb
    public final sha d() {
        return this.c;
    }

    @Override // rxb
    public final boolean e() {
        return doa.C0;
    }

    @Override // rxb
    public final int f(int i) {
        return i(i);
    }

    @Override // rxb
    public final boolean g() {
        rxb rxbVar = this.a;
        return rxbVar != null ? rxbVar.g() : vxb.X.e();
    }

    @Override // rxb
    public final Drawable getDrawable(String str) {
        rxb rxbVar = this.a;
        return rxbVar != null ? rxbVar.getDrawable(str) : vxb.P0(str);
    }

    @Override // rxb
    public final int i(int i) {
        rxb rxbVar = this.a;
        return rxbVar != null ? rxbVar.i(i) : vxb.v0(null, i, false);
    }

    @Override // rxb
    public final int k(int i) {
        rxb rxbVar = this.a;
        return rxbVar != null ? rxbVar.k(i) : i(i);
    }

    public final void l(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        o89 o89Var;
        int i = vxb.Wc;
        int i2 = i(i);
        int i3 = i(vxb.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof un7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        sha shaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && we6.e(32)) {
            if (z) {
                un7 un7Var = (un7) drawable;
                bitmap = un7Var.h;
                o89Var = new o89((Object) un7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                o89Var = null;
            } else {
                bitmap = null;
                o89Var = null;
            }
            shaVar.h(bitmap, o89Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            shaVar.h(null, null);
            int i4 = vxb.Tc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(vxb.Uc);
        }
        shaVar.i(1).c.a(i2);
        shaVar.i(2).c.a(i3);
        if (shaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            shaVar.f(1, null, ov7.d4);
            shaVar.f(2, null, ov7.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((un7) drawable).s >= 0.0f) {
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
                float f2 = ((un7) drawable).s;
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
            shaVar.f(1, colorMatrix, ov7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            bm.o2(colorMatrix2, 0.85f);
            shaVar.f(2, colorMatrix2, ov7.d4);
        }
        int i5 = g() ? 352321536 : 0;
        if (shaVar.g != i5) {
            shaVar.g = i5;
            shaVar.j++;
        }
    }

    @Override // rxb
    public final rxb h() {
        return this;
    }

    @Override // rxb
    public final void j(int i, int i2) {
    }
}
