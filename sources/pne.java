// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class pne {
    public static final void b(pne pneVar, byte[] bArr, int i) {
        try {
            oq9 oq9Var = new oq9(i, bArr);
            pneVar.a(oq9Var);
            ByteBuffer byteBuffer = (ByteBuffer) oq9Var.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            gic.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(oq9 oq9Var);

    public final int c() {
        int[] iArr;
        vve vveVar = (vve) this;
        String str = vveVar.x;
        String str2 = vveVar.r;
        String str3 = vveVar.n;
        String str4 = vveVar.h;
        byte[] bArr = vveVar.e;
        long j = vveVar.a;
        int i = 0;
        int P = j != 0 ? oq9.P(j) + oq9.Q(1) : 0;
        awe[] aweVarArr = vveVar.d;
        if (aweVarArr != null && aweVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                awe[] aweVarArr2 = vveVar.d;
                if (i2 >= aweVarArr2.length) {
                    break;
                }
                awe aweVar = aweVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = cyd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            P += oq9.R(bArr.length) + bArr.length + oq9.Q(4);
        }
        if (!Arrays.equals(vveVar.f, bArr2)) {
            byte[] bArr3 = vveVar.f;
            P += oq9.R(bArr3.length) + bArr3.length + oq9.Q(6);
        }
        if (str4 != null && !str4.equals("")) {
            P += oq9.J(8, str4);
        }
        int i3 = vveVar.c;
        if (i3 != 0) {
            P += (i3 >= 0 ? oq9.R(i3) : 10) + oq9.Q(11);
        }
        if (str3 != null && !str3.equals("")) {
            P += oq9.J(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            P += oq9.J(14, str2);
        }
        long j2 = vveVar.s;
        if (j2 != 180000) {
            P += oq9.P((j2 << 1) ^ (j2 >> 63)) + oq9.Q(15);
        }
        long j3 = vveVar.b;
        if (j3 != 0) {
            P += oq9.P(j3) + oq9.Q(17);
        }
        if (!Arrays.equals(vveVar.w, bArr2)) {
            byte[] bArr4 = vveVar.w;
            P += oq9.R(bArr4.length) + bArr4.length + oq9.Q(18);
        }
        int[] iArr2 = vveVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = vveVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? oq9.R(i5) : 10;
                i++;
            }
            P = P + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            P += oq9.J(24, str);
        }
        return vveVar.E ? oq9.Q(25) + 1 + P : P;
    }

    public final pne d() {
        pne pneVar = (pne) super.clone();
        Object obj = noe.a;
        return pneVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            llf.a(null, this, new StringBuffer(), stringBuffer);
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
