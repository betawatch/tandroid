// default package

import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cm5 {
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

    public cm5(int i) {
        this.i = i;
    }

    public final void a(float f) {
        int i = this.i;
        if (i == 0) {
            int i2 = this.j;
            int i3 = j6c.Ch;
            if (i2 != j6c.v0(null, i3, false) || this.k != j6c.v0(null, j6c.Dh, false)) {
                int v0 = j6c.v0(null, i3, false);
                this.j = v0;
                int v02 = j6c.v0(null, j6c.Dh, false);
                this.k = v02;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v0, v02}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else if (i == 1) {
            int i4 = this.j;
            int i5 = j6c.Eh;
            if (i4 != j6c.v0(null, i5, false) || this.k != j6c.v0(null, j6c.Fh, false)) {
                int v03 = j6c.v0(null, i5, false);
                this.j = v03;
                int v04 = j6c.v0(null, j6c.Fh, false);
                this.k = v04;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v03, v04}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else {
            if (i != 3) {
                return;
            }
            int i6 = this.j;
            int i7 = j6c.Rh;
            if (i6 != j6c.v0(null, i7, false) || this.k != j6c.v0(null, j6c.Sh, false) || this.l != j6c.v0(null, j6c.Th, false)) {
                int v05 = j6c.v0(null, j6c.Sh, false);
                this.k = v05;
                int v06 = j6c.v0(null, j6c.Th, false);
                this.l = v06;
                int v07 = j6c.v0(null, i7, false);
                this.j = v07;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{v05, v06, v07}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        int M = cm.M(130.0f);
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
        float i8 = xv2.i(0.32f, f, 16.0f, this.f);
        this.f = i8;
        float f3 = this.e;
        if (i8 > f3) {
            this.f = f3;
            i8 = f3;
        }
        float interpolation = i83.g.getInterpolation(i8 / f3);
        float f4 = M;
        float f5 = this.c;
        float f6 = ((((this.a - f5) * interpolation) + f5) * f4) - 200.0f;
        float f7 = this.d;
        float f8 = ((((this.b - f7) * interpolation) + f7) * f4) - 200.0f;
        float f9 = (f4 / 400.0f) * (i == 3 ? 2.0f : 1.5f);
        Matrix matrix = this.h;
        matrix.reset();
        matrix.postTranslate(f6, f8);
        matrix.postScale(f9, f9, f6 + 200.0f, f8 + 200.0f);
        this.g.setLocalMatrix(matrix);
    }

    public final void b() {
        int i = this.i;
        if (i == 0) {
            SecureRandom secureRandom = Utilities.b;
            this.a = ny6.b(secureRandom.nextInt(100), 0.1f, 100.0f, 0.2f);
            this.b = ny6.b(secureRandom.nextInt(100), 0.1f, 100.0f, 0.7f);
        } else if (i == 3) {
            SecureRandom secureRandom2 = Utilities.b;
            this.a = ny6.b(secureRandom2.nextInt(100), 0.1f, 100.0f, 0.6f);
            this.b = (secureRandom2.nextInt(100) * 0.1f) / 100.0f;
        } else {
            SecureRandom secureRandom3 = Utilities.b;
            this.a = y40.B(secureRandom3.nextInt(100), 100.0f, 0.2f, 0.8f);
            this.b = secureRandom3.nextInt(100) / 100.0f;
        }
    }
}
