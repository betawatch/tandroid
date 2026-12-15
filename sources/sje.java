// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class sje {
    public static final void b(sje sjeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            c1e c1eVar = new c1e();
            c1eVar.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            sjeVar.a(c1eVar);
            ByteBuffer byteBuffer = (ByteBuffer) c1eVar.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            gfc.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(c1e c1eVar);

    public final int c() {
        int[] iArr;
        zre zreVar = (zre) this;
        String str = zreVar.x;
        String str2 = zreVar.r;
        String str3 = zreVar.n;
        String str4 = zreVar.h;
        byte[] bArr = zreVar.e;
        long j = zreVar.a;
        int i = 0;
        int l = j != 0 ? c1e.l(j) + c1e.m(1) : 0;
        ese[] eseVarArr = zreVar.d;
        if (eseVarArr != null && eseVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                ese[] eseVarArr2 = zreVar.d;
                if (i2 >= eseVarArr2.length) {
                    break;
                }
                ese eseVar = eseVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = vwd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            l += c1e.n(bArr.length) + bArr.length + c1e.m(4);
        }
        if (!Arrays.equals(zreVar.f, bArr2)) {
            byte[] bArr3 = zreVar.f;
            l += c1e.n(bArr3.length) + bArr3.length + c1e.m(6);
        }
        if (str4 != null && !str4.equals("")) {
            l += c1e.h(8, str4);
        }
        int i3 = zreVar.c;
        if (i3 != 0) {
            l += (i3 >= 0 ? c1e.n(i3) : 10) + c1e.m(11);
        }
        if (str3 != null && !str3.equals("")) {
            l += c1e.h(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            l += c1e.h(14, str2);
        }
        long j2 = zreVar.s;
        if (j2 != 180000) {
            l += c1e.l((j2 << 1) ^ (j2 >> 63)) + c1e.m(15);
        }
        long j3 = zreVar.b;
        if (j3 != 0) {
            l += c1e.l(j3) + c1e.m(17);
        }
        if (!Arrays.equals(zreVar.w, bArr2)) {
            byte[] bArr4 = zreVar.w;
            l += c1e.n(bArr4.length) + bArr4.length + c1e.m(18);
        }
        int[] iArr2 = zreVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = zreVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? c1e.n(i5) : 10;
                i++;
            }
            l = l + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            l += c1e.h(24, str);
        }
        return zreVar.E ? c1e.m(25) + 1 + l : l;
    }

    public final sje d() {
        sje sjeVar = (sje) super.clone();
        Object obj = qke.a;
        return sjeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            rhf.a(null, this, new StringBuffer(), stringBuffer);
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
