// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class afd implements bnd, cu3, wr2, gpf {
    @Override // wr2
    public final Object X(dn2 dn2Var) {
        return new qe9(dn2Var.c(mge.class));
    }

    @Override // cu3
    public final int a(Context context, String str, boolean z) {
        return eu3.d(context, str, z);
    }

    @Override // cu3
    public final int b(Context context, String str) {
        return eu3.a(context, str);
    }

    @Override // bnd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
