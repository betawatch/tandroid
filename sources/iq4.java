// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iq4 {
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
    public final int m = eve.Gh;
    public final int n = eve.Hh;
    public final int o = eve.Ih;
    public final int p = eve.Jh;
    public final int q = eve.Rh;
    public final int r = eve.Sh;
    public final int s = eve.Th;

    public iq4(int i) {
        this.i = i;
        a();
    }

    public final void a() {
        int i = this.i;
        if (i == 0) {
            int v0 = eve.v0(null, this.m, false);
            this.j = v0;
            int v02 = eve.v0(null, this.n, false);
            this.k = v02;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v0, v02}, (float[]) null, Shader.TileMode.CLAMP);
            return;
        }
        if (i == 1) {
            int v03 = eve.v0(null, this.o, false);
            this.j = v03;
            int v04 = eve.v0(null, this.p, false);
            this.k = v04;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v03, v04}, (float[]) null, Shader.TileMode.CLAMP);
            return;
        }
        if (i == 3) {
            int v05 = eve.v0(null, this.q, false);
            this.j = v05;
            int v06 = eve.v0(null, this.s, false);
            this.l = v06;
            int v07 = eve.v0(null, this.r, false);
            this.k = v07;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v05, v06, v07}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        }
    }

    public final void b(Paint paint) {
        int i = this.i;
        if (i != 0 && i != 1 && i != 3) {
            paint.setShader(null);
            paint.setColor(eve.v0(null, eve.Kh, false));
        } else {
            if (a3i.e(512)) {
                paint.setShader(this.g);
                return;
            }
            paint.setShader(null);
            int i2 = this.j;
            int i3 = this.k;
            if (i == 3) {
                paint.setColor(im2.f(0.5f, im2.f(0.5f, i2, i3), this.l));
            } else {
                paint.setColor(im2.f(0.5f, i2, i3));
            }
        }
    }
}
