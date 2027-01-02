// default package

import android.os.Bundle;
import android.os.IBinder;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k41 {
    public static final int b = q61.a;
    public final f41 a;

    public k41(byte[] bArr) {
        vp5 p = xp5.p();
        int length = bArr.length;
        int i = b;
        int g = ojf.g(length, i);
        for (int i2 = 0; i2 < g; i2++) {
            Bundle bundle = new Bundle();
            int i3 = i2 * i;
            bundle.putByteArray("bytes", Arrays.copyOfRange(bArr, i3, Math.min(i3 + i, bArr.length)));
            p.c(bundle);
        }
        this.a = new f41(p.g());
    }

    public static byte[] a(Bundle bundle) {
        IBinder binder = bundle.getBinder(l41.g);
        if (binder != null) {
            try {
                xp5 a = f41.a(binder);
                if (a.isEmpty()) {
                    return ojf.b;
                }
                byte[] byteArray = ((Bundle) p1i.c(a)).getByteArray("bytes");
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
                dog.h("BundleableByteArray", "Failed to read byte array from bundle list retriever", e);
                return null;
            }
        }
        return null;
    }
}
