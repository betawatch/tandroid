// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ar4 {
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
    public final int m = brb.Oh;
    public final int n = brb.Ph;
    public final int o = brb.Qh;
    public final int p = brb.Rh;
    public final int q = brb.Zh;
    public final int r = brb.ai;
    public final int s = brb.bi;

    public ar4(int i) {
        this.i = i;
        a();
    }

    public final void a() {
        int i = this.i;
        if (i == 0) {
            int w0 = brb.w0(null, this.m, false);
            this.j = w0;
            int w02 = brb.w0(null, this.n, false);
            this.k = w02;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{w0, w02}, (float[]) null, Shader.TileMode.CLAMP);
            return;
        }
        if (i == 1) {
            int w03 = brb.w0(null, this.o, false);
            this.j = w03;
            int w04 = brb.w0(null, this.p, false);
            this.k = w04;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{w03, w04}, (float[]) null, Shader.TileMode.CLAMP);
            return;
        }
        if (i == 3) {
            int w05 = brb.w0(null, this.q, false);
            this.j = w05;
            int w06 = brb.w0(null, this.s, false);
            this.l = w06;
            int w07 = brb.w0(null, this.r, false);
            this.k = w07;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{w05, w06, w07}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        }
    }

    public final void b(Paint paint) {
        int i = this.i;
        if (i != 0 && i != 1 && i != 3) {
            paint.setShader(null);
            paint.setColor(brb.w0(null, brb.Sh, false));
        } else {
            if (ga6.e(512)) {
                paint.setShader(this.g);
                return;
            }
            paint.setShader(null);
            int i2 = this.j;
            int i3 = this.k;
            if (i == 3) {
                paint.setColor(co2.f(0.5f, co2.f(0.5f, i2, i3), this.l));
            } else {
                paint.setColor(co2.f(0.5f, i2, i3));
            }
        }
    }
}
