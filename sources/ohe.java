// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class ohe {
    public static final void b(ohe oheVar, byte[] bArr, int i) {
        try {
            rgd rgdVar = new rgd(i, bArr);
            oheVar.a(rgdVar);
            ByteBuffer byteBuffer = (ByteBuffer) rgdVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            lec.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(rgd rgdVar);

    public final int c() {
        int[] iArr;
        vpe vpeVar = (vpe) this;
        String str = vpeVar.x;
        String str2 = vpeVar.r;
        String str3 = vpeVar.n;
        String str4 = vpeVar.h;
        byte[] bArr = vpeVar.e;
        long j = vpeVar.a;
        int i = 0;
        int u = j != 0 ? rgd.u(j) + rgd.v(1) : 0;
        aqe[] aqeVarArr = vpeVar.d;
        if (aqeVarArr != null && aqeVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                aqe[] aqeVarArr2 = vpeVar.d;
                if (i2 >= aqeVarArr2.length) {
                    break;
                }
                aqe aqeVar = aqeVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = sud.b;
        if (!Arrays.equals(bArr, bArr2)) {
            u += rgd.w(bArr.length) + bArr.length + rgd.v(4);
        }
        if (!Arrays.equals(vpeVar.f, bArr2)) {
            byte[] bArr3 = vpeVar.f;
            u += rgd.w(bArr3.length) + bArr3.length + rgd.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            u += rgd.q(8, str4);
        }
        int i3 = vpeVar.c;
        if (i3 != 0) {
            u += (i3 >= 0 ? rgd.w(i3) : 10) + rgd.v(11);
        }
        if (str3 != null && !str3.equals("")) {
            u += rgd.q(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            u += rgd.q(14, str2);
        }
        long j2 = vpeVar.s;
        if (j2 != 180000) {
            u += rgd.u((j2 << 1) ^ (j2 >> 63)) + rgd.v(15);
        }
        long j3 = vpeVar.b;
        if (j3 != 0) {
            u += rgd.u(j3) + rgd.v(17);
        }
        if (!Arrays.equals(vpeVar.w, bArr2)) {
            byte[] bArr4 = vpeVar.w;
            u += rgd.w(bArr4.length) + bArr4.length + rgd.v(18);
        }
        int[] iArr2 = vpeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = vpeVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? rgd.w(i5) : 10;
                i++;
            }
            u = u + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            u += rgd.q(24, str);
        }
        return vpeVar.E ? rgd.v(25) + 1 + u : u;
    }

    public final ohe d() {
        ohe oheVar = (ohe) super.clone();
        Object obj = mie.a;
        return oheVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            mff.a(null, this, new StringBuffer(), stringBuffer);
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
