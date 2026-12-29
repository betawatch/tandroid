// default package

import android.util.SparseArray;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m01 implements k01 {
    public final /* synthetic */ byte a = 1;
    public final int b;
    public final int c;
    public final Object d;

    public m01(mp7 mp7Var, et4 et4Var) {
        r88 r88Var = mp7Var.e;
        this.d = r88Var;
        r88Var.N(12);
        int E = r88Var.E();
        if ("audio/raw".equals(et4Var.t)) {
            int w = lbf.w(et4Var.Q) * et4Var.N;
            if (E % w != 0) {
                tgg.g("BoxParsers", "Audio sample size mismatch. stsd sample size: " + w + ", stsz sample size: " + E);
                E = w;
            }
        }
        this.b = E == 0 ? -1 : E;
        this.c = r88Var.E();
    }

    @Override // k01
    public final int a() {
        return this.b;
    }

    @Override // k01
    public final int b() {
        return this.c;
    }

    @Override // k01
    public final int c() {
        int i = this.b;
        return i == -1 ? ((r88) this.d).E() : i;
    }

    public final byte d(int i, int i2) {
        return ((byte[][]) this.d)[i2][i];
    }

    public final void e(int i, int i2, int i3) {
        ((byte[][]) this.d)[i2][i] = (byte) i3;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                int i = this.b;
                int i2 = this.c;
                StringBuilder sb = new StringBuilder(((i << 1) * i2) + 2);
                for (int i3 = 0; i3 < i2; i3++) {
                    byte[] bArr = ((byte[][]) this.d)[i3];
                    for (int i4 = 0; i4 < i; i4++) {
                        byte b = bArr[i4];
                        if (b == 0) {
                            sb.append(" 0");
                        } else if (b != 1) {
                            sb.append("  ");
                        } else {
                            sb.append(" 1");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public m01(int i, int i2, SparseArray sparseArray) {
        this.b = i;
        this.c = i2;
        this.d = sparseArray;
    }

    public m01(int i, int i2) {
        this.d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.b = i;
        this.c = i2;
    }
}
