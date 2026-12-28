// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class p6h {
    public static final void b(p6h p6hVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            lb6 lb6Var = new lb6();
            lb6Var.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            p6hVar.a(lb6Var);
            ByteBuffer byteBuffer = lb6Var.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            wte.i("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(lb6 lb6Var);

    public final int c() {
        int[] iArr;
        ueh uehVar = (ueh) this;
        String str = uehVar.x;
        String str2 = uehVar.r;
        String str3 = uehVar.n;
        String str4 = uehVar.h;
        byte[] bArr = uehVar.e;
        long j = uehVar.a;
        int i = 0;
        int j2 = j != 0 ? lb6.j(j) + lb6.k(1) : 0;
        zeh[] zehVarArr = uehVar.d;
        if (zehVarArr != null && zehVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zeh[] zehVarArr2 = uehVar.d;
                if (i2 >= zehVarArr2.length) {
                    break;
                }
                zeh zehVar = zehVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = rmg.b;
        if (!Arrays.equals(bArr, bArr2)) {
            j2 += lb6.l(bArr.length) + bArr.length + lb6.k(4);
        }
        if (!Arrays.equals(uehVar.f, bArr2)) {
            byte[] bArr3 = uehVar.f;
            j2 += lb6.l(bArr3.length) + bArr3.length + lb6.k(6);
        }
        if (str4 != null && !str4.equals("")) {
            j2 += lb6.f(8, str4);
        }
        int i3 = uehVar.c;
        if (i3 != 0) {
            j2 += (i3 >= 0 ? lb6.l(i3) : 10) + lb6.k(11);
        }
        if (str3 != null && !str3.equals("")) {
            j2 += lb6.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            j2 += lb6.f(14, str2);
        }
        long j3 = uehVar.s;
        if (j3 != 180000) {
            j2 += lb6.j((j3 << 1) ^ (j3 >> 63)) + lb6.k(15);
        }
        long j4 = uehVar.b;
        if (j4 != 0) {
            j2 += lb6.j(j4) + lb6.k(17);
        }
        if (!Arrays.equals(uehVar.w, bArr2)) {
            byte[] bArr4 = uehVar.w;
            j2 += lb6.l(bArr4.length) + bArr4.length + lb6.k(18);
        }
        int[] iArr2 = uehVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = uehVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? lb6.l(i5) : 10;
                i++;
            }
            j2 = j2 + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            j2 += lb6.f(24, str);
        }
        return uehVar.H ? lb6.k(25) + 1 + j2 : j2;
    }

    public final p6h d() {
        p6h p6hVar = (p6h) super.clone();
        Object obj = n7h.a;
        return p6hVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            v6i.a(null, this, new StringBuffer(), stringBuffer);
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
