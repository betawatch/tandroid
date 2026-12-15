// default package

import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class eh5 {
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

    public eh5(int i) {
        this.i = i;
    }

    public final void a(float f) {
        int i = this.i;
        if (i == 0) {
            int i2 = this.j;
            int i3 = vxb.Ch;
            if (i2 != vxb.v0(null, i3, false) || this.k != vxb.v0(null, vxb.Dh, false)) {
                int v0 = vxb.v0(null, i3, false);
                this.j = v0;
                int v02 = vxb.v0(null, vxb.Dh, false);
                this.k = v02;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v0, v02}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else if (i == 1) {
            int i4 = this.j;
            int i5 = vxb.Eh;
            if (i4 != vxb.v0(null, i5, false) || this.k != vxb.v0(null, vxb.Fh, false)) {
                int v03 = vxb.v0(null, i5, false);
                this.j = v03;
                int v04 = vxb.v0(null, vxb.Fh, false);
                this.k = v04;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v03, v04}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else {
            if (i != 3) {
                return;
            }
            int i6 = this.j;
            int i7 = vxb.Rh;
            if (i6 != vxb.v0(null, i7, false) || this.k != vxb.v0(null, vxb.Sh, false) || this.l != vxb.v0(null, vxb.Th, false)) {
                int v05 = vxb.v0(null, vxb.Sh, false);
                this.k = v05;
                int v06 = vxb.v0(null, vxb.Th, false);
                this.l = v06;
                int v07 = vxb.v0(null, i7, false);
                this.j = v07;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v05, v06, v07}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        int M = bm.M(130.0f);
        float f2 = this.e;
        if (f2 == 0.0f || this.f >= f2) {
            this.e = Utilities.b.nextInt(700) + 500;
            this.f = 0.0f;
            if (this.a == -1.0f) {
                b();
            }
            this.c = this.a;
            this.d = this.b;
            b();
        }
        float f3 = zu2.f(0.32f, f, 16.0f, this.f);
        this.f = f3;
        float f4 = this.e;
        if (f3 > f4) {
            this.f = f4;
            f3 = f4;
        }
        float interpolation = f73.g.getInterpolation(f3 / f4);
        float f5 = M;
        float f6 = this.c;
        float f7 = ((((this.a - f6) * interpolation) + f6) * f5) - 200.0f;
        float f8 = this.d;
        float f9 = ((((this.b - f8) * interpolation) + f8) * f5) - 200.0f;
        float f10 = (f5 / 400.0f) * (i == 3 ? 2.0f : 1.5f);
        Matrix matrix = this.h;
        matrix.reset();
        matrix.postTranslate(f7, f9);
        matrix.postScale(f10, f10, f7 + 200.0f, f9 + 200.0f);
        this.g.setLocalMatrix(matrix);
    }

    public final void b() {
        int i = this.i;
        if (i == 0) {
            SecureRandom secureRandom = Utilities.b;
            this.a = go4.A(secureRandom.nextInt(100), 0.1f, 100.0f, 0.2f);
            this.b = go4.A(secureRandom.nextInt(100), 0.1f, 100.0f, 0.7f);
        } else if (i == 3) {
            SecureRandom secureRandom2 = Utilities.b;
            this.a = go4.A(secureRandom2.nextInt(100), 0.1f, 100.0f, 0.6f);
            this.b = (secureRandom2.nextInt(100) * 0.1f) / 100.0f;
        } else {
            SecureRandom secureRandom3 = Utilities.b;
            this.a = o40.B(secureRandom3.nextInt(100), 100.0f, 0.2f, 0.8f);
            this.b = secureRandom3.nextInt(100) / 100.0f;
        }
    }
}
