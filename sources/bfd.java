// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
