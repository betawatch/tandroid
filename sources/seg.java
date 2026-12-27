// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class seg {
    public static final void b(seg segVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            nh6 nh6Var = new nh6();
            nh6Var.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            segVar.a(nh6Var);
            ByteBuffer byteBuffer = nh6Var.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            mvd.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(nh6 nh6Var);

    public final int c() {
        int[] iArr;
        ymg ymgVar = (ymg) this;
        String str = ymgVar.x;
        String str2 = ymgVar.r;
        String str3 = ymgVar.n;
        String str4 = ymgVar.h;
        byte[] bArr = ymgVar.e;
        long j = ymgVar.a;
        int i = 0;
        int j2 = j != 0 ? nh6.j(j) + nh6.k(1) : 0;
        dng[] dngVarArr = ymgVar.d;
        if (dngVarArr != null && dngVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                dng[] dngVarArr2 = ymgVar.d;
                if (i2 >= dngVarArr2.length) {
                    break;
                }
                dng dngVar = dngVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = vuf.b;
        if (!Arrays.equals(bArr, bArr2)) {
            j2 += nh6.l(bArr.length) + bArr.length + nh6.k(4);
        }
        if (!Arrays.equals(ymgVar.f, bArr2)) {
            byte[] bArr3 = ymgVar.f;
            j2 += nh6.l(bArr3.length) + bArr3.length + nh6.k(6);
        }
        if (str4 != null && !str4.equals("")) {
            j2 += nh6.f(8, str4);
        }
        int i3 = ymgVar.c;
        if (i3 != 0) {
            j2 += (i3 >= 0 ? nh6.l(i3) : 10) + nh6.k(11);
        }
        if (str3 != null && !str3.equals("")) {
            j2 += nh6.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            j2 += nh6.f(14, str2);
        }
        long j3 = ymgVar.s;
        if (j3 != 180000) {
            j2 += nh6.j((j3 << 1) ^ (j3 >> 63)) + nh6.k(15);
        }
        long j4 = ymgVar.b;
        if (j4 != 0) {
            j2 += nh6.j(j4) + nh6.k(17);
        }
        if (!Arrays.equals(ymgVar.w, bArr2)) {
            byte[] bArr4 = ymgVar.w;
            j2 += nh6.l(bArr4.length) + bArr4.length + nh6.k(18);
        }
        int[] iArr2 = ymgVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = ymgVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? nh6.l(i5) : 10;
                i++;
            }
            j2 = j2 + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            j2 += nh6.f(24, str);
        }
        return ymgVar.H ? nh6.k(25) + 1 + j2 : j2;
    }

    public final seg d() {
        seg segVar = (seg) super.clone();
        Object obj = qfg.a;
        return segVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            heh.a(null, this, new StringBuffer(), stringBuffer);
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
