// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class sde {
    public static final void b(sde sdeVar, byte[] bArr, int i) {
        try {
            ucd ucdVar = new ucd(i, bArr);
            sdeVar.a(ucdVar);
            ByteBuffer byteBuffer = (ByteBuffer) ucdVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            fhc.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(ucd ucdVar);

    public final int c() {
        int[] iArr;
        zle zleVar = (zle) this;
        String str = zleVar.x;
        String str2 = zleVar.r;
        String str3 = zleVar.n;
        String str4 = zleVar.h;
        byte[] bArr = zleVar.e;
        long j = zleVar.a;
        int i = 0;
        int u = j != 0 ? ucd.u(j) + ucd.v(1) : 0;
        eme[] emeVarArr = zleVar.d;
        if (emeVarArr != null && emeVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                eme[] emeVarArr2 = zleVar.d;
                if (i2 >= emeVarArr2.length) {
                    break;
                }
                eme emeVar = emeVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = uqd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            u += ucd.w(bArr.length) + bArr.length + ucd.v(4);
        }
        if (!Arrays.equals(zleVar.f, bArr2)) {
            byte[] bArr3 = zleVar.f;
            u += ucd.w(bArr3.length) + bArr3.length + ucd.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            u += ucd.o(8, str4);
        }
        int i3 = zleVar.c;
        if (i3 != 0) {
            u += (i3 >= 0 ? ucd.w(i3) : 10) + ucd.v(11);
        }
        if (str3 != null && !str3.equals("")) {
            u += ucd.o(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            u += ucd.o(14, str2);
        }
        long j2 = zleVar.s;
        if (j2 != 180000) {
            u += ucd.u((j2 << 1) ^ (j2 >> 63)) + ucd.v(15);
        }
        long j3 = zleVar.b;
        if (j3 != 0) {
            u += ucd.u(j3) + ucd.v(17);
        }
        if (!Arrays.equals(zleVar.w, bArr2)) {
            byte[] bArr4 = zleVar.w;
            u += ucd.w(bArr4.length) + bArr4.length + ucd.v(18);
        }
        int[] iArr2 = zleVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = zleVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? ucd.w(i5) : 10;
                i++;
            }
            u = u + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            u += ucd.o(24, str);
        }
        return zleVar.E ? ucd.v(25) + 1 + u : u;
    }

    public final sde d() {
        sde sdeVar = (sde) super.clone();
        Object obj = qee.a;
        return sdeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            jbf.a(null, this, new StringBuffer(), stringBuffer);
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
