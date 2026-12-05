// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class jhe {
    public static final void b(jhe jheVar, byte[] bArr, int i) {
        try {
            egd egdVar = new egd(i, bArr);
            jheVar.a(egdVar);
            ByteBuffer byteBuffer = (ByteBuffer) egdVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            ucc.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(egd egdVar);

    public final int c() {
        int[] iArr;
        qpe qpeVar = (qpe) this;
        String str = qpeVar.x;
        String str2 = qpeVar.r;
        String str3 = qpeVar.n;
        String str4 = qpeVar.h;
        byte[] bArr = qpeVar.e;
        long j = qpeVar.a;
        int i = 0;
        int u = j != 0 ? egd.u(j) + egd.v(1) : 0;
        vpe[] vpeVarArr = qpeVar.d;
        if (vpeVarArr != null && vpeVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                vpe[] vpeVarArr2 = qpeVar.d;
                if (i2 >= vpeVarArr2.length) {
                    break;
                }
                vpe vpeVar = vpeVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = nud.b;
        if (!Arrays.equals(bArr, bArr2)) {
            u += egd.w(bArr.length) + bArr.length + egd.v(4);
        }
        if (!Arrays.equals(qpeVar.f, bArr2)) {
            byte[] bArr3 = qpeVar.f;
            u += egd.w(bArr3.length) + bArr3.length + egd.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            u += egd.q(8, str4);
        }
        int i3 = qpeVar.c;
        if (i3 != 0) {
            u += (i3 >= 0 ? egd.w(i3) : 10) + egd.v(11);
        }
        if (str3 != null && !str3.equals("")) {
            u += egd.q(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            u += egd.q(14, str2);
        }
        long j2 = qpeVar.s;
        if (j2 != 180000) {
            u += egd.u((j2 << 1) ^ (j2 >> 63)) + egd.v(15);
        }
        long j3 = qpeVar.b;
        if (j3 != 0) {
            u += egd.u(j3) + egd.v(17);
        }
        if (!Arrays.equals(qpeVar.w, bArr2)) {
            byte[] bArr4 = qpeVar.w;
            u += egd.w(bArr4.length) + bArr4.length + egd.v(18);
        }
        int[] iArr2 = qpeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = qpeVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? egd.w(i5) : 10;
                i++;
            }
            u = u + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            u += egd.q(24, str);
        }
        return qpeVar.E ? egd.v(25) + 1 + u : u;
    }

    public final jhe d() {
        jhe jheVar = (jhe) super.clone();
        Object obj = hie.a;
        return jheVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            gff.a(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            valueOf = String.valueOf(e.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        } catch (InvocationTargetException e2) {
            valueOf = String.valueOf(e2.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        }
    }
}
