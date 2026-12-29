// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class jah {
    public static final void b(jah jahVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            pb6 pb6Var = new pb6();
            pb6Var.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            jahVar.a(pb6Var);
            ByteBuffer byteBuffer = pb6Var.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            cze.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(pb6 pb6Var);

    public final int c() {
        int[] iArr;
        oih oihVar = (oih) this;
        String str = oihVar.x;
        String str2 = oihVar.r;
        String str3 = oihVar.n;
        String str4 = oihVar.h;
        byte[] bArr = oihVar.e;
        long j = oihVar.a;
        int i = 0;
        int j2 = j != 0 ? pb6.j(j) + pb6.k(1) : 0;
        tih[] tihVarArr = oihVar.d;
        if (tihVarArr != null && tihVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                tih[] tihVarArr2 = oihVar.d;
                if (i2 >= tihVarArr2.length) {
                    break;
                }
                tih tihVar = tihVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = fqg.b;
        if (!Arrays.equals(bArr, bArr2)) {
            j2 += pb6.l(bArr.length) + bArr.length + pb6.k(4);
        }
        if (!Arrays.equals(oihVar.f, bArr2)) {
            byte[] bArr3 = oihVar.f;
            j2 += pb6.l(bArr3.length) + bArr3.length + pb6.k(6);
        }
        if (str4 != null && !str4.equals("")) {
            j2 += pb6.f(8, str4);
        }
        int i3 = oihVar.c;
        if (i3 != 0) {
            j2 += (i3 >= 0 ? pb6.l(i3) : 10) + pb6.k(11);
        }
        if (str3 != null && !str3.equals("")) {
            j2 += pb6.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            j2 += pb6.f(14, str2);
        }
        long j3 = oihVar.s;
        if (j3 != 180000) {
            j2 += pb6.j((j3 << 1) ^ (j3 >> 63)) + pb6.k(15);
        }
        long j4 = oihVar.b;
        if (j4 != 0) {
            j2 += pb6.j(j4) + pb6.k(17);
        }
        if (!Arrays.equals(oihVar.w, bArr2)) {
            byte[] bArr4 = oihVar.w;
            j2 += pb6.l(bArr4.length) + bArr4.length + pb6.k(18);
        }
        int[] iArr2 = oihVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = oihVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? pb6.l(i5) : 10;
                i++;
            }
            j2 = j2 + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            j2 += pb6.f(24, str);
        }
        return oihVar.H ? pb6.k(25) + 1 + j2 : j2;
    }

    public final jah d() {
        jah jahVar = (jah) super.clone();
        Object obj = hbh.a;
        return jahVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            mai.a(null, this, new StringBuffer(), stringBuffer);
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
