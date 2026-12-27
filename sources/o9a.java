// default package

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o9a {
    public final s63 a;
    public final int b;
    public final td8 c;
    public k11 d;
    public k11 e;
    public k11 f;
    public long g;

    public o9a(s63 s63Var) {
        this.a = s63Var;
        synchronized (s63Var) {
            ((ph3) s63Var.d).c.getClass();
        }
        this.b = 65536;
        this.c = new td8(32);
        k11 k11Var = new k11(0L, 65536);
        this.d = k11Var;
        this.e = k11Var;
        this.f = k11Var;
    }

    public static k11 d(k11 k11Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= k11Var.b) {
            k11Var = (k11) k11Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (k11Var.b - j));
            gl glVar = (gl) k11Var.c;
            byteBuffer.put(glVar.a, ((int) (j - k11Var.a)) + glVar.b, min);
            i -= min;
            j += min;
            if (j == k11Var.b) {
                k11Var = (k11) k11Var.d;
            }
        }
        return k11Var;
    }

    public static k11 e(k11 k11Var, long j, byte[] bArr, int i) {
        while (j >= k11Var.b) {
            k11Var = (k11) k11Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (k11Var.b - j));
            gl glVar = (gl) k11Var.c;
            System.arraycopy(glVar.a, ((int) (j - k11Var.a)) + glVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == k11Var.b) {
                k11Var = (k11) k11Var.d;
            }
        }
        return k11Var;
    }

    public static k11 f(k11 k11Var, se3 se3Var, pg1 pg1Var, td8 td8Var) {
        if (se3Var.getFlag(TLObject.FLAG_30)) {
            long j = pg1Var.b;
            int i = 1;
            td8Var.K(1);
            k11 e = e(k11Var, j, td8Var.a, 1);
            long j2 = j + 1;
            byte b = td8Var.a[0];
            boolean z = (b & 128) != 0;
            int i2 = b & Byte.MAX_VALUE;
            y83 y83Var = se3Var.b;
            byte[] bArr = y83Var.a;
            if (bArr == null) {
                y83Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            k11Var = e(e, j2, y83Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                td8Var.K(2);
                k11Var = e(k11Var, j3, td8Var.a, 2);
                j3 += 2;
                i = td8Var.H();
            }
            int[] iArr = y83Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = y83Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                td8Var.K(i3);
                k11Var = e(k11Var, j3, td8Var.a, i3);
                j3 += i3;
                td8Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = td8Var.H();
                    iArr2[i4] = td8Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = pg1Var.a - ((int) (j3 - pg1Var.b));
            }
            l4e l4eVar = (l4e) pg1Var.c;
            String str = ufe.a;
            byte[] bArr2 = l4eVar.b;
            byte[] bArr3 = y83Var.a;
            byte b2 = l4eVar.a;
            int i5 = l4eVar.c;
            int i6 = l4eVar.d;
            y83Var.f = i;
            y83Var.d = iArr;
            y83Var.e = iArr2;
            y83Var.b = bArr2;
            y83Var.a = bArr3;
            y83Var.c = b2;
            y83Var.g = i5;
            y83Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = y83Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                x83 x83Var = y83Var.j;
                x83Var.getClass();
                x83Var.a(i5, i6);
            }
            long j4 = pg1Var.b;
            int i7 = (int) (j3 - j4);
            pg1Var.b = j4 + i7;
            pg1Var.a -= i7;
        }
        if (!se3Var.hasSupplementalData()) {
            se3Var.b(pg1Var.a);
            return d(k11Var, pg1Var.b, se3Var.c, pg1Var.a);
        }
        td8Var.K(4);
        k11 e2 = e(k11Var, pg1Var.b, td8Var.a, 4);
        int E = td8Var.E();
        pg1Var.b += 4;
        pg1Var.a -= 4;
        se3Var.b(E);
        k11 d = d(e2, pg1Var.b, se3Var.c, E);
        pg1Var.b += E;
        int i8 = pg1Var.a - E;
        pg1Var.a = i8;
        ByteBuffer byteBuffer = se3Var.f;
        if (byteBuffer == null || byteBuffer.capacity() < i8) {
            se3Var.f = ByteBuffer.allocate(i8);
        } else {
            se3Var.f.clear();
        }
        return d(d, pg1Var.b, se3Var.f, pg1Var.a);
    }

    public final void a(k11 k11Var) {
        if (((gl) k11Var.c) == null) {
            return;
        }
        s63 s63Var = this.a;
        synchronized (s63Var) {
            ((ph3) s63Var.d).c.z(k11Var);
            k11 k11Var2 = k11Var;
            while (k11Var2 != null) {
                gl glVar = (gl) k11Var2.c;
                glVar.getClass();
                s63Var.z(glVar);
                k11Var2 = (k11) k11Var2.d;
                if (k11Var2 == null || ((gl) k11Var2.c) == null) {
                    k11Var2 = null;
                }
            }
        }
        k11Var.c = null;
        k11Var.d = null;
    }

    public final void b(long j) {
        k11 k11Var;
        if (j != -1) {
            while (true) {
                k11Var = this.d;
                if (j < k11Var.b) {
                    break;
                }
                s63 s63Var = this.a;
                gl glVar = (gl) k11Var.c;
                synchronized (s63Var) {
                    ((ph3) s63Var.d).c.y(glVar);
                    s63Var.z(glVar);
                }
                k11 k11Var2 = this.d;
                k11Var2.c = null;
                k11 k11Var3 = (k11) k11Var2.d;
                k11Var2.d = null;
                this.d = k11Var3;
            }
            if (this.e.a < k11Var.a) {
                this.e = k11Var;
            }
        }
    }

    public final int c(int i) {
        gl a;
        k11 k11Var = this.f;
        if (((gl) k11Var.c) == null) {
            s63 s63Var = this.a;
            synchronized (s63Var) {
                a = ((ph3) s63Var.d).c.a();
                ((HashMap) s63Var.b).put(a, (ew8) s63Var.c);
                oh3 oh3Var = (oh3) ((ph3) s63Var.d).p.get((ew8) s63Var.c);
                if (oh3Var != null) {
                    oh3Var.a();
                }
            }
            k11 k11Var2 = new k11(this.f.b, this.b);
            k11Var.c = a;
            k11Var.d = k11Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
