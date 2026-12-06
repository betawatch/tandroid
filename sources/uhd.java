// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uhd implements vpd, bv3, os2, bsf {
    @Override // bv3
    public final int a(Context context, String str, boolean z) {
        return dv3.d(context, str, z);
    }

    @Override // bv3
    public final int b(Context context, String str) {
        return dv3.a(context, str);
    }

    @Override // vpd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // os2
    public final Object d0(vn2 vn2Var) {
        return new xg9(vn2Var.e(fje.class));
    }
}
