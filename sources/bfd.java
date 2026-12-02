// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bfd implements cnd, bu3, wr2, hpf {
    @Override // wr2
    public final Object X(dn2 dn2Var) {
        return new re9(dn2Var.c(nge.class));
    }

    @Override // bu3
    public final int a(Context context, String str, boolean z) {
        return du3.d(context, str, z);
    }

    @Override // bu3
    public final int b(Context context, String str) {
        return du3.a(context, str);
    }

    @Override // cnd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
