// default package

import android.util.SparseArray;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t01 implements r01 {
    public final /* synthetic */ byte a = 1;
    public final int b;
    public final int c;
    public final Object d;

    public t01(cu7 cu7Var, ew4 ew4Var) {
        jd8 jd8Var = cu7Var.e;
        this.d = jd8Var;
        jd8Var.N(12);
        int E = jd8Var.E();
        if ("audio/raw".equals(ew4Var.t)) {
            int w = ovc.w(ew4Var.Q) * ew4Var.N;
            if (E % w != 0) {
                v0e.g("BoxParsers", "Audio sample size mismatch. stsd sample size: " + w + ", stsz sample size: " + E);
                E = w;
            }
        }
        this.b = E == 0 ? -1 : E;
        this.c = jd8Var.E();
    }

    @Override // r01
    public final int a() {
        return this.b;
    }

    @Override // r01
    public final int b() {
        return this.c;
    }

    @Override // r01
    public final int c() {
        int i = this.b;
        return i == -1 ? ((jd8) this.d).E() : i;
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

    public t01(int i, int i2, SparseArray sparseArray) {
        this.b = i;
        this.c = i2;
        this.d = sparseArray;
    }

    public t01(int i, int i2) {
        this.d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.b = i;
        this.c = i2;
    }
}
