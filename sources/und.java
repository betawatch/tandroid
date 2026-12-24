// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class und implements wvd, vv3, ct2, byf {
    @Override // ct2
    public final Object K(ko2 ko2Var) {
        return new uk9(ko2Var.d(gpe.class));
    }

    @Override // vv3
    public final int a(Context context, String str, boolean z) {
        return xv3.d(context, str, z);
    }

    @Override // vv3
    public final int b(Context context, String str) {
        return xv3.a(context, str);
    }

    @Override // wvd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
