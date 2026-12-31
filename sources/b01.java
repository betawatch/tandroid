// default package

import android.util.SparseArray;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b01 implements zz0 {
    public final /* synthetic */ byte a = 1;
    public final int b;
    public final int c;
    public final Object d;

    public b01(gl7 gl7Var, qq4 qq4Var) {
        h48 h48Var = gl7Var.e;
        this.d = h48Var;
        h48Var.N(12);
        int E = h48Var.E();
        if ("audio/raw".equals(qq4Var.t)) {
            int w = pjf.w(qq4Var.Q) * qq4Var.N;
            if (E % w != 0) {
                log.g("BoxParsers", "Audio sample size mismatch. stsd sample size: " + w + ", stsz sample size: " + E);
                E = w;
            }
        }
        this.b = E == 0 ? -1 : E;
        this.c = h48Var.E();
    }

    @Override // zz0
    public final int a() {
        return this.b;
    }

    @Override // zz0
    public final int b() {
        return this.c;
    }

    @Override // zz0
    public final int c() {
        int i = this.b;
        return i == -1 ? ((h48) this.d).E() : i;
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

    public b01(int i, int i2, SparseArray sparseArray) {
        this.b = i;
        this.c = i2;
        this.d = sparseArray;
    }

    public b01(int i, int i2) {
        this.d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.b = i;
        this.c = i2;
    }
}
