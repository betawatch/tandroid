// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class hgg {
    public static final void b(hgg hggVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ph6 ph6Var = new ph6();
            ph6Var.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            hggVar.a(ph6Var);
            ByteBuffer byteBuffer = ph6Var.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            zwd.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(ph6 ph6Var);

    public final int c() {
        int[] iArr;
        nog nogVar = (nog) this;
        String str = nogVar.x;
        String str2 = nogVar.r;
        String str3 = nogVar.n;
        String str4 = nogVar.h;
        byte[] bArr = nogVar.e;
        long j = nogVar.a;
        int i = 0;
        int j2 = j != 0 ? ph6.j(j) + ph6.k(1) : 0;
        sog[] sogVarArr = nogVar.d;
        if (sogVarArr != null && sogVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                sog[] sogVarArr2 = nogVar.d;
                if (i2 >= sogVarArr2.length) {
                    break;
                }
                sog sogVar = sogVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = ewf.b;
        if (!Arrays.equals(bArr, bArr2)) {
            j2 += ph6.l(bArr.length) + bArr.length + ph6.k(4);
        }
        if (!Arrays.equals(nogVar.f, bArr2)) {
            byte[] bArr3 = nogVar.f;
            j2 += ph6.l(bArr3.length) + bArr3.length + ph6.k(6);
        }
        if (str4 != null && !str4.equals("")) {
            j2 += ph6.f(8, str4);
        }
        int i3 = nogVar.c;
        if (i3 != 0) {
            j2 += (i3 >= 0 ? ph6.l(i3) : 10) + ph6.k(11);
        }
        if (str3 != null && !str3.equals("")) {
            j2 += ph6.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            j2 += ph6.f(14, str2);
        }
        long j3 = nogVar.s;
        if (j3 != 180000) {
            j2 += ph6.j((j3 << 1) ^ (j3 >> 63)) + ph6.k(15);
        }
        long j4 = nogVar.b;
        if (j4 != 0) {
            j2 += ph6.j(j4) + ph6.k(17);
        }
        if (!Arrays.equals(nogVar.w, bArr2)) {
            byte[] bArr4 = nogVar.w;
            j2 += ph6.l(bArr4.length) + bArr4.length + ph6.k(18);
        }
        int[] iArr2 = nogVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = nogVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? ph6.l(i5) : 10;
                i++;
            }
            j2 = j2 + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            j2 += ph6.f(24, str);
        }
        return nogVar.H ? ph6.k(25) + 1 + j2 : j2;
    }

    public final hgg d() {
        hgg hggVar = (hgg) super.clone();
        Object obj = fhg.a;
        return hggVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ofh.a(null, this, new StringBuffer(), stringBuffer);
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
