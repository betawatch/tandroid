// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class ufe {
    public static final void b(ufe ufeVar, byte[] bArr, int i) {
        try {
            xed xedVar = new xed(i, bArr);
            ufeVar.a(xedVar);
            ByteBuffer byteBuffer = (ByteBuffer) xedVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            rkc.f("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(xed xedVar);

    public final int c() {
        int[] iArr;
        boe boeVar = (boe) this;
        String str = boeVar.x;
        String str2 = boeVar.r;
        String str3 = boeVar.n;
        String str4 = boeVar.h;
        byte[] bArr = boeVar.e;
        long j = boeVar.a;
        int i = 0;
        int u = j != 0 ? xed.u(j) + xed.v(1) : 0;
        goe[] goeVarArr = boeVar.d;
        if (goeVarArr != null && goeVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                goe[] goeVarArr2 = boeVar.d;
                if (i2 >= goeVarArr2.length) {
                    break;
                }
                goe goeVar = goeVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = ysd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            u += xed.w(bArr.length) + bArr.length + xed.v(4);
        }
        if (!Arrays.equals(boeVar.f, bArr2)) {
            byte[] bArr3 = boeVar.f;
            u += xed.w(bArr3.length) + bArr3.length + xed.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            u += xed.q(8, str4);
        }
        int i3 = boeVar.c;
        if (i3 != 0) {
            u += (i3 >= 0 ? xed.w(i3) : 10) + xed.v(11);
        }
        if (str3 != null && !str3.equals("")) {
            u += xed.q(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            u += xed.q(14, str2);
        }
        long j2 = boeVar.s;
        if (j2 != 180000) {
            u += xed.u((j2 << 1) ^ (j2 >> 63)) + xed.v(15);
        }
        long j3 = boeVar.b;
        if (j3 != 0) {
            u += xed.u(j3) + xed.v(17);
        }
        if (!Arrays.equals(boeVar.w, bArr2)) {
            byte[] bArr4 = boeVar.w;
            u += xed.w(bArr4.length) + bArr4.length + xed.v(18);
        }
        int[] iArr2 = boeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = boeVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? xed.w(i5) : 10;
                i++;
            }
            u = u + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            u += xed.q(24, str);
        }
        return boeVar.E ? xed.v(25) + 1 + u : u;
    }

    public final ufe d() {
        ufe ufeVar = (ufe) super.clone();
        Object obj = sge.a;
        return ufeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            odf.a(null, this, new StringBuffer(), stringBuffer);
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
