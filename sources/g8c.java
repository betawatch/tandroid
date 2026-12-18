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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g8c implements f6c {
    public f6c a;
    public final SparseIntArray b = new SparseIntArray();
    public final vpa c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ f9c g;
    public final /* synthetic */ f9c h;

    public g8c(f9c f9cVar) {
        this.h = f9cVar;
        this.g = f9cVar;
        vpa vpaVar = new vpa();
        this.c = vpaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        textPaint2.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
        textPaint3.setTextSize(cm.M(15.0f));
        textPaint3.setTypeface(cm.o());
        vpaVar.i(3).c.a(TLObject.FLAG_30);
        if (vpaVar.f != Integer.MAX_VALUE) {
            vpaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            vpaVar.j++;
        }
    }

    @Override // f6c
    public final boolean a() {
        x8c x8cVar = this.h.u1;
        if (x8cVar != null) {
            return x8cVar.a();
        }
        x8c x8cVar2 = this.g.u1;
        if (x8cVar2 != null) {
            return x8cVar2.a();
        }
        f6c f6cVar = this.a;
        return f6cVar != null ? f6cVar.a() : j6c.I.o();
    }

    @Override // f6c
    public final ColorFilter b() {
        return j6c.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // f6c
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
        vpa vpaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return vpaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return vpaVar.c(2);
            case 4:
                return this.d;
            default:
                f6c f6cVar = this.a;
                return f6cVar != null ? f6cVar.c(str) : j6c.U0(str);
        }
    }

    @Override // f6c
    public final vpa d() {
        return this.c;
    }

    @Override // f6c
    public final boolean e() {
        return hwa.C0;
    }

    @Override // f6c
    public final int f(int i) {
        return i(i);
    }

    @Override // f6c
    public final boolean g() {
        f6c f6cVar = this.a;
        return f6cVar != null ? f6cVar.g() : j6c.X.e();
    }

    @Override // f6c
    public final Drawable getDrawable(String str) {
        f6c f6cVar = this.a;
        return f6cVar != null ? f6cVar.getDrawable(str) : j6c.P0(str);
    }

    @Override // f6c
    public final int i(int i) {
        f6c f6cVar = this.a;
        return f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false);
    }

    @Override // f6c
    public final int k(int i) {
        f6c f6cVar = this.a;
        return f6cVar != null ? f6cVar.k(i) : i(i);
    }

    public final void l(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        pf9 pf9Var;
        int i = j6c.Wc;
        int i2 = i(i);
        int i3 = i(j6c.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof rt7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        vpa vpaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && fk6.e(32)) {
            if (z) {
                rt7 rt7Var = (rt7) drawable;
                bitmap = rt7Var.h;
                pf9Var = new pf9((Object) rt7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                pf9Var = null;
            } else {
                bitmap = null;
                pf9Var = null;
            }
            vpaVar.h(bitmap, pf9Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            vpaVar.h(null, null);
            int i4 = j6c.Tc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(j6c.Uc);
        }
        vpaVar.i(1).c.a(i2);
        vpaVar.i(2).c.a(i3);
        if (vpaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            vpaVar.f(1, null, v18.d4);
            vpaVar.f(2, null, v18.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((rt7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    cm.o2(colorMatrix, a() ? 0.97f : 0.92f);
                    cm.h(colorMatrix, a() ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    cm.o2(colorMatrix, a() ? 0.4f : 0.8f);
                    cm.h(colorMatrix, a() ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cm.o2(colorMatrix, a() ? 0.9f : 0.84f);
                cm.h(colorMatrix, a() ? -0.04f : 0.06f);
            }
            if (z) {
                float f2 = ((rt7) drawable).s;
                if (f != null) {
                    f2 = f.floatValue();
                }
                if (f2 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    cm.o2(colorMatrix, 0.97f);
                    cm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    cm.o2(colorMatrix, 0.35f);
                    cm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cm.o2(colorMatrix, 0.97f);
                cm.h(colorMatrix, 0.06f);
            }
            vpaVar.f(1, colorMatrix, v18.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            cm.o2(colorMatrix2, 0.85f);
            vpaVar.f(2, colorMatrix2, v18.d4);
        }
        int i5 = g() ? 352321536 : 0;
        if (vpaVar.g != i5) {
            vpaVar.g = i5;
            vpaVar.j++;
        }
    }

    @Override // f6c
    public final f6c h() {
        return this;
    }

    @Override // f6c
    public final void j(int i, int i2) {
    }
}
