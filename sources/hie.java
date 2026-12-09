// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class hie {
    public static final void b(hie hieVar, byte[] bArr, int i) {
        try {
            sm9 sm9Var = new sm9(i, bArr);
            hieVar.a(sm9Var);
            ByteBuffer byteBuffer = (ByteBuffer) sm9Var.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            ffc.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(sm9 sm9Var);

    public final int c() {
        int[] iArr;
        oqe oqeVar = (oqe) this;
        String str = oqeVar.x;
        String str2 = oqeVar.r;
        String str3 = oqeVar.n;
        String str4 = oqeVar.h;
        byte[] bArr = oqeVar.e;
        long j = oqeVar.a;
        int i = 0;
        int p0 = j != 0 ? sm9.p0(j) + sm9.q0(1) : 0;
        tqe[] tqeVarArr = oqeVar.d;
        if (tqeVarArr != null && tqeVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                tqe[] tqeVarArr2 = oqeVar.d;
                if (i2 >= tqeVarArr2.length) {
                    break;
                }
                tqe tqeVar = tqeVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = kvd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            p0 += sm9.r0(bArr.length) + bArr.length + sm9.q0(4);
        }
        if (!Arrays.equals(oqeVar.f, bArr2)) {
            byte[] bArr3 = oqeVar.f;
            p0 += sm9.r0(bArr3.length) + bArr3.length + sm9.q0(6);
        }
        if (str4 != null && !str4.equals("")) {
            p0 += sm9.j0(8, str4);
        }
        int i3 = oqeVar.c;
        if (i3 != 0) {
            p0 += (i3 >= 0 ? sm9.r0(i3) : 10) + sm9.q0(11);
        }
        if (str3 != null && !str3.equals("")) {
            p0 += sm9.j0(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            p0 += sm9.j0(14, str2);
        }
        long j2 = oqeVar.s;
        if (j2 != 180000) {
            p0 += sm9.p0((j2 << 1) ^ (j2 >> 63)) + sm9.q0(15);
        }
        long j3 = oqeVar.b;
        if (j3 != 0) {
            p0 += sm9.p0(j3) + sm9.q0(17);
        }
        if (!Arrays.equals(oqeVar.w, bArr2)) {
            byte[] bArr4 = oqeVar.w;
            p0 += sm9.r0(bArr4.length) + bArr4.length + sm9.q0(18);
        }
        int[] iArr2 = oqeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = oqeVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? sm9.r0(i5) : 10;
                i++;
            }
            p0 = p0 + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            p0 += sm9.j0(24, str);
        }
        return oqeVar.E ? sm9.q0(25) + 1 + p0 : p0;
    }

    public final hie d() {
        hie hieVar = (hie) super.clone();
        Object obj = fje.a;
        return hieVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ggf.a(null, this, new StringBuffer(), stringBuffer);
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
