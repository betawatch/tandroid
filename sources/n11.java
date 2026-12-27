// default package

import android.util.SparseArray;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n11 implements l11 {
    public final /* synthetic */ byte a = 1;
    public final int b;
    public final int c;
    public final Object d;

    public n11(kv7 kv7Var, cx4 cx4Var) {
        te8 te8Var = kv7Var.e;
        this.d = te8Var;
        te8Var.N(12);
        int E = te8Var.E();
        if ("audio/raw".equals(cx4Var.t)) {
            int w = ghe.w(cx4Var.Q) * cx4Var.N;
            if (E % w != 0) {
                rmf.g("BoxParsers", "Audio sample size mismatch. stsd sample size: " + w + ", stsz sample size: " + E);
                E = w;
            }
        }
        this.b = E == 0 ? -1 : E;
        this.c = te8Var.E();
    }

    @Override // l11
    public final int a() {
        return this.b;
    }

    @Override // l11
    public final int b() {
        return this.c;
    }

    @Override // l11
    public final int c() {
        int i = this.b;
        return i == -1 ? ((te8) this.d).E() : i;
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

    public n11(int i, int i2, SparseArray sparseArray) {
        this.b = i;
        this.c = i2;
        this.d = sparseArray;
    }

    public n11(int i, int i2) {
        this.d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.b = i;
        this.c = i2;
    }
}
