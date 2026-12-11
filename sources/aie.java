// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class aie {
    public static final void b(aie aieVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            lrd lrdVar = new lrd();
            lrdVar.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            aieVar.a(lrdVar);
            ByteBuffer byteBuffer = (ByteBuffer) lrdVar.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            odc.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(lrd lrdVar);

    public final int c() {
        int[] iArr;
        gqe gqeVar = (gqe) this;
        String str = gqeVar.x;
        String str2 = gqeVar.r;
        String str3 = gqeVar.n;
        String str4 = gqeVar.h;
        byte[] bArr = gqeVar.e;
        long j = gqeVar.a;
        int i = 0;
        int u = j != 0 ? lrd.u(j) + lrd.v(1) : 0;
        lqe[] lqeVarArr = gqeVar.d;
        if (lqeVarArr != null && lqeVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                lqe[] lqeVarArr2 = gqeVar.d;
                if (i2 >= lqeVarArr2.length) {
                    break;
                }
                lqe lqeVar = lqeVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = evd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            u += lrd.w(bArr.length) + bArr.length + lrd.v(4);
        }
        if (!Arrays.equals(gqeVar.f, bArr2)) {
            byte[] bArr3 = gqeVar.f;
            u += lrd.w(bArr3.length) + bArr3.length + lrd.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            u += lrd.q(8, str4);
        }
        int i3 = gqeVar.c;
        if (i3 != 0) {
            u += (i3 >= 0 ? lrd.w(i3) : 10) + lrd.v(11);
        }
        if (str3 != null && !str3.equals("")) {
            u += lrd.q(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            u += lrd.q(14, str2);
        }
        long j2 = gqeVar.s;
        if (j2 != 180000) {
            u += lrd.u((j2 << 1) ^ (j2 >> 63)) + lrd.v(15);
        }
        long j3 = gqeVar.b;
        if (j3 != 0) {
            u += lrd.u(j3) + lrd.v(17);
        }
        if (!Arrays.equals(gqeVar.w, bArr2)) {
            byte[] bArr4 = gqeVar.w;
            u += lrd.w(bArr4.length) + bArr4.length + lrd.v(18);
        }
        int[] iArr2 = gqeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = gqeVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? lrd.w(i5) : 10;
                i++;
            }
            u = u + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            u += lrd.q(24, str);
        }
        return gqeVar.E ? lrd.v(25) + 1 + u : u;
    }

    public final aie d() {
        aie aieVar = (aie) super.clone();
        Object obj = yie.a;
        return aieVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            yff.a(null, this, new StringBuffer(), stringBuffer);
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
