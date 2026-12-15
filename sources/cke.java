// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class cke {
    public static final void b(cke ckeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            m1e m1eVar = new m1e();
            m1eVar.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            ckeVar.a(m1eVar);
            ByteBuffer byteBuffer = (ByteBuffer) m1eVar.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            nfc.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(m1e m1eVar);

    public final int c() {
        int[] iArr;
        jse jseVar = (jse) this;
        String str = jseVar.x;
        String str2 = jseVar.r;
        String str3 = jseVar.n;
        String str4 = jseVar.h;
        byte[] bArr = jseVar.e;
        long j = jseVar.a;
        int i = 0;
        int l = j != 0 ? m1e.l(j) + m1e.m(1) : 0;
        ose[] oseVarArr = jseVar.d;
        if (oseVarArr != null && oseVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                ose[] oseVarArr2 = jseVar.d;
                if (i2 >= oseVarArr2.length) {
                    break;
                }
                ose oseVar = oseVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = fxd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            l += m1e.n(bArr.length) + bArr.length + m1e.m(4);
        }
        if (!Arrays.equals(jseVar.f, bArr2)) {
            byte[] bArr3 = jseVar.f;
            l += m1e.n(bArr3.length) + bArr3.length + m1e.m(6);
        }
        if (str4 != null && !str4.equals("")) {
            l += m1e.h(8, str4);
        }
        int i3 = jseVar.c;
        if (i3 != 0) {
            l += (i3 >= 0 ? m1e.n(i3) : 10) + m1e.m(11);
        }
        if (str3 != null && !str3.equals("")) {
            l += m1e.h(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            l += m1e.h(14, str2);
        }
        long j2 = jseVar.s;
        if (j2 != 180000) {
            l += m1e.l((j2 << 1) ^ (j2 >> 63)) + m1e.m(15);
        }
        long j3 = jseVar.b;
        if (j3 != 0) {
            l += m1e.l(j3) + m1e.m(17);
        }
        if (!Arrays.equals(jseVar.w, bArr2)) {
            byte[] bArr4 = jseVar.w;
            l += m1e.n(bArr4.length) + bArr4.length + m1e.m(18);
        }
        int[] iArr2 = jseVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = jseVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? m1e.n(i5) : 10;
                i++;
            }
            l = l + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            l += m1e.h(24, str);
        }
        return jseVar.E ? m1e.m(25) + 1 + l : l;
    }

    public final cke d() {
        cke ckeVar = (cke) super.clone();
        Object obj = ale.a;
        return ckeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            bif.a(null, this, new StringBuffer(), stringBuffer);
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
