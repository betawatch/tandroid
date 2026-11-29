// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class mce {
    public static final void b(mce mceVar, byte[] bArr, int i) {
        try {
            obd obdVar = new obd(i, bArr);
            mceVar.a(obdVar);
            ByteBuffer byteBuffer = (ByteBuffer) obdVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            okb.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(obd obdVar);

    public final int c() {
        int[] iArr;
        tke tkeVar = (tke) this;
        String str = tkeVar.x;
        String str2 = tkeVar.r;
        String str3 = tkeVar.n;
        String str4 = tkeVar.h;
        byte[] bArr = tkeVar.e;
        long j = tkeVar.a;
        int i = 0;
        int u = j != 0 ? obd.u(j) + obd.v(1) : 0;
        yke[] ykeVarArr = tkeVar.d;
        if (ykeVarArr != null && ykeVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                yke[] ykeVarArr2 = tkeVar.d;
                if (i2 >= ykeVarArr2.length) {
                    break;
                }
                yke ykeVar = ykeVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = xmd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            u += obd.w(bArr.length) + bArr.length + obd.v(4);
        }
        if (!Arrays.equals(tkeVar.f, bArr2)) {
            byte[] bArr3 = tkeVar.f;
            u += obd.w(bArr3.length) + bArr3.length + obd.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            u += obd.o(8, str4);
        }
        int i3 = tkeVar.c;
        if (i3 != 0) {
            u += (i3 >= 0 ? obd.w(i3) : 10) + obd.v(11);
        }
        if (str3 != null && !str3.equals("")) {
            u += obd.o(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            u += obd.o(14, str2);
        }
        long j2 = tkeVar.s;
        if (j2 != 180000) {
            u += obd.u((j2 << 1) ^ (j2 >> 63)) + obd.v(15);
        }
        long j3 = tkeVar.b;
        if (j3 != 0) {
            u += obd.u(j3) + obd.v(17);
        }
        if (!Arrays.equals(tkeVar.w, bArr2)) {
            byte[] bArr4 = tkeVar.w;
            u += obd.w(bArr4.length) + bArr4.length + obd.v(18);
        }
        int[] iArr2 = tkeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = tkeVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? obd.w(i5) : 10;
                i++;
            }
            u = u + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            u += obd.o(24, str);
        }
        return tkeVar.E ? obd.v(25) + 1 + u : u;
    }

    public final mce d() {
        mce mceVar = (mce) super.clone();
        Object obj = kde.a;
        return mceVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            caf.a(null, this, new StringBuffer(), stringBuffer);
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
