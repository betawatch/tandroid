// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class tfe {
    public static final void b(tfe tfeVar, byte[] bArr, int i) {
        try {
            wed wedVar = new wed(i, bArr);
            tfeVar.a(wedVar);
            ByteBuffer byteBuffer = (ByteBuffer) wedVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            rkc.f("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(wed wedVar);

    public final int c() {
        int[] iArr;
        aoe aoeVar = (aoe) this;
        String str = aoeVar.x;
        String str2 = aoeVar.r;
        String str3 = aoeVar.n;
        String str4 = aoeVar.h;
        byte[] bArr = aoeVar.e;
        long j = aoeVar.a;
        int i = 0;
        int u = j != 0 ? wed.u(j) + wed.v(1) : 0;
        foe[] foeVarArr = aoeVar.d;
        if (foeVarArr != null && foeVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                foe[] foeVarArr2 = aoeVar.d;
                if (i2 >= foeVarArr2.length) {
                    break;
                }
                foe foeVar = foeVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = xsd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            u += wed.w(bArr.length) + bArr.length + wed.v(4);
        }
        if (!Arrays.equals(aoeVar.f, bArr2)) {
            byte[] bArr3 = aoeVar.f;
            u += wed.w(bArr3.length) + bArr3.length + wed.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            u += wed.q(8, str4);
        }
        int i3 = aoeVar.c;
        if (i3 != 0) {
            u += (i3 >= 0 ? wed.w(i3) : 10) + wed.v(11);
        }
        if (str3 != null && !str3.equals("")) {
            u += wed.q(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            u += wed.q(14, str2);
        }
        long j2 = aoeVar.s;
        if (j2 != 180000) {
            u += wed.u((j2 << 1) ^ (j2 >> 63)) + wed.v(15);
        }
        long j3 = aoeVar.b;
        if (j3 != 0) {
            u += wed.u(j3) + wed.v(17);
        }
        if (!Arrays.equals(aoeVar.w, bArr2)) {
            byte[] bArr4 = aoeVar.w;
            u += wed.w(bArr4.length) + bArr4.length + wed.v(18);
        }
        int[] iArr2 = aoeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = aoeVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? wed.w(i5) : 10;
                i++;
            }
            u = u + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            u += wed.q(24, str);
        }
        return aoeVar.E ? wed.v(25) + 1 + u : u;
    }

    public final tfe d() {
        tfe tfeVar = (tfe) super.clone();
        Object obj = rge.a;
        return tfeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ndf.a(null, this, new StringBuffer(), stringBuffer);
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
