// default package

import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class re5 {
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

    public re5(int i) {
        this.i = i;
    }

    public final void a(float f) {
        int i = this.i;
        if (i == 0) {
            int i2 = this.j;
            int i3 = xtb.Kh;
            if (i2 != xtb.w0(null, i3, false) || this.k != xtb.w0(null, xtb.Lh, false)) {
                int w0 = xtb.w0(null, i3, false);
                this.j = w0;
                int w02 = xtb.w0(null, xtb.Lh, false);
                this.k = w02;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{w0, w02}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else if (i == 1) {
            int i4 = this.j;
            int i5 = xtb.Mh;
            if (i4 != xtb.w0(null, i5, false) || this.k != xtb.w0(null, xtb.Nh, false)) {
                int w03 = xtb.w0(null, i5, false);
                this.j = w03;
                int w04 = xtb.w0(null, xtb.Nh, false);
                this.k = w04;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{w03, w04}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else {
            if (i != 3) {
                return;
            }
            int i6 = this.j;
            int i7 = xtb.Zh;
            if (i6 != xtb.w0(null, i7, false) || this.k != xtb.w0(null, xtb.ai, false) || this.l != xtb.w0(null, xtb.bi, false)) {
                int w05 = xtb.w0(null, xtb.ai, false);
                this.k = w05;
                int w06 = xtb.w0(null, xtb.bi, false);
                this.l = w06;
                int w07 = xtb.w0(null, i7, false);
                this.j = w07;
                this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{w05, w06, w07}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        int M = ol.M(130.0f);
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
        float i8 = wt2.i(0.32f, f, 16.0f, this.f);
        this.f = i8;
        float f3 = this.e;
        if (i8 > f3) {
            this.f = f3;
            i8 = f3;
        }
        float interpolation = j63.g.getInterpolation(i8 / f3);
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
            this.a = ny6.d(secureRandom.nextInt(100), 0.1f, 100.0f, 0.2f);
            this.b = ny6.d(secureRandom.nextInt(100), 0.1f, 100.0f, 0.7f);
        } else if (i == 3) {
            SecureRandom secureRandom2 = Utilities.b;
            this.a = ny6.d(secureRandom2.nextInt(100), 0.1f, 100.0f, 0.6f);
            this.b = (secureRandom2.nextInt(100) * 0.1f) / 100.0f;
        } else {
            SecureRandom secureRandom3 = Utilities.b;
            this.a = z00.B(secureRandom3.nextInt(100), 100.0f, 0.2f, 0.8f);
            this.b = secureRandom3.nextInt(100) / 100.0f;
        }
    }
}
