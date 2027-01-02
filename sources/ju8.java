// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ju8 {
    public static final float[] n = new ColorMatrix().getArray();
    public static final float[] o;
    public static final fh5 p;
    public final c15 a;
    public final b15 b;
    public final bn0 c;
    public final bn0 d;
    public final bn0 e;
    public final l25 f;
    public final bn0 g;
    public final l99 h = new l99(0, false);
    public final l99 i = new l99(0, false);
    public int j;
    public boolean k;
    public float l;
    public float m;

    static {
        ColorMatrix colorMatrix = new ColorMatrix();
        pm.i(colorMatrix, 0.65f);
        pm.p2(colorMatrix, 0.5f);
        o = colorMatrix.getArray();
        p = new fh5((byte) 25);
    }

    public ju8(n15 n15Var, wh0 wh0Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            wh0Var.m = true;
            c15 c15Var = wh0Var.h;
            this.a = c15Var;
            this.b = c15Var != null ? c15Var.d(4) : null;
        } else {
            this.a = null;
            this.b = null;
        }
        f25 iu8Var = new iu8(this, null);
        f25 iu8Var2 = new iu8(this, new hu8(wh0Var.c));
        this.c = a(n15Var, iu8Var);
        bn0 a = a(n15Var, iu8Var2);
        this.d = a;
        a.k = true;
        l25 l25Var = new l25(iu8Var2, new hu8(wh0Var.g));
        this.f = l25Var;
        bn0 a2 = a(n15Var, l25Var);
        this.e = a2;
        a2.k = true;
        this.g = a(n15Var, new hu8(wh0Var.c));
    }

    public final bn0 a(n15 n15Var, f25 f25Var) {
        bn0 bn0Var = new bn0(f25Var, f25Var, f25Var);
        bn0Var.j = n15Var;
        bn0Var.g = this.h;
        bn0Var.f = this.i;
        return bn0Var;
    }

    public final void b() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((zm0) it.next()).updateColors();
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void c(float f) {
        c15 c15Var;
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (this.l != f) {
            this.l = f;
            if (Build.VERSION.SDK_INT >= 31 && (c15Var = this.a) != null) {
                if (f > 0.0f) {
                    float[] fArr = n;
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = pm.V1(fArr[i], o[i], f);
                    }
                    colorMatrixColorFilter = new ColorMatrixColorFilter(fArr2);
                } else {
                    colorMatrixColorFilter = null;
                }
                if (c15Var.k != colorMatrixColorFilter) {
                    c15Var.k = colorMatrixColorFilter;
                    for (int i2 = 0; i2 < c15Var.b; i2++) {
                        ((a15) c15Var.a.get(i2)).c(colorMatrixColorFilter);
                    }
                }
            }
            b();
        }
    }
}
