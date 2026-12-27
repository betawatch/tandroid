// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oy4 {
    public float c;
    public float d;
    public float e;
    public float f;
    public RadialGradient g;
    public final int i;
    public int j;
    public int k;
    public int l;
    public float a = -1.0f;
    public float b = -1.0f;
    public final Matrix h = new Matrix();
    public final int m = fqd.Gh;
    public final int n = fqd.Hh;
    public final int o = fqd.Ih;
    public final int p = fqd.Jh;
    public final int q = fqd.Rh;
    public final int r = fqd.Sh;
    public final int s = fqd.Th;

    public oy4(int i) {
        this.i = i;
        a();
    }

    public final void a() {
        int i = this.i;
        if (i == 0) {
            int v0 = fqd.v0(null, this.m, false);
            this.j = v0;
            int v02 = fqd.v0(null, this.n, false);
            this.k = v02;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v0, v02}, (float[]) null, Shader.TileMode.CLAMP);
            return;
        }
        if (i == 1) {
            int v03 = fqd.v0(null, this.o, false);
            this.j = v03;
            int v04 = fqd.v0(null, this.p, false);
            this.k = v04;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v03, v04}, (float[]) null, Shader.TileMode.CLAMP);
            return;
        }
        if (i == 3) {
            int v05 = fqd.v0(null, this.q, false);
            this.j = v05;
            int v06 = fqd.v0(null, this.s, false);
            this.l = v06;
            int v07 = fqd.v0(null, this.r, false);
            this.k = v07;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v05, v06, v07}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        }
    }

    public final void b(Paint paint) {
        int i = this.i;
        if (i != 0 && i != 1 && i != 3) {
            paint.setShader(null);
            paint.setColor(fqd.v0(null, fqd.Kh, false));
        } else {
            if (gl6.e(512)) {
                paint.setShader(this.g);
                return;
            }
            paint.setShader(null);
            int i2 = this.j;
            int i3 = this.k;
            if (i == 3) {
                paint.setColor(fr2.f(0.5f, fr2.f(0.5f, i2, i3), this.l));
            } else {
                paint.setColor(fr2.f(0.5f, i2, i3));
            }
        }
    }
}
