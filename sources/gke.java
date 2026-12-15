// default package

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class gke {
    public static final void b(gke gkeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            q1e q1eVar = new q1e();
            q1eVar.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            gkeVar.a(q1eVar);
            ByteBuffer byteBuffer = (ByteBuffer) q1eVar.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            rfc.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(q1e q1eVar);

    public final int c() {
        int[] iArr;
        nse nseVar = (nse) this;
        String str = nseVar.x;
        String str2 = nseVar.r;
        String str3 = nseVar.n;
        String str4 = nseVar.h;
        byte[] bArr = nseVar.e;
        long j = nseVar.a;
        int i = 0;
        int l = j != 0 ? q1e.l(j) + q1e.m(1) : 0;
        sse[] sseVarArr = nseVar.d;
        if (sseVarArr != null && sseVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                sse[] sseVarArr2 = nseVar.d;
                if (i2 >= sseVarArr2.length) {
                    break;
                }
                sse sseVar = sseVarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = jxd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            l += q1e.n(bArr.length) + bArr.length + q1e.m(4);
        }
        if (!Arrays.equals(nseVar.f, bArr2)) {
            byte[] bArr3 = nseVar.f;
            l += q1e.n(bArr3.length) + bArr3.length + q1e.m(6);
        }
        if (str4 != null && !str4.equals("")) {
            l += q1e.h(8, str4);
        }
        int i3 = nseVar.c;
        if (i3 != 0) {
            l += (i3 >= 0 ? q1e.n(i3) : 10) + q1e.m(11);
        }
        if (str3 != null && !str3.equals("")) {
            l += q1e.h(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            l += q1e.h(14, str2);
        }
        long j2 = nseVar.s;
        if (j2 != 180000) {
            l += q1e.l((j2 << 1) ^ (j2 >> 63)) + q1e.m(15);
        }
        long j3 = nseVar.b;
        if (j3 != 0) {
            l += q1e.l(j3) + q1e.m(17);
        }
        if (!Arrays.equals(nseVar.w, bArr2)) {
            byte[] bArr4 = nseVar.w;
            l += q1e.n(bArr4.length) + bArr4.length + q1e.m(18);
        }
        int[] iArr2 = nseVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = nseVar.y;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? q1e.n(i5) : 10;
                i++;
            }
            l = l + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            l += q1e.h(24, str);
        }
        return nseVar.E ? q1e.m(25) + 1 + l : l;
    }

    public final gke d() {
        gke gkeVar = (gke) super.clone();
        Object obj = ele.a;
        return gkeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            fif.a(null, this, new StringBuffer(), stringBuffer);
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
