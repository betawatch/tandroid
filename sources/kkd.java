// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kkd implements lsd, uv3, et2, ruf {
    @Override // et2
    public final Object H(mo2 mo2Var) {
        return new xi9(mo2Var.e(wle.class));
    }

    @Override // uv3
    public final int a(Context context, String str, boolean z) {
        return wv3.d(context, str, z);
    }

    @Override // uv3
    public final int b(Context context, String str) {
        return wv3.a(context, str);
    }

    @Override // lsd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
