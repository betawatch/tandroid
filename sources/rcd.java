// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rcd implements rkd, cu3, zr2, ymf {
    @Override // cu3
    public final int a(Context context, String str, boolean z) {
        return eu3.d(context, str, z);
    }

    @Override // cu3
    public final int b(Context context, String str) {
        return eu3.a(context, str);
    }

    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        return new pc9(hn2Var.d(dee.class));
    }

    @Override // rkd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
