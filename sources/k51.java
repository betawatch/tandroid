// default package

import android.os.Bundle;
import android.os.IBinder;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k51 {
    public static final int b = r71.a;
    public final f51 a;

    public k51(byte[] bArr) {
        sz5 p = uz5.p();
        int length = bArr.length;
        int i = b;
        int g = ovc.g(length, i);
        for (int i2 = 0; i2 < g; i2++) {
            Bundle bundle = new Bundle();
            int i3 = i2 * i;
            bundle.putByteArray("bytes", Arrays.copyOfRange(bArr, i3, Math.min(i3 + i, bArr.length)));
            p.c(bundle);
        }
        this.a = new f51(p.g());
    }

    public static byte[] a(Bundle bundle) {
        IBinder binder = bundle.getBinder(l51.g);
        if (binder != null) {
            try {
                uz5 a = f51.a(binder);
                if (a.isEmpty()) {
                    return ovc.b;
                }
                byte[] byteArray = ((Bundle) kcf.c(a)).getByteArray("bytes");
                if (byteArray != null) {
                    int size = a.size() - 1;
                    int i = b;
                    int i2 = size * i;
                    byte[] bArr = new byte[byteArray.length + i2];
                    System.arraycopy(byteArray, 0, bArr, i2, byteArray.length);
                    for (int i3 = 0; i3 < size; i3++) {
                        byte[] byteArray2 = ((Bundle) a.get(i3)).getByteArray("bytes");
                        if (byteArray2 != null && byteArray2.length == i) {
                            System.arraycopy(byteArray2, 0, bArr, i3 * i, i);
                        }
                    }
                    return bArr;
                }
            } catch (RuntimeException e) {
                v0e.h("BundleableByteArray", "Failed to read byte array from bundle list retriever", e);
                return null;
            }
        }
        return null;
    }
}
