// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class nue {
    public static final void b(nue nueVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            hue hueVar = new hue();
            hueVar.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            nueVar.a(hueVar);
            ByteBuffer byteBuffer = (ByteBuffer) hueVar.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            nhc.k("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(hue hueVar);

    public final int c() {
        int[] iArr;
        u2f u2fVar = (u2f) this;
        String str = u2fVar.x;
        String str2 = u2fVar.r;
        String str3 = u2fVar.n;
        String str4 = u2fVar.h;
        byte[] bArr = u2fVar.e;
        long j = u2fVar.a;
        int i = 0;
        int k = j != 0 ? hue.k(j) + hue.l(1) : 0;
        z2f[] z2fVarArr = u2fVar.d;
        if (z2fVarArr != null && z2fVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                z2f[] z2fVarArr2 = u2fVar.d;
                if (i2 >= z2fVarArr2.length) {
                    break;
                }
                z2f z2fVar = z2fVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = bae.b;
        if (!Arrays.equals(bArr, bArr2)) {
            k += hue.m(bArr.length) + bArr.length + hue.l(4);
        }
        if (!Arrays.equals(u2fVar.f, bArr2)) {
            byte[] bArr3 = u2fVar.f;
            k += hue.m(bArr3.length) + bArr3.length + hue.l(6);
        }
        if (str4 != null && !str4.equals("")) {
            k += hue.f(8, str4);
        }
        int i3 = u2fVar.c;
        if (i3 != 0) {
            k += (i3 >= 0 ? hue.m(i3) : 10) + hue.l(11);
        }
        if (str3 != null && !str3.equals("")) {
            k += hue.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            k += hue.f(14, str2);
        }
        long j2 = u2fVar.s;
        if (j2 != 180000) {
            k += hue.k((j2 << 1) ^ (j2 >> 63)) + hue.l(15);
        }
        long j3 = u2fVar.b;
        if (j3 != 0) {
            k += hue.k(j3) + hue.l(17);
        }
        if (!Arrays.equals(u2fVar.w, bArr2)) {
            byte[] bArr4 = u2fVar.w;
            k += hue.m(bArr4.length) + bArr4.length + hue.l(18);
        }
        int[] iArr2 = u2fVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = u2fVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? hue.m(i5) : 10;
                i++;
            }
            k = k + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            k += hue.f(24, str);
        }
        return u2fVar.H ? hue.l(25) + 1 + k : k;
    }

    public final nue d() {
        nue nueVar = (nue) super.clone();
        Object obj = lve.a;
        return nueVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            itf.a(null, this, new StringBuffer(), stringBuffer);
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
