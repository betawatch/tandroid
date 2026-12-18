// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class avd implements t2e, hy3, ju2, z4g {
    @Override // hy3
    public final int a(Context context, String str, boolean z) {
        return jy3.d(context, str, z);
    }

    @Override // hy3
    public final int b(Context context, String str) {
        return jy3.a(context, str);
    }

    @Override // t2e
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        return new vp9(pp2Var.e(ewe.class));
    }
}
