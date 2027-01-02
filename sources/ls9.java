// default package

import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ls9 {
    public final qg2 a;
    public final int b;
    public final r18 c;
    public tz0 d;
    public tz0 e;
    public tz0 f;
    public long g;

    public ls9(qg2 qg2Var) {
        this.a = qg2Var;
        synchronized (qg2Var) {
            ((bc3) qg2Var.d).c.getClass();
        }
        this.b = 65536;
        this.c = new r18(32);
        tz0 tz0Var = new tz0(0L, 65536);
        this.d = tz0Var;
        this.e = tz0Var;
        this.f = tz0Var;
    }

    public static tz0 d(tz0 tz0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= tz0Var.b) {
            tz0Var = (tz0) tz0Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (tz0Var.b - j));
            vk vkVar = (vk) tz0Var.c;
            byteBuffer.put(vkVar.a, ((int) (j - tz0Var.a)) + vkVar.b, min);
            i -= min;
            j += min;
            if (j == tz0Var.b) {
                tz0Var = (tz0) tz0Var.d;
            }
        }
        return tz0Var;
    }

    public static tz0 e(tz0 tz0Var, long j, byte[] bArr, int i) {
        while (j >= tz0Var.b) {
            tz0Var = (tz0) tz0Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (tz0Var.b - j));
            vk vkVar = (vk) tz0Var.c;
            System.arraycopy(vkVar.a, ((int) (j - tz0Var.a)) + vkVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == tz0Var.b) {
                tz0Var = (tz0) tz0Var.d;
            }
        }
        return tz0Var;
    }

    public static tz0 f(tz0 tz0Var, d93 d93Var, ne1 ne1Var, r18 r18Var) {
        if (d93Var.getFlag(TLObject.FLAG_30)) {
            long j = ne1Var.b;
            int i = 1;
            r18Var.K(1);
            tz0 e = e(tz0Var, j, r18Var.a, 1);
            long j2 = j + 1;
            byte b = r18Var.a[0];
            boolean z = (b & 128) != 0;
            int i2 = b & Byte.MAX_VALUE;
            m33 m33Var = d93Var.b;
            byte[] bArr = m33Var.a;
            if (bArr == null) {
                m33Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            tz0Var = e(e, j2, m33Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                r18Var.K(2);
                tz0Var = e(tz0Var, j3, r18Var.a, 2);
                j3 += 2;
                i = r18Var.H();
            }
            int[] iArr = m33Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = m33Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                r18Var.K(i3);
                tz0Var = e(tz0Var, j3, r18Var.a, i3);
                j3 += i3;
                r18Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = r18Var.H();
                    iArr2[i4] = r18Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = ne1Var.a - ((int) (j3 - ne1Var.b));
            }
            o8f o8fVar = (o8f) ne1Var.c;
            String str = ojf.a;
            byte[] bArr2 = o8fVar.b;
            byte[] bArr3 = m33Var.a;
            byte b2 = o8fVar.a;
            int i5 = o8fVar.c;
            int i6 = o8fVar.d;
            m33Var.f = i;
            m33Var.d = iArr;
            m33Var.e = iArr2;
            m33Var.b = bArr2;
            m33Var.a = bArr3;
            m33Var.c = b2;
            m33Var.g = i5;
            m33Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = m33Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                l33 l33Var = m33Var.j;
                l33Var.getClass();
                l33Var.a(i5, i6);
            }
            long j4 = ne1Var.b;
            int i7 = (int) (j3 - j4);
            ne1Var.b = j4 + i7;
            ne1Var.a -= i7;
        }
        if (!d93Var.hasSupplementalData()) {
            d93Var.c(ne1Var.a);
            return d(tz0Var, ne1Var.b, d93Var.c, ne1Var.a);
        }
        r18Var.K(4);
        tz0 e2 = e(tz0Var, ne1Var.b, r18Var.a, 4);
        int E = r18Var.E();
        ne1Var.b += 4;
        ne1Var.a -= 4;
        d93Var.c(E);
        tz0 d = d(e2, ne1Var.b, d93Var.c, E);
        ne1Var.b += E;
        int i8 = ne1Var.a - E;
        ne1Var.a = i8;
        ByteBuffer byteBuffer = d93Var.f;
        if (byteBuffer == null || byteBuffer.capacity() < i8) {
            d93Var.f = ByteBuffer.allocate(i8);
        } else {
            d93Var.f.clear();
        }
        return d(d, ne1Var.b, d93Var.f, ne1Var.a);
    }

    public final void a(tz0 tz0Var) {
        if (((vk) tz0Var.c) == null) {
            return;
        }
        qg2 qg2Var = this.a;
        synchronized (qg2Var) {
            ((bc3) qg2Var.d).c.z(tz0Var);
            tz0 tz0Var2 = tz0Var;
            while (tz0Var2 != null) {
                vk vkVar = (vk) tz0Var2.c;
                vkVar.getClass();
                qg2Var.H(vkVar);
                tz0Var2 = (tz0) tz0Var2.d;
                if (tz0Var2 == null || ((vk) tz0Var2.c) == null) {
                    tz0Var2 = null;
                }
            }
        }
        tz0Var.c = null;
        tz0Var.d = null;
    }

    public final void b(long j) {
        tz0 tz0Var;
        if (j != -1) {
            while (true) {
                tz0Var = this.d;
                if (j < tz0Var.b) {
                    break;
                }
                qg2 qg2Var = this.a;
                vk vkVar = (vk) tz0Var.c;
                synchronized (qg2Var) {
                    ((bc3) qg2Var.d).c.y(vkVar);
                    qg2Var.H(vkVar);
                }
                tz0 tz0Var2 = this.d;
                tz0Var2.c = null;
                tz0 tz0Var3 = (tz0) tz0Var2.d;
                tz0Var2.d = null;
                this.d = tz0Var3;
            }
            if (this.e.a < tz0Var.a) {
                this.e = tz0Var;
            }
        }
    }

    public final int c(int i) {
        vk a;
        tz0 tz0Var = this.f;
        if (((vk) tz0Var.c) == null) {
            qg2 qg2Var = this.a;
            synchronized (qg2Var) {
                a = ((bc3) qg2Var.d).c.a();
                ((HashMap) qg2Var.b).put(a, (yi8) qg2Var.c);
                ac3 ac3Var = (ac3) ((bc3) qg2Var.d).p.get((yi8) qg2Var.c);
                if (ac3Var != null) {
                    ac3Var.a();
                }
            }
            tz0 tz0Var2 = new tz0(this.f.b, this.b);
            tz0Var.c = a;
            tz0Var.d = tz0Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
