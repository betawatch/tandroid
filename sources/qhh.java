// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class qhh {
    public static final void b(qhh qhhVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            z56 z56Var = new z56();
            z56Var.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            qhhVar.a(z56Var);
            ByteBuffer byteBuffer = z56Var.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            o7f.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(z56 z56Var);

    public final int c() {
        int[] iArr;
        vph vphVar = (vph) this;
        String str = vphVar.x;
        String str2 = vphVar.r;
        String str3 = vphVar.n;
        String str4 = vphVar.h;
        byte[] bArr = vphVar.e;
        long j = vphVar.a;
        int i = 0;
        int j2 = j != 0 ? z56.j(j) + z56.k(1) : 0;
        aqh[] aqhVarArr = vphVar.d;
        if (aqhVarArr != null && aqhVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                aqh[] aqhVarArr2 = vphVar.d;
                if (i2 >= aqhVarArr2.length) {
                    break;
                }
                aqh aqhVar = aqhVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = sxg.b;
        if (!Arrays.equals(bArr, bArr2)) {
            j2 += z56.l(bArr.length) + bArr.length + z56.k(4);
        }
        if (!Arrays.equals(vphVar.f, bArr2)) {
            byte[] bArr3 = vphVar.f;
            j2 += z56.l(bArr3.length) + bArr3.length + z56.k(6);
        }
        if (str4 != null && !str4.equals("")) {
            j2 += z56.f(8, str4);
        }
        int i3 = vphVar.c;
        if (i3 != 0) {
            j2 += (i3 >= 0 ? z56.l(i3) : 10) + z56.k(11);
        }
        if (str3 != null && !str3.equals("")) {
            j2 += z56.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            j2 += z56.f(14, str2);
        }
        long j3 = vphVar.s;
        if (j3 != 180000) {
            j2 += z56.j((j3 << 1) ^ (j3 >> 63)) + z56.k(15);
        }
        long j4 = vphVar.b;
        if (j4 != 0) {
            j2 += z56.j(j4) + z56.k(17);
        }
        if (!Arrays.equals(vphVar.w, bArr2)) {
            byte[] bArr4 = vphVar.w;
            j2 += z56.l(bArr4.length) + bArr4.length + z56.k(18);
        }
        int[] iArr2 = vphVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = vphVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? z56.l(i5) : 10;
                i++;
            }
            j2 = j2 + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            j2 += z56.f(24, str);
        }
        return vphVar.H ? z56.k(25) + 1 + j2 : j2;
    }

    public final qhh d() {
        qhh qhhVar = (qhh) super.clone();
        Object obj = oih.a;
        return qhhVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            sli.a(null, this, new StringBuffer(), stringBuffer);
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
