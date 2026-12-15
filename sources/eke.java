// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class eke {
    public static final void b(eke ekeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            o1e o1eVar = new o1e();
            o1eVar.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            ekeVar.a(o1eVar);
            ByteBuffer byteBuffer = (ByteBuffer) o1eVar.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            pfc.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(o1e o1eVar);

    public final int c() {
        int[] iArr;
        lse lseVar = (lse) this;
        String str = lseVar.x;
        String str2 = lseVar.r;
        String str3 = lseVar.n;
        String str4 = lseVar.h;
        byte[] bArr = lseVar.e;
        long j = lseVar.a;
        int i = 0;
        int l = j != 0 ? o1e.l(j) + o1e.m(1) : 0;
        qse[] qseVarArr = lseVar.d;
        if (qseVarArr != null && qseVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                qse[] qseVarArr2 = lseVar.d;
                if (i2 >= qseVarArr2.length) {
                    break;
                }
                qse qseVar = qseVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = hxd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            l += o1e.n(bArr.length) + bArr.length + o1e.m(4);
        }
        if (!Arrays.equals(lseVar.f, bArr2)) {
            byte[] bArr3 = lseVar.f;
            l += o1e.n(bArr3.length) + bArr3.length + o1e.m(6);
        }
        if (str4 != null && !str4.equals("")) {
            l += o1e.h(8, str4);
        }
        int i3 = lseVar.c;
        if (i3 != 0) {
            l += (i3 >= 0 ? o1e.n(i3) : 10) + o1e.m(11);
        }
        if (str3 != null && !str3.equals("")) {
            l += o1e.h(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            l += o1e.h(14, str2);
        }
        long j2 = lseVar.s;
        if (j2 != 180000) {
            l += o1e.l((j2 << 1) ^ (j2 >> 63)) + o1e.m(15);
        }
        long j3 = lseVar.b;
        if (j3 != 0) {
            l += o1e.l(j3) + o1e.m(17);
        }
        if (!Arrays.equals(lseVar.w, bArr2)) {
            byte[] bArr4 = lseVar.w;
            l += o1e.n(bArr4.length) + bArr4.length + o1e.m(18);
        }
        int[] iArr2 = lseVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = lseVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? o1e.n(i5) : 10;
                i++;
            }
            l = l + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            l += o1e.h(24, str);
        }
        return lseVar.E ? o1e.m(25) + 1 + l : l;
    }

    public final eke d() {
        eke ekeVar = (eke) super.clone();
        Object obj = cle.a;
        return ekeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            dif.a(null, this, new StringBuffer(), stringBuffer);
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
