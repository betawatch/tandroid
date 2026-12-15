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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c0c implements cyb {
    public cyb a;
    public final SparseIntArray b = new SparseIntArray();
    public final yha c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ a1c g;
    public final /* synthetic */ a1c h;

    public c0c(a1c a1cVar) {
        this.h = a1cVar;
        this.g = a1cVar;
        yha yhaVar = new yha();
        this.c = yhaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, joa.S0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, joa.S0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        yhaVar.i(3).c.a(TLObject.FLAG_30);
        if (yhaVar.f != Integer.MAX_VALUE) {
            yhaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            yhaVar.j++;
        }
    }

    @Override // cyb
    public final boolean a() {
        s0c s0cVar = this.h.r1;
        if (s0cVar != null) {
            return s0cVar.a();
        }
        s0c s0cVar2 = this.g.r1;
        if (s0cVar2 != null) {
            return s0cVar2.a();
        }
        cyb cybVar = this.a;
        return cybVar != null ? cybVar.a() : gyb.I.o();
    }

    @Override // cyb
    public final ColorFilter b() {
        return gyb.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // cyb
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
        yha yhaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return yhaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return yhaVar.c(2);
            case 4:
                return this.d;
            default:
                cyb cybVar = this.a;
                return cybVar != null ? cybVar.c(str) : gyb.U0(str);
        }
    }

    @Override // cyb
    public final yha d() {
        return this.c;
    }

    @Override // cyb
    public final boolean e() {
        return joa.C0;
    }

    @Override // cyb
    public final int f(int i) {
        return i(i);
    }

    @Override // cyb
    public final boolean g() {
        cyb cybVar = this.a;
        return cybVar != null ? cybVar.g() : gyb.X.e();
    }

    @Override // cyb
    public final Drawable getDrawable(String str) {
        cyb cybVar = this.a;
        return cybVar != null ? cybVar.getDrawable(str) : gyb.P0(str);
    }

    @Override // cyb
    public final int i(int i) {
        cyb cybVar = this.a;
        return cybVar != null ? cybVar.i(i) : gyb.v0(null, i, false);
    }

    @Override // cyb
    public final int k(int i) {
        cyb cybVar = this.a;
        return cybVar != null ? cybVar.k(i) : i(i);
    }

    public final void l(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        u89 u89Var;
        int i = gyb.Wc;
        int i2 = i(i);
        int i3 = i(gyb.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof ao7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        yha yhaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && bf6.e(32)) {
            if (z) {
                ao7 ao7Var = (ao7) drawable;
                bitmap = ao7Var.h;
                u89Var = new u89((Object) ao7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                u89Var = null;
            } else {
                bitmap = null;
                u89Var = null;
            }
            yhaVar.h(bitmap, u89Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            yhaVar.h(null, null);
            int i4 = gyb.Tc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(gyb.Uc);
        }
        yhaVar.i(1).c.a(i2);
        yhaVar.i(2).c.a(i3);
        if (yhaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            yhaVar.f(1, null, uv7.d4);
            yhaVar.f(2, null, uv7.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((ao7) drawable).s >= 0.0f) {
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
                float f2 = ((ao7) drawable).s;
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
            yhaVar.f(1, colorMatrix, uv7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            bm.o2(colorMatrix2, 0.85f);
            yhaVar.f(2, colorMatrix2, uv7.d4);
        }
        int i5 = g() ? 352321536 : 0;
        if (yhaVar.g != i5) {
            yhaVar.g = i5;
            yhaVar.j++;
        }
    }

    @Override // cyb
    public final cyb h() {
        return this;
    }

    @Override // cyb
    public final void j(int i, int i2) {
    }
}
