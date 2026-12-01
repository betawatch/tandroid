// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class uee {
    public static final void b(uee ueeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            u3e u3eVar = new u3e();
            u3eVar.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            ueeVar.a(u3eVar);
            ByteBuffer byteBuffer = (ByteBuffer) u3eVar.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            kic.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(u3e u3eVar);

    public final int c() {
        int[] iArr;
        bne bneVar = (bne) this;
        String str = bneVar.x;
        String str2 = bneVar.r;
        String str3 = bneVar.n;
        String str4 = bneVar.h;
        byte[] bArr = bneVar.e;
        long j = bneVar.a;
        int i = 0;
        int k = j != 0 ? u3e.k(j) + u3e.l(1) : 0;
        gne[] gneVarArr = bneVar.d;
        if (gneVarArr != null && gneVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                gne[] gneVarArr2 = bneVar.d;
                if (i2 >= gneVarArr2.length) {
                    break;
                }
                gne gneVar = gneVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = xrd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            k += u3e.m(bArr.length) + bArr.length + u3e.l(4);
        }
        if (!Arrays.equals(bneVar.f, bArr2)) {
            byte[] bArr3 = bneVar.f;
            k += u3e.m(bArr3.length) + bArr3.length + u3e.l(6);
        }
        if (str4 != null && !str4.equals("")) {
            k += u3e.g(8, str4);
        }
        int i3 = bneVar.c;
        if (i3 != 0) {
            k += (i3 >= 0 ? u3e.m(i3) : 10) + u3e.l(11);
        }
        if (str3 != null && !str3.equals("")) {
            k += u3e.g(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            k += u3e.g(14, str2);
        }
        long j2 = bneVar.s;
        if (j2 != 180000) {
            k += u3e.k((j2 << 1) ^ (j2 >> 63)) + u3e.l(15);
        }
        long j3 = bneVar.b;
        if (j3 != 0) {
            k += u3e.k(j3) + u3e.l(17);
        }
        if (!Arrays.equals(bneVar.w, bArr2)) {
            byte[] bArr4 = bneVar.w;
            k += u3e.m(bArr4.length) + bArr4.length + u3e.l(18);
        }
        int[] iArr2 = bneVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = bneVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? u3e.m(i5) : 10;
                i++;
            }
            k = k + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            k += u3e.g(24, str);
        }
        return bneVar.E ? u3e.l(25) + 1 + k : k;
    }

    public final uee d() {
        uee ueeVar = (uee) super.clone();
        Object obj = sfe.a;
        return ueeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ncf.a(null, this, new StringBuffer(), stringBuffer);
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
